package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.PlaybackParameters;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class StandaloneMediaClock implements MediaClock {

    /* JADX INFO: renamed from: b */
    private final Clock f80596b;

    /* JADX INFO: renamed from: c */
    private boolean f80597c;

    /* JADX INFO: renamed from: d */
    private long f80598d;

    /* JADX INFO: renamed from: f */
    private long f80599f;

    /* JADX INFO: renamed from: g */
    private PlaybackParameters f80600g;

    /* JADX INFO: renamed from: a */
    public void m73916a(long j3) {
        this.f80598d = j3;
        if (this.f80597c) {
            this.f80599f = this.f80596b.elapsedRealtime();
        }
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* JADX INFO: renamed from: b */
    public void mo67248b(PlaybackParameters playbackParameters) {
        if (this.f80597c) {
            m73916a(getPositionUs());
        }
        this.f80600g = playbackParameters;
    }

    /* JADX INFO: renamed from: c */
    public void m73917c() {
        if (this.f80597c) {
            return;
        }
        this.f80599f = this.f80596b.elapsedRealtime();
        this.f80597c = true;
    }

    /* JADX INFO: renamed from: d */
    public void m73918d() {
        if (this.f80597c) {
            m73916a(getPositionUs());
            this.f80597c = false;
        }
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        return this.f80600g;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
        long j3 = this.f80598d;
        if (!this.f80597c) {
            return j3;
        }
        long jElapsedRealtime = this.f80596b.elapsedRealtime() - this.f80599f;
        PlaybackParameters playbackParameters = this.f80600g;
        return j3 + (playbackParameters.f74015b == 1.0f ? Util.m73960B0(jElapsedRealtime) : playbackParameters.m68002b(jElapsedRealtime));
    }
}
