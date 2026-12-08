import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Cuenta from './cuenta';
import CuentaDeleteDialog from './cuenta-delete-dialog';
import CuentaDetail from './cuenta-detail';
import CuentaUpdate from './cuenta-update';

const CuentaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Cuenta />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['cuenta'].edit}>
          <CuentaUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<CuentaDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['cuenta'].edit}>
            <CuentaUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <CuentaDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default CuentaRoutes;
