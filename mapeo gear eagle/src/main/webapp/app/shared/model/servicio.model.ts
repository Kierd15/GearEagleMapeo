import { IMecanico } from 'app/shared/model/mecanico.model';

export interface IServicio {
  id?: number;
  nombreServicio?: string;
  descripcion?: string;
  precioBase?: number;
  duracionEstimado?: number;
  mecanicos?: IMecanico[] | null;
}

export const defaultValue: Readonly<IServicio> = {};
