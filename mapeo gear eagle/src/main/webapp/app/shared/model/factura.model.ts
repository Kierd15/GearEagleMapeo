import dayjs from 'dayjs';

import { IOrdenTrabajo } from 'app/shared/model/orden-trabajo.model';

export interface IFactura {
  id?: number;
  numeroFactura?: string;
  fechaEmision?: dayjs.Dayjs;
  subtotal?: number;
  iva?: number;
  total?: number;
  ordenTrabajo?: IOrdenTrabajo;
}

export const defaultValue: Readonly<IFactura> = {};
