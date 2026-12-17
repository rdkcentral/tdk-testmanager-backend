package com.rdkm.tdkservice.exception;

/**
 * Thrown when a request targets a category that the deployment flavour does not serve.
 * Mapped to a 400 response by {@link GlobalExceptionHandler}.
 */
public class UnsupportedFlavorException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public UnsupportedFlavorException(String message) {
		super(message);
	}
}
