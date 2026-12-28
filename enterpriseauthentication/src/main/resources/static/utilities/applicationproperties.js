const VERSION = "v1";
const BASE_URL = `http://localhost:8080/api/${VERSION}`;
export const REGISTRATION_API_URL = `${BASE_URL}/auth/register`;
export const USERS_API_URL = `${BASE_URL}/users/profile`;
export const REFRESH_API_URL = `${BASE_URL}/auth/refresh`;
export const CSRF_API_URL = `${BASE_URL}/auth/csrf`;
export const LOGOUT_API_URL = `${BASE_URL}/auth/logout`;
export const LOGIN_API_URL = `${BASE_URL}/auth/login`;
