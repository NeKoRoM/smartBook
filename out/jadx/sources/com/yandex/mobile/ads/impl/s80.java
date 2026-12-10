package com.yandex.mobile.ads.impl;

import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class s80 implements InterfaceC22338qs {

    /* JADX INFO: renamed from: d */
    public static final boolean f158256d;

    /* JADX INFO: renamed from: a */
    public final UUID f158257a;

    /* JADX INFO: renamed from: b */
    public final byte[] f158258b;

    /* JADX INFO: renamed from: c */
    public final boolean f158259c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z2;
        if ("Amazon".equals(u12.f159071c)) {
            String str = u12.f159072d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        f158256d = z2;
    }

    public s80(UUID uuid, byte[] bArr, boolean z2) {
        this.f158257a = uuid;
        this.f158258b = bArr;
        this.f158259c = z2;
    }
}
