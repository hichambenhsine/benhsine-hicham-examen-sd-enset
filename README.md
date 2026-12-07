# Application bancaire (CQRS / Event Sourcing)

## C'est quoi ce projet ?
Ce projet est une petite application bancaire (POC). Elle permet de :
- gerer des beneficiaires (ajouter, consulter) ;
- creer des virements et changer leur statut ;
- poser des questions a un petit assistant (chatbot).

Le but est de montrer une architecture micro-services avec **CQRS** et **Event Sourcing**.

## Le probleme
Dans une application classique, on modifie directement les donnees en base. On perd alors l'historique des actions.
Ici, chaque action importante est enregistree comme un evenement (ex: beneficiaire cree, virement cree, statut change). Cela permet de mieux suivre ce qui s'est passe.

## Comment ca marche (architecture simple)
- **frontend** (Angular) : l'interface web utilisee par l'utilisateur.
- **gateway-service** : la porte d'entree de l'application. Le frontend appelle la gateway.
- **discovery-service** (Eureka) : permet aux services de se trouver automatiquement.
- **config-service** : donne la configuration aux services.
- **beneficiary-service** : gere les beneficiaires (CQRS + Event Sourcing).
- **transfer-service** : gere les virements (CQRS + Event Sourcing).
- **chat-bot-service** : recoit les messages du chat et lit les donnees des services metier.
- **Axon Server** : sert de bus de messages et de stockage des evenements.
- **H2** : base de donnees en memoire pour les lectures (projections).

Schema simple : `docs/architecture.svg` (et aussi `docs/architecture.mmd`).

## Regles metier importantes
- Beneficiaire : le RIB doit contenir **24 chiffres**.
- Virement : le montant doit etre **strictement superieur a 100 DH**.
- Virement : le solde du compte source est verifie (simulation POC).
- Statut du virement : `PENDING -> EXECUTED | REJECTED | CANCELED`. Apres, on ne peut plus changer.

## Structure du projet
```text
.
├── pom.xml
├── common-api/            # commandes, evenements, DTO partages
├── beneficiary-service/   # service beneficiaires (commande + lecture)
├── transfer-service/      # service virements (commande + lecture)
├── discovery-service/     # Eureka
├── config-service/        # configuration centralisee
├── gateway-service/       # API Gateway
├── chat-bot-service/      # assistant conversationnel
├── frontend/              # application Angular
└── docs/
    ├── architecture.svg
    ├── architecture.mmd
    └── class-diagram.mmd
```

## Ce qu'il faut installer
- Java 21
- Maven 3.8+
- Node.js + npm (pour le frontend Angular)
- Docker (optionnel, pour Axon Server / docker-compose)

## Lancer les tests
```bash
mvn clean test
```

## Lancer le projet (en local)
1. Demarrer Axon Server :
```bash
docker run -d --name axonserver -p 8024:8024 -p 8124:8124 axoniq/axonserver
```

2. Demarrer les services (un terminal par service) :
```bash
mvn -pl discovery-service spring-boot:run
mvn -pl config-service spring-boot:run
mvn -pl gateway-service spring-boot:run
mvn -pl beneficiary-service spring-boot:run
mvn -pl transfer-service spring-boot:run
mvn -pl chat-bot-service spring-boot:run
```

3. Demarrer le frontend Angular :
```bash
cd frontend
npm install
npm start
```

## Liens utiles
- Eureka : http://localhost:8761
- Gateway : http://localhost:8080
- Frontend Angular : http://localhost:4200 (avec `npm start`)

## Exemples d'appels API (via la gateway)
Creer un beneficiaire :
```bash
curl -X POST http://localhost:8080/beneficiary-service/commands/beneficiaries \
  -H "Content-Type: application/json" \
  -d '{"nom":"Dupont","prenom":"Jean","rib":"123456789012345678901234","type":"PHYSIQUE"}'
```

Voir les beneficiaires :
```bash
curl http://localhost:8080/beneficiary-service/queries/beneficiaries
```

Creer un virement :
```bash
curl -X POST http://localhost:8080/transfer-service/commands/transfers \
  -H "Content-Type: application/json" \
  -d '{"beneficiaryId":"<id>","sourceRib":"123456789012345678901234","amount":500,"description":"Loyer","type":"NORMAL"}'
```

Changer le statut d'un virement :
```bash
curl -X PUT http://localhost:8080/transfer-service/commands/transfers/<transferId>/status \
  -H "Content-Type: application/json" \
  -d '{"status":"EXECUTED","reason":"Validation manuelle"}'
```

Parler au chatbot :
```bash
curl -X POST http://localhost:8080/chat-bot-service/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message":"liste des beneficiaires"}'
```

## Securite (proposition simple)
Pour une vraie application (pas seulement un POC), on peut ajouter :
- connexion avec login/mot de passe (OAuth2/OIDC, par exemple Keycloak) ;
- des roles (client, agent) pour limiter les actions ;
- HTTPS entre les services ;
- des secrets dans des variables d'environnement (pas dans le code).

## Remarque
Ce projet est un POC pedagogique. Certaines verifications (RIB/solde) sont simulees pour rester simples.
