# Guía de marca: tiendo

Vale para todo el diseño, UI, textos y assets del proyecto. Si algo no está definido aquí, mantén el estilo: limpio, moderno, confiable y con mucho espacio en blanco.

## Concepto

- Nombre: **tiendo**, siempre en minúsculas. Nunca "Tiendo" ni "TIENDO" en el logotipo.
- Paleta: "Confianza Digital" (azul eléctrico y blanco).
- Tono visual: fintech / comercio, amigable, claro y confiable.

## Colores

| Rol | Nombre | HEX | Token Tailwind |
|---|---|---|---|
| Primario | Azul Eléctrico | `#0052FF` | `primary` |
| Contraste | Azul Marino | `#0B132B` | `navy` |
| Base | Blanco Puro | `#FFFFFF` | — |

Los tokens viven en el bloque `@theme` de `frontend/src/index.css` y se usan como `bg-primary`, `text-navy`, `border-primary`, etc.

```css
@theme {
    --color-primary: #0052ff;
    --color-navy: #0b132b;
}
```

Reglas de uso:

- Fondo principal: blanco.
- Botones principales, enlaces y acentos: azul `#0052FF` con texto blanco.
- Títulos y cuerpo sobre fondo claro: azul marino `#0B132B`.
- Secciones de impacto (hero, banners, footer): fondo azul con texto blanco.
- No introducir otros colores de marca. Para error, éxito o aviso, usa tonos neutros y sobrios que no compitan con el azul.

## Tipografía

- Familia única: **Inter**, auto-hospedada con `@fontsource-variable/inter` (no se usa Google Fonts).
- Pesos: Bold (700) títulos, SemiBold (600) subtítulos y botones, Medium (500) etiquetas, Regular (400) cuerpo.
- Se aplica globalmente via `--font-sans` en `@theme`; no hace falta añadir clases de fuente.
- Títulos en capitalización normal; MAYÚSCULAS Bold solo en etiquetas de guía.

## Logo

- **Isotipo:** cuadrado azul con esquinas muy redondeadas y símbolo blanco (una "t" estilizada con sonrisa y guiño).
- **Logotipo principal:** isotipo arriba y "tiendo" abajo en azul, tipografía redondeada y en negrita.
- **Sobre fondo azul u oscuro:** isotipo blanco a la izquierda y "tiendo" en blanco a la derecha.
- **Variante alternativa:** "tiendo" en azul a la izquierda e isotipo a la derecha, sobre blanco.

Reglas:

- Sobre blanco, logo azul. Sobre azul o marino, logo blanco.
- No deformar, rotar, recolorear ni añadir sombras.
- Espacio libre alrededor equivalente al menos a la altura de la "t" del isotipo.
- En tamaños pequeños (favicon, avatar, ícono de app), usar solo el isotipo.

En la UI no se usan los WebP de `brand/`: se combina el isotipo (`/favicon.png`) con los wordmarks `tiendo-wordmark-white.png` / `tiendo-wordmark-primary.png`, extraídos del logotipo horizontal para que respeten la tipografía redondeada de la marca en lugar de reescribir el texto en Inter. El isotipo no se recolorea ni se reconstruye: si el fondo no contrasta, se cambia el fondo del contenedor o se le añade un anillo claro.

## Assets

| Archivo | Uso |
|---|---|
| `frontend/public/favicon.ico` | Favicon clásico |
| `frontend/public/favicon.png` | Favicon 512×512, isotipo completo (cuadrado azul + símbolo) |
| `frontend/public/apple-touch-icon.png` | Ícono iOS |
| `frontend/public/tiendo-wordmark-white.png` | Logotipo "tiendo" en blanco y transparente, para fondos oscuros |
| `frontend/public/tiendo-wordmark-primary.png` | Logotipo "tiendo" en azul y transparente, para fondos claros |
| `brand/*.webp` | Material fuente (guía, logotipos). No se sirve al navegador |

## Aplicaciones

- **Ícono de app:** isotipo azul con esquinas redondeadas, centrado, sin texto.
- **Sticker para local:** círculo azul con isotipo blanco arriba y "Paga con tiendo" abajo.
- **Tarjeta / credencial:** tarjeta azul con isotipo blanco, minimalista.

## Estilo de UI

- Radios generosos: botones, tarjetas e inputs con `rounded-xl` o superior.
- Mucho espacio en blanco y jerarquía tipográfica clara.
- Botón primario: `bg-primary`, texto blanco, SemiBold, radio alto.
- Botón secundario: borde `border-primary`, texto `text-primary`, fondo blanco.
- Iconografía simple de trazo redondeado, en azul o marino.
- Estados de error en tonos neutros (`red-600` sobre `red-50`), nunca compitiendo con el azul.

## Voz y tono

- Cercano, claro y confiable. Frases cortas, sin jerga técnica.
- Idioma por defecto: español.
