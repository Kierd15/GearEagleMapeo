import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import ClienteMoto from './cliente-moto';
import ClienteMotoDeleteDialog from './cliente-moto-delete-dialog';
import ClienteMotoDetail from './cliente-moto-detail';
import ClienteMotoUpdate from './cliente-moto-update';

const ClienteMotoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<ClienteMoto />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['cliente-moto'].edit}>
          <ClienteMotoUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<ClienteMotoDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['cliente-moto'].edit}>
            <ClienteMotoUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <ClienteMotoDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ClienteMotoRoutes;
