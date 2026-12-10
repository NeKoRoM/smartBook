package androidx.media3.exoplayer;

import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
@Deprecated
public class SimpleExoPlayer extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {

    /* JADX INFO: renamed from: b */
    private final ExoPlayerImpl f40812b;

    /* JADX INFO: renamed from: c */
    private final ConditionVariable f40813c;

    @Deprecated
    public static final class Builder {
    }

    /* JADX INFO: renamed from: r */
    private void m34030r() {
        this.f40813c.m32682c();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: a */
    public void mo32148a(int i3, int i4) {
        m34030r();
        this.f40812b.mo32148a(i3, i4);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: e */
    public DecoderCounters mo33508e() {
        m34030r();
        return this.f40812b.mo33508e();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: f */
    public DecoderCounters mo33509f() {
        m34030r();
        return this.f40812b.mo33509f();
    }

    @Override // androidx.media3.common.Player
    public long getContentPosition() {
        m34030r();
        return this.f40812b.getContentPosition();
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdGroupIndex() {
        m34030r();
        return this.f40812b.getCurrentAdGroupIndex();
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdIndexInAdGroup() {
        m34030r();
        return this.f40812b.getCurrentAdIndexInAdGroup();
    }

    @Override // androidx.media3.common.Player
    public int getCurrentMediaItemIndex() {
        m34030r();
        return this.f40812b.getCurrentMediaItemIndex();
    }

    @Override // androidx.media3.common.Player
    public int getCurrentPeriodIndex() {
        m34030r();
        return this.f40812b.getCurrentPeriodIndex();
    }

    @Override // androidx.media3.common.Player
    public long getCurrentPosition() {
        m34030r();
        return this.f40812b.getCurrentPosition();
    }

    @Override // androidx.media3.common.Player
    public Timeline getCurrentTimeline() {
        m34030r();
        return this.f40812b.getCurrentTimeline();
    }

    @Override // androidx.media3.common.Player
    public Tracks getCurrentTracks() {
        m34030r();
        return this.f40812b.getCurrentTracks();
    }

    @Override // androidx.media3.common.Player
    public long getDuration() {
        m34030r();
        return this.f40812b.getDuration();
    }

    @Override // androidx.media3.common.Player
    public boolean getPlayWhenReady() {
        m34030r();
        return this.f40812b.getPlayWhenReady();
    }

    @Override // androidx.media3.common.Player
    public PlaybackParameters getPlaybackParameters() {
        m34030r();
        return this.f40812b.getPlaybackParameters();
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackState() {
        m34030r();
        return this.f40812b.getPlaybackState();
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackSuppressionReason() {
        m34030r();
        return this.f40812b.getPlaybackSuppressionReason();
    }

    @Override // androidx.media3.common.Player
    public int getRepeatMode() {
        m34030r();
        return this.f40812b.getRepeatMode();
    }

    @Override // androidx.media3.common.Player
    public boolean getShuffleModeEnabled() {
        m34030r();
        return this.f40812b.getShuffleModeEnabled();
    }

    @Override // androidx.media3.common.Player
    public long getTotalBufferedDuration() {
        m34030r();
        return this.f40812b.getTotalBufferedDuration();
    }

    @Override // androidx.media3.common.Player
    public float getVolume() {
        m34030r();
        return this.f40812b.getVolume();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: h */
    public Format mo33510h() {
        m34030r();
        return this.f40812b.mo33510h();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: i */
    public Format mo33511i() {
        m34030r();
        return this.f40812b.mo33511i();
    }

    @Override // androidx.media3.common.Player
    public boolean isPlayingAd() {
        m34030r();
        return this.f40812b.isPlayingAd();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: j */
    public void mo33512j(MediaSource mediaSource, boolean z2) {
        m34030r();
        this.f40812b.mo33512j(mediaSource, z2);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: k */
    public void mo31918k(Player.Listener listener) {
        m34030r();
        this.f40812b.mo31918k(listener);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: l */
    public void mo31919l(Player.Listener listener) {
        m34030r();
        this.f40812b.mo31919l(listener);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: m */
    public void mo33513m(MediaSource mediaSource) {
        m34030r();
        this.f40812b.mo33513m(mediaSource);
    }

    @Override // androidx.media3.common.BasePlayer
    /* JADX INFO: renamed from: p */
    public void mo31779p(int i3, long j3, int i4, boolean z2) {
        m34030r();
        this.f40812b.mo31779p(i3, j3, i4, z2);
    }

    @Override // androidx.media3.common.Player
    public void prepare() {
        m34030r();
        this.f40812b.prepare();
    }

    @Override // androidx.media3.common.Player
    public void release() {
        m34030r();
        this.f40812b.release();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ExoPlaybackException mo31917c() {
        m34030r();
        return this.f40812b.mo31917c();
    }

    @Override // androidx.media3.common.Player
    public void setPlayWhenReady(boolean z2) {
        m34030r();
        this.f40812b.setPlayWhenReady(z2);
    }

    @Override // androidx.media3.common.Player
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        m34030r();
        this.f40812b.setVideoSurfaceView(surfaceView);
    }

    @Override // androidx.media3.common.Player
    public void setVideoTextureView(TextureView textureView) {
        m34030r();
        this.f40812b.setVideoTextureView(textureView);
    }

    @Override // androidx.media3.common.Player
    public void setVolume(float f3) {
        m34030r();
        this.f40812b.setVolume(f3);
    }

    @Override // androidx.media3.common.Player
    public void stop() {
        m34030r();
        this.f40812b.stop();
    }
}
