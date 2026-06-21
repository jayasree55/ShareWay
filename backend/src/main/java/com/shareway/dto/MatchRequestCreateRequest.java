package com.shareway.dto;

public class MatchRequestCreateRequest {
    private Long fromCommuteId;
    private Long toCommuteId;

    public Long getFromCommuteId() {
        return fromCommuteId;
    }

    public void setFromCommuteId(Long fromCommuteId) {
        this.fromCommuteId = fromCommuteId;
    }

    public Long getToCommuteId() {
        return toCommuteId;
    }

    public void setToCommuteId(Long toCommuteId) {
        this.toCommuteId = toCommuteId;
    }
}
