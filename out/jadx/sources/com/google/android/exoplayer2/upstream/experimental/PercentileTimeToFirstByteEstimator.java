package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.SlidingPercentile;
import com.google.android.exoplayer2.upstream.TimeToFirstByteEstimator;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class PercentileTimeToFirstByteEstimator implements TimeToFirstByteEstimator {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f80387a;

    /* JADX INFO: renamed from: b */
    private final SlidingPercentile f80388b;

    /* JADX INFO: renamed from: c */
    private final float f80389c;

    /* JADX INFO: renamed from: d */
    private final Clock f80390d;

    /* JADX INFO: renamed from: e */
    private boolean f80391e;

    /* JADX INFO: loaded from: classes.dex */
    private static class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {

        /* JADX INFO: renamed from: b */
        private final int f80392b;

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.f80392b;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: a */
    public long mo73403a() {
        return !this.f80391e ? (long) this.f80388b.m73398f(this.f80389c) : C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: b */
    public void mo73404b(DataSpec dataSpec) {
        this.f80387a.remove(dataSpec);
        this.f80387a.put(dataSpec, Long.valueOf(Util.m73960B0(this.f80390d.elapsedRealtime())));
    }

    @Override // com.google.android.exoplayer2.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: c */
    public void mo73405c(DataSpec dataSpec) {
        Long l2 = (Long) this.f80387a.remove(dataSpec);
        if (l2 == null) {
            return;
        }
        this.f80388b.m73397c(1, Util.m73960B0(this.f80390d.elapsedRealtime()) - l2.longValue());
        this.f80391e = false;
    }
}
