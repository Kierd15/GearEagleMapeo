import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import OrdenTrabajoProducto from './orden-trabajo-producto';
import OrdenTrabajoProductoDeleteDialog from './orden-trabajo-producto-delete-dialog';
import OrdenTrabajoProductoDetail from './orden-trabajo-producto-detail';
import OrdenTrabajoProductoUpdate from './orden-trabajo-producto-update';

const OrdenTrabajoProductoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<OrdenTrabajoProducto />} />
    <Route path="new" element={<OrdenTrabajoProductoUpdate />} />
    <Route path=":id">
      <Route index element={<OrdenTrabajoProductoDetail />} />
      <Route path="edit" element={<OrdenTrabajoProductoUpdate />} />
      <Route path="delete" element={<OrdenTrabajoProductoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default OrdenTrabajoProductoRoutes;
