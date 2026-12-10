package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class ExponentialWeightedAverageTimeToFirstByteEstimator implements TimeToFirstByteEstimator {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f43549a;

    /* JADX INFO: renamed from: b */
    private final double f43550b;

    /* JADX INFO: renamed from: c */
    private final Clock f43551c;

    /* JADX INFO: renamed from: d */
    private long f43552d;

    /* JADX INFO: loaded from: classes13.dex */
    private static class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {

        /* JADX INFO: renamed from: b */
        private final int f43553b;

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.f43553b;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: a */
    public long mo36812a() {
        return this.f43552d;
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: b */
    public void mo36813b(DataSpec dataSpec) {
        Long l2 = (Long) this.f43549a.remove(dataSpec);
        if (l2 == null) {
            return;
        }
        long jM32936G0 = Util.m32936G0(this.f43551c.elapsedRealtime()) - l2.longValue();
        long j3 = this.f43552d;
        if (j3 == C16907C.TIME_UNSET) {
            this.f43552d = jM32936G0;
        } else {
            double d3 = this.f43550b;
            this.f43552d = (long) ((j3 * d3) + ((1.0d - d3) * jM32936G0));
        }
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: c */
    public void mo36814c(DataSpec dataSpec) {
        this.f43549a.remove(dataSpec);
        this.f43549a.put(dataSpec, Long.valueOf(Util.m32936G0(this.f43551c.elapsedRealtime())));
    }
}
