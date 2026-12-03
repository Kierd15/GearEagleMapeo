import './footer.scss';
import React from 'react';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

const Footer = () => (
  <footer className="geareagle-footer">
    <div className="geareagle-footer__brand">
      <div className="geareagle-footer__icon-box">
        <FontAwesomeIcon icon="cog" />
      </div>
      <div className="geareagle-footer__titles">
        <span className="geareagle-footer__name">GEAR EAGLE</span>
        <span className="geareagle-footer__subtitle">Taller de Motocicletas</span>
      </div>
    </div>
    <p className="geareagle-footer__copyright">
      © 2026 GEAR EAGLE. Todos los derechos reservados.
    </p>
  </footer>
);

export default Footer;
