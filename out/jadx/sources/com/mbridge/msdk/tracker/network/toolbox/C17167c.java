package com.mbridge.msdk.tracker.network.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C17167c {

    /* JADX INFO: renamed from: a */
    protected static final Comparator<byte[]> f125647a = new Comparator<byte[]>() { // from class: com.mbridge.msdk.tracker.network.toolbox.c.1
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    };

    /* JADX INFO: renamed from: b */
    private final List<byte[]> f125648b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final List<byte[]> f125649c = new ArrayList(64);

    /* JADX INFO: renamed from: d */
    private int f125650d = 0;

    /* JADX INFO: renamed from: e */
    private final int f125651e;

    public C17167c(int i3) {
        this.f125651e = i3;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m114732a() {
        while (this.f125650d > this.f125651e) {
            byte[] bArrRemove = this.f125648b.remove(0);
            this.f125649c.remove(bArrRemove);
            this.f125650d -= bArrRemove.length;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m114733a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f125651e) {
                this.f125648b.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f125649c, bArr, f125647a);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f125649c.add(iBinarySearch, bArr);
                this.f125650d += bArr.length;
                m114732a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized byte[] m114734a(int i3) {
        for (int i4 = 0; i4 < this.f125649c.size(); i4++) {
            byte[] bArr = this.f125649c.get(i4);
            if (bArr.length >= i3) {
                this.f125650d -= bArr.length;
                this.f125649c.remove(i4);
                this.f125648b.remove(bArr);
                return bArr;
            }
        }
        return new byte[i3];
    }
}
