package com.test1;

public class GreenDCProvisioningDtl {
	private Integer serverProvReq;
	private long dbServersListed;
	private String noOfAppServers;
	private Integer noOfWebServers;
	private Integer dbCopyDone;
	private Integer sitUrl;
	private String dnsName;
	private String certIssuingGroup;
	private String approvalState;
	private String updatedDate;

	public GreenDCProvisioningDtl() {

	}

	public GreenDCProvisioningDtl(Integer serverProvReq, long dbServersListed, String noOfAppServers,
			Integer noOfWebServers, Integer dbCopyDone, Integer sitUrl, String dnsName, String certIssuingGroup,
			String approvalState, String updatedDate) {
		super();
		this.serverProvReq = serverProvReq;
		this.dbServersListed = dbServersListed;
		this.noOfAppServers = noOfAppServers;
		this.noOfWebServers = noOfWebServers;
		this.dbCopyDone = dbCopyDone;
		this.sitUrl = sitUrl;
		this.dnsName = dnsName;
		this.certIssuingGroup = certIssuingGroup;
		this.approvalState = approvalState;
		this.updatedDate = updatedDate;
	}

	public Integer getServerProvReq() {
		return serverProvReq;
	}

	public void setServerProvReq(Integer serverProvReq) {
		this.serverProvReq = serverProvReq;
	}

	public long getDbServersListed() {
		return dbServersListed;
	}

	public void setDbServersListed(long dbServersListed) {
		this.dbServersListed = dbServersListed;
	}

	public String getNoOfAppServers() {
		return noOfAppServers;
	}

	public void setNoOfAppServers(String noOfAppServers) {
		this.noOfAppServers = noOfAppServers;
	}

	public Integer getNoOfWebServers() {
		return noOfWebServers;
	}

	public void setNoOfWebServers(Integer noOfWebServers) {
		this.noOfWebServers = noOfWebServers;
	}

	public Integer getDbCopyDone() {
		return dbCopyDone;
	}

	public void setDbCopyDone(Integer dbCopyDone) {
		this.dbCopyDone = dbCopyDone;
	}

	public Integer getSitUrl() {
		return sitUrl;
	}

	public void setSitUrl(Integer sitUrl) {
		this.sitUrl = sitUrl;
	}

	public String getDnsName() {
		return dnsName;
	}

	public void setDnsName(String dnsName) {
		this.dnsName = dnsName;
	}

	public String getCertIssuingGroup() {
		return certIssuingGroup;
	}

	public void setCertIssuingGroup(String certIssuingGroup) {
		this.certIssuingGroup = certIssuingGroup;
	}

	public String getApprovalState() {
		return approvalState;
	}

	public void setApprovalState(String approvalState) {
		this.approvalState = approvalState;
	}

	public String getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(String updatedDate) {
		this.updatedDate = updatedDate;
	}

}
