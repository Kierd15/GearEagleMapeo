import { ICliente } from 'app/shared/model/cliente.model';
import { Estado } from 'app/shared/model/enumerations/estado.model';
import { IMoto } from 'app/shared/model/moto.model';

export interface IClienteMoto {
  id?: number;
  estado?: keyof typeof Estado;
  cliente?: ICliente;
  moto?: IMoto;
}

export const defaultValue: Readonly<IClienteMoto> = {};
