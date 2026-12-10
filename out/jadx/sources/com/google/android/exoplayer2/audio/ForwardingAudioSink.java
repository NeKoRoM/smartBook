package com.google.android.exoplayer2.audio;

import android.media.AudioDeviceInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class ForwardingAudioSink implements AudioSink {

    /* JADX INFO: renamed from: a */
    private final AudioSink f74846a;

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: a */
    public boolean mo68743a(Format format) {
        return this.f74846a.mo68743a(format);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: b */
    public void mo68744b(PlaybackParameters playbackParameters) {
        this.f74846a.mo68744b(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: c */
    public void mo68745c() {
        this.f74846a.mo68745c();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: d */
    public void mo68746d(AudioDeviceInfo audioDeviceInfo) {
        this.f74846a.mo68746d(audioDeviceInfo);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void disableTunneling() {
        this.f74846a.disableTunneling();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: e */
    public boolean mo68747e(ByteBuffer byteBuffer, long j3, int i3) {
        return this.f74846a.mo68747e(byteBuffer, j3, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: f */
    public void mo68748f(long j3) {
        this.f74846a.mo68748f(j3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
        this.f74846a.flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: g */
    public void mo68749g(boolean z2) {
        this.f74846a.mo68749g(z2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long getCurrentPositionUs(boolean z2) {
        return this.f74846a.getCurrentPositionUs(z2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public PlaybackParameters getPlaybackParameters() {
        return this.f74846a.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: h */
    public void mo68750h(AudioAttributes audioAttributes) {
        this.f74846a.mo68750h(audioAttributes);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void handleDiscontinuity() {
        this.f74846a.handleDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean hasPendingData() {
        return this.f74846a.hasPendingData();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: i */
    public void mo68751i(PlayerId playerId) {
        this.f74846a.mo68751i(playerId);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean isEnded() {
        return this.f74846a.isEnded();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: j */
    public void mo68752j() {
        this.f74846a.mo68752j();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: k */
    public int mo68753k(Format format) {
        return this.f74846a.mo68753k(format);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: l */
    public void mo68754l(AuxEffectInfo auxEffectInfo) {
        this.f74846a.mo68754l(auxEffectInfo);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* JADX INFO: renamed from: m */
    public void mo68755m(Format format, int i3, int[] iArr) {
        this.f74846a.mo68755m(format, i3, iArr);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.f74846a.pause();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.f74846a.play();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void playToEndOfStream() {
        this.f74846a.playToEndOfStream();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public /* synthetic */ void release() {
        AbstractC9808m.m69023a(this);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        this.f74846a.reset();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAudioSessionId(int i3) {
        this.f74846a.setAudioSessionId(i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setVolume(float f3) {
        this.f74846a.setVolume(f3);
    }
}
