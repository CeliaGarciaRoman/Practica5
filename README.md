
# Practica5 SmartBrush

Práctica 5 GitHub

# Integrantes
Celia García Román
Alejandro Lavado Monzón
Paula Fernández Díaz
## Control sencillo de la base UV

La API permite consultar y cambiar el estado del ciclo de desinfección de la
cabeza desmontable. Es una simulación en memoria: no acciona una luz UV ni
controla físicamente el cargador.

- `GET /api/base`: consulta el estado.
- `POST /api/base/desinfeccion`: inicia el ciclo.
- `DELETE /api/base/desinfeccion`: detiene el ciclo.

Las respuestas son JSON, por ejemplo: `{"desinfeccionActiva":true}`.