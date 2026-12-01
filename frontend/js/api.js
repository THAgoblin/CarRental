
const API_URL = "http://localhost:8080";

async function handleResponse(response) {
    if (!response.ok) {
        let message = "Request failed.";

        try {
            const error = await response.json();
            message = error.message || message;
        } catch {
            // Response had no JSON body.
        }

        throw new Error(message);
    }

    if (response.status === 204) return null;

    const text = await response.text();
    return text ? JSON.parse(text) : null;
}

export async function apiGet(endpoint) {
    const response = await fetch(`${API_URL}${endpoint}`);
    return handleResponse(response);
}

export async function apiPost(endpoint, data) {
    const response = await fetch(`${API_URL}${endpoint}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });

    return handleResponse(response);
}

// Sends a PUT request to update backend data.
export async function apiPut(endpoint, data) {

    const options = {
        method: "PUT"
    };

    if (data !== undefined) {
        options.headers = {
            "Content-Type": "application/json"
        };

        options.body = JSON.stringify(data);
    }

    const response = await fetch(`${API_URL}${endpoint}`, options);

    return handleResponse(response);
}

export async function apiDelete(endpoint) {
    const response = await fetch(`${API_URL}${endpoint}`, {
        method: "DELETE"
    });

    return handleResponse(response);
}
