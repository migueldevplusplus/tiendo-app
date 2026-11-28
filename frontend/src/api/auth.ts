const API_URL = import.meta.env.VITE_API_URL;

export type LoginRequest = {
    username: string;
    password: string;
};

export type LoginResponse = {
    accessToken: string;
    username: string;
    role: string;
};

export async function login(credentials: LoginRequest): Promise<LoginResponse> {
    const response = await fetch(`${API_URL}/api/v1/auth/login`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
        },
        body: JSON.stringify(credentials),
    });

    if (response.status === 401) {
        throw new Error("INVALID_CREDENTIALS");
    }

    if (!response.ok) {
        throw new Error("REQUEST_FAILED");
    }

    return response.json();
}
