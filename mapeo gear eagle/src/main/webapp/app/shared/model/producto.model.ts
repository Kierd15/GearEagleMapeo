export interface IProducto {
  id?: number;
  nombreProducto?: string;
  precio?: number;
  stock?: number;
}

export const defaultValue: Readonly<IProducto> = {};
