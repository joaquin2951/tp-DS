package com.prueba.pruebatp.services;

import com.prueba.pruebatp.DAO.ICandidatoDAO;
import com.prueba.pruebatp.DAO.ICuestionarioDAO;
import com.prueba.pruebatp.DAO.IUsuarioDAO;
import com.prueba.pruebatp.DTO.CandidatoDTO;
import com.prueba.pruebatp.DTO.UsuarioDTO;
import com.prueba.pruebatp.domain.Candidato;
import com.prueba.pruebatp.domain.Consultor;
import com.prueba.pruebatp.domain.Cuestionario;
import com.prueba.pruebatp.domain.Usuario;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * CU001 - Autenticación. Ante un dato inválido lanza IllegalArgumentException con el texto que
 * la pantalla muestra al usuario.
 */
@Service
public class GestorDeAutenticacion {

    public static final String MSG_CONSULTOR_INVALIDO = "Usuario o contraseña inválidos";
    public static final String MSG_CANDIDATO_INVALIDO = "Los datos de ingreso son incorrectos";
    public static final String MSG_LIMITE_ACCESOS =
            "Ha superado la cantidad de accesos permitidos para completar el cuestionario";

    private final GestorLDAP gestorLDAP;
    private final IUsuarioDAO usuarioDAO;
    private final ICandidatoDAO candidatoDAO;
    private final ICuestionarioDAO cuestionarioDAO;

    @Autowired
    public GestorDeAutenticacion(GestorLDAP gestorLDAP, IUsuarioDAO usuarioDAO,
                                 ICandidatoDAO candidatoDAO, ICuestionarioDAO cuestionarioDAO) {
        this.gestorLDAP = gestorLDAP;
        this.usuarioDAO = usuarioDAO;
        this.candidatoDAO = candidatoDAO;
        this.cuestionarioDAO = cuestionarioDAO;
    }

    @Transactional(readOnly = true)
    public UsuarioDTO autenticarConsultor(String usuario, String contrasenia) {
        if (!gestorLDAP.validarCredenciales(usuario, contrasenia)) {
            throw new IllegalArgumentException(MSG_CONSULTOR_INVALIDO);
        }

        // Además de estar en el LDAP, el usuario debe existir en el sistema con el rol Consultor activo
        Usuario u = usuarioDAO.buscarPorNombreUsuario(usuario)
                .orElseThrow(() -> new IllegalArgumentException(MSG_CONSULTOR_INVALIDO));

        boolean esConsultorActivo = u.getRoles().stream()
                .anyMatch(r -> r.isEstaActivo() && Hibernate.unproxy(r) instanceof Consultor);
        if (!esConsultorActivo) {
            throw new IllegalArgumentException(MSG_CONSULTOR_INVALIDO);
        }

        return new UsuarioDTO(u.getIdUsuario(), u.getNombreUsuario(), u.getNombre(), u.getApellido());
    }

    @Transactional(readOnly = true)
    public CandidatoDTO autenticarCandidato(String tipoDoc, String nroDoc, String clave) {
        Candidato candidato = candidatoDAO.buscarPorDocumento(tipoDoc, nroDoc)
                .filter(Candidato::isEstaActivo)
                .orElseThrow(() -> new IllegalArgumentException(MSG_CANDIDATO_INVALIDO));

        // La clave de acceso pertenece al cuestionario activo o en proceso del candidato
        Cuestionario cuestionario = cuestionarioDAO.buscarActivoPorCandidato(candidato.getLegajoCandidato())
                .filter(c -> c.getClaveAcceso().equals(clave))
                .orElseThrow(() -> new IllegalArgumentException(MSG_CANDIDATO_INVALIDO));

        // Límite de accesos permitidos (la validación vive acá y no en CU026)
        if (cuestionario.getCantidadAccesos() >= cuestionario.getAccesosPermitidos()) {
            throw new IllegalArgumentException(MSG_LIMITE_ACCESOS);
        }

        return new CandidatoDTO(candidato.getLegajoCandidato(),
                candidato.getUsuario().getNombre(), candidato.getUsuario().getApellido());
    }
}
