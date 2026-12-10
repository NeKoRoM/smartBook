package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SingleSampleMediaSource extends BaseMediaSource {

    /* JADX INFO: renamed from: j */
    private final DataSpec f42871j;

    /* JADX INFO: renamed from: k */
    private final DataSource.Factory f42872k;

    /* JADX INFO: renamed from: l */
    private final Format f42873l;

    /* JADX INFO: renamed from: m */
    private final long f42874m;

    /* JADX INFO: renamed from: n */
    private final LoadErrorHandlingPolicy f42875n;

    /* JADX INFO: renamed from: o */
    private final boolean f42876o;

    /* JADX INFO: renamed from: p */
    private final Timeline f42877p;

    /* JADX INFO: renamed from: q */
    private final MediaItem f42878q;

    /* JADX INFO: renamed from: r */
    private TransferListener f42879r;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Factory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f42880a;

        /* JADX INFO: renamed from: b */
        private LoadErrorHandlingPolicy f42881b = new DefaultLoadErrorHandlingPolicy();

        /* JADX INFO: renamed from: c */
        private boolean f42882c = true;

        /* JADX INFO: renamed from: d */
        private Object f42883d;

        /* JADX INFO: renamed from: e */
        private String f42884e;

        public Factory(DataSource.Factory factory) {
            this.f42880a = (DataSource.Factory) Assertions.m32644e(factory);
        }

        /* JADX INFO: renamed from: a */
        public SingleSampleMediaSource m36204a(MediaItem.SubtitleConfiguration subtitleConfiguration, long j3) {
            return new SingleSampleMediaSource(this.f42884e, subtitleConfiguration, this.f42880a, j3, this.f42881b, this.f42882c, this.f42883d);
        }

        /* JADX INFO: renamed from: b */
        public Factory m36205b(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            if (loadErrorHandlingPolicy == null) {
                loadErrorHandlingPolicy = new DefaultLoadErrorHandlingPolicy();
            }
            this.f42881b = loadErrorHandlingPolicy;
            return this;
        }
    }

    private SingleSampleMediaSource(String str, MediaItem.SubtitleConfiguration subtitleConfiguration, DataSource.Factory factory, long j3, LoadErrorHandlingPolicy loadErrorHandlingPolicy, boolean z2, Object obj) {
        this.f42872k = factory;
        this.f42874m = j3;
        this.f42875n = loadErrorHandlingPolicy;
        this.f42876o = z2;
        MediaItem mediaItemM31935a = new MediaItem.Builder().m31944j(Uri.EMPTY).m31939e(subtitleConfiguration.f39155b.toString()).m31942h(ImmutableList.m80194A(subtitleConfiguration)).m31943i(obj).m31935a();
        this.f42878q = mediaItemM31935a;
        Format.Builder builderM31899Y = new Format.Builder().m31909i0((String) MoreObjects.m79257a(subtitleConfiguration.f39156c, "text/x-unknown")).m31900Z(subtitleConfiguration.f39157d).m31911k0(subtitleConfiguration.f39158f).m31907g0(subtitleConfiguration.f39159g).m31899Y(subtitleConfiguration.f39160h);
        String str2 = subtitleConfiguration.f39161i;
        this.f42873l = builderM31899Y.m31897W(str2 == null ? str : str2).m31882H();
        this.f42871j = new DataSpec.Builder().m33138i(subtitleConfiguration.f39155b).m33131b(1).m33130a();
        this.f42877p = new SinglePeriodTimeline(j3, true, false, false, null, mediaItemM31935a);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        ((SingleSampleMediaPeriod) mediaPeriod).m36199i();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        return new SingleSampleMediaPeriod(this.f42871j, this.f42872k, this.f42879r, this.f42873l, this.f42874m, this.f42875n, m35863b0(mediaPeriodId), this.f42876o);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected void mo35149g0(TransferListener transferListener) {
        this.f42879r = transferListener;
        m35868h0(this.f42877p);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f42878q;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }
}
