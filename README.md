\# LlanquihueTour - Sistema OOP en Java



\## Descripción

Prototipo de sistema orientado a objetos para la agencia de turismo Llanquihue Tour, 

desarrollado en Java como parte del curso Fundamentos de Programación (PRY2202).



\## Estructura del Proyecto

LlanquihueTour/

└── src/

├── model/

│   ├── Persona.java      → Clase base con atributos comunes

│   ├── Empleado.java     → Hereda de Persona, contiene Direccion

│   └── Direccion.java    → Clase de composición

└── app/

└── Main.java         → Punto de entrada, instancia objetos



\## Relaciones entre Clases

\- \*\*Herencia:\*\* `Empleado extends Persona`

\- \*\*Composición:\*\* `Empleado` tiene un atributo de tipo `Direccion`

\- \*\*Encapsulamiento:\*\* todos los atributos son `private` con getters y setters



\## Cómo ejecutar

1\. Abrir el proyecto en IntelliJ IDEA

2\. Configurar JDK 21 (Eclipse Temurin)

3\. Ejecutar la clase `app.Main`



\## Autor

Oscar Fuentes — Estudiante Analista Programador

