# 🧠 Evaluación Final Transversal – Desarrollo Orientado a Objetos I

**Proyecto LlanquihueTourApp – Sistema orientado a objetos para la gestión de una agencia de turismo**

## 👤 Autor del proyecto

- **Nombre completo:** Daniel Flores Elizondo
- **Sección:** 2026_204_OL_PRY2202_24684769_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la Evaluación Final Transversal (EFT) de la asignatura Desarrollo Orientado a Objetos I. Es un prototipo en Java para **Llanquihue Tour**, una agencia de turismo de la comuna de Llanquihue, en la Región de Los Lagos.

La agencia tenía los datos de clientes, guías y proveedores en archivos separados y gestionaba las reservas por correo o WhatsApp, lo que producía errores y sobreventas. Este prototipo ordena esa información en una estructura modular: clasifica a las personas por tipo, valida sus datos, carga la información desde archivos de texto y controla los cupos de cada tour al hacer reservas.

El sistema permite:

- Cargar personas, tours y reservas desde archivos `.txt` ubicados en `src/main/resources`.
- Diferenciar cuatro tipos de personas: clientes, guías, operadores de transporte y proveedores de alojamiento.
- Validar el RUT con una excepción personalizada (`RutInvalidoException`) y omitir las líneas con datos inválidos al cargar.
- Consultar personas, tours y reservas desde una ventana gráfica (Swing).
- Buscar una persona por RUT y filtrar tours por precio máximo o por nombre.
- Crear reservas nuevas verificando que el cliente y el tour existan y que queden cupos disponibles.
- Recorrer una lista polimórfica de `Registrable` y reconocer el tipo de cada objeto con `instanceof`.

---

## 🧩 Principios de POO aplicados

| Principio | Dónde se aplica |
|---|---|
| **Encapsulamiento** | Atributos `private` con getters y setters en todas las clases del modelo. Los setters validan los datos (por ejemplo, que no estén vacíos o que la capacidad esté entre 1 y 30). |
| **Composición** | `Persona` contiene un `Rut` y una `Direccion`. `Tour` contiene un `Guia`. `Reserva` contiene un `Cliente` y un `Tour`. |
| **Colecciones** | `HashMap` para personas (clave: RUT) y tours (clave: código). `ArrayList` para reservas y para la lista polimórfica de registros. |
| **Herencia** | `Persona` es una clase abstracta de la que heredan `Cliente`, `Guia`, `OperadorTransporte` y `ProveedorAlojamiento`. |
| **Interfaces** | `Registrable` declara `registrar()` y `mostrarDatos()`. La implementan `Persona` (y con ella todas sus subclases), `Tour` y `Reserva`. |
| **Polimorfismo** | `ArrayList<Registrable>` guarda personas, tours y reservas juntos. Cada objeto responde con su propia versión de `registrar()` y `mostrarDatos()`. |
| **Sobreescritura y sobrecarga** | `@Override` de `toString()`, `registrar()` y `mostrarDatos()`. El método `filtrarTours` está sobrecargado: recibe un `int` (precio máximo) o un `String` (nombre). |
| **Excepciones personalizadas** | `RutInvalidoException`, lanzada por la clase `Rut` cuando el formato no es válido. |

---

## 🧩 Clases e interfaces utilizadas

| Clase / interfaz | Paquete | Para qué sirve |
|---|---|---|
| `Registrable` (interfaz) | `model` | Contrato común: `registrar()` y `mostrarDatos()` |
| `Persona` (abstracta) | `model` | Superclase con nombre, RUT, teléfono y dirección |
| `Cliente` | `model` | Hereda de `Persona`. Agrega el email |
| `Guia` | `model` | Hereda de `Persona`. Agrega el idioma |
| `OperadorTransporte` | `model` | Hereda de `Persona`. Agrega tipo de vehículo y capacidad de personas |
| `ProveedorAlojamiento` | `model` | Hereda de `Persona`. Agrega el tipo de alojamiento |
| `Rut` | `model` | Representa un RUT chileno. Lo limpia y valida su formato |
| `Direccion` | `model` | Calle, número, comuna y región, con validación |
| `Tour` | `model` | Tour con código, nombre, precio, cupos y guía. Descuenta y libera cupos |
| `Reserva` | `model` | Reserva de un cliente para un tour. Calcula el valor total |
| `RutInvalidoException` | `util` | Excepción personalizada para RUT inválidos |
| `GestorDatos` | `data` | Lee los `.txt`, administra las colecciones, busca, filtra y crea reservas |
| `VentanaPrincipal` | `ui` | Ventana gráfica con Swing. Muestra los resultados en un área de texto |
| `Main` | `app` | Clase principal. Crea el gestor, carga los archivos y abre la ventana |

---

## 📁 Estructura del proyecto

```
📁 LlanquihueTourApp-EFT
├── src/
│   └── main/
│       ├── java/cl/llanquihuetourapp/
│       │   ├── app/
│       │   │   └── Main.java                    # Clase principal
│       │   ├── data/
│       │   │   └── GestorDatos.java             # Lectura de .txt y colecciones
│       │   ├── model/
│       │   │   ├── Registrable.java             # Interfaz
│       │   │   ├── Persona.java                 # Superclase abstracta
│       │   │   ├── Cliente.java
│       │   │   ├── Guia.java
│       │   │   ├── OperadorTransporte.java
│       │   │   ├── ProveedorAlojamiento.java
│       │   │   ├── Rut.java
│       │   │   ├── Direccion.java
│       │   │   ├── Tour.java
│       │   │   └── Reserva.java
│       │   ├── ui/
│       │   │   └── VentanaPrincipal.java        # Interfaz gráfica (Swing)
│       │   └── util/
│       │       └── RutInvalidoException.java
│       └── resources/
│           ├── personas.txt
│           ├── tours.txt
│           └── reservas.txt
├── pom.xml
├── .gitignore
└── README.md
```

---

## 📄 Archivos de datos

Los archivos están separados por comas. Las líneas en blanco, con un número incorrecto de campos o con datos inválidos se omiten y se informa el motivo.

| Archivo | Campos |
|---|---|
| `personas.txt` | `tipo, rut, nombre, teléfono, calle, número, comuna, región, dato propio, capacidad` |
| `tours.txt` | `código, nombre, precio, cupos, rut del guía` |
| `reservas.txt` | `código, rut del cliente, código del tour, cantidad de personas` |

En `personas.txt`, el tipo puede ser `Cliente`, `Guia`, `Transporte` o `Alojamiento`. El "dato propio" es el email, el idioma, el tipo de vehículo o el tipo de alojamiento, según el tipo. La capacidad solo se usa en `Transporte`.

Los archivos se cargan en este orden: primero las personas, luego los tours (que necesitan a su guía) y al final las reservas (que necesitan al cliente y al tour).

---

## 🖥️ Funcionalidades de la ventana

1. **Consultar datos:** `Ver personas`, `Ver tours`, `Ver reservas` y `Registrar todos`. Este último recorre la lista de `Registrable`, ejecuta `registrar()` e indica con `instanceof` si cada objeto es cliente, guía, proveedor de alojamiento, operador de transporte, tour o reserva.
2. **Buscar y filtrar:** busca una persona por RUT y filtra los tours por precio máximo o por parte del nombre.
3. **Crear reserva:** se ingresa el RUT del cliente, se elige un tour y se indica la cantidad de personas. El sistema descuenta los cupos y genera el código de la reserva (`R004`, `R005`, etc.).

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```
git clone https://github.com/Apsulon/LlanquihueTourApp-EFT.git
```

2. Abre la carpeta del proyecto en **IntelliJ IDEA**. Es un proyecto Maven, así que IntelliJ configura todo al abrir el `pom.xml`. El proyecto está configurado para **JDK 23**.
3. Espera a que termine la sincronización de Maven.
4. Abre la clase `Main`, que está en `cl/llanquihuetourapp/app/Main.java`, y ejecútala.
5. Se abre la ventana "Llanquihue Tour" con los datos de los tres archivos ya cargados.

Los archivos se leen con la ruta `src/main/resources/...`, por lo que el programa debe ejecutarse desde la carpeta raíz del proyecto. IntelliJ lo hace así por defecto.

---

- **Repositorio GitHub:** https://github.com/Apsulon/LlanquihueTourApp-EFT
- **Fecha de entrega:** [20/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal