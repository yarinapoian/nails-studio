package com.example.nails_studio.modules.client.application.query;

public class GetClientByIdQuery {
    private final Long id;

    public GetClientByIdQuery(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}

