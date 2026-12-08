import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Factura from './factura';
import FacturaDeleteDialog from './factura-delete-dialog';
import FacturaDetail from './factura-detail';
import FacturaUpdate from './factura-update';

const FacturaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Factura />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['factura'].edit}>
          <FacturaUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<FacturaDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['factura'].edit}>
            <FacturaUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <FacturaDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default FacturaRoutes;
