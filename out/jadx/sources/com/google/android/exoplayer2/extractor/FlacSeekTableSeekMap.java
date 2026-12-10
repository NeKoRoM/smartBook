package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class FlacSeekTableSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final FlacStreamMetadata f75290a;

    /* JADX INFO: renamed from: b */
    private final long f75291b;

    public FlacSeekTableSeekMap(FlacStreamMetadata flacStreamMetadata, long j3) {
        this.f75290a = flacStreamMetadata;
        this.f75291b = j3;
    }

    /* JADX INFO: renamed from: b */
    private SeekPoint m69363b(long j3, long j4) {
        return new SeekPoint((j3 * 1000000) / ((long) this.f75290a.f75296e), this.f75291b + j4);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f75290a.m69370f();
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        Assertions.m73590i(this.f75290a.f75302k);
        FlacStreamMetadata flacStreamMetadata = this.f75290a;
        FlacStreamMetadata.SeekTable seekTable = flacStreamMetadata.f75302k;
        long[] jArr = seekTable.f75304a;
        long[] jArr2 = seekTable.f75305b;
        int iM74033i = Util.m74033i(jArr, flacStreamMetadata.m69373i(j3), true, false);
        SeekPoint seekPointM69363b = m69363b(iM74033i == -1 ? 0L : jArr[iM74033i], iM74033i != -1 ? jArr2[iM74033i] : 0L);
        if (seekPointM69363b.f75321a == j3 || iM74033i == jArr.length - 1) {
            return new SeekMap.SeekPoints(seekPointM69363b);
        }
        int i3 = iM74033i + 1;
        return new SeekMap.SeekPoints(seekPointM69363b, m69363b(jArr[i3], jArr2[i3]));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
