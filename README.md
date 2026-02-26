# myFisrtWebService - TP Web Service Java avec Apache Axis 1.4

## Prerequis obligatoires

| Composant | Version requise |
|-----------|----------------|
| JDK       | 8, 11 ou 17    |
| Tomcat    | 8.5.x ou 9.x   |
| IntelliJ  | Any (Ultimate ou Community) |
| Java EE   | Java EE 8      |

> ATTENTION : Ne pas utiliser Tomcat 5.5 (incompatible JDK 9+) ni Tomcat 10+ (incompatible Axis 1.4)

## Ouverture dans IntelliJ

1. File -> Open -> selectionner le dossier myFisrtWebService
2. IntelliJ detecte automatiquement le projet Maven
3. Cliquer sur "Load Maven Project" si propose
4. Attendre le telechargement des dependances (premiere fois)

## Configuration du serveur Tomcat

1. Run -> Edit Configurations -> + -> Tomcat Server -> Local
2. Server tab -> Configure -> pointer vers votre dossier apache-tomcat-8.5.x
3. Deployment tab -> + -> Artifact -> myFisrtWebService:war exploded
4. Application context : /myFisrtWebService
5. Apply -> OK

## Lancement

- Cliquer sur Run (bouton vert)
- Ouvrir : http://localhost:8080/myFisrtWebService/
- Tester le service : http://localhost:8080/myFisrtWebService/Calculator.jws
- Voir le WSDL : http://localhost:8080/myFisrtWebService/Calculator.jws?wsdl

## Executer le client CalcClient

1. Run -> Edit Configurations -> selectionner CalcClient (ou creer une config Application)
2. Main class : com.example.myfisrtwebservice.CalcClient
3. Program arguments : add 5 3
4. Run -> affiche "Resultat : 8"

## Structure du projet

```
src/main/java/com/example/myfisrtwebservice/
  HelloServlet.java   - Servlet de demonstration
  CalcClient.java     - Client du Web Service

webapp/
  Calculator.jws      - Le Web Service (compile par Axis a la volee)
  index.jsp           - Page d'accueil
  WEB-INF/web.xml     - Configuration AxisServlet

pom.xml               - Dependances Maven (Axis 1.4, Servlet API 4.0.1)
```
