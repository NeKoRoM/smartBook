package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class FlacSeekTableSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final FlacStreamMetadata f44033a;

    /* JADX INFO: renamed from: b */
    private final long f44034b;

    public FlacSeekTableSeekMap(FlacStreamMetadata flacStreamMetadata, long j3) {
        this.f44033a = flacStreamMetadata;
        this.f44034b = j3;
    }

    /* JADX INFO: renamed from: b */
    private SeekPoint m37280b(long j3, long j4) {
        return new SeekPoint((j3 * 1000000) / ((long) this.f44033a.f44039e), this.f44034b + j4);
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f44033a.m37287f();
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        Assertions.m32648i(this.f44033a.f44045k);
        FlacStreamMetadata flacStreamMetadata = this.f44033a;
        FlacStreamMetadata.SeekTable seekTable = flacStreamMetadata.f44045k;
        long[] jArr = seekTable.f44047a;
        long[] jArr2 = seekTable.f44048b;
        int iM32996h = Util.m32996h(jArr, flacStreamMetadata.m37290i(j3), true, false);
        SeekPoint seekPointM37280b = m37280b(iM32996h == -1 ? 0L : jArr[iM32996h], iM32996h != -1 ? jArr2[iM32996h] : 0L);
        if (seekPointM37280b.f44090a == j3 || iM32996h == jArr.length - 1) {
            return new SeekMap.SeekPoints(seekPointM37280b);
        }
        int i3 = iM32996h + 1;
        return new SeekMap.SeekPoints(seekPointM37280b, m37280b(jArr[i3], jArr2[i3]));
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
