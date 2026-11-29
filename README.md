# Repaso DAM 1

Repaso intensivo de 1º de DAM (Comunidad de Madrid) del **30 de noviembre de 2026 al 14 de enero de 2027**: 7 semanas, unas 20 h a la semana.

Cada práctica tiene su carpeta con un `README.md`: enunciado, requisitos para marcar, cómo ejecutarla, capturas y qué he aprendido.

## Módulos

| Carpeta | Módulo |
|---|---|
| `PRO/` | Programación (Java) |
| `BD/` | Bases de Datos (MySQL) |
| `SI/` | Sistemas Informáticos |
| `LM/` | Lenguajes de Marcas y Sistemas de Gestión de Información |
| `ED/` | Entornos de Desarrollo |
| `apuntes/` | Chuletas propias y registro de errores |

## Prácticas

Cambia ⬜ por ✅ al entregar cada una.

| Semana | Práctica | Módulo | Título | Hecha |
|---|---|---|---|---|
| 1 | [P01](PRO/P01-nomina) | PRO | Calculadora de nómina | ⬜ |
| 1 | [P02](SI/P02-ficha-pc) | SI | Ficha técnica de mi PC | ⬜ |
| 1 | [P03](PRO/P03-menu-conversor) | PRO | Menú conversor | ⬜ |
| 1 | [P04](SI/P04-vm-ubuntu) | SI | Máquina virtual Ubuntu | ⬜ |
| 1 | [P05](PRO/P05-notas) | PRO | Estadísticas de notas | ⬜ |
| 1 | [P06](SI/P06-bandit) | SI | Diario de Bandit _(opcional)_ | ⬜ |
| 2 | [P07](ED/P07-ramas) | ED | Flujo de trabajo con ramas | ⬜ |
| 2 | [P08](SI/P08-permisos-backup) | SI | Usuarios, permisos y backup | ⬜ |
| 2 | [P09](PRO/P09-tres-en-raya) | PRO | Tres en raya | ⬜ |
| 2 | [P10](BD/P10-er-gimnasio) | BD | E/R de un gimnasio | ⬜ |
| 3 | [P11](PRO/P11-cuenta) | PRO | Cuenta bancaria | ⬜ |
| 3 | [P12](BD/P12-normalizacion) | BD | Paso a tablas y normalización | ⬜ |
| 3 | [P13](PRO/P13-zoo) | PRO | Zoo polimórfico | ⬜ |
| 3 | [P14](BD/P14-ddl) | BD | Script DDL del gimnasio | ⬜ |
| 4 | [P15](PRO/P15-agenda) | PRO | Agenda de contactos | ⬜ |
| 4 | [P16](BD/P16-consultas) | BD | Datos y 20 consultas | ⬜ |
| 4 | [P17](PRO/P17-inventario) | PRO | Inventario con CSV | ⬜ |
| 4 | [P18](BD/P18-sakila) | BD | 12 consultas sobre Sakila | ⬜ |
| 5 | [P19](ED/P19-junit) | ED | Tests de la cuenta bancaria | ⬜ |
| 5 | [P20](BD/P20-seguridad) | BD | Seguridad en la base de datos | ⬜ |
| 5 | [P21](BD/P21-procedimientos) | BD | Procedimientos y triggers | ⬜ |
| 5 | [P22](PRO/P22-crud-jdbc) | PRO | CRUD con JDBC | ⬜ |
| 6 | [P23](LM/P23-portfolio) | LM | Portfolio web | ⬜ |
| 6 | [P24](ED/P24-uml-clases) | ED | Diagramas de clases | ⬜ |
| 6 | [P25](LM/P25-xml) | LM | Catálogo XML validado | ⬜ |
| 6 | [P26](ED/P26-uml-comportamiento) | ED | Casos de uso y secuencia _(opcional)_ | ⬜ |
| 6 | [P27](LM/P27-xpath-xslt) | LM | XPath, XSLT y JSON | ⬜ |
| 7 | [P28](SI/P28-redes) | SI | Subredes y Packet Tracer | ⬜ |
| 7 | [P29](SI/P29-powershell) | SI | Administración con PowerShell _(opcional)_ | ⬜ |
| 7 | [P30](LM/P30-odoo) | LM | Odoo con Docker _(opcional)_ | ⬜ |
| 7 | [P32](PRO/P32-simulacro) | PRO | Simulacro de examen: concesionario | ⬜ |
| — | [P31](PRO/P31-proyecto) | PRO | Proyecto integrador _(opcional)_ | ⬜ |

## Normas de trabajo

- Un commit por cada paso que funcione, con el código de la práctica delante: `P11: añade método transferir`.
- Cada práctica en su rama (`feature/p11-cuenta`) y fusionada con un Pull Request.
- Nunca subir contraseñas: van en `config.properties`, que está en `.gitignore`.
