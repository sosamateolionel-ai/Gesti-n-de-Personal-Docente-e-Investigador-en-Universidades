# Sistema de Gestión de Personal Universitario

## Descripción

Este proyecto consiste en un sistema de gestión de personal universitario desarrollado en Java. Permite representar diferentes categorías de empleados de una institución educativa, calcular sus salarios brutos según sus funciones y antigüedad, y generar un reporte institucional con la información salarial de todo el plantel.

El programa utiliza una clase abstracta, herencia y polimorfismo para establecer reglas salariales específicas para cada tipo de personal.

## Funcionamiento del programa

El sistema contempla tres tipos de personal universitario:

- **Profesor titular:** su salario depende de las horas semanales frente a alumnos, la categoría docente y la antigüedad.
- **Investigador:** recibe un sueldo base, un bono por publicaciones científicas, un porcentaje del subsidio asignado y un bono por antigüedad.
- **Ayudante de cátedra:** recibe un sueldo base, un adicional por prácticas asignadas y un bono por antigüedad.

### Flujo de ejecución

1. Se crea un arreglo de personal universitario con cuatro empleados.
2. Se almacenan los datos particulares de cada empleado.
3. Se recorre el arreglo mediante un ciclo `for`.
4. Se muestra la información de cada integrante del plantel.
5. Se calcula el salario bruto individual.
6. Se acumulan los salarios para obtener la masa salarial total.
7. Se calcula y muestra el salario bruto promedio.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `PersonalUniversitario` | Clase abstracta que define los atributos y comportamientos comunes del personal. |
| `ProfesorTitular` | Calcula el salario según horas de docencia, categoría y antigüedad. |
| `Investigador` | Calcula el salario según publicaciones, subsidios y antigüedad. |
| `AyudanteCatedra` | Calcula el salario según las prácticas asignadas y la antigüedad. |
| `Main` | Crea el plantel, genera el reporte y calcula los totales salariales. |

## Reglas de cálculo salarial

### Profesor titular

- Valor por hora semanal frente a alumnos: $45.000.
- Categoría A: bono del 20%.
- Categoría B: bono del 10%.
- Categoría C u otra categoría: sin bono por categoría.
- Antigüedad: 1% por año, con un máximo del 30%.

### Investigador

- Sueldo base: $1.000.000.
- Bono por publicación científica: $30.000.
- Bono por subsidio gestionado: 2%.
- Antigüedad: 1% por año, con un máximo del 30%.

### Ayudante de cátedra

- Sueldo base: $350.000.
- Adicional por práctica asignada: $40.000.
- Antigüedad: 1% por año, con un máximo del 30%.

## Datos de prueba

| Nombre | Cargo | Antigüedad | Datos adicionales |
|---|---|---:|---|
| Ricardo Sosa | Profesor titular | 15 años | 20 horas, categoría A |
| Elena Ruiz | Investigadora | 10 años | 8 papers, subsidio de $5.000.000 |
| Julián Torres | Ayudante de cátedra | 2 años | 3 prácticas |
| Camila Ríos | Ayudante de cátedra | 5 años | 2 prácticas |

## Resultados esperados

| Empleado | Salario bruto |
|---|---:|
| Ricardo Sosa | $1.104.000,00 |
| Elena Ruiz | $1.640.000,00 |
| Julián Torres | $476.000,00 |
| Camila Ríos | $468.000,00 |

<text weight="semibold">Resumen institucional</text>

- Personal total: 4 empleados.
- Masa salarial bruta: $3.688.000,00.
- Salario bruto promedio: $922.000,00.

## Conceptos de programación aplicados

- **Abstracción:** `PersonalUniversitario` define una estructura general para los empleados.
- **Herencia:** las clases concretas extienden la clase abstracta.
- **Encapsulamiento:** se utilizan atributos privados y protegidos, junto con métodos de acceso.
- **Polimorfismo:** todos los empleados se almacenan en un arreglo del tipo `PersonalUniversitario`, aunque pertenecen a distintas clases.
- **Sobrescritura (`@Override`):** cada clase implementa sus propios métodos `getTipo()`, `calcularSalarioBruto()` y `toString()`.
- **Métodos abstractos:** obligan a cada categoría a definir su forma de calcular el salario.
- **Constantes (`static final`):** permiten establecer valores salariales y porcentajes fijos.
- **Arreglos:** almacenan los integrantes del plantel.
- **Ciclos:** permiten recorrer los empleados y acumular sus salarios.
- **Condicionales:** se utilizan para determinar el bono según la categoría docente.
- **Métodos auxiliares:** permiten reutilizar el cálculo del bono por antigüedad.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Programación orientada a objetos.
- Arreglos y estructuras de control.

## Ejecución

<img width="1239" height="338" alt="image" src="https://github.com/user-attachments/assets/f4415dc2-79f9-43a9-b683-9f5158b4d082" />

## Objetivo del ejercicio

Aplicar los conceptos de programación orientada a objetos mediante un sistema que utiliza abstracción, herencia y polimorfismo para representar diferentes categorías de personal universitario y calcular sus salarios de acuerdo con reglas específicas.

## Estructura del proyecto

```text
SistemaPersonalUniversitario/
├── src/
│   ├── PersonalUniversitario.java
│   ├── ProfesorTitular.java
│   ├── Investigador.java
│   ├── AyudanteCatedra.java
│   └── Main.java
└── README.md
```

## Capturas de pantalla

Agregar capturas de pantalla de la ejecución del programa en IntelliJ IDEA, mostrando:

- El reporte institucional completo.
- Los datos y salarios de cada empleado.
- La masa salarial bruta total.
- El salario bruto promedio.

**Nombre sugerido para el repositorio:** `sistema-gestion-personal-universitario`
