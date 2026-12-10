package androidx.media3.decoder;

import android.media.MediaCodec;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class CryptoInfo {

    /* JADX INFO: renamed from: a */
    public byte[] f40311a;

    /* JADX INFO: renamed from: b */
    public byte[] f40312b;

    /* JADX INFO: renamed from: c */
    public int f40313c;

    /* JADX INFO: renamed from: d */
    public int[] f40314d;

    /* JADX INFO: renamed from: e */
    public int[] f40315e;

    /* JADX INFO: renamed from: f */
    public int f40316f;

    /* JADX INFO: renamed from: g */
    public int f40317g;

    /* JADX INFO: renamed from: h */
    public int f40318h;

    /* JADX INFO: renamed from: i */
    private final MediaCodec.CryptoInfo f40319i;

    /* JADX INFO: renamed from: j */
    private final PatternHolderV24 f40320j;

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static final class PatternHolderV24 {

        /* JADX INFO: renamed from: a */
        private final MediaCodec.CryptoInfo f40321a;

        /* JADX INFO: renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f40322b;

        private PatternHolderV24(MediaCodec.CryptoInfo cryptoInfo) {
            this.f40321a = cryptoInfo;
            this.f40322b = AbstractC2570c.m33394a(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m33364b(int i3, int i4) {
            this.f40322b.set(i3, i4);
            this.f40321a.setPattern(this.f40322b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CryptoInfo() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f40319i = cryptoInfo;
        this.f40320j = Util.f39943a >= 24 ? new PatternHolderV24(cryptoInfo) : null;
    }

    /* JADX INFO: renamed from: a */
    public MediaCodec.CryptoInfo m33360a() {
        return this.f40319i;
    }

    /* JADX INFO: renamed from: b */
    public void m33361b(int i3) {
        if (i3 == 0) {
            return;
        }
        if (this.f40314d == null) {
            int[] iArr = new int[1];
            this.f40314d = iArr;
            this.f40319i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f40314d;
        iArr2[0] = iArr2[0] + i3;
    }

    /* JADX INFO: renamed from: c */
    public void m33362c(int i3, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i4, int i5, int i6) {
        this.f40316f = i3;
        this.f40314d = iArr;
        this.f40315e = iArr2;
        this.f40312b = bArr;
        this.f40311a = bArr2;
        this.f40313c = i4;
        this.f40317g = i5;
        this.f40318h = i6;
        MediaCodec.CryptoInfo cryptoInfo = this.f40319i;
        cryptoInfo.numSubSamples = i3;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i4;
        if (Util.f39943a >= 24) {
            ((PatternHolderV24) Assertions.m32644e(this.f40320j)).m33364b(i5, i6);
        }
    }
}
