import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getOrdenTrabajos } from 'app/entities/orden-trabajo/orden-trabajo.reducer';
import { getEntities as getServicios } from 'app/entities/servicio/servicio.reducer';

import { createEntity, getEntity, reset, updateEntity } from './orden-trabajo-servicio.reducer';

export const OrdenTrabajoServicioUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const ordenTrabajos = useAppSelector(state => state.ordenTrabajo.entities);
  const servicios = useAppSelector(state => state.servicio.entities);
  const ordenTrabajoServicioEntity = useAppSelector(state => state.ordenTrabajoServicio.entity);
  const loading = useAppSelector(state => state.ordenTrabajoServicio.loading);
  const updating = useAppSelector(state => state.ordenTrabajoServicio.updating);
  const updateSuccess = useAppSelector(state => state.ordenTrabajoServicio.updateSuccess);

  const handleClose = () => {
    navigate(`/orden-trabajo-servicio${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getOrdenTrabajos({}));
    dispatch(getServicios({}));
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
    if (values.cantidad !== undefined && typeof values.cantidad !== 'number') {
      values.cantidad = Number(values.cantidad);
    }
    if (values.precioUnitario !== undefined && typeof values.precioUnitario !== 'number') {
      values.precioUnitario = Number(values.precioUnitario);
    }

    const entity = {
      ...ordenTrabajoServicioEntity,
      ...values,
      ordenTrabajo: ordenTrabajos.find(it => it.id.toString() === values.ordenTrabajo?.toString()),
      servicio: servicios.find(it => it.id.toString() === values.servicio?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {}
      : {
          ...ordenTrabajoServicioEntity,
          ordenTrabajo: ordenTrabajoServicioEntity?.ordenTrabajo?.id,
          servicio: ordenTrabajoServicioEntity?.servicio?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="geareagleApp.ordenTrabajoServicio.home.createOrEditLabel" data-cy="OrdenTrabajoServicioCreateUpdateHeading">
            Crear o editar Orden Trabajo Servicio
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && (
                <ValidatedField name="id" required readOnly id="orden-trabajo-servicio-id" label="ID" validate={{ required: true }} />
              )}
              <ValidatedField
                label="Cantidad"
                id="orden-trabajo-servicio-cantidad"
                name="cantidad"
                data-cy="cantidad"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Precio Unitario"
                id="orden-trabajo-servicio-precioUnitario"
                name="precioUnitario"
                data-cy="precioUnitario"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                id="orden-trabajo-servicio-ordenTrabajo"
                name="ordenTrabajo"
                data-cy="ordenTrabajo"
                label="Orden Trabajo"
                type="select"
                required
              >
                <option value="" key="0" />
                {ordenTrabajos
                  ? ordenTrabajos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField
                id="orden-trabajo-servicio-servicio"
                name="servicio"
                data-cy="servicio"
                label="Servicio"
                type="select"
                required
              >
                <option value="" key="0" />
                {servicios
                  ? servicios.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombreServicio}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button
                as={Link as any}
                id="cancel-save"
                data-cy="entityCreateCancelButton"
                to="/orden-trabajo-servicio"
                replace
                variant="info"
              >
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

export default OrdenTrabajoServicioUpdate;
