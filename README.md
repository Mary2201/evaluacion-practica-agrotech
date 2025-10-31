# 🌱 AgroTech Solutions – Integración de Sistemas (ETL con Apache Camel)

Este proyecto es un **prototipo de integración empresarial** desarrollado para la empresa ficticia **AgroTech Solutions S.A.**, que busca integrar tres sistemas independientes mediante **patrones clásicos de integración (File Transfer, Shared Database y RPC simulado)**.

---

## 🧩 Contexto del Caso Empresarial

**AgroTech Solutions S.A.** desarrolla soluciones tecnológicas para optimizar el uso del agua y los recursos agrícolas mediante sensores distribuidos.  
Actualmente, la empresa posee tres sistemas independientes:

1. **SensData** – recopila lecturas de sensores de humedad y temperatura y genera archivos CSV.
2. **AgroAnalyzer** – procesa los datos para calcular promedios y guardar resultados en una base de datos.
3. **FieldControl** – controla sistemas de riego y consulta lecturas recientes para activar o detener bombas.

La integración entre estos sistemas se realiza mediante Apache Camel aplicando tres patrones de integración.

---

## 🚀 Objetivo General

Implementar una **arquitectura ETL (Extract, Transform, Load)** que permita:

- Transferir automáticamente archivos CSV desde **SensData → AgroAnalyzer**.  
- Almacenar las lecturas en una **base de datos MySQL compartida**.  
- Permitir consultas sincronizadas **FieldControl → AgroAnalyzer** usando un **RPC simulado**.

---

## ⚙️ Tecnologías Utilizadas

| Componente | Tecnología |
|-------------|-------------|
| Lenguaje | Java 21 |
| Framework | Apache Camel 4.6.0 |
| Base de Datos | MySQL 8.0 |
| Pool de Conexiones | Apache Commons DBCP2 |
| JSON Processor | Jackson |
| Logging | Spring Boot + Logback |
| IDE recomendado | Visual Studio Code / IntelliJ IDEA |

---

## 🧱 Arquitectura de Integración

```text
[SensData] --> (File Transfer) --> [AgroAnalyzer] --> (Shared DB) --> [FieldControl]
                                     ↑                                 ↓
                                     └-----------(RPC Simulado)--------┘
