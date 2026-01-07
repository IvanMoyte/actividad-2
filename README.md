## Actividad 2. Relaciones y consultas avanzadas

**Notes and Categories Application**
## Hola

## Descripción
Aplicación Android desarrollada en Kotlin que permite gestionar notas organizadas por categorías.
El proyecto utiliza Room como sistema de persistencia local y sigue la arquitectura MVC.



## Funcionalidades
- Crear, listar y visualizar categorías
- Crear y listar notas asociadas a una categoría
- Relación 1:N entre categorías y notas
- Consultas avanzadas utilizando Room



## Tecnologías utilizadas
- Kotlin
- Android Studio
- Room (SQLite)
- RecyclerView
- Arquitectura MVC

---

## Instrucciones de instalación y ejecución
1. Clonar el repositorio:
   git clone https://github.com/IvanMoyte/actividad-2.git
2. Abrir el proyecto en Android Studio.
3. Sincronizar Gradle.
4. Ejecutar en un emulador o dispositivo físico.

---

## Estructura de la base de datos

### Tabla: categories
| Campo | Tipo |
|----|----|
| category_id | INTEGER (PK) |
| category_name | TEXT |

### Tabla: notes
| Campo | Tipo |
|----|----|
| note_id | INTEGER (PK) |
| note_title | TEXT |
| note_content | TEXT |
| created_at | INTEGER |
| category_id | INTEGER (FK) |

Relación:  
**Una categoría puede tener muchas notas (1:N)**

## Capturas de pantalla


### Pantalla de de inicio

<img width="1080" height="2340" alt="pantallaprin-act2" src="https://github.com/user-attachments/assets/aabf1ba9-d826-4094-89ad-e3789d32d148" />

<img width="1080" height="2340" alt="pan-prin-2-act2" src="https://github.com/user-attachments/assets/4a0c2172-a2a3-4bfa-9fa4-2136c4b365dd" />

### Pantalla de para agregar categorias y/o notas

<img width="1080" height="2340" alt="Interfazsecundaria2" src="https://github.com/user-attachments/assets/7a0ce778-147d-4dcb-ad63-e6d165bc4799" />


