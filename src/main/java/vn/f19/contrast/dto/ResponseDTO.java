package vn.f19.contrast.dto;

public class ResponseDTO<T> {
	private int status;
	private T data;
	private String error;

	// Default constructor
	public ResponseDTO() {
	}

	public ResponseDTO(T data) {
		this.status = 1;
		this.data = data;
		this.error = null;
	}

	public ResponseDTO(String error) {
		this.status = 0;
		this.data = null;
		this.error = error;
	}

	public ResponseDTO(int status, T data, String error) {
		this.status = status;
		this.data = data;
		this.error = error;
	}

	public static <T> ResponseDTO<T> success(T data) {
		return new ResponseDTO<>(data);
	}

	public static <T> ResponseDTO<T> error(String errorMessage) {
		return new ResponseDTO<>(errorMessage);
	}

	// Getters and setters
	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}
}
