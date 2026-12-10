package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class lx1 implements InterfaceC21568et {

    /* JADX INFO: renamed from: a */
    private final InterfaceC21568et f155263a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC21501dt f155264b;

    /* JADX INFO: renamed from: c */
    private boolean f155265c;

    /* JADX INFO: renamed from: d */
    private long f155266d;

    public lx1(InterfaceC21568et interfaceC21568et, C22322qk c22322qk) {
        this.f155263a = (InterfaceC21568et) C21988le.m138527a(interfaceC21568et);
        this.f155264b = (InterfaceC21501dt) C21988le.m138527a(c22322qk);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws IOException {
        long jMo135066a = this.f155263a.mo135066a(c21884jt);
        this.f155266d = jMo135066a;
        if (jMo135066a == 0) {
            return 0L;
        }
        if (c21884jt.f154286g == -1 && jMo135066a != -1) {
            c21884jt = c21884jt.m137834a(jMo135066a);
        }
        this.f155265c = true;
        this.f155264b.mo135560a(c21884jt);
        return this.f155266d;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final void mo135983a(uz1 uz1Var) {
        uz1Var.getClass();
        this.f155263a.mo135983a(uz1Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() throws IOException {
        try {
            this.f155263a.close();
        } finally {
            if (this.f155265c) {
                this.f155265c = false;
                this.f155264b.close();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f155263a.getResponseHeaders();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return this.f155263a.getUri();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f155266d == 0) {
            return -1;
        }
        int i5 = this.f155263a.read(bArr, i3, i4);
        if (i5 > 0) {
            this.f155264b.write(bArr, i3, i5);
            long j3 = this.f155266d;
            if (j3 != -1) {
                this.f155266d = j3 - ((long) i5);
            }
        }
        return i5;
    }
}
