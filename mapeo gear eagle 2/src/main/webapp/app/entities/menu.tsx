import React from 'react';

import { EntityKey, useCanView } from 'app/config/permissions';
import MenuItem from 'app/shared/layout/menus/menu-item';

const RoleMenuItem = ({ entity, children }: { entity: EntityKey; children: React.ReactNode }) => {
  const canView = useCanView(entity);
  return canView ? (
    <MenuItem icon="asterisk" to={`/${entity}`}>
      {children}
    </MenuItem>
  ) : null;
};

const EntitiesMenu = () => {
  return (
    <>
      <RoleMenuItem entity="tipo-documento">Tipo Documento</RoleMenuItem>
      <RoleMenuItem entity="cuenta">Cuenta</RoleMenuItem>
      <RoleMenuItem entity="cliente">Cliente</RoleMenuItem>
      <RoleMenuItem entity="moto">Moto</RoleMenuItem>
      <RoleMenuItem entity="cliente-moto">Cliente Moto</RoleMenuItem>
      <RoleMenuItem entity="mecanico">Mecanico</RoleMenuItem>
      <RoleMenuItem entity="servicio">Servicio</RoleMenuItem>
      <RoleMenuItem entity="producto">Producto</RoleMenuItem>
      <RoleMenuItem entity="orden-trabajo">Orden Trabajo</RoleMenuItem>
      <RoleMenuItem entity="orden-trabajo-servicio">Orden Trabajo Servicio</RoleMenuItem>
      <RoleMenuItem entity="orden-trabajo-producto">Orden Trabajo Producto</RoleMenuItem>
      <RoleMenuItem entity="factura">Factura</RoleMenuItem>
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </>
  );
};

export default EntitiesMenu;
