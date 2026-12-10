package androidx.media3.exoplayer;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;

/* JADX INFO: loaded from: classes14.dex */
final class DefaultMediaClock implements MediaClock {

    /* JADX INFO: renamed from: b */
    private final StandaloneMediaClock f40451b;

    /* JADX INFO: renamed from: c */
    private final PlaybackParametersListener f40452c;

    /* JADX INFO: renamed from: d */
    private Renderer f40453d;

    /* JADX INFO: renamed from: f */
    private MediaClock f40454f;

    /* JADX INFO: renamed from: g */
    private boolean f40455g = true;

    /* JADX INFO: renamed from: h */
    private boolean f40456h;

    public interface PlaybackParametersListener {
        void onPlaybackParametersChanged(PlaybackParameters playbackParameters);
    }

    public DefaultMediaClock(PlaybackParametersListener playbackParametersListener, Clock clock) {
        this.f40452c = playbackParametersListener;
        this.f40451b = new StandaloneMediaClock(clock);
    }

    /* JADX INFO: renamed from: e */
    private boolean m33483e(boolean z2) {
        Renderer renderer = this.f40453d;
        return renderer == null || renderer.isEnded() || (!this.f40453d.isReady() && (z2 || this.f40453d.hasReadStreamToEnd()));
    }

    /* JADX INFO: renamed from: i */
    private void m33484i(boolean z2) {
        if (m33483e(z2)) {
            this.f40455g = true;
            if (this.f40456h) {
                this.f40451b.m34033c();
                return;
            }
            return;
        }
        MediaClock mediaClock = (MediaClock) Assertions.m32644e(this.f40454f);
        long positionUs = mediaClock.getPositionUs();
        if (this.f40455g) {
            if (positionUs < this.f40451b.getPositionUs()) {
                this.f40451b.m34034d();
                return;
            } else {
                this.f40455g = false;
                if (this.f40456h) {
                    this.f40451b.m34033c();
                }
            }
        }
        this.f40451b.m34032a(positionUs);
        PlaybackParameters playbackParameters = mediaClock.getPlaybackParameters();
        if (playbackParameters.equals(this.f40451b.getPlaybackParameters())) {
            return;
        }
        this.f40451b.mo33486b(playbackParameters);
        this.f40452c.onPlaybackParametersChanged(playbackParameters);
    }

    /* JADX INFO: renamed from: a */
    public void m33485a(Renderer renderer) {
        if (renderer == this.f40453d) {
            this.f40454f = null;
            this.f40453d = null;
            this.f40455g = true;
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: b */
    public void mo33486b(PlaybackParameters playbackParameters) {
        MediaClock mediaClock = this.f40454f;
        if (mediaClock != null) {
            mediaClock.mo33486b(playbackParameters);
            playbackParameters = this.f40454f.getPlaybackParameters();
        }
        this.f40451b.mo33486b(playbackParameters);
    }

    /* JADX INFO: renamed from: c */
    public void m33487c(Renderer renderer) throws ExoPlaybackException {
        MediaClock mediaClock;
        MediaClock mediaClock2 = renderer.getMediaClock();
        if (mediaClock2 == null || mediaClock2 == (mediaClock = this.f40454f)) {
            return;
        }
        if (mediaClock != null) {
            throw ExoPlaybackException.m33504k(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f40454f = mediaClock2;
        this.f40453d = renderer;
        mediaClock2.mo33486b(this.f40451b.getPlaybackParameters());
    }

    /* JADX INFO: renamed from: d */
    public void m33488d(long j3) {
        this.f40451b.m34032a(j3);
    }

    /* JADX INFO: renamed from: f */
    public void m33489f() {
        this.f40456h = true;
        this.f40451b.m34033c();
    }

    /* JADX INFO: renamed from: g */
    public void m33490g() {
        this.f40456h = false;
        this.f40451b.m34034d();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        MediaClock mediaClock = this.f40454f;
        return mediaClock != null ? mediaClock.getPlaybackParameters() : this.f40451b.getPlaybackParameters();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public long getPositionUs() {
        return this.f40455g ? this.f40451b.getPositionUs() : ((MediaClock) Assertions.m32644e(this.f40454f)).getPositionUs();
    }

    /* JADX INFO: renamed from: h */
    public long m33491h(boolean z2) {
        m33484i(z2);
        return getPositionUs();
    }
}
