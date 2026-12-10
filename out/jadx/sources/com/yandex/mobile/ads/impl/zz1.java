package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class zz1 {

    /* JADX INFO: renamed from: a */
    private final byte[] f162087a = new byte[10];

    /* JADX INFO: renamed from: b */
    private boolean f162088b;

    /* JADX INFO: renamed from: c */
    private int f162089c;

    /* JADX INFO: renamed from: d */
    private long f162090d;

    /* JADX INFO: renamed from: e */
    private int f162091e;

    /* JADX INFO: renamed from: f */
    private int f162092f;

    /* JADX INFO: renamed from: g */
    private int f162093g;

    /* JADX INFO: renamed from: a */
    public final void m143648a() {
        this.f162088b = false;
        this.f162089c = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m143649a(h40 h40Var) throws IOException {
        if (this.f162088b) {
            return;
        }
        h40Var.mo135099a(this.f162087a, 0, 10);
        h40Var.mo135108c();
        byte[] bArr = this.f162087a;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b3 = bArr[7];
            if ((b3 & 254) != 186) {
                return;
            }
            if ((40 << ((bArr[(b3 & 255) == 187 ? '\t' : '\b'] >> 4) & 7)) == 0) {
                return;
            }
            this.f162088b = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143650a(ty1 ty1Var, long j3, int i3, int i4, int i5, @Nullable ty1.C22530a c22530a) {
        if (!(this.f162093g <= i4 + i5)) {
            throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
        }
        if (this.f162088b) {
            int i6 = this.f162089c;
            int i7 = i6 + 1;
            this.f162089c = i7;
            if (i6 == 0) {
                this.f162090d = j3;
                this.f162091e = i3;
                this.f162092f = 0;
            }
            this.f162092f += i4;
            this.f162093g = i5;
            if (i7 >= 16) {
                m143651a(ty1Var, c22530a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143651a(ty1 ty1Var, @Nullable ty1.C22530a c22530a) {
        if (this.f162089c > 0) {
            ty1Var.mo136065a(this.f162090d, this.f162091e, this.f162092f, this.f162093g, c22530a);
            this.f162089c = 0;
        }
    }
}
