package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.CryptoInfo;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public interface MediaCodecAdapter {

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Configuration {

        /* JADX INFO: renamed from: a */
        public final MediaCodecInfo f42164a;

        /* JADX INFO: renamed from: b */
        public final MediaFormat f42165b;

        /* JADX INFO: renamed from: c */
        public final Format f42166c;

        /* JADX INFO: renamed from: d */
        public final Surface f42167d;

        /* JADX INFO: renamed from: e */
        public final MediaCrypto f42168e;

        /* JADX INFO: renamed from: f */
        public final int f42169f;

        private Configuration(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, Surface surface, MediaCrypto mediaCrypto, int i3) {
            this.f42164a = mediaCodecInfo;
            this.f42165b = mediaFormat;
            this.f42166c = format;
            this.f42167d = surface;
            this.f42168e = mediaCrypto;
            this.f42169f = i3;
        }

        /* JADX INFO: renamed from: a */
        public static Configuration m35458a(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, MediaCrypto mediaCrypto) {
            return new Configuration(mediaCodecInfo, mediaFormat, format, null, mediaCrypto, 0);
        }

        /* JADX INFO: renamed from: b */
        public static Configuration m35459b(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, Surface surface, MediaCrypto mediaCrypto) {
            return new Configuration(mediaCodecInfo, mediaFormat, format, surface, mediaCrypto, 0);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        MediaCodecAdapter mo35415a(Configuration configuration);
    }

    public interface OnFrameRenderedListener {
        /* JADX INFO: renamed from: a */
        void mo35460a(MediaCodecAdapter mediaCodecAdapter, long j3, long j4);
    }

    /* JADX INFO: renamed from: a */
    boolean mo35398a();

    /* JADX INFO: renamed from: b */
    void mo35399b(Bundle bundle);

    /* JADX INFO: renamed from: c */
    void mo35400c(int i3, long j3);

    /* JADX INFO: renamed from: d */
    int mo35401d(MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: renamed from: e */
    void mo35402e(int i3, boolean z2);

    /* JADX INFO: renamed from: f */
    MediaFormat mo35403f();

    void flush();

    /* JADX INFO: renamed from: g */
    ByteBuffer mo35404g(int i3);

    /* JADX INFO: renamed from: h */
    void mo35405h(Surface surface);

    /* JADX INFO: renamed from: i */
    void mo35406i(int i3, int i4, int i5, long j3, int i6);

    /* JADX INFO: renamed from: j */
    int mo35407j();

    /* JADX INFO: renamed from: k */
    ByteBuffer mo35408k(int i3);

    /* JADX INFO: renamed from: l */
    void mo35409l(OnFrameRenderedListener onFrameRenderedListener, Handler handler);

    /* JADX INFO: renamed from: m */
    void mo35410m(int i3, int i4, CryptoInfo cryptoInfo, long j3, int i5);

    void release();

    void setVideoScalingMode(int i3);
}
