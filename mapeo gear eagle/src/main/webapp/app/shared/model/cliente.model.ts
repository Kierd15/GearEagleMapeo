import { ICuenta } from 'app/shared/model/cuenta.model';
import { Estado } from 'app/shared/model/enumerations/estado.model';

export interface ICliente {
  id?: number;
  nombre?: string;
  estado?: keyof typeof Estado;
  direccion?: string;
  totalPuntos?: number;
  cuenta?: ICuenta;
}

export const defaultValue: Readonly<ICliente> = {};
