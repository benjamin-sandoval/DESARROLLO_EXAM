# Modelo Entidad-Relación (MER) - Doggie Walker (3FN)

## Diagrama Entidad-Relación

```mermaid
erDiagram
    USUARIO {
        int id PK
        varchar nombre_usuario UK
        varchar contrasena
        enum rol
    }
    CLIENTE {
        varchar id PK
        varchar nombre
        char telefono
        varchar direccion
        enum tipo_vivienda
    }
    PEDIDO {
        varchar id PK
        varchar codigo_pedido UK
        enum tipo_pedido
        date fecha
        enum estado
        varchar cliente_id FK
        varchar producto
        int cantidad
        decimal precio_unitario
        enum metodo_pago
        varchar agregado
        int cantidad_agregados
        varchar zona
        int distancia_km
        time hora_pedido
        varchar atendido_por
        time hora_venta
        int numero_retiro
    }
    CLIENTE ||--o{ PEDIDO : "realiza (max 5 por R2)"
```

## Justificación de Tercera Forma Normal (3FN)

1. **Primera Forma Normal (1FN):** Todas las columnas almacenan valores atómicos indivisibles; no existen arreglos, listas ni grupos repetitivos.
2. **Segunda Forma Normal (2FN):** Todas las entidades cuentan con clave primaria simple (`id`), por lo que no existen dependencias funcionales parciales.
3. **Tercera Forma Normal (3FN):** No existen dependencias transitivas entre atributos no clave. Los atributos de `CLIENTE` se almacenan una sola vez en su propia tabla y se vinculan a `PEDIDO` mediante la clave foránea `cliente_id`.
4. **Integridad Referencial y Restricciones:**
   - `codigo_pedido` cuenta con restricción `UNIQUE` para cumplir la condición C5.
   - `fk_pedido_cliente` usa `ON DELETE RESTRICT` porque los clientes no se eliminan.
   - El diagrama visual se encuentra en `sql/MER_DoggieWalker_3FN.png`.
