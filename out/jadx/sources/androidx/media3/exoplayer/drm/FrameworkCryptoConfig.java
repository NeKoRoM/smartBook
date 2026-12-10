package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class FrameworkCryptoConfig implements CryptoConfig {

    /* JADX INFO: renamed from: d */
    public static final boolean f41623d;

    /* JADX INFO: renamed from: a */
    public final UUID f41624a;

    /* JADX INFO: renamed from: b */
    public final byte[] f41625b;

    /* JADX INFO: renamed from: c */
    public final boolean f41626c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z2;
        if ("Amazon".equals(Util.f39945c)) {
            String str = Util.f39946d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        f41623d = z2;
    }

    public FrameworkCryptoConfig(UUID uuid, byte[] bArr, boolean z2) {
        this.f41624a = uuid;
        this.f41625b = bArr;
        this.f41626c = z2;
    }
}
