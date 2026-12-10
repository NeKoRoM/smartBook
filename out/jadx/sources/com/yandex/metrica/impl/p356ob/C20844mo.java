package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import java.util.Comparator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mo */
/* JADX INFO: loaded from: classes12.dex */
public class C20844mo implements Comparator<C20470Z2> {
    @Override // java.util.Comparator
    public int compare(C20470Z2 c20470z2, C20470Z2 c20470z3) {
        C20470Z2 c20470z4 = c20470z2;
        C20470Z2 c20470z5 = c20470z3;
        return (TextUtils.equals(c20470z4.f146867a, c20470z5.f146867a) && TextUtils.equals(c20470z4.f146868b, c20470z5.f146868b)) ? 0 : 10;
    }
}
