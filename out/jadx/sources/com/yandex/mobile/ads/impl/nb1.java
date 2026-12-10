package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class nb1 implements InterfaceC21568et {

    /* JADX INFO: renamed from: a */
    public static final nb1 f155862a = new nb1();

    static {
        new InterfaceC21568et.a() { // from class: com.yandex.mobile.ads.impl.io2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21568et.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC21568et mo135984a() {
                return nb1.m139111e();
            }
        };
    }

    private nb1() {
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ nb1 m139111e() {
        return new nb1();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final void mo135983a(uz1 uz1Var) {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public /* synthetic */ Map getResponseHeaders() {
        return ck2.m134962a(this);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) {
        throw new UnsupportedOperationException();
    }
}
