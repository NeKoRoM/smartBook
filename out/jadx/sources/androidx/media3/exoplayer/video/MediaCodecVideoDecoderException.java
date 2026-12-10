package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {

    /* JADX INFO: renamed from: d */
    public final int f43692d;

    /* JADX INFO: renamed from: f */
    public final boolean f43693f;

    public MediaCodecVideoDecoderException(Throwable th, MediaCodecInfo mediaCodecInfo, Surface surface) {
        super(th, mediaCodecInfo);
        this.f43692d = System.identityHashCode(surface);
        this.f43693f = surface == null || surface.isValid();
    }
}
