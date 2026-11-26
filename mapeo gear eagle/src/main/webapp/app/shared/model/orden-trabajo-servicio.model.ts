import { IOrdenTrabajo } from 'app/shared/model/orden-trabajo.model';
import { IServicio } from 'app/shared/model/servicio.model';

export interface IOrdenTrabajoServicio {
  id?: number;
  cantidad?: number;
  precioUnitario?: number;
  ordenTrabajo?: IOrdenTrabajo;
  servicio?: IServicio;
}

export const defaultValue: Readonly<IOrdenTrabajoServicio> = {};
