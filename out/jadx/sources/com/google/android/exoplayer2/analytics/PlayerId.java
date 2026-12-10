package com.google.android.exoplayer2.analytics;

import android.media.metrics.LogSessionId;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class PlayerId {

    /* JADX INFO: renamed from: b */
    public static final PlayerId f74424b;

    /* JADX INFO: renamed from: a */
    private final LogSessionIdApi31 f74425a;

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static final class LogSessionIdApi31 {

        /* JADX INFO: renamed from: b */
        public static final LogSessionIdApi31 f74426b = new LogSessionIdApi31(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: a */
        public final LogSessionId f74427a;

        public LogSessionIdApi31(LogSessionId logSessionId) {
            this.f74427a = logSessionId;
        }
    }

    static {
        f74424b = Util.f80617a < 31 ? new PlayerId() : new PlayerId(LogSessionIdApi31.f74426b);
    }

    public PlayerId() {
        this((LogSessionIdApi31) null);
        Assertions.m73588g(Util.f80617a < 31);
    }

    public PlayerId(LogSessionId logSessionId) {
        this(new LogSessionIdApi31(logSessionId));
    }

    private PlayerId(LogSessionIdApi31 logSessionIdApi31) {
        this.f74425a = logSessionIdApi31;
    }

    /* JADX INFO: renamed from: a */
    public LogSessionId m68574a() {
        return ((LogSessionIdApi31) Assertions.m73586e(this.f74425a)).f74427a;
    }
}
