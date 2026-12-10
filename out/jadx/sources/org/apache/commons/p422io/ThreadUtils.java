package org.apache.commons.p422io;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.TemporalAmount;

/* JADX INFO: loaded from: classes12.dex */
public final class ThreadUtils {
    /* JADX INFO: renamed from: a */
    private static int m162287a(Duration duration) {
        return duration.getNano() % 1000000;
    }

    /* JADX INFO: renamed from: b */
    public static void m162288b(Duration duration) throws InterruptedException {
        Instant instantPlus = Instant.now().plus((TemporalAmount) duration);
        do {
            Thread.sleep(duration.toMillis(), m162287a(duration));
            duration = Duration.between(Instant.now(), instantPlus);
        } while (!duration.isNegative());
    }
}
