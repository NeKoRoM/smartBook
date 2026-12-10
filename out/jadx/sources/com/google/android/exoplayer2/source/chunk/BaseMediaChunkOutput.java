package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class BaseMediaChunkOutput implements ChunkExtractor.TrackOutputProvider {

    /* JADX INFO: renamed from: a */
    private final int[] f77419a;

    /* JADX INFO: renamed from: b */
    private final SampleQueue[] f77420b;

    public BaseMediaChunkOutput(int[] iArr, SampleQueue[] sampleQueueArr) {
        this.f77419a = iArr;
        this.f77420b = sampleQueueArr;
    }

    /* JADX INFO: renamed from: a */
    public int[] m71169a() {
        int[] iArr = new int[this.f77420b.length];
        int i3 = 0;
        while (true) {
            SampleQueue[] sampleQueueArr = this.f77420b;
            if (i3 >= sampleQueueArr.length) {
                return iArr;
            }
            iArr[i3] = sampleQueueArr[i3].m70969G();
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m71170b(long j3) {
        for (SampleQueue sampleQueue : this.f77420b) {
            sampleQueue.m70982a0(j3);
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.TrackOutputProvider
    public TrackOutput track(int i3, int i4) {
        int i5 = 0;
        while (true) {
            int[] iArr = this.f77419a;
            if (i5 >= iArr.length) {
                Log.m73736c("BaseMediaChunkOutput", "Unmatched track of type: " + i4);
                return new DummyTrackOutput();
            }
            if (i4 == iArr[i5]) {
                return this.f77420b[i5];
            }
            i5++;
        }
    }
}
