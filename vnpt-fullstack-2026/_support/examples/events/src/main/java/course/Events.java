package course;

import com.rabbitmq.client.*;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;

public class Events {
    public static void main(String[] args) throws Exception {
        var factory = new ConnectionFactory();
        factory.setHost("127.0.0.1");
        factory.setPort(15683);
        factory.setUsername("lab");
        factory.setPassword("demo-local-only");
        try (Connection c = factory.newConnection(); Channel ch = c.createChannel()) {
            String exchange = "lab." + java.util.UUID.randomUUID();
            ch.exchangeDeclare(exchange, "fanout", false, true, null);
            String notices = ch.queueDeclare().getQueue();
            String audit = ch.queueDeclare().getQueue();
            ch.queueBind(notices, exchange, "");
            ch.queueBind(audit, exchange, "");
            ch.confirmSelect();
            for (String id : args) {
                ch.basicPublish(exchange, "", null, id.getBytes(StandardCharsets.UTF_8));
            }
            ch.waitForConfirmsOrDie(5000);
            drain(ch, notices, "notice", true);
            drain(ch, audit, "audit", false);
        }
    }

    static void drain(Channel ch, String queue, String name, boolean retry) throws Exception {
        var seen = new HashSet<String>();
        int deliveries = 0;
        for (GetResponse msg; (msg = ch.basicGet(queue, false)) != null; ) {
            var env = msg.getEnvelope();
            String id = new String(msg.getBody(), StandardCharsets.UTF_8);
            deliveries++;
            boolean fresh = seen.add(id);
            System.out.printf("%s id=%s redelivery=%s action=%s%n",
                    name, id, env.isRedeliver(), fresh ? "apply" : "skip");
            if (retry) {
                retry = false;
                ch.basicNack(env.getDeliveryTag(), false, true);
            } else {
                ch.basicAck(env.getDeliveryTag(), false);
            }
        }
        System.out.printf("%s deliveries=%d effects=%d%n", name, deliveries, seen.size());
    }
}
