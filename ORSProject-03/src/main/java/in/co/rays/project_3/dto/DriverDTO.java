package in.co.rays.project_3.dto;

public class DriverDTO extends BaseDTO{
	
	private String driverCode;
	private String driverName;
	private String mobileNo;
	private String driverStatus;
	
	
	public String getDriverCode() {
		return driverCode;
	}
	public void setDriverCode(String driverCode) {
		this.driverCode = driverCode;
	}
	public String getDriverName() {
		return driverName;
	}
	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getDriverStatus() {
		return driverStatus;
	}
	public void setDriverStatus(String driverStatus) {
		this.driverStatus = driverStatus;
	}
	@Override
	public String getKey() {
		
		return id != null ? id.toString() : "";
	}
	@Override
	public String getValue() {
		
		return driverName;
	}

}
