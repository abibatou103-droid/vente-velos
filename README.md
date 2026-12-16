# Projet JPA – Vente de vélos (MILIA 2)

Application Spring Boot 4 / JPA (Hibernate) sur les bases existantes `production` et `vente`.

## 1. Restauration des bases à partir du backup

Le fichier `vente_velos.sql` a été produit avec `mysqldump` :

```bash
mysqldump -u root -p --databases production vente > vente_velos.sql
```

Comme il contient les `CREATE DATABASE` et `USE`, la restauration se fait en une commande :

```bash
mysql -u root -p < vente_velos.sql
```

Vérification :

```sql
SHOW DATABASES;                              -- production et vente
SELECT COUNT(*) FROM production.produit;     -- 321
SELECT COUNT(*) FROM vente.employe;          -- 10
```

## 2. Configuration JPA

`src/main/resources/application.yaml` pointe sur la base **production**, avec
`spring.jpa.hibernate.ddl-auto: none` : Hibernate ne crée ni ne modifie aucune table.

Les tables de la base `vente` (employe, magasin, client…) sont déclarées avec
`@Table(catalog = "vente")`. Avec MySQL, le catalog correspond à la base de données, donc
une seule connexion suffit pour lire les deux bases (la table `stock` a d'ailleurs déjà une
clé étrangère vers `vente.magasin`).

Le mot de passe MySQL est lu dans la variable d'environnement `DB_PWD`
(IntelliJ : *Run > Edit Configurations > Environment variables*).

## 3. Entités

| Base | Entités |
|---|---|
| production | `Produit`, `Marque`, `Categorie`, `Stock` (+ clé composée `StockId`) |
| vente | `Magasin`, `Employe`, `Client`, `Commande`, `ArticleCommande` (+ clé composée `ArticleCommandeId`) |

## 4, 5, 6. Controllers

| Méthode | URL | Rôle |
|---|---|---|
| GET | `/employes` | liste des employés (magasin et manager) |
| GET | `/produits` | liste des produits (marque et catégorie) |
| GET | `/stocks` | stock restant de chaque produit (somme sur tous les magasins) |
| GET | `/stocks/produits/{id}` | détail du stock d'un produit par magasin |
| GET | `/magasins` | magasins avec leur adresse (point 9) |
| GET | `/clients/{id}`, `/clients?ville=...` | client avec son adresse (point 9) |

Swagger : http://localhost:8080/swagger-ui/index.html

Le stock restant est calculé par une requête JPQL avec `LEFT JOIN` et `SUM` : un produit qui
n'a aucune ligne dans `stock` apparaît quand même, avec une quantité de 0.

## 7. Héritage avec `@MappedSuperclass`

`Personne` (abstraite) regroupe `prenom`, `nom`, `email`, `telephone`.
`Employe` et `Client` en héritent. `@MappedSuperclass` ne crée pas de table `personne` :
les colonnes restent dans `employe` et `client`, la structure de la base ne change pas.
L'`id` reste dans chaque sous-classe, car il n'a pas la même stratégie
(`client.ID` est en AUTO_INCREMENT, `employe.ID` non).

## 8. Vérification

Après l'héritage, `/employes`, `/produits` et `/stocks` renvoient les mêmes résultats.
Exemple : `/stocks` donne 55 pour le produit 1, ce qui correspond à
`SELECT SUM(QUANTITE) FROM production.stock WHERE PRODUIT_ID = 1;`.

## 9. `@Embeddable` / `@Embedded`

`Adresse` (`rue`, `ville`, `etat`, `codeZip`) est un `@Embeddable` utilisé dans `Magasin` et
`Client` avec `@Embedded`. Les colonnes `ADRESSE`, `VILLE`, `ETAT` et `CODE_ZIP` restent dans
leurs tables. On peut même chercher sur un champ de l'adresse :
`findByAdresseVilleIgnoreCase(...)` dans `ClientRepository`.

## Lancement

```bash
export DB_PWD=votre_mot_de_passe
./mvnw spring-boot:run
```
