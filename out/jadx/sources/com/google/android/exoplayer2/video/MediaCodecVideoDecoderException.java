package com.google.android.exoplayer2.video;

import android.view.Surface;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {

    /* JADX INFO: renamed from: d */
    public final int f80732d;

    /* JADX INFO: renamed from: f */
    public final boolean f80733f;

    public MediaCodecVideoDecoderException(Throwable th, MediaCodecInfo mediaCodecInfo, Surface surface) {
        super(th, mediaCodecInfo);
        this.f80732d = System.identityHashCode(surface);
        this.f80733f = surface == null || surface.isValid();
    }
}
