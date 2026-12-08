import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './orden-trabajo-producto.reducer';

export const OrdenTrabajoProductoDetail = () => {
  const canEdit = useCanEdit('orden-trabajo-producto');
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const ordenTrabajoProductoEntity = useAppSelector(state => state.ordenTrabajoProducto.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="ordenTrabajoProductoDetailsHeading">Orden Trabajo Producto</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{ordenTrabajoProductoEntity.id}</dd>
          <dt>
            <span id="cantidad">Cantidad</span>
          </dt>
          <dd>{ordenTrabajoProductoEntity.cantidad}</dd>
          <dt>
            <span id="precioUnitario">Precio Unitario</span>
          </dt>
          <dd>{ordenTrabajoProductoEntity.precioUnitario}</dd>
          <dt>Orden Trabajo</dt>
          <dd>{ordenTrabajoProductoEntity.ordenTrabajo ? ordenTrabajoProductoEntity.ordenTrabajo.id : ''}</dd>
          <dt>Producto</dt>
          <dd>{ordenTrabajoProductoEntity.producto ? ordenTrabajoProductoEntity.producto.nombreProducto : ''}</dd>
        </dl>
        <Button as={Link as any} to="/orden-trabajo-producto" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        {canEdit && (
          <Button as={Link as any} to={`/orden-trabajo-producto/${ordenTrabajoProductoEntity.id}/edit`} replace variant="primary">
            <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
          </Button>
        )}
      </Col>
    </Row>
  );
};

export default OrdenTrabajoProductoDetail;
