# BlockCred – Worker App

A fully interactive mobile-style web app prototype for the BlockCred platform, built for the **OFFGRID 1.0 Hackathon** by **Team MetaAnchors**, V.S.B Engineering College, Karur.

---

## How to Run

Just open `index.html` in any modern browser — no server, no install needed.

---

## Screens & Features

### Auth Flow
| Screen | Description |
|--------|-------------|
| Register | 4-step flow: Details → OTP (use `1 2 3 4 5 6`) → Face capture → Worker ID generated |
| Login | Name + Worker ID + Password, or Face ID login |

### Main App (Bottom Nav — 5 Tabs)
| Tab | Description |
|-----|-------------|
| Home | Greeting, ID card, stats (jobs / rating / earnings), bank account |
| Records | Work history with blockchain tx hashes, verified/pending badges |
| QR Passport | Scannable QR for banks/employers, shows what verifiers see |
| Payments | Earnings summary, recent payments, bank details |
| Loans | CIBIL score gauge, eligible loan schemes (SBI, PM SVANidhi), AI financial tips |

### Profile Menu (Top Right "DV" button)
- Edit Profile (name, phone, email, trade, city, language, bank details)
- Settings (password, Face ID, theme toggle, language, notifications, privacy)
- About (team info, tech stack)
- Logout

### Other UI
- **Theme toggle** (sun icon) — switches between light and dark mode
- **Bot FAB** (bottom right bubble) — AI chatbot, responds to questions about records, payments, loans, CIBIL, investments
- **Dropdown menus** on every screen — profile options always accessible

---

## Tech Stack
Pure HTML + CSS + Vanilla JavaScript — zero dependencies, zero frameworks.

| Layer | Technology |
|-------|-----------|
| UI | HTML5 + CSS Variables |
| Logic | Vanilla JavaScript |
| Icons | Inline SVG |
| Fonts | Segoe UI (system font) |
| Theme | CSS custom properties (light/dark) |

---

## Team MetaAnchors
- Dharshini V
- Dhatchayani K
- Logitha P
- Nivethitha S
- Vinusha V

**Event:** OFFGRID 1.0 Hackathon — CodeDecode  
**College:** V.S.B Engineering College, Karur
