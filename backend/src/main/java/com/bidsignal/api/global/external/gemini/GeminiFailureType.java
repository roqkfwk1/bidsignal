package com.bidsignal.api.global.external.gemini;

public enum GeminiFailureType {
    NETWORK,            // 연결 실패, 타임아웃
    HTTP_ERROR,         // 429, 503 외의 HTTP 오류
    INVALID_RESPONSE    // 응답에 텍스트가 없거나 처리 실패
}
