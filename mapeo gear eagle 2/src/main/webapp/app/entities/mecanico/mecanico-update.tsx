import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getCuentas } from 'app/entities/cuenta/cuenta.reducer';
import { getEntities as getOrdenTrabajos } from 'app/entities/orden-trabajo/orden-trabajo.reducer';
import { getEntities as getServicios } from 'app/entities/servicio/servicio.reducer';
import { Estado } from 'app/shared/model/enumerations/estado.model';
import { mapIdList } from 'app/shared/util/entity-utils';

import { createEntity, getEntity, reset, updateEntity } from './mecanico.reducer';

export const MecanicoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const cuentas = useAppSelector(state => state.cuenta.entities);
  const servicios = useAppSelector(state => state.servicio.entities);
  const ordenTrabajos = useAppSelector(state => state.ordenTrabajo.entities);
  const mecanicoEntity = useAppSelector(state => state.mecanico.entity);
  const loading = useAppSelector(state => state.mecanico.loading);
  const updating = useAppSelector(state => state.mecanico.updating);
  const updateSuccess = useAppSelector(state => state.mecanico.updateSuccess);
  const estadoValues = Object.keys(Estado);

  const handleClose = () => {
    navigate(`/mecanico${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getCuentas({}));
    dispatch(getServicios({}));
    dispatch(getOrdenTrabajos({}));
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

    const entity = {
      ...mecanicoEntity,
      ...values,
      cuenta: cuentas.find(it => it.id.toString() === values.cuenta?.toString()),
      servicios: mapIdList(values.servicios),
      ordenTrabajos: mapIdList(values.ordenTrabajos),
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
          estado: 'ACTIVO',
          ...mecanicoEntity,
          cuenta: mecanicoEntity?.cuenta?.id,
          servicios: mecanicoEntity?.servicios?.map(e => e.id.toString()),
          ordenTrabajos: mecanicoEntity?.ordenTrabajos?.map(e => e.id.toString()),
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="geareagleApp.mecanico.home.createOrEditLabel" data-cy="MecanicoCreateUpdateHeading">
            Crear o editar Mecanico
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && <ValidatedField name="id" required readOnly id="mecanico-id" label="ID" validate={{ required: true }} />}
              <ValidatedField label="Estado" id="mecanico-estado" name="estado" data-cy="estado" type="select">
                {estadoValues.map(estado => (
                  <option value={estado} key={estado}>
                    {estado}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField id="mecanico-cuenta" name="cuenta" data-cy="cuenta" label="Cuenta" type="select" required>
                <option value="" key="0" />
                {cuentas
                  ? cuentas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.primerNombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField label="Servicio" id="mecanico-servicio" data-cy="servicio" type="select" multiple name="servicios">
                <option value="" key="0" />
                {servicios
                  ? servicios.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombreServicio}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <ValidatedField
                label="Orden Trabajo"
                id="mecanico-ordenTrabajo"
                data-cy="ordenTrabajo"
                type="select"
                multiple
                name="ordenTrabajos"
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
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/mecanico" replace variant="info">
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

export default MecanicoUpdate;
