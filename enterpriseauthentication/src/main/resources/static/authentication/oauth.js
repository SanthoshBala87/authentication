const authorizeWithGoogle = document.querySelector("#authorize-with-google");
const authorizeWithGithub = document.querySelector("#authorize-with-github");

authorizeWithGoogle.addEventListener("click", () => {
     authorizeWithGoogle.disabled = true;
     authorizeUsersWithGoogle();
     authorizeWithGoogle.disabled = false;
});

authorizeWithGithub.addEventListener("click", () => {
     authorizeWithGithub.disable = true;
     authorizeUsersWithGithub();
     authorizeWithGithub.disable = false;

});

function authorizeUsersWithGoogle() {
     window.location.href = "https://forbital.onrender.com/oauth2/authorization/google";
}

function authorizeUsersWithGithub() {
     window.location.href = "https://forbital.onrender.com/oauth2/authorization/github";
}