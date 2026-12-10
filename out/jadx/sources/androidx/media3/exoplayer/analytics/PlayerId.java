package androidx.media3.exoplayer.analytics;

import android.media.metrics.LogSessionId;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class PlayerId {

    /* JADX INFO: renamed from: b */
    public static final PlayerId f41025b;

    /* JADX INFO: renamed from: a */
    private final LogSessionIdApi31 f41026a;

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static final class LogSessionIdApi31 {

        /* JADX INFO: renamed from: b */
        public static final LogSessionIdApi31 f41027b = new LogSessionIdApi31(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: a */
        public final LogSessionId f41028a;

        public LogSessionIdApi31(LogSessionId logSessionId) {
            this.f41028a = logSessionId;
        }
    }

    static {
        f41025b = Util.f39943a < 31 ? new PlayerId() : new PlayerId(LogSessionIdApi31.f41027b);
    }

    public PlayerId() {
        Assertions.m32646g(Util.f39943a < 31);
        this.f41026a = null;
    }

    public PlayerId(LogSessionId logSessionId) {
        this(new LogSessionIdApi31(logSessionId));
    }

    private PlayerId(LogSessionIdApi31 logSessionIdApi31) {
        this.f41026a = logSessionIdApi31;
    }

    /* JADX INFO: renamed from: a */
    public LogSessionId m34397a() {
        return ((LogSessionIdApi31) Assertions.m32644e(this.f41026a)).f41028a;
    }
}
