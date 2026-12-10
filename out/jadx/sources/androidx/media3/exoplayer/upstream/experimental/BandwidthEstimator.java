package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface BandwidthEstimator {
    /* JADX INFO: renamed from: a */
    long mo36820a();

    /* JADX INFO: renamed from: b */
    void mo36821b(BandwidthMeter.EventListener eventListener);

    /* JADX INFO: renamed from: c */
    void mo36822c(Handler handler, BandwidthMeter.EventListener eventListener);

    /* JADX INFO: renamed from: d */
    void mo36823d(DataSource dataSource);

    /* JADX INFO: renamed from: e */
    void mo36824e(DataSource dataSource);

    /* JADX INFO: renamed from: f */
    void mo36825f(DataSource dataSource, int i3);

    /* JADX INFO: renamed from: g */
    void mo36826g(DataSource dataSource);
}
