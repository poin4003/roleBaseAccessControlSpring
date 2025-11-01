package com.test_mybastis_plus.ooo.repository;

import java.util.Date;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.web.authentication.rememberme.JdbcTokenRepositoryImpl;
import org.springframework.security.web.authentication.rememberme.PersistentRememberMeToken;

public class CustomPersistentTokenRepository extends JdbcTokenRepositoryImpl {
    @Override
    public void createNewToken(PersistentRememberMeToken token) {
        String tokenValue = BCrypt.hashpw(token.getTokenValue(), BCrypt.gensalt());
        super.createNewToken(
            new PersistentRememberMeToken(
                token.getUsername(),
                token.getSeries(),
                tokenValue,
                token.getDate()
            )
        );
    }

    @Override
    public void updateToken(String series, String tokenValue, Date lastUsed) {
        String enTokenValue = BCrypt.hashpw(tokenValue, BCrypt.gensalt());
        super.updateToken(series, enTokenValue, lastUsed);
    }

    @Override
    public PersistentRememberMeToken getTokenForSeries(String seriesId) {
        return null;
    }

    @Override
    public void removeUserTokens(String username) {

    }
}
