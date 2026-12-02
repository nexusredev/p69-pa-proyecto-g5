# CONDOADMIN — Sistema de Gestión de Condominios (Vista Verde)

Aplicación de escritorio desarrollada en **Java (Swing)** bajo el patrón arquitectónico **MVC (Modelo-Vista-Controlador)**, utilizando clases genéricas (`RepositorioGenerico<T>`) y persistencia en archivos para la administración del Conjunto Residencial Vista Verde.

## Roles del Sistema
* **Administración:** Gestión de departamentos, residentes, emisión de alícuotas y registro de pagos.
* **Guardianía:** Consulta operativa y control de accesos.
* **Residente:** Consulta de estado de cuenta y alícuotas.

## Módulos Implementados (Primer Parcial)
1. **Autenticación y Roles:** Control de acceso mediante `FrmLogin` y permisos dinámicos en `FrmPrincipal`.
2. **Gestión de Departamentos:** Registro y listado de unidades habitacionales.
3. **Gestión de Residentes:** Registro de propietarios/inquilinos vinculados a su departamento.
4. **Alícuotas y Pagos:** Generación de cuotas mensuales y registro de abonos con actualización de saldo.

## Equipo de Desarrollo — Grupo 5 (UPS - Programación Aplicada)
* **Anderly Camacho** — Coordinador / Módulo Login y Núcleo Base
* **Kevin** — Navegación Principal y Módulo de Alícuotas/Pagos
* **Andrés** — Gestión de Departamentos y Residentes
* **Estefanía** — Diseño UI (Mockups) y Documentación Base

## Mockups (Primer Parcial)

Archivo fuente: [condoadmin_mockups.drawio](docs/mockups/condoadmin_mockups.drawio)

### Flujo de navegación
![Flujo](docs/mockups/0_Flujo_Navegacion.png)

### Login
![Login](docs/mockups/1_Login.png)

### Principal
![Principal](docs/mockups/2_Principal.png)

### Departamentos
![Departamentos](docs/mockups/3_Departamentos.png)

### Residentes
![Residentes](docs/mockups/4_Residentes.png)

### Alícuotas y Pagos
![Alicuotas](docs/mockups/5_AlicuotasPagos.png)