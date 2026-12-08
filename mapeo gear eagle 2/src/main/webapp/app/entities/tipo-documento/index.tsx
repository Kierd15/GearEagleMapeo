import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import TipoDocumento from './tipo-documento';
import TipoDocumentoDeleteDialog from './tipo-documento-delete-dialog';
import TipoDocumentoDetail from './tipo-documento-detail';
import TipoDocumentoUpdate from './tipo-documento-update';

const TipoDocumentoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<TipoDocumento />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['tipo-documento'].edit}>
          <TipoDocumentoUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<TipoDocumentoDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['tipo-documento'].edit}>
            <TipoDocumentoUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <TipoDocumentoDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default TipoDocumentoRoutes;
