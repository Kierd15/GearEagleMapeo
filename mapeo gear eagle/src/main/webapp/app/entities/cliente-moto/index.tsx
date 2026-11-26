import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import ClienteMoto from './cliente-moto';
import ClienteMotoDeleteDialog from './cliente-moto-delete-dialog';
import ClienteMotoDetail from './cliente-moto-detail';
import ClienteMotoUpdate from './cliente-moto-update';

const ClienteMotoRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<ClienteMoto />} />
    <Route path="new" element={<ClienteMotoUpdate />} />
    <Route path=":id">
      <Route index element={<ClienteMotoDetail />} />
      <Route path="edit" element={<ClienteMotoUpdate />} />
      <Route path="delete" element={<ClienteMotoDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default ClienteMotoRoutes;
