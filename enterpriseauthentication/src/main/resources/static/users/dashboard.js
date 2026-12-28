import {
    visibilityHidden,
    visibilityVisible,
    displayBlock,
    displayNone,
} from "../utilities/displayutils.js";
import {
    USERS_API_URL,
    LOGOUT_API_URL,
} from "../utilities/applicationproperties.js";
import {
    getFreshCsrfToken,
    getAccessToken,
    initializeToken,
} from "../authentication/auth.js";
import {
    apiRequest
} from "../utilities/api.js";
import {
    showLoading,
    hideLoading
} from "../utilities/loadinganimation.js";

const main = document.querySelector("#main");
const profilePicture = document.querySelector("#profile-picture");
const profileName = document.querySelector("#profile-name");
const profileEmail = document.querySelector("#profile-email");
const profileError = document.querySelector("#profile-error");
const errorContainer = document.querySelector("#error-container");
const logoutButton = document.querySelector("#logout-button");

document.addEventListener("DOMContentLoaded", tokenInitialization);

async function tokenInitialization() {
    //csrf,access & refresh tokens
    try {
        const isInitialized = await initializeToken();
        console.log("After initializeToken:", document.cookie);
        if (!isInitialized) {
            showNotification("Something went wrong");
            return;
        }
        await assignProfileDetails();
        console.log("After initializeToken:", document.cookie);
    } catch (exception) {
        showNotification("Something went wrong");
    }
}

async function assignProfileDetails() {
    try {
        const response = await apiRequest(USERS_API_URL, {
            headers: {
                Authorization: `Bearer ${getAccessToken()}`,
            },
        });
        if (!response.ok) {
            showNotification("Something went wrong");
            return;
        }
        const data = await response.json();
        profileName.textContent = data.name;
        profileEmail.textContent = data.email;
        profilePicture.textContent = data.name.charAt(0).toUpperCase();
        visibilityVisible(profilePicture);
        visibilityVisible(profileName);
        visibilityVisible(profileEmail);
        displayBlock(logoutButton);
        displayBlock(main);
    } catch (exception) {
        hideUserDetailsElements("Something went wrong");
    }
}

logoutButton.addEventListener("click", logoutUser);

async function logoutUser() {
    try {
        showLoading(logoutButton);
        const csrfToken = await getFreshCsrfToken();
        const accessToken = getAccessToken();
        if (!csrfToken || !accessToken) {
            hideLoading(logoutButton);
            return;
        }
        const response = await apiRequest(LOGOUT_API_URL, {
            method: "POST",
            headers: {
                "X-XSRF-TOKEN": `${csrfToken}`,
                Authorization: `Bearer ${accessToken}`,
            },
            credentials: "include"
        });
        if (!response.ok) {
            console.log("LOGOUT API FETCH API ERROR", await response.json());
            hideLoading(logoutButton);
            alert("Logout unsuccessful");
            return;
        }
        const data = await response.text();
        hideUserDetailsElements(data);
    } catch (exception) {
        showNotification("Something went wrong");
    }
}

function hideUserDetailsElements(message) {
    displayNone(main);
    hideLoading(logoutButton);
    visibilityHidden(profilePicture);
    visibilityHidden(profileName);
    visibilityHidden(profileEmail);
    showNotification(message);
}

let timeoutId = null;

function showNotification(error) {
    clearTimeout(timeoutId);
    profileError.textContent = error;
    visibilityVisible(profileError);
    displayBlock(errorContainer);
    timeoutId = setTimeout(() => {
        displayNone(errorContainer);
        profileError.textContent = "";
        visibilityHidden(profileError);
        window.location.href = "../index.html";
    }, 3000);
}
