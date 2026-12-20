package com.parkingsystem.modules.auth.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum TokenType {
    @JsonProperty("Bearer")
    BEARER
}
