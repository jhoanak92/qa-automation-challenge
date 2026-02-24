================================================================================
 DemoBlaze API Automation - Serenity BDD + Screenplay + Cucumber + Gradle
================================================================================

STACK DE TECNOLOGIAS
--------------------
- Serenity BDD:   3.9.8  (serenity-core, serenity-screenplay, serenity-screenplay-rest,
                           serenity-cucumber)
- Gradle:         7.6    (via Gradle Wrapper)
- Java:           17
- Cucumber:       7.34.2 (cucumber-java, cucumber-junit-platform-engine)
- JUnit Platform: 1.13.0 (junit-platform-suite, junit-platform-launcher)
- Jackson:        2.18.3 (jackson-databind, serializacion JSON)

PRERREQUISITOS
--------------
- Java 17 instalado y JAVA_HOME configurado
- Gradle Wrapper incluido (no se necesita instalacion adicional)
- Conexion a internet (para descargar dependencias y llamar a la API)

ESTRUCTURA DEL PROYECTO
-----------------------
src/test/
  java/demoblaze/api/serenityrest/automation/
    runners/
      CucumberTestSuite.java       Runner JUnit Platform Suite para Cucumber
    stepdefinitions/
      AuthStepDefinitions.java     Step Definitions de los escenarios Cucumber
    tasks/
      SignUp.java                  Task Screenplay: POST /signup
      Login.java                   Task Screenplay: POST /login
    questions/
      ResponseBody.java            Question Screenplay: body de la respuesta
    model/
      AuthCredentials.java         POJO body request (username + password)
  resources/
    features/
      auth.feature                 Escenarios BDD en Gherkin
    serenity.conf                  Configuracion de Serenity (baseUrl, etc.)

EJECUCION
---------
1. Ejecutar todos los tests y generar reporte:

   Windows:
     .\gradlew.bat clean test aggregate

   Linux/Mac:
     ./gradlew clean test aggregate

2. Ejecutar solo escenarios de signup:
     gradlew.bat clean test -Dcucumber.filter.tags="@signup" aggregate

3. Ejecutar solo escenarios de login:
     gradlew.bat clean test -Dcucumber.filter.tags="@login" aggregate

4. Cambiar entorno (si se definen entornos en serenity.conf):
     gradlew.bat clean test -Denvironment=staging aggregate

REPORTE HTML SERENITY
---------------------
Ubicacion tras ejecutar aggregate:
  target/site/serenity/index.html

Abrir en el navegador para ver el reporte completo con pasos,
evidencia y estadisticas de ejecucion.

ESCENARIOS AUTOMATIZADOS
------------------------
1. @signup @new-user
   Registro exitoso: username dinamico con timestamp → body vacio ""

2. @signup @existing-user
   Registro fallido: usuario ya existente → {"errorMessage":"This user already exist."}

3. @login @valid-credentials
   Login exitoso: credenciales correctos → "Auth_token: <valor>"

4. @login @invalid-credentials
   Login fallido: contrasena incorrecta → {"errorMessage":"Wrong password."}

NOTAS TECNICAS
--------------
- La baseUrl se configura en src/test/resources/serenity.conf
- Los tests usan Screenplay Pattern: Actor → Task → Question
- No hay anotaciones @Test de JUnit en el codigo de negocio
- El runner CucumberTestSuite.java usa @Suite de JUnit Platform (no JUnit 4)
================================================================================
