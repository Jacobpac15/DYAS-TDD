# Taller de TDD: Registro de Votantes para la Registraduría

## Descripción
Este proyecto implementa un sistema de registro de votantes para la "Registraduría" utilizando Test-Driven Development (TDD) y Arquitectura Limpia. Valida votantes según las siguientes reglas:
- Solo votantes válidos: edad entre 18 y 120 años, vivos, ID positivo y único.
- Resultados posibles: VALID, DUPLICATED, INVALID, DEAD, UNDERAGE, INVALID_AGE.

## Instrucciones para Compilar y Ejecutar
1. Asegúrate de tener Java 8 y Maven instalados.
2. Navega al directorio del proyecto:

Abre `target/site/jacoco/index.html` para ver la cobertura (≥80%).

## Explicación de TDD
El proyecto sigue el ciclo TDD (Red → Green → Refactor):
- **Red**: Escribir una prueba que falla para un nuevo comportamiento.
- **Green**: Implementar la mínima lógica para que la prueba pase.
- **Refactor**: Mejorar el código sin romper las pruebas.
Las pruebas usan el patrón AAA (Arrange–Act–Assert) y comentarios en estilo BDD (Given–When–Then) para alinearlas con las reglas de negocio.

### Historia TDD
1. **Iteración 1**:
- Red: Prueba `shouldRegisterValidPerson` (espera VALID para persona viva, 30 años, ID único).
- Green: Implementación inicial en `Registry.java` devolviendo VALID.
- Refactor: Sin cambios.
2. **Iteración 2**:
- Red: Prueba `shouldRejectDeadPerson` (espera DEAD para persona no viva).
- Green: Agregar chequeo `if (!p.isAlive()) return RegisterResult.DEAD`.
- Refactor: Agregar validación de null (`if (p == null) return RegisterResult.INVALID`).
3. **Iteración 3**:
- Red: Prueba `shouldRejectUnderageAt17` (espera UNDERAGE para edad 17).
- Green: Agregar validación `if (p.getAge() < MIN_AGE) return RegisterResult.UNDERAGE`.
- Refactor: Extraer constantes `MIN_AGE`, `MAX_AGE`, `MIN_ID` y usar `HashSet` para IDs.

## Matriz de Pruebas
| Nombre del Test | Entrada | Resultado Esperado | Escenario BDD |
|-----------------|---------|--------------------|---------------|
| shouldRegisterValidPerson | Edad=30, vivo=true, id=1 | VALID | Dado una persona viva, 30 años, ID único<br>Cuando la registro<br>Entonces el resultado es VALID |
| shouldReturnInvalidWhenPersonIsNull | Persona=null | INVALID | Dado una persona nula<br>Cuando la registro<br>Entonces el resultado es INVALID |
| shouldRejectWhenIdIsZeroOrNegative | ID=0 o -5, edad=25, vivo=true | INVALID | Dado una persona con ID=0 o negativo, edad 25, viva<br>Cuando la registro<br>Entonces el resultado es INVALID |
| shouldRejectDeadPerson | Edad=40, vivo=false | DEAD | Dado una persona no viva<br>Cuando la registro<br>Entonces el resultado es DEAD |
| shouldRejectUnderageAt17 | Edad=17, vivo=true, id=3 | UNDERAGE | Dado una persona de 17 años, viva, ID válido<br>Cuando la registro<br>Entonces el resultado es UNDERAGE |
| shouldAcceptAdultAt18 | Edad=18, vivo=true, id=4 | VALID | Dado una persona de 18 años, viva, ID válido<br>Cuando la registro<br>Entonces el resultado es VALID |
| shouldAcceptMaxAge120 | Edad=120, vivo=true, id=5 | VALID | Dado una persona de 120 años, viva, ID válido<br>Cuando la registro<br>Entonces el resultado es VALID |
| shouldRejectInvalidAgeOver120 | Edad=121, vivo=true, id=6 | INVALID_AGE | Dado una persona de 121 años, viva, ID válido<br>Cuando la registro<br>Entonces el resultado es INVALID_AGE |
| shouldRejectInvalidAgeNegative | Edad=-1, vivo=true, id=7 | INVALID_AGE | Dado una persona con edad -1, viva, ID válido<br>Cuando la registro<br>Entonces el resultado es INVALID_AGE |
| shouldRejectDuplicatedId | ID=8 (dos veces), edad=25/30, vivo=true | DUPLICATED | Dado una persona con ID válido y otra con el mismo ID<br>Cuando registro la duplicada<br>Entonces el resultado es DUPLICATED |

## Reflexión
- **Escenarios no cubiertos**:
- Validación de nombres vacíos o nulos (no requerido por el taller).
- Casos extremos como ID muy grande (Integer.MAX_VALUE), aunque es improbable que fallen con HashSet.
- Validación de género UNIDENTIFIED, ya que no es parte de las reglas.
- **Defectos detectados**: Ver `defectos.md`. Las pruebas detectaron problemas como la falta de validación de edades negativas, IDs duplicados, y el uso incorrecto de JUnit 5.
- **Mejoras para Registry**:
- Agregar un método `reset()` para limpiar la lista de IDs registrados.
- Implementar una interfaz `IRegistry` para facilitar pruebas con mocks.
- Considerar validaciones adicionales (ej. nombre no vacío) si el dominio evoluciona.

## Dependencias
- Java 8
- Maven
- JUnit 4.13.2
- JaCoCo 0.8.12

## Integrantes
- Jacobo Pacheco