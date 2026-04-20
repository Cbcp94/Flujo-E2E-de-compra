=============================================================================
             Ejercicio de Automatización 2e2
                        Ejercicio 1
=============================================================================

-----------------------------------------------------------------------------
Requisitos Previos:
-----------------------------------------------------------------------------
1. Instalar Java JDK 17
2. Configurar variables de entorno
3. Instalar Maven 3.8.1
4. Instalar Intellij IDEA
5. Plugins de Intellij --> Cucumber para java y Gherkin

-----------------------------------------------------------------------------
Dependencias en archiv pom.xml:
-----------------------------------------------------------------------------
1. Serenity Core
2. Serenity Cucumber
3. Serenity Screenplay
4. Serenity Screenplay Webdriver
5. Serenity Ensure
6. JUnit 4

-----------------------------------------------------------------------------
Estructura del proyecto:
-----------------------------------------------------------------------------
src/test/java/org/example/
├── runners/             --> Clase CucumberTestSuite para lanzar las pruebas.
├── stepdefinitions/     --> Conexión entre Gherkin y código Java.
├── tasks/               --> Acciones lógicas (ej. Autenticarse).
├── ui/                  --> Mapeo de elementos web (Targets).


src/test/resources/
├── features/            --> Escenarios en lenguaje Gherkin (.feature).
└── serenity.conf        --> Configuración de Webdriver y parámetros del reporte.
└── target
       └── site
            └── serenity --> Reporte index.html

-----------------------------------------------------------------------------
Ejecución:
-----------------------------------------------------------------------------
1. Desde IntelliJ
   - Dar clic derecho en 'src/test/java/org/example/runners/CucumberTestSuite.java'
   y seleccionar Run "CucumberTestSuite".
2. Desde la terminal por medio de Maven
   - mvn clean test   --> Ejecutar pruebas
   - mvn clean verify --> Ejecutar pruebas y generar reporte

-----------------------------------------------------------------------------
Reporte con Serenity:
-----------------------------------------------------------------------------
1. Cuando la ejecución culmine puedes verificar el reporte en la siguiente ruta:
   - Directorio: target/site/serenity/index.html
   - Archivo se puede abrir en cualquier navegador disponible en tu maquian
