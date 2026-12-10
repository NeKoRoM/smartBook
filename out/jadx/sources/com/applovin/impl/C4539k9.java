package com.applovin.impl;

import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.k9 */
/* JADX INFO: loaded from: classes14.dex */
public final class C4539k9 implements InterfaceC5304y4 {

    /* JADX INFO: renamed from: d */
    public static final boolean f55728d;

    /* JADX INFO: renamed from: a */
    public final UUID f55729a;

    /* JADX INFO: renamed from: b */
    public final byte[] f55730b;

    /* JADX INFO: renamed from: c */
    public final boolean f55731c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z2;
        if ("Amazon".equals(AbstractC5288xp.f60489c)) {
            String str = AbstractC5288xp.f60490d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        f55728d = z2;
    }

    public C4539k9(UUID uuid, byte[] bArr, boolean z2) {
        this.f55729a = uuid;
        this.f55730b = bArr;
        this.f55731c = z2;
    }
}
