package course;

import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import io.micrometer.tracing.Tracer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SignalsTest {
    @Test void countsByOutcome() {
        var meters = new SimpleMeterRegistry();
        var api = new Signals(meters, Tracer.NOOP);
        assertEquals(200, api.demo(false).getStatusCode().value());
        assertEquals(503, api.demo(true).getStatusCode().value());
        assertEquals(1.0, meters.get("lab.calls").tag("result", "ok").counter().count());
        assertEquals(1.0, meters.get("lab.calls").tag("result", "error").counter().count());
    }
}
