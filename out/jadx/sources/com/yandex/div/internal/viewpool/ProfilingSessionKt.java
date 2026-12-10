package com.yandex.div.internal.viewpool;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0006\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001c\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0082\u0004¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "e", "a", "(JJ)J", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ProfilingSessionKt {
    /* JADX INFO: renamed from: a */
    private static final long m123609a(long j3, long j4) {
        return (j3 / j4) * j4;
    }

    /* JADX INFO: renamed from: b */
    public static final long m123610b(long j3) {
        if (j3 < 0) {
            return 0L;
        }
        if (j3 < 100) {
            return m123609a(j3, 20L);
        }
        if (j3 < 1000) {
            return m123609a(j3, 100L);
        }
        if (j3 < 2000) {
            return m123609a(j3, 200L);
        }
        if (j3 < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            return m123609a(j3, 500L);
        }
        if (j3 < 10000) {
            return m123609a(j3, 1000L);
        }
        if (j3 < 20000) {
            return m123609a(j3, 2000L);
        }
        if (j3 < 50000) {
            return m123609a(j3, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        return 50000L;
    }
}
