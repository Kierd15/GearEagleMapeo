import dayjs from 'dayjs';

import { ICliente } from 'app/shared/model/cliente.model';
import { EstadoOrden } from 'app/shared/model/enumerations/estado-orden.model';
import { IMecanico } from 'app/shared/model/mecanico.model';
import { IMoto } from 'app/shared/model/moto.model';

export interface IOrdenTrabajo {
  id?: number;
  fecha?: dayjs.Dayjs;
  estado?: keyof typeof EstadoOrden;
  cliente?: ICliente;
  moto?: IMoto;
  mecanicos?: IMecanico[] | null;
}

export const defaultValue: Readonly<IOrdenTrabajo> = {};
