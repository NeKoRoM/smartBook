package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class IllegalSeekPositionException extends IllegalStateException {

    /* JADX INFO: renamed from: b */
    public final Timeline f39015b;

    /* JADX INFO: renamed from: c */
    public final int f39016c;

    /* JADX INFO: renamed from: d */
    public final long f39017d;

    public IllegalSeekPositionException(Timeline timeline, int i3, long j3) {
        this.f39015b = timeline;
        this.f39016c = i3;
        this.f39017d = j3;
    }
}
