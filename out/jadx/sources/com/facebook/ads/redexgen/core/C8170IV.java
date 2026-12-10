package com.facebook.ads.redexgen.core;

import android.media.MediaCodec;
import android.os.Handler;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.IV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8170IV implements MediaCodec.OnFrameRenderedListener {
    public final /* synthetic */ C72693F A00;

    public C8170IV(C72693F c72693f, MediaCodec mediaCodec) {
        this.A00 = c72693f;
        mediaCodec.setOnFrameRenderedListener(this, new Handler());
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j3, long j4) {
        if (this != this.A00.A00) {
            return;
        }
        this.A00.A1S();
    }
}
