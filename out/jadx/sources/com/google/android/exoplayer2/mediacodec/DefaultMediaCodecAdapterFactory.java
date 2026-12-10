package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class DefaultMediaCodecAdapterFactory implements MediaCodecAdapter.Factory {

    /* JADX INFO: renamed from: a */
    private int f76419a;

    /* JADX INFO: renamed from: b */
    private boolean f76420b;

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.Factory
    /* JADX INFO: renamed from: a */
    public MediaCodecAdapter mo70057a(MediaCodecAdapter.Configuration configuration) {
        int i3;
        int i4 = Util.f80617a;
        if (i4 < 23 || ((i3 = this.f76419a) != 1 && (i3 != 0 || i4 < 31))) {
            return new SynchronousMediaCodecAdapter.Factory().mo70057a(configuration);
        }
        int iM73774k = MimeTypes.m73774k(configuration.f76428c.f73597n);
        Log.m73739f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + Util.m74031h0(iM73774k));
        return new AsynchronousMediaCodecAdapter.Factory(iM73774k, this.f76420b).mo70057a(configuration);
    }
}
