import { assignErrors } from "./errors.js";
function validateName(name, errors) {
  if (
    name === null ||
    name.trim() === "" ||
    !/^[A-Za-z\.\_\-\s]{3,50}$/.test(name.trim())
  ) {
    errors.name = "Enter a valid name ( e.g. balasanthosh )";
  }
}

function validateEmail(email, errors) {
  if (
    email === null ||
    email.trim() === "" ||
    !/^[A-Za-z][A-Za-z0-9\.\-\_]*@[A-Za-z0-9\.\-\_]{2,25}\.[A-Za-z]{2,15}$/.test(
      email.trim(),
    )
  ) {
    errors.email = "Enter a valid email ( e.g. balasanthosh@fmail.com )";
  }
}

function validatePassword(password, errors) {
  if (
    password === null ||
    password.trim() === "" ||
    !/^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*()_+])[A-Za-z0-9!@#$%^&*()_+]{8,16}$/.test(
      password.trim(),
    )
  ) {
    errors.password =
      "Password must contain at least 1 uppercase, 1 lowercase, 1 digit, 1 special character";
  }
}

export function registrationValidation(name, email, password) {
  const errors = {};
  validateName(name.value, errors);
  validateEmail(email.value, errors);
  validatePassword(password.value, errors);
  return assignError(errors);
}

export function loginValidation(email, password) {
  const errors = {};
  validateEmail(email.value, errors);
  validatePassword(password.value, errors);
  return assignError(errors);
}

function assignError(errors) {
  if (Object.keys(errors).length > 0) {
    assignErrors(errors);
    return false;
  }
  assignErrors(errors);
  return true;
}
