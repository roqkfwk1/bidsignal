alter table notices
    add column summary_status varchar(20) not null default 'PENDING' check (summary_status in ('PENDING', 'DONE', 'FAILED')),
    add column summary_retry_count integer not null default 0,
    add column summary_fail_reason varchar(30) check (summary_fail_reason in ('NO_DOCUMENT', 'EXTRACT_FAILED', 'NETWORK', 'HTTP_ERROR', 'INVALID_RESPONSE', 'LEGACY'));

update notices set summary_status = 'DONE'
where ai_summary is not null and ai_summary <> '';

update notices set summary_status = 'FAILED', summary_fail_reason = 'LEGACY'
where ai_summary = '';

drop index idx_notices_summary_target;

create index idx_notices_summary_target on notices (bid_clse_dt)
where summary_status = 'PENDING' and std_ntce_doc_url is not null and std_ntce_doc_url <> '' and is_latest;
