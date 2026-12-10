package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class VideoFrameProcessingException extends Exception {

    /* JADX INFO: renamed from: b */
    public final long f39644b;

    public VideoFrameProcessingException(Throwable th, long j3) {
        super(th);
        this.f39644b = j3;
    }

    /* JADX INFO: renamed from: a */
    public static VideoFrameProcessingException m32496a(Exception exc) {
        return m32497b(exc, C16907C.TIME_UNSET);
    }

    /* JADX INFO: renamed from: b */
    public static VideoFrameProcessingException m32497b(Exception exc, long j3) {
        return exc instanceof VideoFrameProcessingException ? (VideoFrameProcessingException) exc : new VideoFrameProcessingException(exc, j3);
    }
}
