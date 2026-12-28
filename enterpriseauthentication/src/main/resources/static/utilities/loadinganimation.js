import { displayBlock, displayNone } from "./displayutils.js";
const loadingAnimation = document.querySelector(".loading-animation");

export function showLoading(element) {
  element.disabled = true;
  displayNone(element);
  displayBlock(loadingAnimation);
}

export function hideLoading(element) {
  displayNone(loadingAnimation);
  element.disabled = false;
  displayBlock(element);
}
