package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.util.Util;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class FrameworkCryptoConfig implements CryptoConfig {

    /* JADX INFO: renamed from: d */
    public static final boolean f75175d;

    /* JADX INFO: renamed from: a */
    public final UUID f75176a;

    /* JADX INFO: renamed from: b */
    public final byte[] f75177b;

    /* JADX INFO: renamed from: c */
    public final boolean f75178c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z2;
        if ("Amazon".equals(Util.f80619c)) {
            String str = Util.f80620d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        f75175d = z2;
    }

    public FrameworkCryptoConfig(UUID uuid, byte[] bArr, boolean z2) {
        this.f75176a = uuid;
        this.f75177b = bArr;
        this.f75178c = z2;
    }
}
