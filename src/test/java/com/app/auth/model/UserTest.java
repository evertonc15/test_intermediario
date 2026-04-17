package com.app.auth.model;

import com.app.auth.dao.UserDAO;
import com.app.auth.validator.UserValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    @DisplayName("CT01 - Criar usuário válido")
    void criarUsuarioValido() {
        User user = new User("Everton Candido", "everton@gmail.com");
        assertNotNull(user.getId());
        assertEquals("Everton Candido", user.getName());
        assertNull(user.getPassword());
    }

    @Test
    @DisplayName("CT02 - Validar nome nulo")
    void nomeNulo() {
        assertThrows(Exception.class, () ->
                UserValidator.validate(null, "teste@gmail.com", "12345678"));
    }

    @Test
    @DisplayName("CT03 - Validar e-mail nulo")
    void emailNulo() {
        assertThrows(Exception.class, () ->
                UserValidator.validate("Everton", null, "12345678"));
    }

    @Test
    @DisplayName("CT04 - Validar e-mail com formato inválido")
    void emailInvalido() {
        assertThrows(Exception.class, () ->
                UserValidator.validate("Everton", "email_errado", "12345678"));
    }

    @Test
    @DisplayName("CT05 - Validar nome muito curto")
    void nomeCurto() {
        assertThrows(Exception.class, () ->
                UserValidator.validate("EC", "ec@gmail.com", "12345678"));
    }

    @Test
    @DisplayName("CT06 - Validar senha com menos de 8 caracteres")
    void senhaCurta() {
        assertThrows(Exception.class, () ->
                UserValidator.validate("Everton", "e@gmail.com", "123"));
    }

    @Test
    @DisplayName("CT07 - Verificar se a senha vira Hash")
    void senhaViraHash() throws Exception {
        User user = new User("Everton", "a@a.com");
        user.setPassword("senha123");
        assertNotEquals("senha123", user.getPassword()); // A senha deve ser criptografada
    }

    @Test
    @DisplayName("CT08 - Verificar geração de Salt")
    void geraSalt() throws Exception {
        User user = new User("Everton", "a@a.com");
        user.setPassword("senha123");
        assertNotNull(user.getSalt());
    }

    @Test
    @DisplayName("CT09 - Testar salvamento no DAO")
    void testarSalvamento() {
        UserDAO dao = new UserDAO();
        dao.save(new User("Teste", "teste@gamil.com"));
        assertFalse(dao.findAll().isEmpty());
    }

    @Test
    @DisplayName("CT10 - Verificar IDs diferentes")
    void verificarIds() {
        User u1 = new User("Everton", "everton@gmail.com");
        User u2 = new User("Sheldo", "sheldo@gmail.com");
        assertNotEquals(u1.getId(), u2.getId());
    }

    @Test
    @DisplayName("CT11 - toString não deve mostrar senha")
    void toStringNaoDeveMostrarSenha() throws Exception {
        User user = new User("Everton", "everton@gmail.com");
        user.setPassword("segredo123");
        assertFalse(user.toString().contains("segredo123"));
    }
}