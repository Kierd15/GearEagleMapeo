import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './moto.reducer';

export const MotoDetail = () => {
  const canEdit = useCanEdit('moto');
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const motoEntity = useAppSelector(state => state.moto.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="motoDetailsHeading">Moto</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{motoEntity.id}</dd>
          <dt>
            <span id="placa">Placa</span>
          </dt>
          <dd>{motoEntity.placa}</dd>
          <dt>
            <span id="marca">Marca</span>
          </dt>
          <dd>{motoEntity.marca}</dd>
          <dt>
            <span id="modelo">Modelo</span>
          </dt>
          <dd>{motoEntity.modelo}</dd>
        </dl>
        <Button as={Link as any} to="/moto" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        {canEdit && (
          <Button as={Link as any} to={`/moto/${motoEntity.id}/edit`} replace variant="primary">
            <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
          </Button>
        )}
      </Col>
    </Row>
  );
};

export default MotoDetail;
