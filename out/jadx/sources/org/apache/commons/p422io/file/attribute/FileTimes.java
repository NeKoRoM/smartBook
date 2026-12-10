package org.apache.commons.p422io.file.attribute;

import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public final class FileTimes {

    /* JADX INFO: renamed from: a */
    public static final FileTime f184751a = FileTime.from(Instant.EPOCH);

    /* JADX INFO: renamed from: b */
    private static final long f184752b = TimeUnit.SECONDS.toNanos(1) / 100;

    /* JADX INFO: renamed from: c */
    static final long f184753c = TimeUnit.MILLISECONDS.toNanos(1) / 100;
}
