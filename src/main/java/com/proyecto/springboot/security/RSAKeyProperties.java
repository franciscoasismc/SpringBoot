package com.proyecto.springboot.security;

import org.springframework.boot.context.properties.ConfigurationProperties;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

//==================================================================================
// Carga las claves RSA (públicas y privadas) para firmar y validar tokens JWT
//==================================================================================

@ConfigurationProperties(prefix = "rsa")
public record RSAKeyProperties(RSAPublicKey publicKey, RSAPrivateKey privateKey) {
}