package com.google.android.exoplayer2.p198ui;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public interface TimeBar {

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnScrubListener {
        /* JADX INFO: renamed from: l */
        void mo72933l(TimeBar timeBar, long j3, boolean z2);

        /* JADX INFO: renamed from: r */
        void mo72934r(TimeBar timeBar, long j3);

        /* JADX INFO: renamed from: s */
        void mo72935s(TimeBar timeBar, long j3);
    }

    /* JADX INFO: renamed from: a */
    void mo72880a(long[] jArr, boolean[] zArr, int i3);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j3);

    void setDuration(long j3);

    void setEnabled(boolean z2);

    void setPosition(long j3);
}
