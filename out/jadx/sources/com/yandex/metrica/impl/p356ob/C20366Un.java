package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Un */
/* JADX INFO: loaded from: classes8.dex */
public class C20366Un extends AbstractC20291Rn {
    public C20366Un(int i3) {
        super(i3);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20291Rn
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20267Qn<String, InterfaceC19992Fn> mo131264a(@Nullable String str) {
        int length = 0;
        if (str != null && str.length() > m131263a()) {
            String strSubstring = str.substring(0, m131263a());
            int length2 = C20196O2.m130864c(str).length;
            int length3 = C20196O2.m130864c(strSubstring).length;
            length = str.getBytes().length - strSubstring.getBytes().length;
            str = strSubstring;
        }
        return new C20267Qn<>(str, new C19967En(length));
    }
}
