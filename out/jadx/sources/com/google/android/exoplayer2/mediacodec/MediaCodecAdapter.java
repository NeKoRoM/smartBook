package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public interface MediaCodecAdapter {

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Configuration {

        /* JADX INFO: renamed from: a */
        public final MediaCodecInfo f76426a;

        /* JADX INFO: renamed from: b */
        public final MediaFormat f76427b;

        /* JADX INFO: renamed from: c */
        public final Format f76428c;

        /* JADX INFO: renamed from: d */
        public final Surface f76429d;

        /* JADX INFO: renamed from: e */
        public final MediaCrypto f76430e;

        /* JADX INFO: renamed from: f */
        public final int f76431f;

        private Configuration(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, Surface surface, MediaCrypto mediaCrypto, int i3) {
            this.f76426a = mediaCodecInfo;
            this.f76427b = mediaFormat;
            this.f76428c = format;
            this.f76429d = surface;
            this.f76430e = mediaCrypto;
            this.f76431f = i3;
        }

        /* JADX INFO: renamed from: a */
        public static Configuration m70109a(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, MediaCrypto mediaCrypto) {
            return new Configuration(mediaCodecInfo, mediaFormat, format, null, mediaCrypto, 0);
        }

        /* JADX INFO: renamed from: b */
        public static Configuration m70110b(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, Surface surface, MediaCrypto mediaCrypto) {
            return new Configuration(mediaCodecInfo, mediaFormat, format, surface, mediaCrypto, 0);
        }
    }

    public interface Factory {
        /* JADX INFO: renamed from: a */
        MediaCodecAdapter mo70057a(Configuration configuration);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface OnFrameRenderedListener {
        /* JADX INFO: renamed from: a */
        void mo70111a(MediaCodecAdapter mediaCodecAdapter, long j3, long j4);
    }

    /* JADX INFO: renamed from: a */
    boolean mo70040a();

    /* JADX INFO: renamed from: b */
    void mo70041b(Bundle bundle);

    /* JADX INFO: renamed from: c */
    void mo70042c(int i3, long j3);

    /* JADX INFO: renamed from: d */
    int mo70043d(MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: renamed from: e */
    void mo70044e(int i3, boolean z2);

    /* JADX INFO: renamed from: f */
    MediaFormat mo70045f();

    void flush();

    /* JADX INFO: renamed from: g */
    ByteBuffer mo70046g(int i3);

    /* JADX INFO: renamed from: h */
    void mo70047h(Surface surface);

    /* JADX INFO: renamed from: i */
    void mo70048i(int i3, int i4, int i5, long j3, int i6);

    /* JADX INFO: renamed from: j */
    int mo70049j();

    /* JADX INFO: renamed from: k */
    ByteBuffer mo70050k(int i3);

    /* JADX INFO: renamed from: l */
    void mo70051l(int i3, int i4, CryptoInfo cryptoInfo, long j3, int i5);

    /* JADX INFO: renamed from: m */
    void mo70052m(OnFrameRenderedListener onFrameRenderedListener, Handler handler);

    void release();

    void setVideoScalingMode(int i3);
}
