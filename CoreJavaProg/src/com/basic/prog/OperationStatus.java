package com.basic.prog;

public enum OperationStatus {

	OPEN(1), CLOSE(0);

	private int code;

	private OperationStatus(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}
	public void setCode(int code) {
		this.code = code;
	}

}
