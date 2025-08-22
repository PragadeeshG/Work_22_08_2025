create table if not exists green_dc_info_model(
server_prov_region Integer not null,
infra_team_scope bigint null,
unix_type varchar(255) null,
root_user_name varchar(255) null,
java_version_ins Integer null,
net_mac_device Integer null,
authorised_keys varchar(255) null,
ssh_keys varchar(255) null,
entity_state varchar(255) null,
updated_date varchar(255) null,
constraint green_dc_info_model_pk primary key(server_prov_region));