package com.bidsignal.api.global.external.gemini;

import lombok.Getter;

@Getter
public class GeminiFailedException extends RuntimeException {

    private final GeminiFailureType failureType;

    /**
     * 일시 오류(429, 503)가 아닌 Gemini API 호출 실패. 메시지에 요청 URL(API 키)을 넣지 않는다
     */
    public GeminiFailedException(GeminiFailureType failureType) {
        super("Gemini API 호출 실패 type=" + failureType);
        this.failureType = failureType;
    }

}
