package io.appmetrica.analytics.logger.common.impl;

import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.logger.common.impl.b */
/* JADX INFO: loaded from: classes14.dex */
public final class C24670b {

    /* JADX INFO: renamed from: a */
    public final C24673e f166166a;

    public C24670b() {
        this(new C24673e());
    }

    public C24670b(C24673e c24673e) {
        this.f166166a = c24673e;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m146041a(String str) {
        String[] strArrSplit = str.split("\\n");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            int i3 = 0;
            while (str2.length() > i3) {
                int length = str2.length();
                int i4 = i3 + 3800;
                int iMin = Math.min(length, i4);
                if (length > i4) {
                    int iM146042a = C24673e.m146042a(this.f166166a.f166171a.matcher(str2), i3, iMin);
                    length = iM146042a == -1 ? iMin : iM146042a + 1;
                }
                arrayList.add(str2.substring(i3, length));
                i3 = length;
            }
        }
        return arrayList;
    }
}
