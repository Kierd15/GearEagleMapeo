import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './orden-trabajo-servicio.reducer';

export const OrdenTrabajoServicioDetail = () => {
  const canEdit = useCanEdit('orden-trabajo-servicio');
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const ordenTrabajoServicioEntity = useAppSelector(state => state.ordenTrabajoServicio.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="ordenTrabajoServicioDetailsHeading">Orden Trabajo Servicio</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{ordenTrabajoServicioEntity.id}</dd>
          <dt>
            <span id="cantidad">Cantidad</span>
          </dt>
          <dd>{ordenTrabajoServicioEntity.cantidad}</dd>
          <dt>
            <span id="precioUnitario">Precio Unitario</span>
          </dt>
          <dd>{ordenTrabajoServicioEntity.precioUnitario}</dd>
          <dt>Orden Trabajo</dt>
          <dd>{ordenTrabajoServicioEntity.ordenTrabajo ? ordenTrabajoServicioEntity.ordenTrabajo.id : ''}</dd>
          <dt>Servicio</dt>
          <dd>{ordenTrabajoServicioEntity.servicio ? ordenTrabajoServicioEntity.servicio.nombreServicio : ''}</dd>
        </dl>
        <Button as={Link as any} to="/orden-trabajo-servicio" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        {canEdit && (
          <Button as={Link as any} to={`/orden-trabajo-servicio/${ordenTrabajoServicioEntity.id}/edit`} replace variant="primary">
            <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
          </Button>
        )}
      </Col>
    </Row>
  );
};

export default OrdenTrabajoServicioDetail;
