package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Dl */
/* JADX INFO: loaded from: classes10.dex */
public class C19940Dl implements InterfaceC20288Rk {

    /* JADX INFO: renamed from: a */
    private final int f145012a;

    public C19940Dl(int i3) {
        this.f145012a = i3;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20288Rk
    /* JADX INFO: renamed from: a */
    public void mo130187a(@NonNull C19965El c19965El) {
        if (c19965El.f145094h.length() > this.f145012a) {
            int length = c19965El.f145094h.length();
            int i3 = this.f145012a;
            int i4 = length - i3;
            String strSubstring = c19965El.f145094h.substring(0, i3);
            c19965El.f145094h = strSubstring;
            c19965El.f145096j = Integer.valueOf(strSubstring.length() + i4);
        }
    }
}
