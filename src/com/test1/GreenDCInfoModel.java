package com.test1;

public class GreenDCInfoModel {
	private Integer serverProvRegion;
	private long infraTeamScope;
	private String unixType;
	private String rootUserName;
	private Integer javaVersionIns;
	private Integer netMacDevice;
	private String authorisedKeys;
	private String sshKeys;
	private String entityState;
	private String updatedDate;

	public GreenDCInfoModel() {

	}

	public GreenDCInfoModel(Integer serverProvRegion, long infraTeamScope, String unixType, String rootUserName,
			Integer javaVersionIns, Integer netMacDevice, String authorisedKeys, String sshKeys, String entityState,
			String updatedDate) {
		super();
		this.serverProvRegion = serverProvRegion;
		this.infraTeamScope = infraTeamScope;
		this.unixType = unixType;
		this.rootUserName = rootUserName;
		this.javaVersionIns = javaVersionIns;
		this.netMacDevice = netMacDevice;
		this.authorisedKeys = authorisedKeys;
		this.sshKeys = sshKeys;
		this.entityState = entityState;
		this.updatedDate = updatedDate;
	}

	public Integer getServerProvRegion() {
		return serverProvRegion;
	}

	public void setServerProvRegion(Integer serverProvRegion) {
		this.serverProvRegion = serverProvRegion;
	}

	public long getInfraTeamScope() {
		return infraTeamScope;
	}

	public void setInfraTeamScope(long infraTeamScope) {
		this.infraTeamScope = infraTeamScope;
	}

	public String getUnixType() {
		return unixType;
	}

	public void setUnixType(String unixType) {
		this.unixType = unixType;
	}

	public String getRootUserName() {
		return rootUserName;
	}

	public void setRootUserName(String rootUserName) {
		this.rootUserName = rootUserName;
	}

	public Integer getJavaVersionIns() {
		return javaVersionIns;
	}

	public void setJavaVersionIns(Integer javaVersionIns) {
		this.javaVersionIns = javaVersionIns;
	}

	public Integer getNetMacDevice() {
		return netMacDevice;
	}

	public void setNetMacDevice(Integer netMacDevice) {
		this.netMacDevice = netMacDevice;
	}

	public String getAuthorisedKeys() {
		return authorisedKeys;
	}

	public void setAuthorisedKeys(String authorisedKeys) {
		this.authorisedKeys = authorisedKeys;
	}

	public String getSshKeys() {
		return sshKeys;
	}

	public void setSshKeys(String sshKeys) {
		this.sshKeys = sshKeys;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

	public String getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(String updatedDate) {
		this.updatedDate = updatedDate;
	}

}
