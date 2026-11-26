import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Moto from './moto';
import MotoDeleteDialog from './moto-delete-dialog';
import MotoDetail from './moto-detail';
import MotoUpdate from './moto-update';

const MotoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Moto />} />
    <Route path="new" element={<MotoUpdate />} />
    <Route path=":id">
      <Route index element={<MotoDetail />} />
      <Route path="edit" element={<MotoUpdate />} />
      <Route path="delete" element={<MotoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default MotoRoutes;
