package com.example.issueTrackerOrm.exception;

public class BugStateException extends RuntimeException {
    public BugStateException(String message) {
        super(message);
    }
}