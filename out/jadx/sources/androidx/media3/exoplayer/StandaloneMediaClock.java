package androidx.media3.exoplayer;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class StandaloneMediaClock implements MediaClock {

    /* JADX INFO: renamed from: b */
    private final Clock f40814b;

    /* JADX INFO: renamed from: c */
    private boolean f40815c;

    /* JADX INFO: renamed from: d */
    private long f40816d;

    /* JADX INFO: renamed from: f */
    private long f40817f;

    /* JADX INFO: renamed from: g */
    private PlaybackParameters f40818g = PlaybackParameters.f39295f;

    public StandaloneMediaClock(Clock clock) {
        this.f40814b = clock;
    }

    /* JADX INFO: renamed from: a */
    public void m34032a(long j3) {
        this.f40816d = j3;
        if (this.f40815c) {
            this.f40817f = this.f40814b.elapsedRealtime();
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: b */
    public void mo33486b(PlaybackParameters playbackParameters) {
        if (this.f40815c) {
            m34032a(getPositionUs());
        }
        this.f40818g = playbackParameters;
    }

    /* JADX INFO: renamed from: c */
    public void m34033c() {
        if (this.f40815c) {
            return;
        }
        this.f40817f = this.f40814b.elapsedRealtime();
        this.f40815c = true;
    }

    /* JADX INFO: renamed from: d */
    public void m34034d() {
        if (this.f40815c) {
            m34032a(getPositionUs());
            this.f40815c = false;
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        return this.f40818g;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public long getPositionUs() {
        long j3 = this.f40816d;
        if (!this.f40815c) {
            return j3;
        }
        long jElapsedRealtime = this.f40814b.elapsedRealtime() - this.f40817f;
        PlaybackParameters playbackParameters = this.f40818g;
        return j3 + (playbackParameters.f39299b == 1.0f ? Util.m32936G0(jElapsedRealtime) : playbackParameters.m32146b(jElapsedRealtime));
    }
}
