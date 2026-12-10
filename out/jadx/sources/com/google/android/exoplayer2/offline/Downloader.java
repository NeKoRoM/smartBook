package com.google.android.exoplayer2.offline;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface Downloader {

    /* JADX INFO: loaded from: classes13.dex */
    public interface ProgressListener {
        /* JADX INFO: renamed from: a */
        void mo70532a(long j3, long j4, float f3);
    }

    /* JADX INFO: renamed from: a */
    void mo70570a(ProgressListener progressListener);

    void cancel();

    void remove();
}
