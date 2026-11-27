import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import OrdenTrabajo from './orden-trabajo';
import OrdenTrabajoDeleteDialog from './orden-trabajo-delete-dialog';
import OrdenTrabajoDetail from './orden-trabajo-detail';
import OrdenTrabajoUpdate from './orden-trabajo-update';

const OrdenTrabajoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<OrdenTrabajo />} />
    <Route path="new" element={<OrdenTrabajoUpdate />} />
    <Route path=":id">
      <Route index element={<OrdenTrabajoDetail />} />
      <Route path="edit" element={<OrdenTrabajoUpdate />} />
      <Route path="delete" element={<OrdenTrabajoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default OrdenTrabajoRoutes;
