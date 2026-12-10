package io.reactivex.internal.util;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
public class LinkedArrayList {

    /* JADX INFO: renamed from: a */
    final int f175052a;

    /* JADX INFO: renamed from: b */
    Object[] f175053b;

    /* JADX INFO: renamed from: c */
    volatile int f175054c;

    /* JADX INFO: renamed from: a */
    public Object[] m150467a() {
        return this.f175053b;
    }

    public String toString() {
        int i3 = this.f175052a;
        int i4 = this.f175054c;
        ArrayList arrayList = new ArrayList(i4 + 1);
        Object[] objArrM150467a = m150467a();
        int i5 = 0;
        while (true) {
            int i6 = 0;
            while (i5 < i4) {
                arrayList.add(objArrM150467a[i6]);
                i5++;
                i6++;
                if (i6 == i3) {
                    objArrM150467a = objArrM150467a[i3];
                }
            }
            return arrayList.toString();
        }
    }
}
