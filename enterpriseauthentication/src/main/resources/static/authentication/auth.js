import {
    CSRF_API_URL,
    REFRESH_API_URL,
} from "../utilities/applicationproperties.js";

let access = "";
let csrf = "";

async function csrfToken() {
    try {
        const response = await fetch(CSRF_API_URL, {
            method: "GET",
            credentials: "include",
        });
        if (!response.ok) {
            return false;
        }
        csrf = document.cookie
            .split("; ")
            .find(row => row.startsWith("XSRF-TOKEN="))
            ?.substring("XSRF-TOKEN=".length);
        return true;
    } catch (exception) {
        return false;
    }
}

export async function getFreshCsrfToken() {
  const ok = await csrfToken(); // calls /auth/csrf and re-reads the cookie
  return ok ? getCsrfToken() : null;
}

export function getCsrfToken() {
    return csrf || null;
}

async function refresh() {
    try {
        const csrftoken = getCsrfToken();
        if (!csrftoken) {
            return false;
        }
        const response = await fetch(REFRESH_API_URL, {
            method: "POST",
            headers: {
                "X-XSRF-TOKEN": `${csrftoken}`,
            },
            credentials: "include",
        });
        if (!response.ok) {
            console.log("REFRESH TOKEN API FETCH ERROR : ", response.json());
            return false; //redirect to login
        }
        const data = await response.json();
        access = data.accessToken;
        if (!access) {
            return false;
        }
        return true;
    } catch (exception) {
        return false;
    }
}

export function getAccessToken() {
    return access;
}

export async function initializeToken() {
    try {
        const csrf = await csrfToken();
        if (!csrf) {
            return false;
        }
        const access = await refresh();
        if (!access) {
            return false;
        }
        return true;
    } catch (exception) {
        return false;
    }
}
