import React from 'react';

import MenuItem from 'app/shared/layout/menus/menu-item';

const EntitiesMenu = () => {
  return (
    <>
      {/* prettier-ignore */}
      <MenuItem icon="asterisk" to="/tipo-documento">
        Tipo Documento
      </MenuItem>
      <MenuItem icon="asterisk" to="/cuenta">
        Cuenta
      </MenuItem>
      <MenuItem icon="asterisk" to="/cliente">
        Cliente
      </MenuItem>
      <MenuItem icon="asterisk" to="/moto">
        Moto
      </MenuItem>
      <MenuItem icon="asterisk" to="/cliente-moto">
        Cliente Moto
      </MenuItem>
      <MenuItem icon="asterisk" to="/mecanico">
        Mecanico
      </MenuItem>
      <MenuItem icon="asterisk" to="/servicio">
        Servicio
      </MenuItem>
      <MenuItem icon="asterisk" to="/producto">
        Producto
      </MenuItem>
      <MenuItem icon="asterisk" to="/orden-trabajo">
        Orden Trabajo
      </MenuItem>
      <MenuItem icon="asterisk" to="/orden-trabajo-servicio">
        Orden Trabajo Servicio
      </MenuItem>
      <MenuItem icon="asterisk" to="/orden-trabajo-producto">
        Orden Trabajo Producto
      </MenuItem>
      <MenuItem icon="asterisk" to="/factura">
        Factura
      </MenuItem>
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </>
  );
};

export default EntitiesMenu;
