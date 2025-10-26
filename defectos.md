### Defecto 01
- Caso: Ejecución de pruebas unitarias en AppTest
- Esperado: Las pruebas deben compilar y ejecutarse correctamente
- Obtenido: Errores de compilación debido a importaciones de JUnit 5 (org.junit.jupiter.api)
- Causa probable: El arquetipo generó AppTest.java con JUnit 5, pero el pom.xml usa JUnit 4
- Estado: Cerrado (se corrigió actualizando AppTest.java para usar org.junit.Test y org.junit.Assert)

### Defecto 02
- Caso: Registrar persona con edad -1
- Esperado: INVALID_AGE
- Obtenido: VALID
- Causa probable: Falta de validación para edades negativas en Registry.java
- Estado: Cerrado (se agregó chequeo p.getAge() < 0)

### Defecto 03
- Caso: Registrar persona con ID duplicado
- Esperado: DUPLICATED
- Obtenido: VALID
- Causa probable: Falta de lógica para rastrear IDs registrados
- Estado: Cerrado (se implementó HashSet para IDs únicos)