import { Estado } from 'app/shared/model/enumerations/estado.model';

export interface ITipoDocumento {
  id?: number;
  estado?: keyof typeof Estado;
  nombreDocumento?: string;
  sigla?: string;
}

export const defaultValue: Readonly<ITipoDocumento> = {};
