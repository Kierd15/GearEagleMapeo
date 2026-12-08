import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { JhiItemCount, JhiPagination, getPaginationState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useCanDelete, useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overridePaginationStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC, ITEMS_PER_PAGE, SORT } from 'app/shared/util/pagination.constants';

import { getEntities } from './orden-trabajo-servicio.reducer';

export const OrdenTrabajoServicio = () => {
  const canEdit = useCanEdit('orden-trabajo-servicio');
  const canDelete = useCanDelete();
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [paginationState, setPaginationState] = useState(
    overridePaginationStateWithQueryParams(getPaginationState(pageLocation, ITEMS_PER_PAGE, 'id'), pageLocation.search),
  );

  const ordenTrabajoServicioList = useAppSelector(state => state.ordenTrabajoServicio.entities);
  const loading = useAppSelector(state => state.ordenTrabajoServicio.loading);
  const totalItems = useAppSelector(state => state.ordenTrabajoServicio.totalItems);

  const getAllEntities = () => {
    dispatch(
      getEntities({
        page: paginationState.activePage - 1,
        size: paginationState.itemsPerPage,
        sort: `${paginationState.sort},${paginationState.order}`,
      }),
    );
  };

  const sortEntities = () => {
    getAllEntities();
    const endURL = `?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`;
    if (pageLocation.search !== endURL) {
      navigate(`${pageLocation.pathname}${endURL}`);
    }
  };

  useEffect(() => {
    sortEntities();
  }, [paginationState.activePage, paginationState.order, paginationState.sort]);

  useEffect(() => {
    const params = new URLSearchParams(pageLocation.search);
    const page = params.get('page');
    const sort = params.get(SORT);
    if (page && sort) {
      const sortSplit = sort.split(',');
      setPaginationState({
        ...paginationState,
        activePage: +page,
        sort: sortSplit[0],
        order: sortSplit[1],
      });
    }
  }, [pageLocation.search]);

  const sort = p => () => {
    setPaginationState({
      ...paginationState,
      order: paginationState.order === ASC ? DESC : ASC,
      sort: p,
    });
  };

  const handlePagination = currentPage =>
    setPaginationState({
      ...paginationState,
      activePage: currentPage,
    });

  const handleSyncList = () => {
    sortEntities();
  };

  const getSortIconByFieldName = (fieldName: string) => {
    const sortFieldName = paginationState.sort;
    const { order } = paginationState;
    if (sortFieldName !== fieldName) {
      return faSort;
    }
    return order === ASC ? faSortUp : faSortDown;
  };

  return (
    <div>
      <h2 id="orden-trabajo-servicio-heading" data-cy="OrdenTrabajoServicioHeading">
        Orden Trabajo Servicios
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} /> Refrescar lista
          </Button>
          {canEdit && (
            <Link
              to="/orden-trabajo-servicio/new"
              className="btn btn-primary jh-create-entity"
              id="jh-create-entity"
              data-cy="entityCreateButton"
            >
              <FontAwesomeIcon icon="plus" />
              &nbsp; Crear nuevo Orden Trabajo Servicio
            </Link>
          )}
        </div>
      </h2>
      <div className="table-responsive">
        {ordenTrabajoServicioList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  ID <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('cantidad')}>
                  Cantidad <FontAwesomeIcon icon={getSortIconByFieldName('cantidad')} />
                </th>
                <th className="hand" onClick={sort('precioUnitario')}>
                  Precio Unitario <FontAwesomeIcon icon={getSortIconByFieldName('precioUnitario')} />
                </th>
                <th>
                  Orden Trabajo <FontAwesomeIcon icon="sort" />
                </th>
                <th>
                  Servicio <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {ordenTrabajoServicioList.map(ordenTrabajoServicio => (
                <tr key={`entity-${ordenTrabajoServicio.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/orden-trabajo-servicio/${ordenTrabajoServicio.id}`} variant="link" size="sm">
                      {ordenTrabajoServicio.id}
                    </Button>
                  </td>
                  <td>{ordenTrabajoServicio.cantidad}</td>
                  <td>{ordenTrabajoServicio.precioUnitario}</td>
                  <td>
                    {ordenTrabajoServicio.ordenTrabajo ? (
                      <Link to={`/orden-trabajo/${ordenTrabajoServicio.ordenTrabajo.id}`}>{ordenTrabajoServicio.ordenTrabajo.id}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td>
                    {ordenTrabajoServicio.servicio ? (
                      <Link to={`/servicio/${ordenTrabajoServicio.servicio.id}`}>{ordenTrabajoServicio.servicio.nombreServicio}</Link>
                    ) : (
                      ''
                    )}
                  </td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button
                        as={Link as any}
                        to={`/orden-trabajo-servicio/${ordenTrabajoServicio.id}`}
                        variant="info"
                        size="sm"
                        data-cy="entityDetailsButton"
                      >
                        <FontAwesomeIcon icon="eye" /> <span className="d-none d-md-inline">Vista</span>
                      </Button>
                      {canEdit && (
                        <Button
                          as={Link as any}
                          to={`/orden-trabajo-servicio/${ordenTrabajoServicio.id}/edit?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`}
                          variant="primary"
                          size="sm"
                          data-cy="entityEditButton"
                        >
                          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
                        </Button>
                      )}
                      {canDelete && (
                        <Button
                          onClick={() =>
                            (globalThis.location.href = `/orden-trabajo-servicio/${ordenTrabajoServicio.id}/delete?page=${paginationState.activePage}&sort=${paginationState.sort},${paginationState.order}`)
                          }
                          variant="danger"
                          size="sm"
                          data-cy="entityDeleteButton"
                        >
                          <FontAwesomeIcon icon="trash" /> <span className="d-none d-md-inline">Eliminar</span>
                        </Button>
                      )}
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </Table>
        ) : (
          !loading && <div className="alert alert-warning">Ningún Orden Trabajo Servicios encontrado</div>
        )}
      </div>
      {totalItems ? (
        <div className={ordenTrabajoServicioList && ordenTrabajoServicioList.length > 0 ? '' : 'd-none'}>
          <div className="justify-content-center d-flex">
            <JhiItemCount page={paginationState.activePage} total={totalItems} itemsPerPage={paginationState.itemsPerPage} />
          </div>
          <div className="justify-content-center d-flex">
            <JhiPagination
              activePage={paginationState.activePage}
              onSelect={handlePagination}
              maxButtons={5}
              itemsPerPage={paginationState.itemsPerPage}
              totalItems={totalItems}
            />
          </div>
        </div>
      ) : (
        ''
      )}
    </div>
  );
};

export default OrdenTrabajoServicio;
