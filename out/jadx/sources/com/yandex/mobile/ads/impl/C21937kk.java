package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kk */
/* JADX INFO: loaded from: classes8.dex */
public final class C21937kk {

    /* JADX INFO: renamed from: e */
    protected static final Comparator<byte[]> f154700e = new a();

    /* JADX INFO: renamed from: a */
    private final ArrayList f154701a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final ArrayList f154702b = new ArrayList(64);

    /* JADX INFO: renamed from: c */
    private int f154703c = 0;

    /* JADX INFO: renamed from: d */
    private final int f154704d = 4096;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kk$a */
    final class a implements Comparator<byte[]> {
        a() {
        }

        @Override // java.util.Comparator
        public final int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m138267a() {
        while (this.f154703c > this.f154704d) {
            byte[] bArr = (byte[]) this.f154701a.remove(0);
            this.f154702b.remove(bArr);
            this.f154703c -= bArr.length;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138268a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f154704d) {
                this.f154701a.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f154702b, bArr, f154700e);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f154702b.add(iBinarySearch, bArr);
                this.f154703c += bArr.length;
                m138267a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized byte[] m138269a(int i3) {
        for (int i4 = 0; i4 < this.f154702b.size(); i4++) {
            byte[] bArr = (byte[]) this.f154702b.get(i4);
            if (bArr.length >= i3) {
                this.f154703c -= bArr.length;
                this.f154702b.remove(i4);
                this.f154701a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i3];
    }
}
