# Chapitre 11 – Keywords & JPQL : ce qui est fait, ce qu'il te reste à faire

## Ce qui est déjà codé

| Step | Where |
|---|---|
| 1 | `exception/ResourceNotFoundException` – new constructor `(ressource, attribut, valeur)` |
| 2 | `exception/MultipleResultsException` + handler in `GlobalExceptionHandler` (409 Conflict) |
| 3 | `IAgenceRepository.findByNom` (returns a List so the service can count results) |
| 4 | `IAgenceService.findByNom` → 404 if none, 409 if several → `GET /api/agences/nom?nom=...` |
| 6 | `findByAdresseContainingIgnoreCase` → `GET /api/agences/adresse?adresse=...` |
| 7 | `findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc` → `GET /api/vehicules/tarif?min=...` |
| 10 | JPQL `rechercherParImmatriculation` (404 if not found) → `GET /api/vehicules/immatriculation?valeur=...` |
| 11 | JPQL `v.agence.effectif >= :effectif` → `GET /api/vehicules/effectif-agence?min=...` |
| 12 | JPQL `SELECT DISTINCT v.marque` → `GET /api/vehicules/marques` |
| 13 | JPQL subquery `> (SELECT AVG(...))` sorted DESC → `GET /api/vehicules/tarif-superieur-moyenne` |
| 14 | `repository/dto/AgenceNbVehiculesDTO` (record) |
| 15 | JPQL `SELECT new ...AgenceNbVehiculesDTO(a.idAgence, a.nom, COUNT(v)) ... LEFT JOIN ... GROUP BY` → `GET /api/agences/nb-vehicules` |
| 16 | `ajouterVehiculeParDefaut()` – immatriculation `TUN-yyyyMMdd-HHmmss` → `POST /api/vehicules/defaut` |
| 17 | JPQL `YEAR(c.dateSignature) = YEAR(CURRENT_DATE)` → `GET /api/contrats/annee-en-cours` |

## Ce que tu dois faire toi-même

### Steps 5, 6, 7, 10–17 – Tester avec Postman
1. Start MySQL (XAMPP/WAMP) and run the app (`./mvnw spring-boot:run` or Run in IntelliJ).
2. Once the app has started (tables created), run `test-data.sql` in phpMyAdmin / MySQL Workbench on `autoloc_db`.
3. In Postman: **Import** → `AutoLoc-Chap11.postman_collection.json`.
4. Run each request. Expected results for step 5:
   - `AutoLoc Lac` → **200** with the agence
   - `Inexistante` → **404** `"Agence introuvable avec nom = Inexistante"`
   - `AutoLoc Centre` → **409** `"2 Agence(s) trouvé(e)s avec nom = AutoLoc Centre ..."`
5. Take screenshots if your teacher asks for them.

You can also test everything in Swagger: `http://localhost:8080/api/swagger-ui/index.html`.

### Steps 8 & 18 – Analyser le code (Linter / SonarQube)
- IntelliJ: right-click the project → **Analyze → Inspect Code**, or with SonarLint/SonarQube for IDE: right-click `src` → **SonarQube → Analyze with SonarQube**.
- Or with a SonarQube server (as in `SonarQubeAnalyze.md`):
  `./mvnw clean verify sonar:sonar -Dsonar.projectKey=autoloc-api -Dsonar.host.url=http://localhost:9000 -Dsonar.token=YOUR_TOKEN`
- Fix anything new it reports (the code already uses `ZoneId` with `now()` to avoid rule S8688).

### Steps 9 & 19 – Commit et push
The changes are already committed locally in the zip (commit `feat: chap11 keywords & JPQL services`).
If you copy the files into your own project instead, run:
```
git add .
git commit -m "feat: chap11 keywords & JPQL services"
git push origin main
```
