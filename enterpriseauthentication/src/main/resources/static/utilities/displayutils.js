export function displayBlock(event) {
  event.classList.add("display-block");
  event.classList.remove("display-none");
}

export function displayNone(event) {
  event.classList.add("display-none");
  event.classList.remove("display-block");
}

export function displayFlex(event) {
  event.classList.add("display-flex");
  event.classList.remove("display-none");
}

export function displayFlexNone(event) {
  event.classList.add("display-none");
  event.classList.remove("display-none");
}

export function visibilityVisible(event){
  event.classList.add("visibility-visible");
  event.classList.remove("visibility-hidden");
}

export function visibilityHidden(event) {
  event.classList.add("visibility-hidden");
  event.classList.remove("visibility-visible");
}
