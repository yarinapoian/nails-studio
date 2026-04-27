package com.example.nails_studio.application.query.studios;

public class GetStudioByIdQuery {
    private Long studioId;

    public GetStudioByIdQuery(Long studioId) {
        this.studioId = studioId;
    }

    public Long getStudioId() {
        return studioId;
    }
}
