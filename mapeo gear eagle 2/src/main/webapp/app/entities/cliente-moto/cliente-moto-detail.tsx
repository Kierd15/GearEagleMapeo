import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './cliente-moto.reducer';

export const ClienteMotoDetail = () => {
  const canEdit = useCanEdit('cliente-moto');
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const clienteMotoEntity = useAppSelector(state => state.clienteMoto.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="clienteMotoDetailsHeading">Cliente Moto</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{clienteMotoEntity.id}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{clienteMotoEntity.estado}</dd>
          <dt>Cliente</dt>
          <dd>{clienteMotoEntity.cliente ? clienteMotoEntity.cliente.nombre : ''}</dd>
          <dt>Moto</dt>
          <dd>{clienteMotoEntity.moto ? clienteMotoEntity.moto.placa : ''}</dd>
        </dl>
        <Button as={Link as any} to="/cliente-moto" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        {canEdit && (
          <Button as={Link as any} to={`/cliente-moto/${clienteMotoEntity.id}/edit`} replace variant="primary">
            <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
          </Button>
        )}
      </Col>
    </Row>
  );
};

export default ClienteMotoDetail;
