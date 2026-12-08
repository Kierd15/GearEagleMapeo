import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Mecanico from './mecanico';
import MecanicoDeleteDialog from './mecanico-delete-dialog';
import MecanicoDetail from './mecanico-detail';
import MecanicoUpdate from './mecanico-update';

const MecanicoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Mecanico />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['mecanico'].edit}>
          <MecanicoUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<MecanicoDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['mecanico'].edit}>
            <MecanicoUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <MecanicoDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default MecanicoRoutes;
