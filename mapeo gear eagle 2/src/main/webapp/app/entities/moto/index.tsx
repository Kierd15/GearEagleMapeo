import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Moto from './moto';
import MotoDeleteDialog from './moto-delete-dialog';
import MotoDetail from './moto-detail';
import MotoUpdate from './moto-update';

const MotoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Moto />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['moto'].edit}>
          <MotoUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<MotoDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['moto'].edit}>
            <MotoUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <MotoDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default MotoRoutes;
