# Kata 6 - Persistencia con SQLite

## Objetivo de la entrega
El objetivo de esta kata consiste en la creación de un wrapper SQL con el que manejar una tabla simple de una base de datos local.

## Cómo compilar y ejecutar
Ejecutar para src/db `sqlite3 kata6.db < schema.sql`
Compilar y ejecutar desde entorno Idea Intellij.

## Dependencias y versión de JDK
JDK Version 27

org.xerial 3.54.1.0<br>

## Estructura de la entrega y clases principales
```
├── pom.xml
├── src
│   ├── db
│   │   ├── kata6.db
│   │   └── schema.sql
│   ├── main
│   │   ├── java
│   │   │   ├── Main.java
│   │   │   └── ulpgc
│   │   │       └── software
│   │   │           ├── DBWrapper.java
│   │   │           └── User.java
│   │   └── resources
│   └── test
│       └── java
└── target
    ├── classes
    │   ├── Main.class
    │   └── ulpgc
    │       └── software
    │           ├── DBWrapper.class
    │           └── User.class
    └── generated-sources
        └── annotations
```
## Enlace al vídeo explicativo de máximo 7 minutos
## Descripción breve de cómo se repitió la kata
Rep-1: Implementación de schema para creación de DB<br>
Rep-2: Implementación de un método de actualización de usuario en la DB<br>
Rep-3: Implementación de método privado de limpieza de tabla en DB<br>

## Evidencias de verificación o pruebas realizadas
Resultado del programa
```
ID | Age | Name
1 | yamal | 21
2 | nabil | 25
3 | yumin | 54
4 | jaina | 28
``` 
