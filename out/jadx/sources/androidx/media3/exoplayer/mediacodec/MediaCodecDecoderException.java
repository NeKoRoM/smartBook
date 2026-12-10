package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public class MediaCodecDecoderException extends DecoderException {

    /* JADX INFO: renamed from: b */
    public final MediaCodecInfo f42170b;

    /* JADX INFO: renamed from: c */
    public final String f42171c;

    public MediaCodecDecoderException(Throwable th, MediaCodecInfo mediaCodecInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoder failed: ");
        sb.append(mediaCodecInfo == null ? null : mediaCodecInfo.f42172a);
        super(sb.toString(), th);
        this.f42170b = mediaCodecInfo;
        this.f42171c = Util.f39943a >= 21 ? m35461a(th) : null;
    }

    /* JADX INFO: renamed from: a */
    private static String m35461a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
