import { IOrdenTrabajo } from 'app/shared/model/orden-trabajo.model';
import { IProducto } from 'app/shared/model/producto.model';

export interface IOrdenTrabajoProducto {
  id?: number;
  cantidad?: number;
  precioUnitario?: number;
  ordenTrabajo?: IOrdenTrabajo;
  producto?: IProducto;
}

export const defaultValue: Readonly<IOrdenTrabajoProducto> = {};
