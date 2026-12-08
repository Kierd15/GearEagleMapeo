import { useAppSelector } from 'app/config/store';
import { hasAnyAuthority } from 'app/shared/auth/private-route';
import { Authority as A } from 'app/shared/jhipster/constants';

const TODOS = [A.ADMIN, A.ALMACENISTA, A.MECANICO, A.CLIENTE];
const SOLO_ADMIN = [A.ADMIN];
const STAFF = [A.ADMIN, A.ALMACENISTA, A.MECANICO];

// IMPORTANTE: debe coincidir con los @PreAuthorize de cada *Resource.java del backend.
export const ACCESS = {
  'tipo-documento': { view: TODOS, edit: SOLO_ADMIN },
  cuenta: { view: STAFF, edit: [A.ADMIN, A.ALMACENISTA] },
  cliente: { view: STAFF, edit: [A.ADMIN, A.ALMACENISTA] },
  moto: { view: STAFF, edit: [A.ADMIN, A.ALMACENISTA] },
  'cliente-moto': { view: STAFF, edit: [A.ADMIN, A.ALMACENISTA] },
  mecanico: { view: [A.ADMIN, A.ALMACENISTA], edit: SOLO_ADMIN },
  servicio: { view: TODOS, edit: SOLO_ADMIN },
  producto: { view: STAFF, edit: [A.ADMIN, A.ALMACENISTA] },
  'orden-trabajo': { view: STAFF, edit: [A.ADMIN, A.MECANICO] },
  'orden-trabajo-servicio': { view: STAFF, edit: [A.ADMIN, A.MECANICO] },
  'orden-trabajo-producto': { view: STAFF, edit: [A.ADMIN, A.MECANICO] },
  factura: { view: [A.ADMIN, A.ALMACENISTA], edit: [A.ADMIN, A.ALMACENISTA] },
};

export const REMOVE = SOLO_ADMIN;   // antes: const REMOVE = SOLO_ADMIN;

export type EntityKey = keyof typeof ACCESS;

export const useCanView = (entity: EntityKey) =>
  useAppSelector(state => hasAnyAuthority(state.authentication.account.authorities, ACCESS[entity].view));

export const useCanEdit = (entity: EntityKey) =>
  useAppSelector(state => hasAnyAuthority(state.authentication.account.authorities, ACCESS[entity].edit));

export const useCanDelete = () =>
  useAppSelector(state => hasAnyAuthority(state.authentication.account.authorities, REMOVE));
