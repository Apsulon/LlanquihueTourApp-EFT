# 🧠 Evaluación Final Transversal – Desarrollo Orientado a Objetos I

**Proyecto LlanquihueTourApp – Sistema orientado a objetos para la gestión de una agencia de turismo**

## 👤 Autor del proyecto

- **Nombre completo:** Daniel Flores Elizondo
- **Sección:** 2026_204_OL_PRY2202_24684769_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la Evaluación Final Transversal (EFT) de la asignatura Desarrollo Orientado a Objetos I. Es un prototipo en Java para **Llanquihue Tour**, una agencia de turismo de la comuna de Llanquihue, en la Región de Los Lagos, que organiza excursiones personalizadas, tours gastronómicos, paseos lacustres y rutas culturales.

La agencia hoy trabaja con procesos manuales: los datos de clientes, proveedores y guías están en archivos separados, las reservas llegan por correo o WhatsApp, y no se distingue formalmente entre los distintos tipos de personas ni existe trazabilidad de los itinerarios y paquetes turísticos. El prototipo no es un sistema comercial final, sino una **base técnica modular y reutilizable** que ordena esa información y se puede ampliar en futuras versiones.

El sistema permite:

- Modelar las entidades clave del negocio (personas, servicios turísticos, tours, transportes y reservas) con clases bien encapsuladas.
- Cargar los datos de prueba desde archivos `.txt` y convertirlos en objetos.
- Gestionar los objetos con colecciones (`ArrayList`, `HashMap`, `Stack`): agregar, recorrer, mostrar, buscar y filtrar.
- Diferenciar tipos de personas y servicios mediante herencia, interfaces y polimorfismo.
- Validar datos sensibles, como el RUT, usando excepciones personalizadas.

---

## 🧩 Principios de POO aplicados

| Principio | Cómo se aplica en el proyecto |
|---|---|
| **Encapsulamiento** | Atributos `private`, métodos `public`, constructores, getters y setters. |
| **Composición** | Una clase contiene objetos de otra (por ejemplo, una persona que tiene un `Rut` y una `Direccion`). |
| **Colecciones** | `ArrayList`, `HashMap` y `Stack` para guardar y consultar las entidades. |
| **Herencia** | Jerarquía a partir de `Persona` (cliente, guía, colaborador, etc.) y de `ServicioTuristico`. |
| **Polimorfismo** | Listas polimórficas `List<Registrable>`, sobreescritura con `@Override` y uso de `instanceof`. |
| **Interfaces** | `Registrable`, que define el contrato común de las entidades registrables. |
| **Excepciones personalizadas** | Validación de atributos como el RUT. |

---

## 🧩 Clases e interfaces utilizadas

| Clase / interfaz | Paquete | Para qué sirve |
|---|---|---|
| `Registrable` (interfaz) | `model` | Contrato común de las entidades registrables (`registrar()`, `mostrarDatos()`) |
| `Persona` | `model` | Superclase con los datos comunes de las personas (nombre, RUT, teléfono) |
| `Cliente`, `Guia`, `ColaboradorExterno` | `model` | Subclases de `Persona` que implementan `Registrable` |
| `Rut`, `Direccion` | `model` | Clases usadas por composición, con validación de sus datos |
| `ServicioTuristico` y sus subclases (`RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural`) | `model` | Jerarquía de servicios que ofrece la agencia |
| `Transporte` | `model` | Representa los transportes asociados a los tours |
| `Tour` | `model` | Paquete turístico que agrupa servicios, horarios, responsables y precio |
| Excepciones personalizadas (por ejemplo, `RutInvalidoException`) | `utils` | Validan datos inválidos y detienen el ingreso de información incorrecta |
| Clases lectoras de archivos | `data` | Leen los `.txt` y los convierten en objetos |
| Gestores de colecciones | `data` | Guardan, buscan y filtran los objetos en las colecciones |
| `Main` | `app` | Clase principal que ejecuta el sistema |

---

## 📁 Estructura del proyecto

```
📁 LlanquihueTourApp-EFT
├── .idea/
├── src/
│   └── main/
│       ├── java/
│       │   └── cl/llanquihuetourapp/
│       │       ├── app/
│       │       │   └── Main.java              # Clase principal
│       │       ├── data/                      # Lectura de .txt y gestión de colecciones
│       │       ├── model/                     # Clases del dominio, herencia e interfaces
│       │       └── utils/                     # Excepciones personalizadas y utilidades
│       └── resources/
│           └── *.txt                          # Archivos con datos de prueba
├── .gitignore
├── pom.xml
└── README.md
```

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```
git clone https://github.com/Apsulon/LlanquihueTourApp-EFT.git
```

2. Abre la carpeta del proyecto en **IntelliJ IDEA**. Al ser un proyecto Maven (`pom.xml`), IntelliJ descarga y configura todo solo. Necesitas JDK 11 o superior.
3. Espera a que termine la sincronización de Maven.
4. Abre la clase `Main` (paquete `app`) y ejecútala.
5. El sistema carga los datos desde los archivos `.txt` y muestra el resultado de cada funcionalidad.

Los archivos `.txt` se leen desde la carpeta del proyecto, así que el programa debe ejecutarse desde la raíz del repositorio. IntelliJ lo hace así por defecto.

---

- **Repositorio GitHub:** https://github.com/Apsulon/LlanquihueTourApp-EFT
- **Fecha de entrega:** [COMPLETAR 20/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal