import { ICuenta } from 'app/shared/model/cuenta.model';
import { Estado } from 'app/shared/model/enumerations/estado.model';
import { IOrdenTrabajo } from 'app/shared/model/orden-trabajo.model';
import { IServicio } from 'app/shared/model/servicio.model';

export interface IMecanico {
  id?: number;
  estado?: keyof typeof Estado;
  cuenta?: ICuenta;
  servicios?: IServicio[] | null;
  ordenTrabajos?: IOrdenTrabajo[] | null;
}

export const defaultValue: Readonly<IMecanico> = {};
