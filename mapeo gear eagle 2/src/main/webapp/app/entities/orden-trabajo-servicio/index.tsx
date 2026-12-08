import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import OrdenTrabajoServicio from './orden-trabajo-servicio';
import OrdenTrabajoServicioDeleteDialog from './orden-trabajo-servicio-delete-dialog';
import OrdenTrabajoServicioDetail from './orden-trabajo-servicio-detail';
import OrdenTrabajoServicioUpdate from './orden-trabajo-servicio-update';

const OrdenTrabajoServicioRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<OrdenTrabajoServicio />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['orden-trabajo-servicio'].edit}>
          <OrdenTrabajoServicioUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<OrdenTrabajoServicioDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['orden-trabajo-servicio'].edit}>
            <OrdenTrabajoServicioUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <OrdenTrabajoServicioDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default OrdenTrabajoServicioRoutes;
