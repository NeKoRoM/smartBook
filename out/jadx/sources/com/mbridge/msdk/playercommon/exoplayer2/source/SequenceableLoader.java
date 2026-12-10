package com.mbridge.msdk.playercommon.exoplayer2.source;

/* JADX INFO: loaded from: classes6.dex */
public interface SequenceableLoader {

    /* JADX INFO: loaded from: classes4.dex */
    public interface Callback<T extends SequenceableLoader> {
        void onContinueLoadingRequested(T t2);
    }

    boolean continueLoading(long j3);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    void reevaluateBuffer(long j3);
}
