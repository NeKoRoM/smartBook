package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.extractor.DummyTrackOutput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class BaseMediaChunkOutput implements ChunkExtractor.TrackOutputProvider {

    /* JADX INFO: renamed from: a */
    private final int[] f42982a;

    /* JADX INFO: renamed from: b */
    private final SampleQueue[] f42983b;

    /* JADX INFO: renamed from: a */
    public int[] m36320a() {
        int[] iArr = new int[this.f42983b.length];
        int i3 = 0;
        while (true) {
            SampleQueue[] sampleQueueArr = this.f42983b;
            if (i3 >= sampleQueueArr.length) {
                return iArr;
            }
            iArr[i3] = sampleQueueArr[i3].m36159D();
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m36321b(long j3) {
        for (SampleQueue sampleQueue : this.f42983b) {
            sampleQueue.m36172X(j3);
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.TrackOutputProvider
    public TrackOutput track(int i3, int i4) {
        int i5 = 0;
        while (true) {
            int[] iArr = this.f42982a;
            if (i5 >= iArr.length) {
                Log.m32761c("BaseMediaChunkOutput", "Unmatched track of type: " + i4);
                return new DummyTrackOutput();
            }
            if (i4 == iArr[i5]) {
                return this.f42983b[i5];
            }
            i5++;
        }
    }
}
