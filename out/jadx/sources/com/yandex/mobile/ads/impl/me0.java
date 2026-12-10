package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.monetization.ads.exo.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class me0 {

    /* JADX INFO: renamed from: a */
    private final ca1 f155471a = new ca1(10);

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Metadata m138850a(C21435cx c21435cx, @Nullable le0.InterfaceC21989a interfaceC21989a) throws IOException {
        Metadata metadataM138555a = null;
        int i3 = 0;
        while (true) {
            try {
                c21435cx.mo135105b(this.f155471a.m134762c(), 0, 10, false);
                this.f155471a.m134766e(0);
                if (this.f155471a.m134785w() != 4801587) {
                    break;
                }
                this.f155471a.m134768f(3);
                int iM134781s = this.f155471a.m134781s();
                int i4 = iM134781s + 10;
                if (metadataM138555a == null) {
                    byte[] bArr = new byte[i4];
                    System.arraycopy(this.f155471a.m134762c(), 0, bArr, 0, 10);
                    c21435cx.mo135105b(bArr, 10, iM134781s, false);
                    metadataM138555a = new le0(interfaceC21989a).m138555a(i4, bArr);
                } else {
                    c21435cx.m135100a(false, iM134781s);
                }
                i3 += i4;
            } catch (EOFException unused) {
            }
        }
        c21435cx.mo135108c();
        c21435cx.m135100a(false, i3);
        return metadataM138555a;
    }
}
