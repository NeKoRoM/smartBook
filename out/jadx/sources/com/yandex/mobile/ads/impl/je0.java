package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
final class je0 implements InterfaceC21568et {

    /* JADX INFO: renamed from: a */
    private final InterfaceC21568et f154177a;

    /* JADX INFO: renamed from: b */
    private final int f154178b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC21864a f154179c;

    /* JADX INFO: renamed from: d */
    private final byte[] f154180d;

    /* JADX INFO: renamed from: e */
    private int f154181e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.je0$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface InterfaceC21864a {
    }

    public je0(qv1 qv1Var, int i3, InterfaceC21864a interfaceC21864a) {
        C21988le.m138531a(i3 > 0);
        this.f154177a = qv1Var;
        this.f154178b = i3;
        this.f154179c = interfaceC21864a;
        this.f154180d = new byte[1];
        this.f154181e = i3;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final void mo135983a(uz1 uz1Var) {
        uz1Var.getClass();
        this.f154177a.mo135983a(uz1Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f154177a.getResponseHeaders();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return this.f154177a.getUri();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f154181e == 0) {
            int i5 = 0;
            if (this.f154177a.read(this.f154180d, 0, 1) != -1) {
                int i6 = (this.f154180d[0] & 255) << 4;
                if (i6 != 0) {
                    byte[] bArr2 = new byte[i6];
                    int i7 = i6;
                    while (i7 > 0) {
                        int i8 = this.f154177a.read(bArr2, i5, i7);
                        if (i8 != -1) {
                            i5 += i8;
                            i7 -= i8;
                        }
                    }
                    while (i6 > 0 && bArr2[i6 - 1] == 0) {
                        i6--;
                    }
                    if (i6 > 0) {
                        ((xf1.C22756a) this.f154179c).m142767a(new ca1(i6, bArr2));
                    }
                }
                this.f154181e = this.f154178b;
            }
            return -1;
        }
        int i9 = this.f154177a.read(bArr, i3, Math.min(this.f154181e, i4));
        if (i9 != -1) {
            this.f154181e -= i9;
        }
        return i9;
    }
}
