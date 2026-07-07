## Resumen:

En este primer proyecto se creara una aplicacion de consola para gestionar las reservas de un espacio real. Se utilizaran fundamentos como variables, tipos de datos, operadores, condicionales, ciclos, metodos con parametros y retorno, arreglos, Scanner, validacion de entradas y organizacion de codigo.

Completada la primera entrega, esta app debe ejecutarse desde App.Java que es el archivo principal donde se encuentra el metodo main que permite la ejecucion, como se solicito esta app unicamente dispone de este punto de ejecucion. De alli en adelante el mismo programa indica al usuario las instrucciones desde su menu principal, y entrada por entrada... Esta diseñado para evitar errores comunes como nombres vacios, entrada de numeros verificada, entre otros errores comunes que pueden presentar los usuarios.

Quedo atento a comentarios de correccion o mejoras. Muchas gracias

## Especificaciones

## 1. Problema de negocio:

    "Marta peluqueria" es una peluqueria. Hoy, doña Marta anota las citas en un cuaderno. El problema: a veces agenda dos clientes a la misma hora, dierde el hilo de cuantos cupos le quedan en el dia, y al cerrar, no sabe cuanto facturo. 

## Pregunta:

    Que datos minimos necesitarias guardar de cada cita para que nada se cruce:
    - Nombre titular de reserva
    - Tipo de cita (cabello, uñas, cejas, etc..)
    - Hora de la cita
    - Cotizacion (precio del procedimiento)
    - Numero de contacto
    - Observaciones (especificaciones particulares)

## Boceto del proyecto:

Una aplicacion CLI que corre en la terminal y muestra un menu. Doña Marta escribe un numero y la app responde. Debe permitir las siguientes opciones:

    - Agender cita (Nombre, Hora, Servicio)
    - Listar reservas del dia
    - Cancelar reserva por un numero
    - Ver reporte del dia (total de citas y dinero facturado)
    - Salir del programa de forma ordenada

## Datos y reglas del negocio

Para simplificar, los servicios se manejaran con los siguientes codigos fijos

    Codigo          | Servicio          | Precio
    1               | Corte de cabello  | $ 25.000
    2               | Tinte             | $ 60.000
    3               | Manicure          | $ 30.000
## Reglas del programa

    - Horario de atencion : 8:00 - 18:00  (Solo agendar citas en horas cerradas)
    - Una hora no puede tener dos reservas. Si ya esta ocupada, se debe rechazar
    - El nombre de cliente no puede estar vacio.
    - El servicio debe ser (codigo) 1, 2 o 3. Cualquier otro numero se rechaza
    - La agenda tiene un cupo maximo (una constante, Ej: 11)
    
## COMENTARIOS FINALES

    Terminado este primer taller, estoy bastante satisfecho con la aplicacion de todos los temas trabajados en este primer modulo, las herramientas brindadas fueron de gran utilidad (guia) y permitieron enfrentar los retos de crear una app con un funcionamiento completo y asimismo evitando errores como que se rompiera, entradas erroneas, fuera de rango. etc etc... Quedo pendiente de anotaciones, mejoras, correcciones y cualquier consejo que permita mejorar esta primera app. 