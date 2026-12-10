package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public class ForwardingAudioSink implements AudioSink {

    /* JADX INFO: renamed from: a */
    private final AudioSink f41420a;

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: a */
    public boolean mo34590a(Format format) {
        return this.f41420a.mo34590a(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: b */
    public void mo34591b(PlaybackParameters playbackParameters) {
        this.f41420a.mo34591b(playbackParameters);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: c */
    public void mo34592c() {
        this.f41420a.mo34592c();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: d */
    public void mo34593d(AudioDeviceInfo audioDeviceInfo) {
        this.f41420a.mo34593d(audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void disableTunneling() {
        this.f41420a.disableTunneling();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: e */
    public boolean mo34594e(ByteBuffer byteBuffer, long j3, int i3) {
        return this.f41420a.mo34594e(byteBuffer, j3, i3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: f */
    public void mo34595f(long j3) {
        this.f41420a.mo34595f(j3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        this.f41420a.flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: g */
    public void mo34596g(boolean z2) {
        this.f41420a.mo34596g(z2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long getCurrentPositionUs(boolean z2) {
        return this.f41420a.getCurrentPositionUs(z2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public PlaybackParameters getPlaybackParameters() {
        return this.f41420a.getPlaybackParameters();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: h */
    public void mo34597h(AudioAttributes audioAttributes) {
        this.f41420a.mo34597h(audioAttributes);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void handleDiscontinuity() {
        this.f41420a.handleDiscontinuity();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean hasPendingData() {
        return this.f41420a.hasPendingData();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: i */
    public void mo34598i(AudioSink.Listener listener) {
        this.f41420a.mo34598i(listener);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean isEnded() {
        return this.f41420a.isEnded();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: j */
    public void mo34599j(int i3) {
        this.f41420a.mo34599j(i3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: k */
    public void mo34600k(Format format, int i3, int[] iArr) {
        this.f41420a.mo34600k(format, i3, iArr);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: l */
    public int mo34601l(Format format) {
        return this.f41420a.mo34601l(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: m */
    public void mo34602m(AuxEffectInfo auxEffectInfo) {
        this.f41420a.mo34602m(auxEffectInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: n */
    public void mo34603n(Clock clock) {
        this.f41420a.mo34603n(clock);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: o */
    public AudioOffloadSupport mo34604o(Format format) {
        return this.f41420a.mo34604o(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: p */
    public void mo34605p(int i3, int i4) {
        this.f41420a.mo34605p(i3, i4);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void pause() {
        this.f41420a.pause();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void play() {
        this.f41420a.play();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void playToEndOfStream() {
        this.f41420a.playToEndOfStream();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: q */
    public void mo34606q(PlayerId playerId) {
        this.f41420a.mo34606q(playerId);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public /* synthetic */ void release() {
        AbstractC2743p.m34852a(this);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void reset() {
        this.f41420a.reset();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setAudioSessionId(int i3) {
        this.f41420a.setAudioSessionId(i3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setVolume(float f3) {
        this.f41420a.setVolume(f3);
    }
}
