import { getAccessToken, initializeToken } from "../authentication/auth.js";

// Centralized api request function
export async function apiRequest(API_URL, options = {}, retired = false) {
  try {
    const validate = isValidUrlAndOptions(API_URL, options);
    if (!validate) {
      return;
    }
    const response = await fetch(API_URL, options);
    if (response.status === 401 && !retired) {
      const apiMethod = options;
      const accessToken = options?.headers?.Authorization?.slice(7);
      if (!accessToken) {
        return response;
      }
      const oldAccessToken = getAccessToken();
      if (accessToken === oldAccessToken) {
        const isInitialized = await initializeToken();
        if (isInitialized) {
          apiMethod.headers.Authorization = `Bearer ${getAccessToken()}`;
          return await apiRequest(API_URL, apiMethod, true);
        }
      } else {
        apiMethod.headers.Authorization = `Bearer ${getAccessToken()}`;
        return await apiRequest(API_URL, apiMethod, true);
      }
    }
    return response;
  } catch (exception) {
    return null;
  }
}

function isValidUrlAndOptions(API_URL, options) {
  if (
    API_URL === null ||
    API_URL.trim() === "" ||
    Object.keys(options).length === 0 //method must be given for options
  ) {
    return false;
  }
  return true;
}
