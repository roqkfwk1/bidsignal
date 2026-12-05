package com.bidsignal.api.notice.domain;

import com.bidsignal.api.global.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "notices",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_notices_bid_ntce_no_ord",
                columnNames = {"bid_ntce_no", "bid_ntce_ord"}
        ),
        indexes = {
                @Index(name = "idx_notices_bid_clse_dt", columnList = "bid_clse_dt")
        }
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Notice extends BaseEntity {

    public static final String CANCELED_NTCE_KIND_NM = "취소공고";
    public static final int MAX_SUMMARY_RETRY_COUNT = 3;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String bidNtceNo;           // 입찰공고번호

    @Column(nullable = false, length = 3)
    private String bidNtceOrd;          // 입찰공고차수

    @Column(nullable = false, length = 1000)
    private String bidNtceNm;           // 입찰공고명

    @Column(nullable = false, length = 400)
    private String ntceInsttNm;         // 공고기관명

    @Column(length = 400)
    private String dminsttNm;           // 수요기관명

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BidType bidType;            // 공고유형 (공사/물품/용역/외자/기타)

    @Column(length = 100)
    private String ntceKindNm;          // 공고종류명

    @Column(length = 1)
    private String reNtceYn;            // 재공고여부

    @Column
    private LocalDateTime bidNtceDt;    // 입찰공고일시

    @Column
    private LocalDateTime bidBeginDt;   // 입찰개시일시

    @Column
    private LocalDateTime bidClseDt;    // 입찰마감일시

    @Column
    private LocalDateTime opengDt;      // 개찰일시

    @Column(nullable = false)
    private LocalDateTime rgstDt;       // 등록일시

    private LocalDateTime chgDt;        // 변경일시

    private Long bdgtAmt;               // 예산금액

    private Long presmptPrce;           // 추정가격

    @Column(length = 500)
    private String cntrctCnclsMthdNm;   // 계약체결방법명

    @Column(length = 500)
    private String bidMethdNm;          // 입찰방식명

    @Column(length = 9)
    private String sucsfbidMthdCd;      // 낙찰방법코드

    @Column(length = 700)
    private String sucsfbidMthdNm;      // 낙찰방법명

    @Column(length = 500)
    private String sucsfbidMthdAppStd;  // 낙찰방법적용기준

    @Column(length = 25)
    private String techAbltEvlRt;       // 기술능력평가비율

    @Column(length = 25)
    private String bidPrceEvlRt;        // 입찰가격평가비율

    @Column(length = 512)
    private String bidNtceDtlUrl;       // 입찰공고상세URL

    @Column(length = 800)
    private String stdNtceDocUrl;   // 표준공고서URL (공고문 원문)

    @Column(columnDefinition = "TEXT")
    private String aiSummary;   // AI 생성 공고 요약

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private NoticeSummaryStatus summaryStatus;  // AI 요약 상태

    @Column(nullable = false)
    private int summaryRetryCount;  // AI 요약 재시도 횟수

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private NoticeSummaryFailReason summaryFailReason;  // AI 요약 실패 이유

    @Column(name = "is_latest", nullable = false)
    private boolean latest;     // 최신 차수 여부

    @Builder
    private Notice(
            String bidNtceNo,
            String bidNtceOrd,
            String bidNtceNm,
            String ntceInsttNm,
            String dminsttNm,
            BidType bidType,
            String ntceKindNm,
            String reNtceYn,
            LocalDateTime bidNtceDt,
            LocalDateTime bidBeginDt,
            LocalDateTime bidClseDt,
            LocalDateTime opengDt,
            LocalDateTime rgstDt,
            LocalDateTime chgDt,
            Long bdgtAmt,
            Long presmptPrce,
            String cntrctCnclsMthdNm,
            String bidMethdNm,
            String sucsfbidMthdCd,
            String sucsfbidMthdNm,
            String sucsfbidMthdAppStd,
            String techAbltEvlRt,
            String bidPrceEvlRt,
            String bidNtceDtlUrl,
            String stdNtceDocUrl
    ) {
        this.bidNtceNo = bidNtceNo;
        this.bidNtceOrd = bidNtceOrd;
        this.bidNtceNm = bidNtceNm;
        this.ntceInsttNm = ntceInsttNm;
        this.dminsttNm = dminsttNm;
        this.bidType = bidType;
        this.ntceKindNm = ntceKindNm;
        this.reNtceYn = reNtceYn;
        this.bidNtceDt = bidNtceDt;
        this.bidBeginDt = bidBeginDt;
        this.bidClseDt = bidClseDt;
        this.opengDt = opengDt;
        this.rgstDt = rgstDt;
        this.chgDt = chgDt;
        this.bdgtAmt = bdgtAmt;
        this.presmptPrce = presmptPrce;
        this.cntrctCnclsMthdNm = cntrctCnclsMthdNm;
        this.bidMethdNm = bidMethdNm;
        this.sucsfbidMthdCd = sucsfbidMthdCd;
        this.sucsfbidMthdNm = sucsfbidMthdNm;
        this.sucsfbidMthdAppStd = sucsfbidMthdAppStd;
        this.techAbltEvlRt = techAbltEvlRt;
        this.bidPrceEvlRt = bidPrceEvlRt;
        this.bidNtceDtlUrl = bidNtceDtlUrl;
        this.stdNtceDocUrl = stdNtceDocUrl;
        this.latest = true;
        this.summaryStatus = NoticeSummaryStatus.PENDING;
        this.summaryRetryCount = 0;
    }

    // 요약 완료 처리
    public void completeSummary(String summary) {
        this.aiSummary = summary;
        this.summaryStatus = NoticeSummaryStatus.DONE;
    }

    // 요약 실패 처리 (다시 시도하지 않음)
    public void failSummary(NoticeSummaryFailReason reason) {
        this.summaryStatus = NoticeSummaryStatus.FAILED;
        this.summaryFailReason = reason;
    }

    // 요약 재시도 처리 (3번째 실패면 FAILED, 그 전이면 다시 요약 대기)
    public void retrySummary(NoticeSummaryFailReason reason) {
        this.summaryRetryCount++;

        if (this.summaryRetryCount >= MAX_SUMMARY_RETRY_COUNT) {
            failSummary(reason);
        } else {
            this.summaryStatus = NoticeSummaryStatus.PENDING;
        }
    }

    public void updateLatest(boolean latest) {
        this.latest = latest;
    }

    public boolean isCanceled() {
        return CANCELED_NTCE_KIND_NM.equals(ntceKindNm);
    }
}