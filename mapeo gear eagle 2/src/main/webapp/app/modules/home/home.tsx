import './home.scss';

import React from 'react';
import { Button, Container, Nav, Navbar } from 'react-bootstrap';
import { Link } from 'react-router';

import { useAppSelector } from 'app/config/store';

export const Home = () => {
  const account = useAppSelector(state => state.authentication.account);

  return (
    <div className="gear-eagle-landing">
      {/* Barra de Navegación Superior */}
      <Navbar expand="lg" variant="dark" className="gear-navbar py-3">
        <Container fluid className="px-4 px-lg-5">
          <div className="d-flex align-items-center gap-3">
            {/* Botón menú lateral */}
            <button className="btn-menu-icon" aria-label="Menú">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                <line x1="3" y1="6" x2="21" y2="6" />
                <line x1="3" y1="12" x2="21" y2="12" />
                <line x1="3" y1="18" x2="21" y2="18" />
              </svg>
            </button>

            {/* Logo y Marca */}
            <Navbar.Brand as={Link} to="/" className="d-flex align-items-center gap-3 m-0">
              <div className="brand-icon-box">
                <GearIcon size={26} />
              </div>
              <div className="d-flex flex-column">
                <span className="brand-title">GEAR EAGLE</span>
                <span className="brand-subtitle">Taller de Motocicletas</span>
              </div>
            </Navbar.Brand>
          </div>

          <Navbar.Toggle aria-controls="gear-nav" />

          <Navbar.Collapse id="gear-nav" className="justify-content-end">
            <Nav className="align-items-center gap-lg-4 my-3 my-lg-0">
              <Nav.Link href="#por-que-elegirnos" className="text-white fw-medium">
                ¿Por qué elegirnos?
              </Nav.Link>
              <Nav.Link href="#servicios" className="text-white fw-medium">
                Servicios
              </Nav.Link>
              <Nav.Link href="#repuestos" className="text-white fw-medium">
                Repuestos
              </Nav.Link>
              <Nav.Link href="#contacto" className="text-white fw-medium">
                Contacto
              </Nav.Link>

              {account?.login ? (
                <Link to="/account/settings" className="btn btn-light fw-semibold px-4 py-2 rounded-3 text-dark">
                  Hola, {account.login}
                </Link>
              ) : (
                <Link to="/login" className="btn btn-light fw-semibold px-4 py-2 rounded-3 text-dark">
                  Iniciar Sesión
                </Link>
              )}
            </Nav>
          </Navbar.Collapse>
        </Container>
      </Navbar>

      {/* Sección Principal (Hero) */}
      <main className="gear-hero d-flex flex-column align-items-center justify-content-center text-center px-3">
        <div className="hero-icon-box mb-4 shadow">
          <GearIcon size={44} />
        </div>

        <h1 className="hero-title mb-3">GEAR EAGLE</h1>

        <p className="hero-description mb-4">
          Taller especializado en mantenimiento y reparación de motocicletas. Servicios profesionales con tecnología de punta.
        </p>

        {/* Botones de Acción */}
        <div className="d-flex flex-wrap justify-content-center gap-3 mt-2">
          {!account?.login ? (
            <Link to="/account/register" className="btn btn-light btn-hero d-flex align-items-center gap-2 shadow-sm">
              <span>Registrarse</span>
              <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                <line x1="5" y1="12" x2="19" y2="12" />
                <polyline points="12 5 19 12 12 19" />
              </svg>
            </Link>
          ) : (
            <Link to="/entities" className="btn btn-light btn-hero d-flex align-items-center gap-2 shadow-sm">
              <span>Panel de Control</span>
              <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                <line x1="5" y1="12" x2="19" y2="12" />
                <polyline points="12 5 19 12 12 19" />
              </svg>
            </Link>
          )}

          <Link to="/consultar-servicio" className="btn btn-light btn-hero d-flex align-items-center gap-2 shadow-sm">
            <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
              <circle cx="11" cy="11" r="8" />
              <line x1="21" y1="21" x2="16.65" y2="16.65" />
            </svg>
            <span>Consultar Mi Servicio</span>
          </Link>
        </div>
      </main>
    </div>
  );
};

/* Icono SVG del engranaje */
const GearIcon = ({ size = 24 }: { size?: number }) => (
  <svg
    width={size}
    height={size}
    viewBox="0 0 24 24"
    fill="none"
    stroke="#0f385a"
    strokeWidth="2"
    strokeLinecap="round"
    strokeLinejoin="round"
  >
    <circle cx="12" cy="12" r="3" />
    <path d="M19.4 15a1.65 1.65 0 0 0 .33 1.82l.06.06a2 2 0 0 1 0 2.83 2 2 0 0 1-2.83 0l-.06-.06a1.65 1.65 0 0 0-1.82-.33 1.65 1.65 0 0 0-1 1.51V21a2 2 0 0 1-2 2 2 2 0 0 1-2-2v-.09A1.65 1.65 0 0 0 9 19.4a1.65 1.65 0 0 0-1.82.33l-.06.06a2 2 0 0 1-2.83 0 2 2 0 0 1 0-2.83l.06-.06a1.65 1.65 0 0 0 .33-1.82 1.65 1.65 0 0 0-1.51-1H3a2 2 0 0 1-2-2 2 2 0 0 1 2-2h.09A1.65 1.65 0 0 0 4.6 9a1.65 1.65 0 0 0-.33-1.82l-.06-.06a2 2 0 0 1 0-2.83 2 2 0 0 1 2.83 0l.06.06a1.65 1.65 0 0 0 1.82.33H9a1.65 1.65 0 0 0 1-1.51V3a2 2 0 0 1 2-2 2 2 0 0 1 2 2v.09a1.65 1.65 0 0 0 1 1.51 1.65 1.65 0 0 0 1.82-.33l.06-.06a2 2 0 0 1 2.83 0 2 2 0 0 1 0 2.83l-.06.06a1.65 1.65 0 0 0-.33 1.82V9a1.65 1.65 0 0 0 1.51 1H21a2 2 0 0 1 2 2 2 2 0 0 1-2 2h-.09a1.65 1.65 0 0 0-1.51 1z" />
  </svg>
);

export default Home;
