import cliente from 'app/entities/cliente/cliente.reducer';
import clienteMoto from 'app/entities/cliente-moto/cliente-moto.reducer';
import cuenta from 'app/entities/cuenta/cuenta.reducer';
import factura from 'app/entities/factura/factura.reducer';
import mecanico from 'app/entities/mecanico/mecanico.reducer';
import moto from 'app/entities/moto/moto.reducer';
import ordenTrabajo from 'app/entities/orden-trabajo/orden-trabajo.reducer';
import ordenTrabajoProducto from 'app/entities/orden-trabajo-producto/orden-trabajo-producto.reducer';
import ordenTrabajoServicio from 'app/entities/orden-trabajo-servicio/orden-trabajo-servicio.reducer';
import producto from 'app/entities/producto/producto.reducer';
import servicio from 'app/entities/servicio/servicio.reducer';
import tipoDocumento from 'app/entities/tipo-documento/tipo-documento.reducer';
/* jhipster-needle-add-reducer-import - JHipster will add reducer here */

const entitiesReducers = {
  tipoDocumento,
  cuenta,
  cliente,
  moto,
  clienteMoto,
  mecanico,
  servicio,
  producto,
  ordenTrabajo,
  ordenTrabajoServicio,
  ordenTrabajoProducto,
  factura,
  // jhipster-needle-add-reducer-combine - JHipster will add reducer here
};

export default entitiesReducers;
