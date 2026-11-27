import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getClientes } from 'app/entities/cliente/cliente.reducer';
import { getEntities as getMecanicos } from 'app/entities/mecanico/mecanico.reducer';
import { getEntities as getMotos } from 'app/entities/moto/moto.reducer';
import { EstadoOrden } from 'app/shared/model/enumerations/estado-orden.model';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';
import { mapIdList } from 'app/shared/util/entity-utils';

import { createEntity, getEntity, reset, updateEntity } from './orden-trabajo.reducer';

export const OrdenTrabajoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const clientes = useAppSelector(state => state.cliente.entities);
  const motos = useAppSelector(state => state.moto.entities);
  const mecanicos = useAppSelector(state => state.mecanico.entities);
  const ordenTrabajoEntity = useAppSelector(state => state.ordenTrabajo.entity);
  const loading = useAppSelector(state => state.ordenTrabajo.loading);
  const updating = useAppSelector(state => state.ordenTrabajo.updating);
  const updateSuccess = useAppSelector(state => state.ordenTrabajo.updateSuccess);
  const estadoOrdenValues = Object.keys(EstadoOrden);

  const handleClose = () => {
    navigate(`/orden-trabajo${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getClientes({}));
    dispatch(getMotos({}));
    dispatch(getMecanicos({}));
  }, []);

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const saveEntity = values => {
    if (values.id !== undefined && typeof values.id !== 'number') {
      values.id = Number(values.id);
    }
    values.fecha = convertDateTimeToServer(values.fecha);

    const entity = {
      ...ordenTrabajoEntity,
      ...values,
      cliente: clientes.find(it => it.id.toString() === values.cliente?.toString()),
      moto: motos.find(it => it.id.toString() === values.moto?.toString()),
      mecanicos: mapIdList(values.mecanicos),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {
          fecha: displayDefaultDateTime(),
        }
      : {
          estado: 'PENDIENTE',
          ...ordenTrabajoEntity,
          fecha: convertDateTimeFromServer(ordenTrabajoEntity.fecha),
          cliente: ordenTrabajoEntity?.cliente?.id,
          moto: ordenTrabajoEntity?.moto?.id,
          mecanicos: ordenTrabajoEntity?.mecanicos?.map(e => e.id.toString()),
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="geareagleApp.ordenTrabajo.home.createOrEditLabel" data-cy="OrdenTrabajoCreateUpdateHeading">
            Crear o editar Orden Trabajo
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="orden-trabajo-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Fecha"
                id="orden-trabajo-fecha"
                name="fecha"
                data-cy="fecha"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                }}
              />
              <ValidatedField label="Estado" id="orden-trabajo-estado" name="estado" data-cy="estado" type="select">
                {estadoOrdenValues.map(estadoOrden => (
                  <option value={estadoOrden} key={estadoOrden}>
                    {estadoOrden}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField id="orden-trabajo-cliente" name="cliente" data-cy="cliente" label="Cliente" type="select" required>
                <option value="" key="0" />
                {clientes
                  ? clientes.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField id="orden-trabajo-moto" name="moto" data-cy="moto" label="Moto" type="select" required>
                <option value="" key="0" />
                {motos
                  ? motos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.placa}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField label="Mecanico" id="orden-trabajo-mecanico" data-cy="mecanico" type="select" multiple name="mecanicos">
                <option value="" key="0" />
                {mecanicos
                  ? mecanicos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/orden-trabajo" replace variant="info">
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">Volver</span>
              </Button>
              &nbsp;
              <Button variant="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp; Guardar
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default OrdenTrabajoUpdate;
