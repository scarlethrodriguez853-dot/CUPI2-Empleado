

\# Sistema de Gestión de Empleados



\## Descripción del proyecto



El Sistema de Gestión de Empleados es una aplicación desarrollada en Java que permite consultar y administrar la información de un empleado mediante una interfaz gráfica.



El proyecto forma parte del integrador CUPI2 y permite aplicar conceptos de programación orientada a objetos, manejo de fechas, cálculos y desarrollo de interfaces gráficas con Java Swing.



\## Funcionalidades



\- Visualizar los datos personales del empleado.

\- Mostrar la fotografía del empleado.

\- Consultar su género.

\- Calcular su edad a partir de su fecha de nacimiento.

\- Calcular su antigüedad en la empresa.

\- Calcular sus prestaciones.

\- Modificar el salario del empleado.

\- Cambiar los datos del empleado.

\- Consultar opciones adicionales del sistema.



\## Tecnologías utilizadas



\- Lenguaje de programación: Java.

\- Interfaz gráfica: Java Swing.

\- Manejo de fechas: Java Time API.

\- Control de versiones: Git.

\- Repositorio remoto: GitHub.



\## Estructura del proyecto



```text

CUPI2/

│

├── data/

│   └── empleado.png

│

├── src/

│   └── cupi2/

│       └── empleado/

│           ├── interfaz/

│           │   ├── DialogoCambiarEmpleado.java

│           │   ├── InterfazEmpleado.java

│           │   ├── PanelConsultas.java

│           │   ├── PanelDatos.java

│           │   ├── PanelImagen.java

│           │   └── PanelOpciones.java

│           │

│           └── mundo/

│               ├── Empleado.java

│               ├── Fecha.java

│               └── PruebasEmpleado.java

│

└── README.md

```



\## Requisitos



\- Tener instalado Java JDK.

\- Contar con Git para administrar las versiones del proyecto.



\## Compilación y ejecución



Desde la carpeta principal del proyecto, ejecutar los siguientes comandos:



\### 1. Compilar las clases



```bash

javac -d . src/cupi2/empleado/mundo/\*.java src/cupi2/empleado/interfaz/\*.java

```



\### 2. Ejecutar la aplicación



```bash

java cupi2.empleado.interfaz.InterfazEmpleado

```



\### 3. Ejecutar las pruebas



```bash

java cupi2.empleado.mundo.PruebasEmpleado

```



\## Cálculo de prestaciones



El sistema utiliza la siguiente fórmula:



Prestaciones = (Antigüedad × Salario básico) / 12



\## Control de versiones



El proyecto utiliza Git para registrar los cambios realizados durante su desarrollo y GitHub como plataforma para almacenar el repositorio remoto.



\*\*Repositorio:\*\*  

https://github.com/scarlethrodriguez853-dot/CUPI2-Empleado



\## Autoría



Proyecto integrador CUPI2.



Desarrollo académico realizado como parte de las actividades de programación.



