package androidx.media3.exoplayer.source;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.LoadingInfo;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public interface SequenceableLoader {

    /* JADX INFO: loaded from: classes8.dex */
    public interface Callback<T extends SequenceableLoader> {
        /* JADX INFO: renamed from: h */
        void mo33809h(SequenceableLoader sequenceableLoader);
    }

    /* JADX INFO: renamed from: b */
    boolean mo35129b(LoadingInfo loadingInfo);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j3);
}
