package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.UUID;

/* JADX INFO: loaded from: classes11.dex */
public final class sg1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sg1$a */
    /* JADX INFO: loaded from: classes6.dex */
    private static class C22446a {

        /* JADX INFO: renamed from: a */
        private final UUID f158345a;

        /* JADX INFO: renamed from: b */
        private final int f158346b;

        /* JADX INFO: renamed from: c */
        private final byte[] f158347c;

        public C22446a(UUID uuid, int i3, byte[] bArr) {
            this.f158345a = uuid;
            this.f158346b = i3;
            this.f158347c = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m140715a(byte[] bArr) {
        return m140717b(bArr) != null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static byte[] m140716a(UUID uuid, byte[] bArr) {
        C22446a c22446aM140717b = m140717b(bArr);
        if (c22446aM140717b == null) {
            return null;
        }
        if (uuid.equals(c22446aM140717b.f158345a)) {
            return c22446aM140717b.f158347c;
        }
        oo0.m139506d("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + c22446aM140717b.f158345a + ".");
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private static C22446a m140717b(byte[] bArr) {
        ca1 ca1Var = new ca1(bArr);
        if (ca1Var.m134765e() < 32) {
            return null;
        }
        ca1Var.m134766e(0);
        if (ca1Var.m134770h() != ca1Var.m134753a() + 4 || ca1Var.m134770h() != 1886614376) {
            return null;
        }
        int iM134770h = (ca1Var.m134770h() >> 24) & 255;
        if (iM134770h > 1) {
            hn0.m137068a("Unsupported pssh version: ", iM134770h, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(ca1Var.m134778p(), ca1Var.m134778p());
        if (iM134770h == 1) {
            ca1Var.m134768f(ca1Var.m134786x() * 16);
        }
        int iM134786x = ca1Var.m134786x();
        if (iM134786x != ca1Var.m134753a()) {
            return null;
        }
        byte[] bArr2 = new byte[iM134786x];
        ca1Var.m134758a(bArr2, 0, iM134786x);
        return new C22446a(uuid, iM134770h, bArr2);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static UUID m140718c(byte[] bArr) {
        C22446a c22446aM140717b = m140717b(bArr);
        if (c22446aM140717b == null) {
            return null;
        }
        return c22446aM140717b.f158345a;
    }

    /* JADX INFO: renamed from: d */
    public static int m140719d(byte[] bArr) {
        C22446a c22446aM140717b = m140717b(bArr);
        if (c22446aM140717b == null) {
            return -1;
        }
        return c22446aM140717b.f158346b;
    }
}
