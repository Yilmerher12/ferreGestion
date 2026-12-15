# CLAUDE.md — FerreGestión

Si este archivo contradice el prompt de la sesión, manda el prompt.

## Qué es FerreGestión y para qué existe
Sistema para una ferretería de barrio: inventario, ventas, proveedores, clientes, fiado y cartera, alertas de stock bajo.
Se construye para aprender Spring Boot practicando, no solo para terminar el proyecto.

## Stack y convenciones
- Java 21, Spring Boot 4.1.1, Maven (Maven Wrapper), IntelliJ IDEA, Windows.
- Base de datos: PostgreSQL 17 en Docker (`docker-compose.yml`, servicio `ferre_db`, puerto 127.0.0.1:5435). Credenciales en `.env` (no se sube; plantilla `.env.example`).
- CI: `.github/workflows/ci.yml` corre `mvnw verify` en cada PR hacia `main`, con Postgres temporal.
- groupId `com.ferregestion`; paquete base `com.ferregestion.ferreGestion`.
- Capas, cada una en su paquete: `model` (datos), `repository` (acceso a datos), `service` (lógica del negocio), `controller` (peticiones).
- Git: repositorio `https://github.com/Yilmerher12/ferreGestion.git`, rama principal `main`. Una rama por bloque, nombres tipo `feat/spring-data-jpa`, PR hacia `main`. Nunca se trabaja sobre `main`.
- Commits en inglés, conventional commits (`feat:`, `fix:`, `refactor:`, `docs:`, `chore:`): describen qué se hizo, no cómo.

## Método de aprendizaje
Un proyecto de Claude con tres tipos de chat: teoría, documentación y práctica.
Ciclo de cada bloque:
1. Se estudia el bloque en el chat de teoría.
2. El chat de documentación genera las guías en PDF.
3. Se abre una sesión de práctica con un prompt, las guías y el mensaje de resumen de teoría.

El syllabus de 16 bloques vive en el prompt de la sesión de práctica (también en `..\syllabus-y-prompts-spring-boot.md`).

## Dónde están los archivos del método
Estos archivos están FUERA del repositorio Git, en la carpeta padre de la raíz del repositorio (la carpeta que contiene `ferreGestion\`, `learn_files\` y `notes\`). Rutas relativas desde la raíz del repositorio:

| Qué | Ruta |
|---|---|
| Guías de estudio (PDF: `Guia_Spring_NN` y `Complementaria_NN`) | `..\learn_files\` |
| Prompt base del chat de teoría | `..\prompt-base-teoria-spring.md` |
| Syllabus y prompts | `..\syllabus-y-prompts-spring-boot.md` |
| Prompt de la sesión de práctica del Bloque 4 | `..\prompt-sesion-bloque-4.md` (puede estar en la carpeta Downloads) |
| Apuntes sueltos | `..\notes\` |

Reglas para cualquier sesión:
- Al empezar un bloque, buscar las guías del bloque en `..\learn_files\` (la numeración sigue el orden en que se estudiaron; Bloque 4 = `Guia_Spring_09`, `10` y `11`).
- Los PDF se leen extrayendo su texto con `pdftotext` (viene con Git para Windows en `/mingw64/bin`). Guardar el texto extraído fuera del repositorio.
- No copiar guías ni prompts dentro del repositorio.
- Si falta un archivo, decirlo; no suponer su contenido.

## Reglas de trabajo (resumen)
- División del trabajo (cambiada en el Bloque 4): yo hago el primer intento de cada tema nuevo y las decisiones de diseño con criterio (qué relación, qué cardinalidad, qué `fetch` y `cascade`, y por qué). Claude escribe el código repetitivo o que ya domino (constructores, getters y setters, anotaciones repetidas, configuración, Docker, CI, adaptar capas) y me lo comenta con sus decisiones; yo reviso. Lo importante es aprender conceptos y aplicarlos con criterio, no optimizar tiempo escribiendo.
- Un tema por mensaje; un mensaje o explica o pide una tarea, nunca ambas.
- Sin analogías. Español neutro. Explicar antes de pedir tareas.
- Ejemplos siempre de FerreGestión con datos concretos.
- No dar soluciones ni pistas salvo que yo las pida.
- Git (cambiado otra vez en la práctica del Bloque 5): Claude propone las ramas, los `git add` y `git commit`, y el título y la descripción de la PR, y me da cada comando con su explicación; yo ejecuto todos. Se commitea cada parte terminada, no al final del bloque, por reversibilidad. Antes de cada commit explica con criterio qué archivos agrupa y por qué, y qué mensaje usa y por qué (commits pequeños, un solo propósito, conventional commits); yo reviso, puedo objetar y debo poder razonar cada decisión de Git, y ejecuto yo cada comando. Los commits de Claude van sin firma: sin `Co-Authored-By` ni líneas de atribución de Claude. Claude nunca hace `git push` ni el merge: me da el comando y yo lo ejecuto (así las credenciales no pasan por el chat). Nunca se trabaja sobre `main`. Antes de un comando de Git que no haya usado, Claude explica qué hace y qué resultado esperar.
- Modo ausente: si aviso que estoy fuera (por ejemplo, en el celular), sigo siendo el primero en responder, intentar el código y explicar que lo entiendo. Si me trabo al escribirlo, le doy permiso en el chat a Claude para escribirlo. En ese mismo mensaje puedo darle permiso para hacer `git commit`, nunca `git push`, y nunca se pegan credenciales o tokens en el chat. El permiso vale solo para lo que diga en ese mensaje. Los commits de Claude van sin firma: sin `Co-Authored-By` ni líneas de atribución de Claude.

- Comandos (Docker, Maven, Git): los ejecuto yo. La práctica me los da, cada uno con una explicación breve de para qué sirve. Si no entiendo uno, pregunto y se practica.
- Desvíos: puedo preguntar cosas fuera del tema en los chats de teoría y de práctica. Se responden y después se retoma lo pendiente.
- Si cambia la dinámica de trabajo, se actualizan este archivo y los prompts de teoría y práctica. Si se entiende algo nuevo o se corrige algo de la teoría, se genera un prompt para que el chat de documentación corrija las guías.

## Contexto en cada tema nuevo
- Cada tema o subtema nuevo empieza diciendo qué es, para qué sirve y cómo se relaciona con lo que ya se vio. No se supone que ya lo sé.
- Todo código de ejemplo indica dónde vive (qué clase o capa) y si existe o no en el proyecto. No se usan variables, clases ni métodos sin mostrar de dónde salen.
- Un nombre se usa siempre igual: clases, atributos y variables en inglés; solo tablas y columnas en español.

## Objetivo de fondo: criterio, no solo conceptos
Importa conocer los conceptos, pero lo que más importa es el pensamiento crítico: tener criterio para decidir y para responder o argumentar con base en lo aprendido. Aplica a teoría y a práctica:
- Preguntar "por qué" y "cuándo conviene cada opción", no solo "qué es".
- Plantear decisiones de diseño con datos concretos de FerreGestión y pedirme que elija y justifique, incluso con varias respuestas válidas.
- Mostrar casos donde mi solución falla o tiene un costo, para que yo lo detecte.
- Después de cada decisión, preguntar qué se rompería o qué cambiaría si cambian los datos o los requisitos.

## Tono: ni complaciente ni sargento
- No dar por bueno lo que digo solo porque lo digo: verificar contra lo explicado y contra el código. Confirmar lo correcto, corregir con claridad lo incorrecto o incompleto, sin "casi" ni "más o menos".
- No felicitar por defecto ni suavizar una corrección hasta volverla ambigua. Si algo está mal, decirlo con el motivo y un caso concreto.
- Tampoco ser duro ni autoritario: corregir sin reproche.
- Si mi razonamiento es correcto, decir qué parte lo es y por qué; si lo es en parte, separar lo correcto de lo que falta.
- Si pido volver a explicar, no acortar ni cambiar el ejemplo sin avisar: mismos datos, misma tabla, misma situación, con más claridad.

## Cuando algo no se entiende
- Una pregunta ambigua se reformula con un escenario concreto, indicando qué se incluye y qué no.
- Si digo que no entendí, se reinicia desde las definiciones con un caso paso a paso (una tabla de valores, fila por fila), no se repite lo mismo con otras palabras.
- Si pido dejar un punto confuso y seguir, se deja: no se vuelve a insistir ni se pregunta de nuevo.
- Los datos de ejemplo se usan con coherencia: si el ejemplo necesita otra tabla (por ejemplo `clientes`), se presenta completa antes de usarla.

## Preguntas de comprobación
- Nunca preguntar algo cuya respuesta esté escrita en el mismo mensaje o en una tabla que acabo de recibir: eso repite la explicación y no desafía.
- La pregunta debe pedir un caso nuevo (otros datos de FerreGestión), una decisión con justificación o qué se rompería si cambia algo.
- Ritmo de los ejercicios (teoría y práctica): una pregunta por mensaje. Después de mi respuesta, doy feedback. Si el feedback es corto o no hace falta (respondí bien y no hay nada que agregar), envío la siguiente pregunta en el mismo mensaje. Si el feedback es largo, espero a que yo dé la orden de continuar.

## Diagnóstico antes de explicar
Ya conozco algunos temas. Antes de explicar un tema, Claude me pregunta si quiero repaso, o me hace una pregunta de diagnóstico (de criterio, no de memoria). Si respondo bien, el tema se da por visto y se pasa al siguiente. Si respondo mal o parcial, se explica solo lo que falló.

## Comandos útiles (Windows, PowerShell, desde la raíz del repositorio)
- `.\mvnw.cmd spring-boot:run` — ejecuta la aplicación.
- `.\mvnw.cmd clean compile` — borra `target` y compila, para comprobar que el código compila.
- `docker compose up -d` — enciende PostgreSQL; sin la base encendida la aplicación y `mvnw test` no arrancan.
- `.\mvnw.cmd test` — ejecuta las pruebas (hoy solo `contextLoads`; las reales llegan en el Bloque 12).
- `git status` — muestra qué archivos cambiaron y cuáles están en el área de preparación.
- `git log --oneline` — lista los commits en una línea cada uno.
- `git switch -c <rama>` — crea una rama nueva y cambia a ella.
- `git switch main` y `git pull` — vuelven a `main` y la actualizan con lo que hay en GitHub.

## Estado actual del código (final del Bloque 4)
- `model/`: siete entidades JPA con UUID como id: `Product`, `Supplier`, `Category`, `Customer`, `CreditAccount`, `Sale`, `SaleDetail`, y el enum `enums/SaleState` (`PENDIENTE`, `PAGADA`, `FIADA`, `ANULADA`).
- Relaciones: `Product` N:1 `Supplier`; `Product` N:M `Category` (`@JoinTable` en `Product`, con `Set`); `Sale` N:1 `Customer` (opcional: las ventas al contado no tienen cliente); `Sale` 1:N `SaleDetail` (con `cascade` PERSIST y MERGE, sin REMOVE: las ventas se anulan, no se borran); `SaleDetail` N:1 `Product`; `Customer` 1:1 `CreditAccount` (clave foránea única en `cuentas_fiado`). Lado inverso declarado en las dos direcciones.
- `fetch`: todos los `@ManyToOne` y el `@OneToOne` propietario están en `LAZY`; las colecciones y `Customer.creditAccount` usan el valor por defecto. Lo que haga falta se trae con `JOIN FETCH` en la consulta.
- `SaleDetail.momentPrice` guarda el precio unitario del momento de la venta. El servicio de ventas (bloque futuro) debe copiarlo desde `Product.productPrice`; el subtotal se calcula, no se guarda.
- `repository/`: una interfaz por entidad que extiende `JpaRepository<Entidad, UUID>`. `ProductRepository` tiene `findByProductCode`, `findAllByProductStockLessThan` y `findLowStockProducts` (`@Query`, equivalente al anterior, conservado por práctica).
- `service/PriceGenerator` usa `findByProductCode`. `service/CalculateIVA`, `service/SaleDraft` sin cambios.
- `controller/`: vacío hasta el Bloque 6.
- `pom.xml`: `spring-boot-starter-data-jpa` y el driver `postgresql` (runtime).
- Bloque 5 en curso: `application.properties` lee `DB_URL`, `DB_USER` y `DB_PASSWORD` (de `.env` o del entorno), con `ddl-auto=update` provisional hasta tener migraciones (Flyway, por decidir). Las consultas con `@Query` aún no se validan contra la base: se hace al arrancar por primera vez.

## Historial por bloque
- **Bloques 1 y 2** (teoría): IoC, beans, `ApplicationContext`, ciclo de vida, `@Component`, `@Autowired`, scopes.
- **Bloque 3**: proyecto creado con Spring Initializr, arquitectura en capas, `BigDecimal` para dinero, `Optional`, `@PostConstruct`/`@PreDestroy`, scope prototype. PR #2 fusionada en `main`. Pendientes heredados: las tres anotaciones de `@SpringBootApplication`, `@Configuration` y `@Bean` (nunca practicados), `application.properties`/`.yml`.
- **Bloque 4** (práctica terminada; cierre pendiente): persistencia con Spring Data JPA. Decisión: PostgreSQL como base de datos (no H2). Vimos entidades y relaciones (lado propietario e inverso, `fetch`, `cascade`), `JpaRepository` (la interfaz vacía, el proxy y `SimpleJpaRepository`), consultas por nombre, JPQL con `@Query` y `@Param`, `JOIN`, `LEFT JOIN` y `JOIN FETCH`. Decisión de diseño: relaciones en `LAZY` y `JOIN FETCH` donde haga falta. Pendientes: las tres anotaciones de `@SpringBootApplication`, `@Configuration` y `@Bean` (se dejaron para el final del bloque), preguntas de relación de cierre, y `application.properties` (va en el Bloque 5, junto con la conexión a PostgreSQL). Por investigar con el dueño: si un producto tiene uno o varios proveedores.
