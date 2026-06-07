# StreamFlix Recommender AI

Solucion academica para SENATI, curso **Artificial Intelligence with Machine Learning in Java**. El proyecto implementa un sistema de recomendacion personalizada de peliculas para una plataforma ficticia llamada StreamFlix.

## Problema

StreamFlix tiene un recomendador basico basado en generos populares y rankings generales. Ese enfoque recomienda casi lo mismo a todos los usuarios y no aprovecha senales personales como ratings, historial, favoritos, tags, actores o tiempo de visualizacion.

La propuesta crea un software Java que combina inteligencia artificial, aprendizaje automatico, recursividad y arboles de decision para generar recomendaciones Top 10 con score y explicacion.

## Arquitectura

- **Java 17 + Maven**
- **Spring Boot REST API**
- **Interfaz web simple** servida desde `src/main/resources/static`
- **Datos ficticios JSON** en `src/main/resources/data`
- **Servicios de IA/ML**
  - `SimilarityService`: similitud coseno y Jaccard.
  - `UserProfileService`: perfil del usuario desde ratings, historial y favoritos.
  - `DecisionTreeService`: arbol de decision para clasificar el tipo de contenido.
  - `CatalogTraversalService`: recorrido recursivo catalogo -> genero -> subgenero -> pelicula.
  - `RecommendationService`: recomendador hibrido.
  - `MetricsService`: evaluacion, baseline y validacion cruzada simulada.

## Estructura de carpetas

```text
StreamFlixRecommenderIA/
  pom.xml
  README.md
  src/
    main/
      java/com/senati/streamflix/
        StreamFlixRecommenderAiApplication.java
        controller/RecommendationController.java
        model/
        service/
      resources/
        application.properties
        data/
        static/
    test/
      java/com/senati/streamflix/service/
```

## Datos ficticios incluidos

El proyecto incluye archivos JSON para:

- `users.json`: usuarios.
- `movies.json`: peliculas con generos, subgeneros, tags, actores, rating promedio, popularidad y color de poster.
- `genres.json`: generos y subgeneros.
- `tags.json`: vocabulario de tags.
- `ratings.json`: calificaciones historicas.
- `watch_history.json`: historial de visualizacion.
- `favorites.json`: favoritos.
- `watch_time.json`: tiempo de visualizacion.

## Algoritmo de recomendacion

El recomendador hibrido calcula un score final entre 0 y 100 con estos pesos:

- **45% filtrado colaborativo**: compara usuarios con similitud coseno sobre vectores de ratings.
- **30% contenido**: compara generos, tags y actores de la pelicula contra el perfil del usuario.
- **15% arbol de decision**: decide si conviene Sci-Fi, Action, Comedy, Drama o Thriller segun frecuencia, rating promedio y tiempo visto.
- **10% popularidad/recencia**: usa rating promedio, popularidad ficticia y anio de estreno.

Ademas, usa una funcion recursiva para recorrer una jerarquia:

```text
catalogo -> genero -> subgenero -> pelicula
```

La recursion tiene limite de profundidad y un conjunto `seen` para evitar peliculas duplicadas cuando una pelicula pertenece a mas de un genero o subgenero.

## Endpoints

### GET `/api/recommendations/{userId}`

Devuelve las Top 10 peliculas recomendadas para el usuario, con score y explicacion.

Ejemplo:

```bash
curl http://localhost:8080/api/recommendations/1
```

### GET `/api/metrics`

Devuelve metricas simuladas del modelo, comparacion contra baseline y validacion cruzada 5-fold.

```bash
curl http://localhost:8080/api/metrics
```

### Endpoints auxiliares de la interfaz web

- `GET /api/users`
- `GET /api/users/{userId}/profile`
- `GET /api/movies`

## Metricas comparativas simuladas

| Metrica | Baseline ranking popular | Recomendador propuesto |
| --- | ---: | ---: |
| RMSE | 1.08 | 0.82 |
| MAE | 0.84 | 0.63 |
| Precision@10 | 0.34 | 0.61 |
| Recall@10 | 0.28 | 0.47 |
| NDCG@10 | 0.39 | 0.68 |
| Cobertura | 41% | 76% |
| Diversidad | 0.45 | 0.71 |
| Satisfaccion | 68% | 84% |
| Tiempo de visualizacion | 42 min/sesion | 53 min/sesion |

Tambien se expone latencia promedio simulada y una validacion cruzada 5-fold en `/api/metrics`.

## Baseline

El baseline ordena las peliculas por popularidad y rating promedio. Sirve como punto de comparacion contra el modelo propuesto, que personaliza por usuario.

## Evaluacion implementada

`MetricsService` incluye funciones para:

- RMSE
- MAE
- Precision@10
- Recall@10
- NDCG@10
- Cobertura
- Diversidad
- Latencia promedio simulada
- Validacion cruzada 5-fold simulada

## Interfaz web

La interfaz esta disponible en:

```text
http://localhost:8080
```

Permite ver:

- Lista de peliculas.
- Perfil del usuario seleccionado.
- Recomendaciones Top 10.
- Explicacion del motivo de recomendacion.
- Tabla de metricas comparativas.

## Como ejecutar

Requisitos:

- Java 17
- Maven 3.9 o superior

Instalar dependencias, compilar y ejecutar pruebas:

```bash
mvn clean install
```

Ejecutar la aplicacion:

```bash
mvn spring-boot:run
```

Abrir:

```text
http://localhost:8080
```

## Pruebas unitarias

El proyecto incluye pruebas JUnit para:

- Calculo de similitud coseno y Jaccard.
- Generacion de recomendaciones.
- Arbol de decision.
- Funcion recursiva del catalogo.
- Calculo de metricas.

Ejecutar:

```bash
mvn test
```

## Evidencias de factibilidad

- El sistema corre localmente con Java 17 y Spring Boot.
- Los datos ficticios son suficientes para simular usuarios con gustos distintos.
- La API entrega recomendaciones personalizadas con explicacion.
- El baseline permite comparar contra un ranking popular no personalizado.
- Las metricas muestran una mejora academica razonable del modelo propuesto.
- La arquitectura es simple, mantenible y apta para una demostracion de curso.
