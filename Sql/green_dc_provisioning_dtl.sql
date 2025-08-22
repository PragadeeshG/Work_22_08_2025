create table if not exists green_dc_provisioning_dtl(
server_prov_req Integer not null,
db_servers_listed bigint null,
no_of_app_servers varchar(255) null,
no_of_web_servers Integer null,
db_copy_done Integer null,
sit_url Integer null,
dns_name varchar(255) null,
cert_issuing_group varchar(255) null,
approval_state varchar(255) null,
updated_date varchar(255) null,
constraint green_dc_provisioning_dtl_pk primary key(server_prov_req));