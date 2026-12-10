package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public interface SequenceableLoader {

    /* JADX INFO: loaded from: classes3.dex */
    public interface Callback<T extends SequenceableLoader> {
        /* JADX INFO: renamed from: e */
        void mo67543e(SequenceableLoader sequenceableLoader);
    }

    boolean continueLoading(long j3);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j3);
}
