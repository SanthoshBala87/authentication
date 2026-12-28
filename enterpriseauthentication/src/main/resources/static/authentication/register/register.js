import { registrationValidation } from "../../utilities/validation.js";
import { REGISTRATION_API_URL } from "../../utilities/applicationproperties.js";
import { apiRequest } from "../../utilities/api.js";
import { showLoading, hideLoading } from "../../utilities/loadinganimation.js";
import { hidePasswordText } from "../../utilities/showandhidepassword.js";

const nameInput = document.querySelector("#name");
const emailInput = document.querySelector("#email");
const passwordInput = document.querySelector("#password");

const registerButton = document.querySelector("#register-button");

registerButton.addEventListener("click", registerUser);
async function registerUser() {
  showLoading(registerButton);
  const hasErrors = registrationValidation(
    nameInput,
    emailInput,
    passwordInput,
  );
  if (!hasErrors) {
    hideLoading(registerButton);
    return;
  }
  await postUser();
}

function userRegistrationData() {
  const userData = {
    name: nameInput.value.trim(),
    email: emailInput.value.trim().toLowerCase(),
    password: passwordInput.value,
  };
  return userData;
}

async function postUser() {
  try {
    hidePasswordText();
    const response = await apiRequest(REGISTRATION_API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      credentials: "include", //include this when cookie is sent/receive by frontend(browser/backend)
      body: JSON.stringify(userRegistrationData()),
    });
    if (!response.ok) {
      const errors = await response.json();
      assignErrors(errors);
      hideLoading(registerButton);
      return;
    }
    nameInput.value = "";
    emailInput.value = "";
    passwordInput.value = "";
    hideLoading(registerButton);
    window.location.href = "../../users/dashboard.html";
  } catch (exception) {
    hideLoading(registerButton);
  }
}
