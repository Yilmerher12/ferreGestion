-- Los productos con ventas no se borran: se desactivan. Las filas existentes quedan activas.
ALTER TABLE productos
    ADD COLUMN activo BOOLEAN NOT NULL DEFAULT TRUE;
