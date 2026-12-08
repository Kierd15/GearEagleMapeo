import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Servicio from './servicio';
import ServicioDeleteDialog from './servicio-delete-dialog';
import ServicioDetail from './servicio-detail';
import ServicioUpdate from './servicio-update';

const ServicioRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Servicio />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['servicio'].edit}>
          <ServicioUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<ServicioDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['servicio'].edit}>
            <ServicioUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <ServicioDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ServicioRoutes;
