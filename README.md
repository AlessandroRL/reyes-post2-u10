# Productos Service

Servicio Spring Boot para demostrar análisis de calidad con SonarQube, cobertura con JaCoCo y ejecución local con Maven.

## Descripción

La aplicación expone una API REST para gestión de productos. Incluye pruebas unitarias e integración, cobertura de código y un flujo de análisis para SonarQube local.

## Requisitos

- Java 21
- Maven 3.9 o superior
- Docker para ejecutar SonarQube local
- Git

## Estructura del proyecto

```text
productos-service/
├─ src/main/java/com/taller/productos/
├─ src/main/resources/
├─ src/test/java/com/taller/productos/
├─ evidencias/sonarqube/
├─ .github/workflows/
├─ pom.xml
└─ README.md
```

## Ejecución local

Instalar dependencias, validar pruebas y ejecutar la aplicación:

```bash
mvn clean verify
mvn spring-boot:run
```

La API queda disponible en:

```text
http://localhost:8080/api/productos
```

## Análisis con SonarQube local

El servidor SonarQube se asume disponible en:

```text
http://localhost:9000
```

Ejecutar el análisis con un token válido:

```powershell
cmd /c "cd /d C:\Users\ACER\reyes-post2-u10 && mvn clean verify sonar:sonar -Dsonar.login=TU_TOKEN"
```

Si prefieres PowerShell, la forma segura es asignar el token a una variable y usarla en el comando:

```powershell
$env:SONAR_LOGIN='TU_TOKEN'
mvn clean verify sonar:sonar -Dsonar.login=$env:SONAR_LOGIN
```

## Evidencias

La captura disponible del dashboard de SonarQube se encuentra en:

![Dashboard final de SonarQube](evidencias/sonarqube/dashboard-final.png)

La carpeta de evidencias está preparada para almacenar capturas adicionales del análisis:

- `evidencias/sonarqube/`

## Hallazgos encontrados

Durante la revisión y corrección del proyecto se resolvieron estos puntos:

- Manejo del caso inexistente en `buscar()`: ahora se evita devolver `null` y se usa una excepción explícita cuando el producto no existe.
- Inyección por constructor: se redujo el acoplamiento y se eliminó la inyección por campo.
- Validación de entradas: se reforzó la validación de cadenas vacías con `isBlank()`.
- Complejidad del servicio: se extrajo la validación de datos a un método auxiliar para simplificar el flujo.

## Resultado del análisis

El último análisis local terminó correctamente y SonarQube generó el dashboard del proyecto.

## GitHub Actions

El repositorio incluye un workflow de ejemplo para CI. Para usar SonarCloud en GitHub Actions, configurar estos secretos:

- `SONAR_TOKEN`
- `SONAR_PROJECT_KEY`
- `SONAR_ORGANIZATION`

## Estructura del código

```text
src/main/java/com/taller/productos/
├─ domain/
├─ repository/
├─ service/
└─ web/
```

## Verificación

Comandos principales usados para validar el proyecto:

```bash
mvn clean verify
mvn clean verify sonar:sonar
```
