
# Practica5 Alejandro, Celia y Paula
Hola grupo

Estamos working, nos queda la segunda parte, vamos a hacer lo de las ramas 
777

## Control sencillo de la base UV

La API permite consultar y cambiar el estado del ciclo de desinfección de la
cabeza desmontable. Es una simulación en memoria: no acciona una luz UV ni
controla físicamente el cargador.

- `GET /api/base`: consulta el estado.
- `POST /api/base/desinfeccion`: inicia el ciclo.
- `DELETE /api/base/desinfeccion`: detiene el ciclo.

Las respuestas son JSON, por ejemplo: `{"desinfeccionActiva":true}`.