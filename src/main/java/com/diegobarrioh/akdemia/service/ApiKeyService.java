package com.diegobarrioh.akdemia.service;

import com.diegobarrioh.akdemia.domain.entity.ApiKey;
import com.diegobarrioh.akdemia.domain.repository.ApiKeyRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;

@Service
public class ApiKeyService {

    private final ApiKeyRepository apiKeyRepository;

    public ApiKeyService(ApiKeyRepository apiKeyRepository) {
        this.apiKeyRepository = apiKeyRepository;
    }

    public List<ApiKey> getAll() {
        return this.apiKeyRepository.findAll();
    }

    /**
     * Looks up an API key by its raw value.
     * The raw value is hashed with SHA-256 before querying the DB,
     * so keyValue in the database must always be stored as SHA-256(rawKey).
     */
    public ApiKey getByApikeyValue(String rawApiKey) {
        String hashedKey = hashApiKey(rawApiKey);
        return this.apiKeyRepository.findByKeyValue(hashedKey);
    }

    /**
     * Hashes a raw API key value using SHA-256.
     * Use this method when persisting a new API key to ensure
     * the stored value is never the raw secret.
     */
    public String hashApiKey(String rawApiKey) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(rawApiKey.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm not available", e);
        }
    }
}
