import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import OrdenTrabajo from './orden-trabajo';
import OrdenTrabajoDeleteDialog from './orden-trabajo-delete-dialog';
import OrdenTrabajoDetail from './orden-trabajo-detail';
import OrdenTrabajoUpdate from './orden-trabajo-update';

const OrdenTrabajoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<OrdenTrabajo />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['orden-trabajo'].edit}>
          <OrdenTrabajoUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<OrdenTrabajoDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['orden-trabajo'].edit}>
            <OrdenTrabajoUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <OrdenTrabajoDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default OrdenTrabajoRoutes;
