create extension if not exists pg_trgm;

create index idx_notices_list_ntce_dt on notices (bid_ntce_dt desc nulls last, id desc)
where is_latest and (ntce_kind_nm is null or ntce_kind_nm <> '취소공고');

create index idx_notices_bid_ntce_nm_trgm on notices using gin (bid_ntce_nm gin_trgm_ops);

create index idx_notices_summary_target on notices (bid_clse_dt)
where ai_summary is null and std_ntce_doc_url is not null and std_ntce_doc_url <> '' and is_latest;

drop index idx_notices_ai_summary_std_doc_url;
drop index idx_notices_bid_type;
drop index idx_notices_bid_ntce_dt;
