package dev.gaurav.patterns.creational.builder;

/**
 * Standard HTTP request methods as defined in RFC 9110.
 */
public enum HttpMethod {

    /** Transfer a current representation of the target resource. */
    GET,

    /** Perform resource-specific processing on the request payload. */
    POST,

    /** Replace all current representations of the target resource with the request payload. */
    PUT,

    /** Apply partial modifications to a resource. */
    PATCH,

    /** Remove all current representations of the target resource. */
    DELETE,

    /** Same as GET but transfer the status line and header section only. */
    HEAD,

    /** Describe the communication options for the target resource. */
    OPTIONS;

    /**
     * Returns whether this HTTP method allows a request body.
     *
     * @return {@code true} for POST, PUT, and PATCH
     */
    public boolean allowsBody() {
        return this == POST || this == PUT || this == PATCH;
    }
}
