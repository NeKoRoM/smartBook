package androidx.media3.exoplayer.offline;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public interface Downloader {

    /* JADX INFO: loaded from: classes2.dex */
    public interface ProgressListener {
        /* JADX INFO: renamed from: a */
        void mo35733a(long j3, long j4, float f3);
    }

    /* JADX INFO: renamed from: a */
    void mo35772a(ProgressListener progressListener);

    void cancel();

    void remove();
}
