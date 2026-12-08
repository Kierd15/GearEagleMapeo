import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './cliente.reducer';

export const ClienteDetail = () => {
  const canEdit = useCanEdit('cliente');
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const clienteEntity = useAppSelector(state => state.cliente.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="clienteDetailsHeading">Cliente</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{clienteEntity.id}</dd>
          <dt>
            <span id="nombre">Nombre</span>
          </dt>
          <dd>{clienteEntity.nombre}</dd>
          <dt>
            <span id="estado">Estado</span>
          </dt>
          <dd>{clienteEntity.estado}</dd>
          <dt>
            <span id="direccion">Direccion</span>
          </dt>
          <dd>{clienteEntity.direccion}</dd>
          <dt>
            <span id="totalPuntos">Total Puntos</span>
          </dt>
          <dd>{clienteEntity.totalPuntos}</dd>
          <dt>Cuenta</dt>
          <dd>{clienteEntity.cuenta ? clienteEntity.cuenta.primerNombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/cliente" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        {canEdit && (
          <Button as={Link as any} to={`/cliente/${clienteEntity.id}/edit`} replace variant="primary">
            <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
          </Button>
        )}
      </Col>
    </Row>
  );
};

export default ClienteDetail;
