package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class y10 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final y10 f161177c = new y10(1, "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCznqFqHos01bT613or9cQ8OWXEB0nvx8UZ//V75T+fb1IDn1/lPBwGY/OK5RfQYuqeIKoKasqfwtRo3sr8dJ+SDm29Brh3lV9r+apohla+GIAyYd5wcJugMfVH5z9SBxh19ukg+GiIvvDpmgi0M8gNVo6Nk21tkEgFxc9FfdT/HwIDAQAB");

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f161178a;

    /* JADX INFO: renamed from: b */
    private final int f161179b;

    public y10(int i3, @NotNull String publicKey) {
        Intrinsics.m151744j(publicKey, "publicKey");
        this.f161178a = publicKey;
        this.f161179b = i3;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m142950b() {
        return this.f161178a;
    }

    /* JADX INFO: renamed from: c */
    public final int m142951c() {
        return this.f161179b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m142952d() {
        return this.f161178a;
    }

    /* JADX INFO: renamed from: e */
    public final int m142953e() {
        return this.f161179b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y10)) {
            return false;
        }
        y10 y10Var = (y10) obj;
        return Intrinsics.m151739e(this.f161178a, y10Var.f161178a) && this.f161179b == y10Var.f161179b;
    }

    public final int hashCode() {
        return this.f161179b + (this.f161178a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "EncryptionParameters(publicKey=" + this.f161178a + ", version=" + this.f161179b + ")";
    }
}
