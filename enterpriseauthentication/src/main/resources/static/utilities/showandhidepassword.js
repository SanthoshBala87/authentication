import { displayNone, displayBlock } from "./displayutils.js";
const passwordInput = document.querySelector("#password");

const showPassword = document.querySelector("#show-password");
const hidePassword = document.querySelector("#hide-password");

showPassword.addEventListener("click", showPasswordText);
function showPasswordText() {
  passwordInput.type = "text";
  displayNone(showPassword);
  displayBlock(hidePassword);
}

hidePassword.addEventListener("click", hidePasswordText);
export function hidePasswordText() {
  passwordInput.type = "password";
  displayNone(hidePassword);
  displayBlock(showPassword);
}
