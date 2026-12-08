import React from 'react';
import { Route } from 'react-router';

import { ACCESS, REMOVE } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Producto from './producto';
import ProductoDeleteDialog from './producto-delete-dialog';
import ProductoDetail from './producto-detail';
import ProductoUpdate from './producto-update';

const ProductoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Producto />} />
    <Route
      path="new"
      element={
        <PrivateRoute hasAnyAuthorities={ACCESS['producto'].edit}>
          <ProductoUpdate />
        </PrivateRoute>
      }
    />
    <Route path=":id">
      <Route index element={<ProductoDetail />} />
      <Route
        path="edit"
        element={
          <PrivateRoute hasAnyAuthorities={ACCESS['producto'].edit}>
            <ProductoUpdate />
          </PrivateRoute>
        }
      />
      <Route
        path="delete"
        element={
          <PrivateRoute hasAnyAuthorities={REMOVE}>
            <ProductoDeleteDialog />
          </PrivateRoute>
        }
      />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ProductoRoutes;
