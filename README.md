# Istorijos VBE pasiruošimo sistema

Kursinio darbo prototipas, skirtas pasiruošti istorijos valstybiniam
brandos egzaminui sprendžiant užduotis ir gaunant DI grįžtamąjį ryšį.

## Galimybės

- Egzamino ir kartojimo režimai.
- Užduočių filtravimas pagal egzaminą, laikotarpį ir tipą.
- Testinių ir atvirojo tipo užduočių sprendimas.
- Automatinis testinių atsakymų vertinimas.
- DI užuominos ir preliminarūs atvirųjų atsakymų įvertinimai.
- Pasirenkamas semantinio panašumo signalas LLM vertinimui.
- Atsakymų ir rezultatų peržiūra.

Prototipe naudojamos 2020 m. istorijos VBE užduotys.

## Technologijos

- Backend: Java 21, Spring Boot, Spring Data JPA.
- Frontend: JavaScript, React, Vite, Tailwind CSS.
- Duomenų bazė: PostgreSQL.
- Duomenų bazės migracijos: Flyway.
- DI funkcijos: OpenAI API.

## Projekto struktūra

- `src/main/backend/java/` – serverio dalies kodas.
- `src/main/backend/resources/` – konfigūracija ir migracijos.
- `frontend/` – naudotojo sąsaja.