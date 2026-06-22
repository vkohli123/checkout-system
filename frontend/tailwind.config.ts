import type { Config } from "tailwindcss";
const config: Config = { darkMode:"class", content:["./app/**/*.{ts,tsx}","./components/**/*.{ts,tsx}","./lib/**/*.{ts,tsx}"], theme:{extend:{boxShadow:{premium:"0 24px 90px rgba(15,23,42,.18)"}}}, plugins:[] };
export default config;
