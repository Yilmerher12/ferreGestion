-- V1: estructura inicial de FerreGestion (8 tablas).
-- Orden: primero las tablas que no dependen de otras, luego las que las referencian.

-- Tabla de proveedores
CREATE TABLE proveedores (
    id UUID PRIMARY KEY,
    nombre_proveedor VARCHAR(255) NOT NULL UNIQUE,
    telefono_proveedor VARCHAR(15) NOT NULL
);

-- Tabla de categorias
CREATE TABLE categorias (
    id UUID PRIMARY KEY,
    nombre_categoria VARCHAR(50) NOT NULL UNIQUE
);

-- Tabla de clientes
CREATE TABLE clientes (
    id UUID PRIMARY KEY,
    nombre_cliente VARCHAR(255) NOT NULL,
    telefono_cliente VARCHAR(15) NOT NULL
);

-- Tabla de productos
CREATE TABLE productos (
    id UUID PRIMARY KEY,
    codigo_producto VARCHAR(8) NOT NULL UNIQUE,
    nombre_producto VARCHAR(100) NOT NULL,
    precio_producto NUMERIC(12, 2) NOT NULL,
    stock_producto INTEGER NOT NULL,
    proveedor_id UUID NOT NULL REFERENCES proveedores(id)
);

-- Tabla intermedia de la relacion muchos a muchos entre productos y categorias
CREATE TABLE productos_categorias (
    producto_id UUID NOT NULL REFERENCES productos(id),
    categoria_id UUID NOT NULL REFERENCES categorias(id),
    PRIMARY KEY (producto_id, categoria_id)
);

-- Tabla de cuentas de fiado (lado propietario de la relacion uno a uno con clientes)
CREATE TABLE cuentas_fiado (
    id UUID PRIMARY KEY,
    saldo NUMERIC(12, 2) NOT NULL,
    cliente_id UUID NOT NULL UNIQUE REFERENCES clientes(id)
);

-- Tabla de ventas (cliente_id acepta NULL: las ventas al contado no tienen cliente)
CREATE TABLE ventas (
    id UUID PRIMARY KEY,
    estado_venta VARCHAR(255) NOT NULL,
    fecha_venta TIMESTAMP NOT NULL,
    cliente_id UUID REFERENCES clientes(id)
);

-- Tabla de detalles de venta
CREATE TABLE detalles_venta (
    id UUID PRIMARY KEY,
    cantidad INTEGER NOT NULL,
    precio_momento NUMERIC(12, 2) NOT NULL,
    producto_id UUID NOT NULL REFERENCES productos(id),
    venta_id UUID NOT NULL REFERENCES ventas(id)
);
