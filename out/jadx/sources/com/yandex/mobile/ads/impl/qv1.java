package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class qv1 implements InterfaceC21568et {

    /* JADX INFO: renamed from: a */
    private final InterfaceC21568et f157464a;

    /* JADX INFO: renamed from: b */
    private long f157465b;

    /* JADX INFO: renamed from: c */
    private Uri f157466c = Uri.EMPTY;

    public qv1(InterfaceC21568et interfaceC21568et) {
        this.f157464a = (InterfaceC21568et) C21988le.m138527a(interfaceC21568et);
        Collections.emptyMap();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws IOException {
        this.f157466c = c21884jt.f154280a;
        Collections.emptyMap();
        long jMo135066a = this.f157464a.mo135066a(c21884jt);
        Uri uri = this.f157464a.getUri();
        uri.getClass();
        this.f157466c = uri;
        this.f157464a.getResponseHeaders();
        return jMo135066a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final void mo135983a(uz1 uz1Var) {
        uz1Var.getClass();
        this.f157464a.mo135983a(uz1Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() throws IOException {
        this.f157464a.close();
    }

    /* JADX INFO: renamed from: e */
    public final long m140170e() {
        return this.f157465b;
    }

    /* JADX INFO: renamed from: f */
    public final Uri m140171f() {
        return this.f157466c;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f157464a.getResponseHeaders();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return this.f157464a.getUri();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.f157464a.read(bArr, i3, i4);
        if (i5 != -1) {
            this.f157465b += (long) i5;
        }
        return i5;
    }
}
