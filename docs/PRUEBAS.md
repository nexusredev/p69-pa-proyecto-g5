# DOCUMENTACIÓN DE PRUEBAS

## 1. Objetivo
Verificar el funcionamiento de los módulos del sistema CONDOADMIN mediante pruebas de caja negra, comprobando las entradas y salidas del sistema.

## 2. Módulos evaluados
- Inicio de sesión.
- Gestión de departamentos.
- Gestión de residentes.
- Generación de alícuotas.
- Registro de pagos.

## 3. Casos de prueba ejecutados

| Código | Módulo | Prueba realizada | Resultado |
|---|---|---|---|
| CP-01 | Login | Ingreso de credenciales incorrectas | Correcto: el sistema rechazó el acceso |
| CP-02 | Departamentos | Registro de departamento válido | Correcto |
| CP-03 | Departamentos | Registro con campos vacíos | Correcto: mostró mensaje de validación |
| CP-04 | Residentes | Registro de residente | Correcto |
| CP-05 | Residentes | Actualización y eliminación | Correcto |
| CP-06 | Alícuotas | Generación de alícuota | Correcto |
| CP-07 | Pagos | Registro de pago válido | Correcto |
| CP-08 | Pagos | Intento de pago de alícuota ya pagada | Correcto: el sistema rechazó la operación |

## 4. Resultados
Las pruebas ejecutadas permitieron comprobar el funcionamiento de los módulos principales. El sistema validó los campos obligatorios, permitió registrar información y rechazó operaciones de pago no permitidas.

## 5. Pruebas pendientes
Queda pendiente verificar la persistencia de los datos después de reiniciar el sistema y completar pruebas adicionales de actualización y eliminación en los módulos que corresponda.

## 6. Evidencias
Las capturas de pantalla de las pruebas se encuentran en la carpeta compartida de OneDrive denominada Evidencias_Pruebas.

## 7. Conclusión
Las pruebas realizadas permitieron verificar el funcionamiento básico de los módulos principales de CONDOADMIN y comprobar sus validaciones ante entradas incorrectas.