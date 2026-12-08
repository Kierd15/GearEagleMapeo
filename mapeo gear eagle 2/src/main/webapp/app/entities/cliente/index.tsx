import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Cliente from './cliente';
import ClienteDeleteDialog from './cliente-delete-dialog';
import ClienteDetail from './cliente-detail';
import ClienteUpdate from './cliente-update';

const ClienteRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Cliente />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['cliente'].edit}>
          <ClienteUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<ClienteDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['cliente'].edit}>
            <ClienteUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <ClienteDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ClienteRoutes;
