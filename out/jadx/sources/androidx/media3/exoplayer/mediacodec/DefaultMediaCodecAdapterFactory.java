package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class DefaultMediaCodecAdapterFactory implements MediaCodecAdapter.Factory {

    /* JADX INFO: renamed from: a */
    private int f42162a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f42163b;

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
    /* JADX INFO: renamed from: a */
    public MediaCodecAdapter mo35415a(MediaCodecAdapter.Configuration configuration) {
        int i3;
        int i4 = Util.f39943a;
        if (i4 < 23 || ((i3 = this.f42162a) != 1 && (i3 != 0 || i4 < 31))) {
            return new SynchronousMediaCodecAdapter.Factory().mo35415a(configuration);
        }
        int iM32123k = MimeTypes.m32123k(configuration.f42166c.f38947n);
        Log.m32764f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + Util.m33012m0(iM32123k));
        return new AsynchronousMediaCodecAdapter.Factory(iM32123k, this.f42163b).mo35415a(configuration);
    }
}
