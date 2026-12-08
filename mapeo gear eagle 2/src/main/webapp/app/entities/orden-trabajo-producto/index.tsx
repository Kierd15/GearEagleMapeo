import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import OrdenTrabajoProducto from './orden-trabajo-producto';
import OrdenTrabajoProductoDeleteDialog from './orden-trabajo-producto-delete-dialog';
import OrdenTrabajoProductoDetail from './orden-trabajo-producto-detail';
import OrdenTrabajoProductoUpdate from './orden-trabajo-producto-update';

const OrdenTrabajoProductoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<OrdenTrabajoProducto />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['orden-trabajo-producto'].edit}>
          <OrdenTrabajoProductoUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<OrdenTrabajoProductoDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['orden-trabajo-producto'].edit}>
            <OrdenTrabajoProductoUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <OrdenTrabajoProductoDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default OrdenTrabajoProductoRoutes;
