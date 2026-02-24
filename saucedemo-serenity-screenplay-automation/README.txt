========================================================
  SAUCEDEMO E2E AUTOMATION - SERENITY BDD SCREENPLAY
========================================================

DESCRIPCION
-----------
Proyecto de automatización E2E para https://www.saucedemo.com/
utilizando Serenity BDD con patrón Screenplay, Java 17 y Gradle.

TECNOLOGIAS
-----------
  - Java          : 17 (OpenJDK/LTS)
  - Gradle        : 8.9 (Groovy DSL)
  - Serenity BDD  : 4.1.4
  - Cucumber      : 4.2.33
  - JUnit         : 4.2.33
  - Selenium      : Incluido vía serenity-core (transitive)
  - WebDriverManager : 5.6.3 (auto-descarga ChromeDriver)
  - Navegador     : Google Chrome (instalado en el sistema)

ESTRUCTURA DEL PROYECTO
-----------------------
  src/test/java/com/saucedemo/
  ├── runners/
  │   └── CucumberTestRunner.java       ← Runner JUnit+Serenity
  ├── steps/
  │   └── PurchaseFlowSteps.java        ← Step Definitions (Gherkin → Screenplay)
  ├── tasks/
  │   ├── NavigateToLoginPage.java      ← Tarea: Navegar a login
  │   ├── Login.java                    ← Tarea: Iniciar sesión
  │   ├── AddProductsToCart.java        ← Tarea: Agregar N productos
  │   ├── ViewCart.java                 ← Tarea: Ver carrito
  │   ├── CompletePurchaseForm.java     ← Tarea: Llenar formulario de checkout
  │   └── FinishPurchase.java           ← Tarea: Finalizar compra
  ├── interactions/
  │   ├── FillField.java                ← Interacción: Limpiar y escribir en campo
  │   └── NavigateTo.java              ← Interacción: Navegar a URL
  ├── questions/
  │   └── OrderConfirmationMessage.java ← Pregunta: Leer mensaje de confirmación
  └── ui/
      ├── LoginPage.java                ← Locators: Página de login
      ├── InventoryPage.java            ← Locators: Página de inventario
      ├── CartPage.java                 ← Locators: Carrito de compras
      ├── CheckoutPage.java             ← Locators: Formulario de checkout
      └── ConfirmationPage.java         ← Locators: Página de confirmación

  src/test/resources/
  ├── features/
  │   └── purchase_flow.feature         ← Escenario BDD en Gherkin
  └── serenity.conf                     ← Configuración de Serenity

PRE-REQUISITOS
--------------
  1. Java 17+ instalado y en el PATH del sistema
     Verificar: java -version

  2. Google Chrome instalado (versión reciente)
     WebDriverManager descarga el ChromeDriver automáticamente.

  3. Conexión a Internet (para descargar dependencias de Maven Central
     y el ChromeDriver compatible en la primera ejecución).

EJECUCION
---------
  Desde el directorio raíz del proyecto ejecutar:

  Windows (CMD):
    .\gradlew.bat clean test aggregate

  Windows (Git Bash / PowerShell):
    ./gradlew clean test aggregate

  El comando realiza:
    1. clean     → Limpia los resultados de ejecuciones anteriores
    2. test      → Ejecuta los escenarios de Cucumber con Serenity
    3. aggregate → Genera el reporte HTML de Serenity

REPORTE
-------
  Al finalizar, el reporte HTML se genera en:
    target/site/serenity/index.html

  Abrirlo directamente en el navegador:
    start target\site\serenity\index.html    (Windows CMD)
    open target/site/serenity/index.html     (macOS/Linux)

EJECUCION HEADLESS (opcional)
------------------------------
  Editar src/test/resources/serenity.conf y cambiar:
    headless.mode = true

ESCENARIO AUTOMATIZADO
----------------------
  Feature : SauceDemo E2E Purchase Flow
  Scenario: Complete purchase flow with two products

  1. Navegar a https://www.saucedemo.com/
  2. Login con usuario "standard_user" / contraseña "secret_sauce"
  3. Agregar los 2 primeros productos al carrito
  4. Ir al carrito
  5. Proceder al checkout (Nombre: John, Apellido: Doe, CP: 12345)
  6. Finalizar la compra
  7. Validar mensaje "THANK YOU FOR YOUR ORDER"

RESOLUCION DE PROBLEMAS
------------------------
  • Si ChromeDriver no descarga automáticamente:
    - Verificar conexión a Internet
    - Establecer headless.mode = false en serenity.conf

  • Si el build falla con "Plugin not found":
    - Verificar conexión a Maven Central
    - Puede tardar la primera descarga (>100 MB de dependencias)

  • Si los tests fallan por timeout:
    - SauceDemo puede estar temporalmente lento
    - Volver a ejecutar: gradlew.bat test aggregate

========================================================
