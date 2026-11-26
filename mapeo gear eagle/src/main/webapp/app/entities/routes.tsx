import React from 'react';
import { Route } from 'react-router';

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

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="/tipo-documento/*" element={<TipoDocumento />} />
        <Route path="/cuenta/*" element={<Cuenta />} />
        <Route path="/cliente/*" element={<Cliente />} />
        <Route path="/moto/*" element={<Moto />} />
        <Route path="/cliente-moto/*" element={<ClienteMoto />} />
        <Route path="/mecanico/*" element={<Mecanico />} />
        <Route path="/servicio/*" element={<Servicio />} />
        <Route path="/producto/*" element={<Producto />} />
        <Route path="/orden-trabajo/*" element={<OrdenTrabajo />} />
        <Route path="/orden-trabajo-servicio/*" element={<OrdenTrabajoServicio />} />
        <Route path="/orden-trabajo-producto/*" element={<OrdenTrabajoProducto />} />
        <Route path="/factura/*" element={<Factura />} />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
        <Route path="*" element={<PageNotFound />} />
      </ErrorBoundaryRoutes>
    </div>
  );
};
