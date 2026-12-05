package com.bidsignal.api.notice.domain;

public enum NoticeSummaryFailReason {
    NO_DOCUMENT,        // 공고문 URL 없음
    EXTRACT_FAILED,     // 공고문 텍스트 추출 실패
    NETWORK,            // Gemini 연결 실패
    HTTP_ERROR,         // Gemini HTTP 오류 (429, 503 제외)
    INVALID_RESPONSE,   // Gemini 응답 처리 실패
    LEGACY              // 상태 기록 전에 빈 문자열로 확정된 공고
}
