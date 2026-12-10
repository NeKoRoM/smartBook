package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.StandaloneMediaClock;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class DefaultMediaClock implements MediaClock {

    /* JADX INFO: renamed from: b */
    private final StandaloneMediaClock f73375b;

    /* JADX INFO: renamed from: c */
    private final PlaybackParametersListener f73376c;

    /* JADX INFO: renamed from: d */
    private Renderer f73377d;

    /* JADX INFO: renamed from: f */
    private MediaClock f73378f;

    /* JADX INFO: renamed from: g */
    private boolean f73379g;

    /* JADX INFO: renamed from: h */
    private boolean f73380h;

    public interface PlaybackParametersListener {
        void onPlaybackParametersChanged(PlaybackParameters playbackParameters);
    }

    /* JADX INFO: renamed from: e */
    private boolean m67245e(boolean z2) {
        Renderer renderer = this.f73377d;
        return renderer == null || renderer.isEnded() || (!this.f73377d.isReady() && (z2 || this.f73377d.hasReadStreamToEnd()));
    }

    /* JADX INFO: renamed from: i */
    private void m67246i(boolean z2) {
        if (m67245e(z2)) {
            this.f73379g = true;
            if (this.f73380h) {
                this.f73375b.m73917c();
                return;
            }
            return;
        }
        MediaClock mediaClock = (MediaClock) Assertions.m73586e(this.f73378f);
        long positionUs = mediaClock.getPositionUs();
        if (this.f73379g) {
            if (positionUs < this.f73375b.getPositionUs()) {
                this.f73375b.m73918d();
                return;
            } else {
                this.f73379g = false;
                if (this.f73380h) {
                    this.f73375b.m73917c();
                }
            }
        }
        this.f73375b.m73916a(positionUs);
        PlaybackParameters playbackParameters = mediaClock.getPlaybackParameters();
        if (playbackParameters.equals(this.f73375b.getPlaybackParameters())) {
            return;
        }
        this.f73375b.mo67248b(playbackParameters);
        this.f73376c.onPlaybackParametersChanged(playbackParameters);
    }

    /* JADX INFO: renamed from: a */
    public void m67247a(Renderer renderer) {
        if (renderer == this.f73377d) {
            this.f73378f = null;
            this.f73377d = null;
            this.f73379g = true;
        }
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* JADX INFO: renamed from: b */
    public void mo67248b(PlaybackParameters playbackParameters) {
        MediaClock mediaClock = this.f73378f;
        if (mediaClock != null) {
            mediaClock.mo67248b(playbackParameters);
            playbackParameters = this.f73378f.getPlaybackParameters();
        }
        this.f73375b.mo67248b(playbackParameters);
    }

    /* JADX INFO: renamed from: c */
    public void m67249c(Renderer renderer) throws ExoPlaybackException {
        MediaClock mediaClock;
        MediaClock mediaClock2 = renderer.getMediaClock();
        if (mediaClock2 == null || mediaClock2 == (mediaClock = this.f73378f)) {
            return;
        }
        if (mediaClock != null) {
            throw ExoPlaybackException.m67267k(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f73378f = mediaClock2;
        this.f73377d = renderer;
        mediaClock2.mo67248b(this.f73375b.getPlaybackParameters());
    }

    /* JADX INFO: renamed from: d */
    public void m67250d(long j3) {
        this.f73375b.m73916a(j3);
    }

    /* JADX INFO: renamed from: f */
    public void m67251f() {
        this.f73380h = true;
        this.f73375b.m73917c();
    }

    /* JADX INFO: renamed from: g */
    public void m67252g() {
        this.f73380h = false;
        this.f73375b.m73918d();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        MediaClock mediaClock = this.f73378f;
        return mediaClock != null ? mediaClock.getPlaybackParameters() : this.f73375b.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
        return this.f73379g ? this.f73375b.getPositionUs() : ((MediaClock) Assertions.m73586e(this.f73378f)).getPositionUs();
    }

    /* JADX INFO: renamed from: h */
    public long m67253h(boolean z2) {
        m67246i(z2);
        return getPositionUs();
    }
}
