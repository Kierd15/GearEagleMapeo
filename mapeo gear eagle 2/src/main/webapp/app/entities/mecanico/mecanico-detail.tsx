import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './mecanico.reducer';

export const MecanicoDetail = () => {
  const canEdit = useCanEdit('mecanico');
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const mecanicoEntity = useAppSelector(state => state.mecanico.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="mecanicoDetailsHeading">Mecanico</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{mecanicoEntity.id}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{mecanicoEntity.estado}</dd>
          <dt>Cuenta</dt>
          <dd>{mecanicoEntity.cuenta ? mecanicoEntity.cuenta.primerNombre : ''}</dd>
          <dt>Servicio</dt>
          <dd>
            {mecanicoEntity.servicios
              ? mecanicoEntity.servicios.map((val, i) => (
                  <span key={val.id}>
                    <a>{val.nombreServicio}</a>
                    {mecanicoEntity.servicios && i === mecanicoEntity.servicios.length - 1 ? '' : ', '}
                  </span>
                ))
              : null}
          </dd>
          <dt>Orden Trabajo</dt>
          <dd>
            {mecanicoEntity.ordenTrabajos
              ? mecanicoEntity.ordenTrabajos.map((val, i) => (
                  <span key={val.id}>
                    <a>{val.id}</a>
                    {mecanicoEntity.ordenTrabajos && i === mecanicoEntity.ordenTrabajos.length - 1 ? '' : ', '}
                  </span>
                ))
              : null}
          </dd>
        </dl>
        <Button as={Link as any} to="/mecanico" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        {canEdit && (
          <Button as={Link as any} to={`/mecanico/${mecanicoEntity.id}/edit`} replace variant="primary">
            <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
          </Button>
        )}
      </Col>
    </Row>
  );
};

export default MecanicoDetail;
