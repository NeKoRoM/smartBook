package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class MediaCodecDecoderException extends DecoderException {

    /* JADX INFO: renamed from: b */
    public final MediaCodecInfo f76432b;

    /* JADX INFO: renamed from: c */
    public final String f76433c;

    public MediaCodecDecoderException(Throwable th, MediaCodecInfo mediaCodecInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoder failed: ");
        sb.append(mediaCodecInfo == null ? null : mediaCodecInfo.f76434a);
        super(sb.toString(), th);
        this.f76432b = mediaCodecInfo;
        this.f76433c = Util.f80617a >= 21 ? m70112a(th) : null;
    }

    /* JADX INFO: renamed from: a */
    private static String m70112a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
