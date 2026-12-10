package com.applovin.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.as */
/* JADX INFO: loaded from: classes9.dex */
final class C4188as implements InterfaceC4763nl {

    /* JADX INFO: renamed from: a */
    private final List f53192a;

    /* JADX INFO: renamed from: b */
    private final long[] f53193b;

    /* JADX INFO: renamed from: c */
    private final long[] f53194c;

    public C4188as(List list) {
        this.f53192a = Collections.unmodifiableList(new ArrayList(list));
        this.f53193b = new long[list.size() * 2];
        for (int i3 = 0; i3 < list.size(); i3++) {
            C5253wr c5253wr = (C5253wr) list.get(i3);
            int i4 = i3 * 2;
            long[] jArr = this.f53193b;
            jArr[i4] = c5253wr.f60153b;
            jArr[i4 + 1] = c5253wr.f60154c;
        }
        long[] jArr2 = this.f53193b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f53194c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m46317a(C5253wr c5253wr, C5253wr c5253wr2) {
        return Long.compare(c5253wr.f60153b, c5253wr2.f60153b);
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46228a() {
        return this.f53194c.length;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46229a(long j3) {
        int iM53923a = AbstractC5288xp.m53923a(this.f53194c, j3, false, false);
        if (iM53923a < this.f53194c.length) {
            return iM53923a;
        }
        return -1;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public long mo46230a(int i3) {
        AbstractC4198b1.m46366a(i3 >= 0);
        AbstractC4198b1.m46366a(i3 < this.f53194c.length);
        return this.f53194c[i3];
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: b */
    public List mo46231b(long j3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < this.f53192a.size(); i3++) {
            long[] jArr = this.f53193b;
            int i4 = i3 * 2;
            if (jArr[i4] <= j3 && j3 < jArr[i4 + 1]) {
                C5253wr c5253wr = (C5253wr) this.f53192a.get(i3);
                C4124a5 c4124a5 = c5253wr.f60152a;
                if (c4124a5.f52830f == -3.4028235E38f) {
                    arrayList2.add(c5253wr);
                } else {
                    arrayList.add(c4124a5);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.applovin.impl.vs
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C4188as.m46317a((C5253wr) obj, (C5253wr) obj2);
            }
        });
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList.add(((C5253wr) arrayList2.get(i5)).f60152a.m45774a().m45776a((-1) - i5, 1).m45781a());
        }
        return arrayList;
    }
}
