package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
final class dc2 implements kw1 {

    /* JADX INFO: renamed from: b */
    private final List<zb2> f151417b;

    /* JADX INFO: renamed from: c */
    private final long[] f151418c;

    /* JADX INFO: renamed from: d */
    private final long[] f151419d;

    public dc2(ArrayList arrayList) {
        this.f151417b = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f151418c = new long[arrayList.size() * 2];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            zb2 zb2Var = (zb2) arrayList.get(i3);
            int i4 = i3 * 2;
            long[] jArr = this.f151418c;
            jArr[i4] = zb2Var.f161867b;
            jArr[i4 + 1] = zb2Var.f161868c;
        }
        long[] jArr2 = this.f151418c;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f151419d = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m135354a(zb2 zb2Var, zb2 zb2Var2) {
        return Long.compare(zb2Var.f161867b, zb2Var2.f161867b);
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135110a() {
        return this.f151419d.length;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135111a(long j3) {
        int iM141285a = u12.m141285a(this.f151419d, j3, false);
        if (iM141285a < this.f151419d.length) {
            return iM141285a;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final long mo135112a(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        long[] jArr = this.f151419d;
        if (i3 < jArr.length) {
            return jArr[i3];
        }
        throw new IllegalArgumentException();
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: b */
    public final List<C22460ss> mo135113b(long j3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < this.f151417b.size(); i3++) {
            long[] jArr = this.f151418c;
            int i4 = i3 * 2;
            if (jArr[i4] <= j3 && j3 < jArr[i4 + 1]) {
                zb2 zb2Var = this.f151417b.get(i3);
                C22460ss c22460ss = zb2Var.f161866a;
                if (c22460ss.f158454f == -3.4028235E38f) {
                    arrayList2.add(zb2Var);
                } else {
                    arrayList.add(c22460ss);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.yandex.mobile.ads.impl.mj2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return dc2.m135354a((zb2) obj, (zb2) obj2);
            }
        });
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList.add(((zb2) arrayList2.get(i5)).f161866a.m140829a().m140849a(1, (-1) - i5).m140852a());
        }
        return arrayList;
    }
}
