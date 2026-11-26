import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isNumber } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getOrdenTrabajos } from 'app/entities/orden-trabajo/orden-trabajo.reducer';
import { getEntities as getProductos } from 'app/entities/producto/producto.reducer';

import { createEntity, getEntity, reset, updateEntity } from './orden-trabajo-producto.reducer';

export const OrdenTrabajoProductoUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const ordenTrabajos = useAppSelector(state => state.ordenTrabajo.entities);
  const productos = useAppSelector(state => state.producto.entities);
  const ordenTrabajoProductoEntity = useAppSelector(state => state.ordenTrabajoProducto.entity);
  const loading = useAppSelector(state => state.ordenTrabajoProducto.loading);
  const updating = useAppSelector(state => state.ordenTrabajoProducto.updating);
  const updateSuccess = useAppSelector(state => state.ordenTrabajoProducto.updateSuccess);

  const handleClose = () => {
    navigate(`/orden-trabajo-producto${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getOrdenTrabajos({}));
    dispatch(getProductos({}));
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
      ...ordenTrabajoProductoEntity,
      ...values,
      ordenTrabajo: ordenTrabajos.find(it => it.id.toString() === values.ordenTrabajo?.toString()),
      producto: productos.find(it => it.id.toString() === values.producto?.toString()),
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
          ...ordenTrabajoProductoEntity,
          ordenTrabajo: ordenTrabajoProductoEntity?.ordenTrabajo?.id,
          producto: ordenTrabajoProductoEntity?.producto?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="geareagleApp.ordenTrabajoProducto.home.createOrEditLabel" data-cy="OrdenTrabajoProductoCreateUpdateHeading">
            Crear o editar Orden Trabajo Producto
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
                <ValidatedField name="id" required readOnly id="orden-trabajo-producto-id" label="ID" validate={{ required: true }} />
              )}
              <ValidatedField
                label="Cantidad"
                id="orden-trabajo-producto-cantidad"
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
                id="orden-trabajo-producto-precioUnitario"
                name="precioUnitario"
                data-cy="precioUnitario"
                type="text"
                validate={{
                  required: { value: true, message: 'Este campo es obligatorio.' },
                  validate: v => isNumber(v) || 'Este campo debe ser un número.',
                }}
              />
              <ValidatedField
                id="orden-trabajo-producto-ordenTrabajo"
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
                id="orden-trabajo-producto-producto"
                name="producto"
                data-cy="producto"
                label="Producto"
                type="select"
                required
              >
                <option value="" key="0" />
                {productos
                  ? productos.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombreProducto}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button
                as={Link as any}
                id="cancel-save"
                data-cy="entityCreateCancelButton"
                to="/orden-trabajo-producto"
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

export default OrdenTrabajoProductoUpdate;
