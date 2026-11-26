import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getMecanicos } from 'app/entities/mecanico/mecanico.reducer';
import { mapIdList } from 'app/shared/util/entity-utils';

import { createEntity, getEntity, reset, updateEntity } from './servicio.reducer';

export const ServicioUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const mecanicos = useAppSelector(state => state.mecanico.entities);
  const servicioEntity = useAppSelector(state => state.servicio.entity);
  const loading = useAppSelector(state => state.servicio.loading);
  const updating = useAppSelector(state => state.servicio.updating);
  const updateSuccess = useAppSelector(state => state.servicio.updateSuccess);

  const handleClose = () => {
    navigate(`/servicio${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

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
    if (values.precioBase !== undefined && typeof values.precioBase !== 'number') {
      values.precioBase = Number(values.precioBase);
    }
    if (values.duracionEstimado !== undefined && typeof values.duracionEstimado !== 'number') {
      values.duracionEstimado = Number(values.duracionEstimado);
    }

    const entity = {
      ...servicioEntity,
      ...values,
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
      ? {}
      : {
          ...servicioEntity,
          mecanicos: servicioEntity?.mecanicos?.map(e => e.id.toString()),
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="geareagleApp.servicio.home.createOrEditLabel" data-cy="ServicioCreateUpdateHeading">
            Crear o editar Servicio
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="servicio-id" label="ID" validate={{ required: true }} />}
              <ValidatedField
                label="Nombre Servicio"
                id="servicio-nombreServicio"
                name="nombreServicio"
                data-cy="nombreServicio"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 100, message: 'Este campo no puede superar más de 100 caracteres.' },
                }}
              />
              <ValidatedField
                label="Descripcion"
                id="servicio-descripcion"
                name="descripcion"
                data-cy="descripcion"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  maxLength: { value: 255, message: 'Este campo no puede superar más de 255 caracteres.' },
                }}
              />
              <ValidatedField
                label="Precio Base"
                id="servicio-precioBase"
                name="precioBase"
                data-cy="precioBase"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                label="Duracion Estimado"
                id="servicio-duracionEstimado"
                name="duracionEstimado"
                data-cy="duracionEstimado"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField label="Mecanico" id="servicio-mecanico" data-cy="mecanico" type="select" multiple name="mecanicos">
                <option value="" key="0" />
                {mecanicos
                  ? mecanicos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/servicio" replace variant="info">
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

export default ServicioUpdate;
