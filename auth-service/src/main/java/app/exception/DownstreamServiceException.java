package app.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatusCode;

@Getter
@AllArgsConstructor
public class DownstreamServiceException extends RuntimeException {
    private final HttpStatusCode statusCode;
    private final String body;
}
