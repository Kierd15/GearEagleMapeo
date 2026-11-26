import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Mecanico from './mecanico';
import MecanicoDeleteDialog from './mecanico-delete-dialog';
import MecanicoDetail from './mecanico-detail';
import MecanicoUpdate from './mecanico-update';

const MecanicoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Mecanico />} />
    <Route path="new" element={<MecanicoUpdate />} />
    <Route path=":id">
      <Route index element={<MecanicoDetail />} />
      <Route path="edit" element={<MecanicoUpdate />} />
      <Route path="delete" element={<MecanicoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default MecanicoRoutes;
