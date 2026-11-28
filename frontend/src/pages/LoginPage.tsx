import { useState, type FormEvent } from "react";
import { login } from "../api/auth";
import {
    clearAccessToken,
    getStoredSession,
    saveAccessToken,
    type AuthSession,
} from "../auth/session";

const inputClassName =
    "w-full rounded-xl border border-slate-400 bg-white px-4 py-3 text-sm text-navy shadow-sm outline-none transition placeholder:text-slate-400 hover:border-slate-500 focus:border-primary focus:ring-4 focus:ring-primary/15";

const labelClassName = "text-sm font-semibold text-navy";

export default function LoginPage() {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState<string | null>(null);
    const [isSubmitting, setIsSubmitting] = useState(false);
    const [session, setSession] = useState<AuthSession | null>(() =>
        getStoredSession(),
    );

    async function handleSubmit(event: FormEvent<HTMLFormElement>) {
        event.preventDefault();
        setError(null);
        setIsSubmitting(true);

        try {
            const response = await login({
                username: username.trim(),
                password,
            });

            saveAccessToken(response.accessToken);
            setSession(response);
            setPassword("");
        } catch (err) {
            setError(
                err instanceof Error && err.message === "INVALID_CREDENTIALS"
                    ? "Usuario o contraseña incorrectos."
                    : "No se pudo iniciar sesión. Inténtalo de nuevo.",
            );
        } finally {
            setIsSubmitting(false);
        }
    }

    function handleSignOut() {
        clearAccessToken();
        setSession(null);
        setUsername("");
        setPassword("");
    }

    if (session) {
        return (
            <main className="flex min-h-screen items-center justify-center bg-slate-100 px-4">
                <section className="w-full max-w-md rounded-3xl border border-slate-200 bg-white p-10 text-center shadow-sm">
                    <div className="mx-auto flex size-14 items-center justify-center rounded-2xl bg-primary text-xl font-bold text-white">
                        {session.username.charAt(0).toUpperCase()}
                    </div>

                    <h1 className="mt-6 text-2xl font-bold tracking-tight text-navy">
                        Bienvenido de nuevo
                    </h1>
                    <p className="mt-2 text-sm text-slate-600">
                        Sesión iniciada como{" "}
                        <span className="font-semibold text-navy">
                            {session.username}
                        </span>
                    </p>

                    <span className="mt-4 inline-flex items-center rounded-full bg-primary/10 px-3 py-1 text-xs font-semibold tracking-wide text-primary">
                        {session.role}
                    </span>

                    <button
                        type="button"
                        onClick={handleSignOut}
                        className="mt-8 w-full rounded-xl border border-primary px-4 py-3 text-sm font-semibold text-primary transition hover:bg-primary/5"
                    >
                        Cerrar sesión
                    </button>
                </section>
            </main>
        );
    }

    return (
        <main className="flex min-h-screen bg-white">
            <aside className="relative hidden w-1/2 flex-col justify-between overflow-hidden bg-navy p-12 lg:flex">
                <div className="pointer-events-none absolute inset-0">
                    <div className="absolute -right-32 -top-32 size-96 rounded-full bg-primary/25 blur-3xl" />
                    <div className="absolute -bottom-40 -left-32 size-[28rem] rounded-full bg-primary/20 blur-3xl" />
                </div>

                <div className="relative flex items-center gap-3">
                    <img
                        src="/favicon.png"
                        alt=""
                        width={44}
                        height={44}
                        className="size-11 rounded-xl"
                    />
                    <img
                        src="/tiendo-wordmark-white.png"
                        alt="tiendo"
                        width={96}
                        height={24}
                        className="h-6 w-auto"
                    />
                </div>

                <div className="relative max-w-md">
                    <h2 className="text-4xl font-bold leading-tight tracking-tight text-white">
                        Tu restaurante,
                        <br />
                        en una sola pantalla.
                    </h2>
                    <p className="mt-5 text-base leading-relaxed text-white/85">
                        Gestiona pedidos, menú y personal desde un solo lugar.
                    </p>
                </div>

                <p className="relative text-xs text-white/70">© 2026 tiendo</p>
            </aside>

            <section className="flex w-full items-start justify-center bg-slate-200 px-4 py-6 sm:px-6 sm:py-12 lg:w-1/2 lg:items-center">
                <div className="w-full max-w-md rounded-3xl border border-slate-200 bg-white p-6 shadow-sm sm:p-10">
                    <div className="mb-5 flex flex-col items-center gap-2 border-b border-slate-100 pb-5 lg:hidden">
                        <img
                            src="/favicon.png"
                            alt=""
                            width={52}
                            height={52}
                            className="size-13 rounded-2xl"
                        />
                        <img
                            src="/tiendo-wordmark-primary.png"
                            alt="tiendo"
                            width={95}
                            height={24}
                            className="h-[22px] w-auto"
                        />
                    </div>

                    <h1 className="text-3xl font-bold tracking-tight text-navy">
                        Iniciar sesión
                    </h1>
                    <p className="mt-2 text-sm text-slate-600">
                        Accede al panel de tu restaurante.
                    </p>

                    <form onSubmit={handleSubmit} className="mt-8 space-y-5">
                        <div className="space-y-2">
                            <label htmlFor="username" className={labelClassName}>
                                Usuario
                            </label>
                            <input
                                id="username"
                                name="username"
                                type="text"
                                autoComplete="username"
                                required
                                value={username}
                                onChange={(event) =>
                                    setUsername(event.target.value)
                                }
                                className={inputClassName}
                            />
                        </div>

                        <div className="space-y-2">
                            <label htmlFor="password" className={labelClassName}>
                                Contraseña
                            </label>
                            <input
                                id="password"
                                name="password"
                                type="password"
                                autoComplete="current-password"
                                required
                                value={password}
                                onChange={(event) =>
                                    setPassword(event.target.value)
                                }
                                className={inputClassName}
                            />
                        </div>

                        {error && (
                            <p
                                role="alert"
                                className="rounded-xl border border-red-200 bg-red-50 px-4 py-3 text-sm font-medium text-red-700"
                            >
                                {error}
                            </p>
                        )}

                        <button
                            type="submit"
                            disabled={isSubmitting}
                            className="w-full rounded-xl bg-primary px-4 py-3 text-sm font-semibold text-white shadow-sm shadow-primary/30 transition hover:bg-primary/90 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-primary disabled:cursor-not-allowed disabled:opacity-60"
                        >
                            {isSubmitting ? "Entrando..." : "Entrar"}
                        </button>
                    </form>

                    <p className="mt-10 text-center text-xs text-slate-500 lg:hidden">
                        © 2026 tiendo
                    </p>
                </div>
            </section>
        </main>
    );
}
