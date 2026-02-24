# Mentoring Guide: Learning Spring Boot with League-Stats API

¡Bienvenido a tu primer proyecto en **Spring Boot**! Este documento está diseñado para ser tu brújula mientras construimos `league-stats-api`. Mi objetivo no es solo escribir código, sino explicarte el *por qué* de cada decisión.

## 1. El Concepto de "Inyección de Dependencias" (DI)
Spring Boot se basa en dejar que el framework gestione los objetos por ti.
- **Antes**: Tú hacías `new MyService()`.
- **Ahora**: Pones `@Service` sobre la clase y `@Autowired` (o mejor, inyección por constructor) donde lo necesites.
- **Beneficio**: Código mucho más fácil de testear y desacoplado.

## 2. La Arquitectura de Capas (N-Layers)
Para no hacer un "espagueti" de código, dividimos todo en responsabilidades claras:
- **Controller**: El "recepcionista". Recibe la petición HTTP, valida que los datos no sean basura y llama al servicio. No sabe nada de bases de datos.
- **Service**: El "cerebro". Aquí vive la lógica de negocio (ej: calcular el KDA). No sabe nada de HTTP.
- **Repository**: El "bibliotecario". Solo sabe ir a buscar o guardar datos en la base de datos (JPA).
- **Entity**: La representacion de tu tabla en Java.

## 3. ¿Qué es ese archivo `pom.xml`?
Es tu lista de compras. Ahí le decimos a **Maven** qué librerías necesitamos (Spring Web, JPA, Lombok, etc.). Maven se encarga de bajarlas y gestionarlas por ti.

## 4. Anotaciones Mágicas que verás pronto
- `@RestController`: "Esto es una API".
- `@GetMapping`: "Responde a una petición GET".
- `@Entity`: "Esto es una tabla en la DB".
- `@Data`: (De Lombok) "Crea los getters y setters automáticamente por mí".

## 5. Tu Roadmap de Aprendizaje en este Proyecto
1. **Semana 1**: Entender el flujo de una petición: Browser -> Controller -> Service -> Response.
2. **Semana 2**: Manejo de datos con JPA (Cómo guardar y buscar sin escribir SQL).
3. **Semana 3**: Consumir APIs externas (Riot API) de forma asíncrona.

> [!TIP]
> No intentes memorizar todo. Enfócate en entender el **flujo del dato**. Si entiendes por dónde entra y por dónde sale la información, el resto es sintaxis que podemos buscar juntos.

## 6. Nuestra Dinámica: El Desafío del Código
Para que realmente aprendas, no basta con ver cómo escribo. A partir de ahora usaremos la dinámica de **"Pieza Clave"**:
1. Yo prepararé la estructura, las librerías y la lógica más compleja o repetitiva.
2. Te dejaré una o varias **piezas clave** sin terminar, con comentarios tipo `// TODO: TU TURNO`.
3. Tú completarás esa parte basándote en mis explicaciones previas.
4. Juntos verificaremos si el código compila y funciona.

---
**¿Tienes alguna duda sobre alguna de estas capas antes de ver el código real?**
