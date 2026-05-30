# Productos Service

![CI con SonarQube](https://github.com/OWNER/REPO/actions/workflows/ci.yml/badge.svg)

Servicio Spring Boot para el laboratorio de SonarQube y GitHub Actions.

## Estructura esperada

- `README.md`
- `src/` con el código fuente
- `evidencias/sonarqube/` con capturas PNG del dashboard de SonarQube

## Requisitos

- Java 21
- Maven 3.9+
- Docker para SonarQube local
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

## Ejecutar localmente

```bash
mvn clean test
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080/api/productos`.

## Paso a paso del taller

### 1. Crear el Quality Gate personalizado

En SonarQube, entra a `http://localhost:9000` con tu cuenta y sigue esta ruta:

1. `Quality Gates`
2. `Create`
3. Nombre: `Estándar Universidad`
4. Agrega estas condiciones:
   - `Bugs is greater than 0`
   - `Coverage is less than 60%`
   - `Code Smells is greater than 5`
   - `Duplicated Lines (%) is greater than 5%`

Después asigna ese Quality Gate al proyecto:

1. Abre el proyecto `Productos Service`
2. Ve a `Project Settings`
3. Entra a `Quality Gate`
4. Selecciona `Estándar Universidad`

### 2. Primer análisis

Ejecuta:

```bash
mvn clean verify sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.token=TU_TOKEN
```

Guarda la captura del dashboard inicial como:

- `evidencias/sonarqube/dashboard-inicial.png`

### 3. Corregir el bug de `orElse(null)`

La corrección aplicada en este proyecto es que `buscar()` lanza `NoSuchElementException` cuando el producto no existe.

### 4. Corregir al menos 3 code smells

Este proyecto ya incorpora las correcciones pedidas:

- Inyección por constructor
- Uso de `isBlank()`
- Extracción de `validarDatos()` para reducir complejidad ciclomática

### 5. Re-ejecutar el análisis

Vuelve a correr:

```bash
mvn clean verify sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.token=TU_TOKEN
```

Guarda la segunda captura como:

- `evidencias/sonarqube/dashboard-final.png`

### 6. Preparar GitHub Actions

Antes de hacer push, crea estos secretos en GitHub:

- `SONAR_TOKEN`
- `SONAR_PROJECT_KEY`
- `SONAR_ORGANIZATION`

Si usas SonarQube local en tu máquina, documenta que el análisis se ejecuta localmente con `http://localhost:9000`. En GitHub Actions se recomienda SonarCloud porque el servidor local no es accesible desde los runners de GitHub.

## Instrucciones detalladas para capturar evidencias PNG

Cuando llegues a la parte de las evidencias, sigue estos pasos:

1. Ejecuta el análisis inicial en SonarQube local.
2. Abre el dashboard del proyecto `Productos Service`.
3. Haz una captura completa del dashboard donde se vea el estado del Quality Gate, los bugs, los code smells y la cobertura.
4. Guarda la imagen en `evidencias/sonarqube/dashboard-inicial.png`.
5. Aplica las correcciones del código.
6. Vuelve a ejecutar `mvn clean verify sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.token=TU_TOKEN`.
7. Abre otra vez el dashboard y toma una segunda captura completa.
8. Guarda la imagen en `evidencias/sonarqube/dashboard-final.png`.
9. Inserta ambas imágenes en esta sección del README.

Comandos sugeridos para preparar la carpeta:

```bash
mkdir -p evidencias/sonarqube
```

Si trabajas en Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force -Path evidencias\sonarqube
```

## Comparativa de análisis

| Métrica | Antes | Después |
| --- | --- | --- |
| Bugs | Ver captura inicial | Ver captura final |
| Code Smells | Ver captura inicial | Ver captura final |
| Coverage | Ver captura inicial | Ver captura final |
| Quality Gate | Failed esperado al inicio | Mejorado tras las correcciones |

## Evidencias

### Dashboard inicial

![Dashboard inicial](evidencias/sonarqube/dashboard-inicial.png)

### Dashboard final

![Dashboard final](evidencias/sonarqube/dashboard-final.png)

## Commits mínimos sugeridos

1. `chore: inicializar proyecto Spring Boot y README del laboratorio`
2. `feat: implementar servicio de productos con correcciones SonarQube`
3. `ci: agregar GitHub Actions con análisis SonarQube`

## Subida al repositorio

```bash
git init
git add .
git commit -m "chore: inicializar proyecto Spring Boot y README del laboratorio"
git remote add origin TU_REMOTE
git branch -M main
git push -u origin main
```

Si quieres conservar el progreso en 3 commits separados, usa los mensajes del apartado anterior y sube al final con `git push`.
