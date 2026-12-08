import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useCanEdit } from 'app/config/permissions';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './factura.reducer';

export const FacturaDetail = () => {
  const canEdit = useCanEdit('factura');
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const facturaEntity = useAppSelector(state => state.factura.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="facturaDetailsHeading">Factura</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{facturaEntity.id}</dd>
          <dt>
            <span id="numeroFactura">Numero Factura</span>
          </dt>
          <dd>{facturaEntity.numeroFactura}</dd>
          <dt>
            <span id="fechaEmision">Fecha Emision</span>
          </dt>
          <dd>
            {facturaEntity.fechaEmision ? <TextFormat value={facturaEntity.fechaEmision} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="subtotal">Subtotal</span>
          </dt>
          <dd>{facturaEntity.subtotal}</dd>
          <dt>
            <span id="iva">Iva</span>
          </dt>
          <dd>{facturaEntity.iva}</dd>
          <dt>
            <span id="total">Total</span>
          </dt>
          <dd>{facturaEntity.total}</dd>
          <dt>Orden Trabajo</dt>
          <dd>{facturaEntity.ordenTrabajo ? facturaEntity.ordenTrabajo.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/factura" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        {canEdit && (
          <Button as={Link as any} to={`/factura/${facturaEntity.id}/edit`} replace variant="primary">
            <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
          </Button>
        )}
      </Col>
    </Row>
  );
};

export default FacturaDetail;
