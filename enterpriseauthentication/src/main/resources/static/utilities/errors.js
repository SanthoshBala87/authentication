import { visibilityVisible, visibilityHidden } from "./displayutils.js";

const nameError = document.querySelector("#name-error");
const emailError = document.querySelector("#email-error");
const passwordError = document.querySelector("#password-error");

function assignNameError(errors) {
  if (nameError) {
    if (errors.name) {
      nameError.textContent = errors.name;
      visibilityVisible(nameError);
    } else {
      nameError.textContent = "";
      visibilityHidden(nameError);
    }
  }
}

function assignEmailError(errors) {
  if (errors.email) {
    emailError.textContent = errors.email;
    visibilityVisible(emailError);
  } else {
    emailError.textContent = "";
    visibilityHidden(emailError);
  }
}

function assignPasswordError(errors) {
  if (errors.password) {
    passwordError.textContent = errors.password;
    visibilityVisible(passwordError);
  } else {
    passwordError.textContent = "";
    visibilityHidden(passwordError);
  }
}

export function assignErrors(errors) {
  assignNameError(errors);
  assignEmailError(errors);
  assignPasswordError(errors);
}
