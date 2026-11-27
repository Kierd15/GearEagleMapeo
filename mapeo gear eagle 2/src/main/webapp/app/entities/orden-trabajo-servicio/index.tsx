import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import OrdenTrabajoServicio from './orden-trabajo-servicio';
import OrdenTrabajoServicioDeleteDialog from './orden-trabajo-servicio-delete-dialog';
import OrdenTrabajoServicioDetail from './orden-trabajo-servicio-detail';
import OrdenTrabajoServicioUpdate from './orden-trabajo-servicio-update';

const OrdenTrabajoServicioRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<OrdenTrabajoServicio />} />
    <Route path="new" element={<OrdenTrabajoServicioUpdate />} />
    <Route path=":id">
      <Route index element={<OrdenTrabajoServicioDetail />} />
      <Route path="edit" element={<OrdenTrabajoServicioUpdate />} />
      <Route path="delete" element={<OrdenTrabajoServicioDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default OrdenTrabajoServicioRoutes;
