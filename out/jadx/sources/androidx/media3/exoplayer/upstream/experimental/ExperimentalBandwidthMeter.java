package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class ExperimentalBandwidthMeter implements BandwidthMeter, TransferListener {

    /* JADX INFO: renamed from: d */
    public static final ImmutableList f43538d = ImmutableList.m80197D(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: e */
    public static final ImmutableList f43539e = ImmutableList.m80197D(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: f */
    public static final ImmutableList f43540f = ImmutableList.m80197D(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: g */
    public static final ImmutableList f43541g = ImmutableList.m80197D(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: h */
    public static final ImmutableList f43542h = ImmutableList.m80197D(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: i */
    public static final ImmutableList f43543i = ImmutableList.m80197D(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* JADX INFO: renamed from: a */
    private final TimeToFirstByteEstimator f43544a;

    /* JADX INFO: renamed from: b */
    private final BandwidthEstimator f43545b;

    /* JADX INFO: renamed from: c */
    private long f43546c;

    public static final class Builder {
    }

    /* JADX INFO: renamed from: i */
    private static boolean m36830i(DataSpec dataSpec, boolean z2) {
        return z2 && !dataSpec.m33126d(8);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: a */
    public synchronized long mo35671a() {
        return this.f43544a.mo36812a();
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: b */
    public synchronized void mo35672b(BandwidthMeter.EventListener eventListener) {
        this.f43545b.mo36821b(eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: c */
    public synchronized void mo35673c(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.m32644e(handler);
        Assertions.m32644e(eventListener);
        this.f43545b.mo36822c(handler, eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: d */
    public TransferListener mo35674d() {
        return this;
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: e */
    public synchronized void mo33191e(DataSource dataSource, DataSpec dataSpec, boolean z2) {
        if (m36830i(dataSpec, z2)) {
            this.f43544a.mo36813b(dataSpec);
            this.f43545b.mo36826g(dataSource);
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: f */
    public synchronized void mo33192f(DataSource dataSource, DataSpec dataSpec, boolean z2, int i3) {
        if (m36830i(dataSpec, z2)) {
            this.f43545b.mo36825f(dataSource, i3);
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: g */
    public synchronized void mo33193g(DataSource dataSource, DataSpec dataSpec, boolean z2) {
        if (m36830i(dataSpec, z2)) {
            this.f43545b.mo36824e(dataSource);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        long jMo36820a;
        jMo36820a = this.f43545b.mo36820a();
        if (jMo36820a == Long.MIN_VALUE) {
            jMo36820a = this.f43546c;
        }
        return jMo36820a;
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: h */
    public synchronized void mo33194h(DataSource dataSource, DataSpec dataSpec, boolean z2) {
        if (m36830i(dataSpec, z2)) {
            this.f43544a.mo36814c(dataSpec);
            this.f43545b.mo36823d(dataSource);
        }
    }
}
