import { useAppSelector } from 'app/config/store';
import { hasAnyAuthority } from 'app/shared/auth/private-route';
import { Authority as A } from 'app/shared/jhipster/constants';

const TODOS = [A.ADMIN, A.ALMACENISTA, A.MECANICO, A.CLIENTE];
const SOLO_ADMIN = [A.ADMIN];

// view = quién puede ver la entidad, edit = quién puede crear, editar y borrar
export const ACCESS = {
  'tipo-documento': { view: [A.ADMIN, A.MECANICO], edit: SOLO_ADMIN },
  cuenta: { view: [A.ADMIN, A.MECANICO], edit: SOLO_ADMIN },
  cliente: { view: [A.ADMIN, A.MECANICO, A.CLIENTE], edit: SOLO_ADMIN },
  moto: { view: [A.ADMIN, A.MECANICO, A.CLIENTE], edit: SOLO_ADMIN },
  'cliente-moto': { view: [A.ADMIN, A.MECANICO, A.CLIENTE], edit: SOLO_ADMIN },
  mecanico: { view: [A.ADMIN, A.MECANICO], edit: SOLO_ADMIN },
  servicio: { view: TODOS, edit: SOLO_ADMIN },
  producto: { view: [A.ADMIN, A.ALMACENISTA, A.MECANICO], edit: [A.ADMIN, A.ALMACENISTA] },
  'orden-trabajo': { view: TODOS, edit: [A.ADMIN, A.MECANICO] },
  'orden-trabajo-servicio': { view: TODOS, edit: [A.ADMIN, A.MECANICO] },
  'orden-trabajo-producto': { view: TODOS, edit: [A.ADMIN, A.MECANICO] },
  factura: { view: [A.ADMIN, A.CLIENTE], edit: SOLO_ADMIN },
};

export type EntityKey = keyof typeof ACCESS;

export const useCanView = (entity: EntityKey) =>
  useAppSelector(state => hasAnyAuthority(state.authentication.account.authorities, ACCESS[entity].view));

export const useCanEdit = (entity: EntityKey) =>
  useAppSelector(state => hasAnyAuthority(state.authentication.account.authorities, ACCESS[entity].edit));
