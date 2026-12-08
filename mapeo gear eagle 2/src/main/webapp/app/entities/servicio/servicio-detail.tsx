import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './servicio.reducer';

export const ServicioDetail = () => {
  const canEdit = useCanEdit('servicio');
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const servicioEntity = useAppSelector(state => state.servicio.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="servicioDetailsHeading">Servicio</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{servicioEntity.id}</dd>
          <dt>
            <span id="nombreServicio">Nombre Servicio</span>
          </dt>
          <dd>{servicioEntity.nombreServicio}</dd>
          <dt>
            <span id="descripcion">Descripcion</span>
          </dt>
          <dd>{servicioEntity.descripcion}</dd>
          <dt>
            <span id="precioBase">Precio Base</span>
          </dt>
          <dd>{servicioEntity.precioBase}</dd>
          <dt>
            <span id="duracionEstimado">Duracion Estimado</span>
          </dt>
          <dd>{servicioEntity.duracionEstimado}</dd>
          <dt>Mecanico</dt>
          <dd>
            {servicioEntity.mecanicos
              ? servicioEntity.mecanicos.map((val, i) => (
                  <span key={val.id}>
                    <a>{val.id}</a>
                    {servicioEntity.mecanicos && i === servicioEntity.mecanicos.length - 1 ? '' : ', '}
                  </span>
                ))
              : null}
          </dd>
        </dl>
        <Button as={Link as any} to="/servicio" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        {canEdit && (
          <Button as={Link as any} to={`/servicio/${servicioEntity.id}/edit`} replace variant="primary">
            <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
          </Button>
        )}
      </Col>
    </Row>
  );
};

export default ServicioDetail;
