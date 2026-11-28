const TOKEN_STORAGE_KEY = "tiendo.accessToken";

export type AuthSession = {
    accessToken: string;
    username: string;
    role: string;
};

type JwtPayload = {
    sub?: string;
    role?: string;
    exp?: number;
};

export function saveAccessToken(token: string): void {
    localStorage.setItem(TOKEN_STORAGE_KEY, token);
}

export function getAccessToken(): string | null {
    return localStorage.getItem(TOKEN_STORAGE_KEY);
}

export function clearAccessToken(): void {
    localStorage.removeItem(TOKEN_STORAGE_KEY);
}

export function getStoredSession(): AuthSession | null {
    const token = getAccessToken();
    if (!token) {
        return null;
    }

    const payload = decodeJwtPayload(token);
    if (!payload?.sub || !payload.role || !payload.exp) {
        clearAccessToken();
        return null;
    }

    if (payload.exp * 1000 <= Date.now()) {
        clearAccessToken();
        return null;
    }

    return {
        accessToken: token,
        username: payload.sub,
        role: payload.role,
    };
}

function decodeJwtPayload(token: string): JwtPayload | null {
    try {
        const payload = token.split(".")[1];
        if (!payload) {
            return null;
        }

        const base64 = payload.replace(/-/g, "+").replace(/_/g, "/");
        const padded = base64.padEnd(Math.ceil(base64.length / 4) * 4, "=");
        const binary = atob(padded);
        const bytes = Uint8Array.from(binary, (char) => char.charCodeAt(0));

        return JSON.parse(new TextDecoder().decode(bytes)) as JwtPayload;
    } catch {
        return null;
    }
}
