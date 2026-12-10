package com.yandex.mobile.ads.impl;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lb */
/* JADX INFO: loaded from: classes3.dex */
public final class C21983lb {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f155030a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final byte[] f155031b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final byte[] f155032c;

    public C21983lb(@NotNull String algorithm, @NotNull byte[] password, @NotNull byte[] iV) {
        Intrinsics.m151744j(algorithm, "algorithm");
        Intrinsics.m151744j(password, "password");
        Intrinsics.m151744j(iV, "iV");
        this.f155030a = algorithm;
        this.f155031b = password;
        this.f155032c = iV;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final byte[] m138506a(@NotNull byte[] input) throws Exception {
        Intrinsics.m151744j(input, "input");
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f155031b, "AES");
        Cipher cipher = Cipher.getInstance(this.f155030a);
        cipher.init(1, secretKeySpec, new IvParameterSpec(this.f155032c));
        byte[] bArrDoFinal = cipher.doFinal(input);
        Intrinsics.m151743i(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }
}
