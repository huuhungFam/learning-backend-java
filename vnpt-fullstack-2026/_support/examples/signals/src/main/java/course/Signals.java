package course;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Signals {
    private static final Logger log = LoggerFactory.getLogger(Signals.class);
    private final MeterRegistry meters;
    private final Tracer tracer;

    public Signals(MeterRegistry meters, Tracer tracer) {
        this.meters = meters;
        this.tracer = tracer;
    }

    public static void main(String[] args) {
        SpringApplication.run(Signals.class, args);
    }

    @GetMapping("/demo")
    ResponseEntity<String> demo(@RequestParam(defaultValue = "false") boolean fail) {
        Span parent = tracer.currentSpan();
        log.info("phase=start trace={} span={}", parent.context().traceId(), parent.context().spanId());
        Span child = tracer.nextSpan().name("lookup").start();
        try (var scope = tracer.withSpan(child)) {
            log.info("phase=lookup trace={} span={} parent={}", child.context().traceId(),
                    child.context().spanId(), parent.context().spanId());
        } finally {
            child.end();
        }
        String result = fail ? "error" : "ok";
        meters.counter("lab.calls", "result", result).increment();
        log.info("phase=end trace={} result={}", parent.context().traceId(), result);
        return ResponseEntity.status(fail ? 503 : 200).body(result);
    }
}
