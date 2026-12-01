package estoque.ventus.VentusEstoque.jwt;

import javax.crypto.SecretKey;

import estoque.ventus.VentusEstoque.users.model.User;
import io.jsonwebtoken.Jwts;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    private final SecretKey signingKey;

    public JwtService(SecretKey secretKey) {
        this.signingKey = secretKey;
    }

    @Value("${jwt.expiration}")
    private long expiration;

    public String generateToken(User user) {
        return Jwts.
                builder()                                                             // Inicia a construção do JWT
                .subject(user.getId().toString())                                     // Define o identificador do usuário
                .claim("role", user.getRole().name())                           // Adiciona uma informação personalizada ao payload
                .issuedAt(new Date())                                                 // Define quando o token foi emitido
                .expiration(new Date(
                        System.currentTimeMillis() + expiration))                     // Define quando o token expira
                .signWith(signingKey, Jwts.SIG.HS256)                                 // Assina o token utlizando nossa chave
                .compact();                                                           // Finaliza a construção e retorna o JWT como uma String
    }

}
