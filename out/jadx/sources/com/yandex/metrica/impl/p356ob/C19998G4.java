package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G4 */
/* JADX INFO: loaded from: classes9.dex */
public class C19998G4 {
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC19973F4 m130332a(@NonNull C19898C4 c19898c4) {
        int iOrdinal = c19898c4.m130129e().ordinal();
        if (iOrdinal == 0) {
            return new C20098K4();
        }
        if (iOrdinal == 1) {
            return new C20198O4();
        }
        if (iOrdinal == 2) {
            return new C19873B4();
        }
        if (iOrdinal == 3) {
            return new C20148M4();
        }
        if (iOrdinal != 4) {
            return iOrdinal != 5 ? new C20098K4() : new C20297S4();
        }
        return new C20272R4();
    }
}
