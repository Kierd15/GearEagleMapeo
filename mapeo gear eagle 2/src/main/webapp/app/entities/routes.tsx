import React from 'react';
import { Route } from 'react-router';

import { ACCESS, EntityKey } from 'app/config/permissions';
import PrivateRoute from 'app/shared/auth/private-route';
import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';
import PageNotFound from 'app/shared/error/page-not-found';

import Cliente from './cliente';
import ClienteMoto from './cliente-moto';
import Cuenta from './cuenta';
import Factura from './factura';
import Mecanico from './mecanico';
import Moto from './moto';
import OrdenTrabajo from './orden-trabajo';
import OrdenTrabajoProducto from './orden-trabajo-producto';
import OrdenTrabajoServicio from './orden-trabajo-servicio';
import Producto from './producto';
import Servicio from './servicio';
import TipoDocumento from './tipo-documento';
/* jhipster-needle-add-route-import - JHipster will add routes here */

const Guard = ({ entity, children }: { entity: EntityKey; children: React.ReactNode }) => (
  <PrivateRoute hasAnyAuthorities={ACCESS[entity].view}>{children}</PrivateRoute>
);

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="/tipo-documento/*" element={<Guard entity="tipo-documento"><TipoDocumento /></Guard>} />
        <Route
          path="/cuenta/*"
          element={
            <Guard entity="cuenta">
              <Cuenta />
            </Guard>
          }
        />
        <Route
          path="/cliente/*"
          element={
            <Guard entity="cliente">
              <Cliente />
            </Guard>
          }
        />
        <Route
          path="/moto/*"
          element={
            <Guard entity="moto">
              <Moto />
            </Guard>
          }
        />
        <Route
          path="/cliente-moto/*"
          element={
            <Guard entity="cliente-moto">
              <ClienteMoto />
            </Guard>
          }
        />
        <Route
          path="/mecanico/*"
          element={
            <Guard entity="mecanico">
              <Mecanico />
            </Guard>
          }
        />
        <Route
          path="/servicio/*"
          element={
            <Guard entity="servicio">
              <Servicio />
            </Guard>
          }
        />
        <Route
          path="/producto/*"
          element={
            <Guard entity="producto">
              <Producto />
            </Guard>
          }
        />
        <Route
          path="/orden-trabajo/*"
          element={
            <Guard entity="orden-trabajo">
              <OrdenTrabajo />
            </Guard>
          }
        />
        <Route
          path="/orden-trabajo-servicio/*"
          element={
            <Guard entity="orden-trabajo-servicio">
              <OrdenTrabajoServicio />
            </Guard>
          }
        />
        <Route
          path="/orden-trabajo-producto/*"
          element={
            <Guard entity="orden-trabajo-producto">
              <OrdenTrabajoProducto />
            </Guard>
          }
        />
        <Route
          path="/factura/*"
          element={
            <Guard entity="factura">
              <Factura />
            </Guard>
          }
        />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
        <Route path="*" element={<PageNotFound />} />
      </ErrorBoundaryRoutes>
    </div>
  );
};
