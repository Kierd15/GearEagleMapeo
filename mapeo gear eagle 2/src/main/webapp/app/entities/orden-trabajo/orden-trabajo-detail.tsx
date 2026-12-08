import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './orden-trabajo.reducer';

export const OrdenTrabajoDetail = () => {
  const canEdit = useCanEdit('orden-trabajo');
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const ordenTrabajoEntity = useAppSelector(state => state.ordenTrabajo.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="ordenTrabajoDetailsHeading">Orden Trabajo</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{ordenTrabajoEntity.id}</dd>
          <dt>
            <span id="fecha">Fecha</span>
          </dt>
          <dd>{ordenTrabajoEntity.fecha ? <TextFormat value={ordenTrabajoEntity.fecha} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{ordenTrabajoEntity.estado}</dd>
          <dt>Cliente</dt>
          <dd>{ordenTrabajoEntity.cliente ? ordenTrabajoEntity.cliente.nombre : ''}</dd>
          <dt>Moto</dt>
          <dd>{ordenTrabajoEntity.moto ? ordenTrabajoEntity.moto.placa : ''}</dd>
          <dt>Mecanico</dt>
          <dd>
            {ordenTrabajoEntity.mecanicos
              ? ordenTrabajoEntity.mecanicos.map((val, i) => (
                  <span key={val.id}>
                    <a>{val.id}</a>
                    {ordenTrabajoEntity.mecanicos && i === ordenTrabajoEntity.mecanicos.length - 1 ? '' : ', '}
                  </span>
                ))
              : null}
          </dd>
        </dl>
        <Button as={Link as any} to="/orden-trabajo" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        {canEdit && (
          <Button as={Link as any} to={`/orden-trabajo/${ordenTrabajoEntity.id}/edit`} replace variant="primary">
            <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
          </Button>
        )}
      </Col>
    </Row>
  );
};

export default OrdenTrabajoDetail;
