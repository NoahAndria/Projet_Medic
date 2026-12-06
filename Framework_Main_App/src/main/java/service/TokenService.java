package service;

import java.util.List;

import config.JpaUtil;
import entities.Token;
import repositories.TokenRepository;

public class TokenService {

    private TokenRepository tokenRepository;

    public TokenService() {
        this.tokenRepository = JpaUtil.getRepository(TokenRepository.class);
    }

    public void saveToken(Token token) {
        tokenRepository.save(token);
    }

    public Token saveTokenAndReturn(Token token) {
        return tokenRepository.save(token);
    }

    public void deleteTokenById(Integer id) {
        Token token = getTokenById(id);
        if (token != null) {
            deleteToken(token);
        }
    }

    public void deleteToken(Token token) {
        tokenRepository.delete(token);
    }
    

    public Token getTokenById(Integer id) {
        return tokenRepository.findById(id).orElse(null);
    }
    
    public List<Token> getAllTokens() {
        return tokenRepository.findAll();
    }

    public void deleteToken(Integer id) {
        tokenRepository.deleteById(id);
    }

    public Token getTokenByToken(String token) {
        return tokenRepository.findByToken(token).stream().findFirst().orElse(null);
    }
}
