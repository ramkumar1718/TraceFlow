
package com.traceflow.shipment.exception;

public class DuplicateTrackingNumberException extends RuntimeException {

    public DuplicateTrackingNumberException(String message) {
        super(message);
    }
}
