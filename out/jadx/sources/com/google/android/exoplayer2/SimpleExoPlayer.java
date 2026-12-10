package com.google.android.exoplayer2;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.video.VideoSize;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class SimpleExoPlayer extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {

    /* JADX INFO: renamed from: b */
    private final ExoPlayerImpl f74202b;

    /* JADX INFO: renamed from: c */
    private final ConditionVariable f74203c;

    @Deprecated
    public static final class Builder {
    }

    /* JADX INFO: renamed from: L */
    private void m68239L() {
        this.f74203c.m73628c();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: A */
    public long mo67372A() {
        m68239L();
        return this.f74202b.mo67372A();
    }

    @Override // com.google.android.exoplayer2.BasePlayer
    /* JADX INFO: renamed from: F */
    public void mo67196F(int i3, long j3, int i4, boolean z2) {
        m68239L();
        this.f74202b.mo67196F(i3, j3, i4, z2);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public ExoPlaybackException mo67381c() {
        m68239L();
        return this.f74202b.mo67381c();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: a */
    public void mo67379a(int i3, int i4) {
        m68239L();
        this.f74202b.mo67379a(i3, i4);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: b */
    public void mo67380b(PlaybackParameters playbackParameters) {
        m68239L();
        this.f74202b.mo67380b(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
        m68239L();
        this.f74202b.clearVideoSurfaceView(surfaceView);
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoTextureView(TextureView textureView) {
        m68239L();
        this.f74202b.clearVideoTextureView(textureView);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* JADX INFO: renamed from: e */
    public DecoderCounters mo67271e() {
        m68239L();
        return this.f74202b.mo67271e();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* JADX INFO: renamed from: f */
    public DecoderCounters mo67272f() {
        m68239L();
        return this.f74202b.mo67272f();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentPosition() {
        m68239L();
        return this.f74202b.getContentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdGroupIndex() {
        m68239L();
        return this.f74202b.getCurrentAdGroupIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdIndexInAdGroup() {
        m68239L();
        return this.f74202b.getCurrentAdIndexInAdGroup();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentMediaItemIndex() {
        m68239L();
        return this.f74202b.getCurrentMediaItemIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        m68239L();
        return this.f74202b.getCurrentPeriodIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        m68239L();
        return this.f74202b.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public Timeline getCurrentTimeline() {
        m68239L();
        return this.f74202b.getCurrentTimeline();
    }

    @Override // com.google.android.exoplayer2.Player
    public Tracks getCurrentTracks() {
        m68239L();
        return this.f74202b.getCurrentTracks();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        m68239L();
        return this.f74202b.getDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        m68239L();
        return this.f74202b.getPlayWhenReady();
    }

    @Override // com.google.android.exoplayer2.Player
    public PlaybackParameters getPlaybackParameters() {
        m68239L();
        return this.f74202b.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        m68239L();
        return this.f74202b.getPlaybackState();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackSuppressionReason() {
        m68239L();
        return this.f74202b.getPlaybackSuppressionReason();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        m68239L();
        return this.f74202b.getRepeatMode();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getShuffleModeEnabled() {
        m68239L();
        return this.f74202b.getShuffleModeEnabled();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getTotalBufferedDuration() {
        m68239L();
        return this.f74202b.getTotalBufferedDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    public float getVolume() {
        m68239L();
        return this.f74202b.getVolume();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* JADX INFO: renamed from: h */
    public Format mo67273h() {
        m68239L();
        return this.f74202b.mo67273h();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* JADX INFO: renamed from: i */
    public Format mo67274i() {
        m68239L();
        return this.f74202b.mo67274i();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlayingAd() {
        m68239L();
        return this.f74202b.isPlayingAd();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: j */
    public void mo67382j(Player.Listener listener) {
        m68239L();
        this.f74202b.mo67382j(listener);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: l */
    public TrackSelectionParameters mo67383l() {
        m68239L();
        return this.f74202b.mo67383l();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: m */
    public long mo67384m() {
        m68239L();
        return this.f74202b.mo67384m();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: n */
    public long mo67385n() {
        m68239L();
        return this.f74202b.mo67385n();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: o */
    public void mo67386o(TrackSelectionParameters trackSelectionParameters) {
        m68239L();
        this.f74202b.mo67386o(trackSelectionParameters);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: p */
    public long mo67387p() {
        m68239L();
        return this.f74202b.mo67387p();
    }

    @Override // com.google.android.exoplayer2.Player
    public void prepare() {
        m68239L();
        this.f74202b.prepare();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: s */
    public CueGroup mo67388s() {
        m68239L();
        return this.f74202b.mo67388s();
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean z2) {
        m68239L();
        this.f74202b.setPlayWhenReady(z2);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(int i3) {
        m68239L();
        this.f74202b.setRepeatMode(i3);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setShuffleModeEnabled(boolean z2) {
        m68239L();
        this.f74202b.setShuffleModeEnabled(z2);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        m68239L();
        this.f74202b.setVideoSurfaceView(surfaceView);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoTextureView(TextureView textureView) {
        m68239L();
        this.f74202b.setVideoTextureView(textureView);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVolume(float f3) {
        m68239L();
        this.f74202b.setVolume(f3);
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop() {
        m68239L();
        this.f74202b.stop();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: t */
    public Looper mo67389t() {
        m68239L();
        return this.f74202b.mo67389t();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: v */
    public Player.Commands mo67390v() {
        m68239L();
        return this.f74202b.mo67390v();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: w */
    public VideoSize mo67391w() {
        m68239L();
        return this.f74202b.mo67391w();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: x */
    public void mo67392x(Player.Listener listener) {
        m68239L();
        this.f74202b.mo67392x(listener);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: z */
    public MediaMetadata mo67393z() {
        m68239L();
        return this.f74202b.mo67393z();
    }
}
