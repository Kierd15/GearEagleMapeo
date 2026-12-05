import React from 'react';
import { NavDropdown } from 'react-bootstrap';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppSelector } from 'app/config/store';
import { hasAnyAuthority } from 'app/shared/auth/private-route';
import { Authority } from 'app/shared/jhipster/constants';
import MenuItem from 'app/shared/layout/menus/menu-item';

export const RoleMenu = () => {
  const account = useAppSelector(state => state.authentication.account);
  const authorities = account?.authorities ?? [];

  const isAdmin = hasAnyAuthority(authorities, [Authority.ADMIN]);
  const isAlmacenista = hasAnyAuthority(authorities, [Authority.ALMACENISTA]);
  const isMecanico = hasAnyAuthority(authorities, [Authority.MECANICO]);

  // Si no tiene ninguno de estos 3 roles (por ejemplo, es ROLE_CLIENTE), no muestra el menú
  if (!isAdmin && !isAlmacenista && !isMecanico) {
    return null;
  }

  // Nombre visible del rol en la barra superior
  const getRoleLabel = () => {
    if (isAdmin) return 'Administrador';
    if (isAlmacenista) return 'Almacenista';
    if (isMecanico) return 'Mecánico';
    return '';
  };

  return (
    <NavDropdown
      title={
        <span>
          <FontAwesomeIcon icon="user-shield" className="me-1" />
          <span>{getRoleLabel()}</span>
        </span>
      }
      id="role-menu"
      data-cy="roleMenu"
    >
      {/* Opciones rápidas según el rol */}
      {isAdmin && (
        <>
          <MenuItem icon="users-cog" to="/admin/user-management">
            Gestión de Usuarios y Roles
          </MenuItem>
          <MenuItem icon="wrench" to="/mecanico">
            Mecánicos
          </MenuItem>
          <MenuItem icon="file-invoice-dollar" to="/factura">
            Facturación
          </MenuItem>
        </>
      )}

      {isAlmacenista && (
        <>
          <MenuItem icon="boxes" to="/producto">
            Inventario de Repuestos
          </MenuItem>
          <MenuItem icon="clipboard-list" to="/orden-trabajo-producto">
            Repuestos en Órdenes
          </MenuItem>
        </>
      )}

      {isMecanico && (
        <>
          <MenuItem icon="clipboard-check" to="/orden-trabajo">
            Mis Órdenes de Trabajo
          </MenuItem>
          <MenuItem icon="motorcycle" to="/moto">
            Motocicletas
          </MenuItem>
          <MenuItem icon="tools" to="/orden-trabajo-servicio">
            Servicios Realizados
          </MenuItem>
        </>
      )}
    </NavDropdown>
  );
};

export default RoleMenu;
