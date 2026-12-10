package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TimeToFirstByteEstimator;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class ExponentialWeightedAverageTimeToFirstByteEstimator implements TimeToFirstByteEstimator {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f80382a;

    /* JADX INFO: renamed from: b */
    private final double f80383b;

    /* JADX INFO: renamed from: c */
    private final Clock f80384c;

    /* JADX INFO: renamed from: d */
    private long f80385d;

    private static class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {

        /* JADX INFO: renamed from: b */
        private final int f80386b;

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.f80386b;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: a */
    public long mo73403a() {
        return this.f80385d;
    }

    @Override // com.google.android.exoplayer2.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: b */
    public void mo73404b(DataSpec dataSpec) {
        this.f80382a.remove(dataSpec);
        this.f80382a.put(dataSpec, Long.valueOf(Util.m73960B0(this.f80384c.elapsedRealtime())));
    }

    @Override // com.google.android.exoplayer2.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: c */
    public void mo73405c(DataSpec dataSpec) {
        Long l2 = (Long) this.f80382a.remove(dataSpec);
        if (l2 == null) {
            return;
        }
        long jM73960B0 = Util.m73960B0(this.f80384c.elapsedRealtime()) - l2.longValue();
        long j3 = this.f80385d;
        if (j3 == C16907C.TIME_UNSET) {
            this.f80385d = jM73960B0;
        } else {
            double d3 = this.f80383b;
            this.f80385d = (long) ((j3 * d3) + ((1.0d - d3) * jM73960B0));
        }
    }
}
