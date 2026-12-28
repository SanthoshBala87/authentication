import {
  visibilityHidden,
  visibilityVisible,
} from "../../utilities/displayutils.js";
import { loginValidation } from "../../utilities/validation.js";
import { showLoading, hideLoading } from "../../utilities/loadinganimation.js";
import { LOGIN_API_URL } from "../../utilities/applicationproperties.js";
import { apiRequest } from "../../utilities/api.js";
import { hidePasswordText } from "../../utilities/showandhidepassword.js";

const emailInput = document.querySelector("#email");
const passwordInput = document.querySelector("#password");

const loginButton = document.querySelector("#login-button");

const loginFailed = document.querySelector("#login-failed");

loginButton.addEventListener("click", loginUser);
async function loginUser() {
  showLoading(loginButton);
  const hasErrors = loginValidation(emailInput, passwordInput);
  if (!hasErrors) {
    hideLoading(loginButton);
    return;
  }
  await login();
}

function userCredentials() {
  return {
    email: emailInput.value.trim().toLowerCase(),
    password: passwordInput.value,
  };
}
async function login() {
  try {
    hidePasswordText();
    const response = await apiRequest(LOGIN_API_URL, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      credentials: "include", //Include this when browser send/receive cookies
      body: JSON.stringify(userCredentials()),
    });
    if (!response.ok) {
      const error = await response.json();
      showLoginFailed(error.message.exception);
      hideLoading(loginButton);
      return;
    }
    const data = await response.json();
    hideLoading(loginButton);
    emailInput.value = "";
    passwordInput.value = "";
    window.location.href = "../../users/dashboard.html";
  } catch (exception) {
    hideLoading(loginButton);
  }
}

let timeoutId = null;
function showLoginFailed(message) {
  clearTimeout(timeoutId);
  loginFailed.textContent = message;
  visibilityVisible(loginFailed);
  timeoutId = setTimeout(() => {
    visibilityHidden(loginFailed);
    loginFailed.textContent = "";
  }, 5000);
}
