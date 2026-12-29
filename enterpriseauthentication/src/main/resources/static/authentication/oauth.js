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
    authorizeWithGoogle.disabled = false;

});

function authorizeUsersWithGoogle() {
    window.location.href = "https://forbital.onrender.com/oauth2/authorization/google";
    // window.location.href = "http://localhost:8080/oauth2/authorization/google";
}

function authorizeUsersWithGithub() {
    window.location.href = "https://forbital.onrender.com/oauth2/authorization/github";
    // window.location.href = "http://localhost:8080/oauth2/authorization/github";
}