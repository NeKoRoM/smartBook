package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.upstream.SlidingPercentile;
import androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class PercentileTimeToFirstByteEstimator implements TimeToFirstByteEstimator {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f43554a;

    /* JADX INFO: renamed from: b */
    private final SlidingPercentile f43555b;

    /* JADX INFO: renamed from: c */
    private final float f43556c;

    /* JADX INFO: renamed from: d */
    private final Clock f43557d;

    /* JADX INFO: renamed from: e */
    private boolean f43558e;

    private static class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {

        /* JADX INFO: renamed from: b */
        private final int f43559b;

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.f43559b;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: a */
    public long mo36812a() {
        return !this.f43558e ? (long) this.f43555b.m36810f(this.f43556c) : C16907C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: b */
    public void mo36813b(DataSpec dataSpec) {
        Long l2 = (Long) this.f43554a.remove(dataSpec);
        if (l2 == null) {
            return;
        }
        this.f43555b.m36809c(1, Util.m32936G0(this.f43557d.elapsedRealtime()) - l2.longValue());
        this.f43558e = false;
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: c */
    public void mo36814c(DataSpec dataSpec) {
        this.f43554a.remove(dataSpec);
        this.f43554a.put(dataSpec, Long.valueOf(Util.m32936G0(this.f43557d.elapsedRealtime())));
    }
}
