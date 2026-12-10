package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ij */
/* JADX INFO: loaded from: classes13.dex */
public class C20063Ij implements InterfaceC19913Cj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19978F9 f145403a;

    public C20063Ij(@NonNull C19978F9 c19978f9) {
        this.f145403a = c19978f9;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19913Cj
    @Nullable
    /* JADX INFO: renamed from: a */
    public String mo130145a() {
        C20659g1 c20659g1M130299t = this.f145403a.m130299t();
        String str = !TextUtils.isEmpty(c20659g1M130299t.f147420a) ? c20659g1M130299t.f147420a : null;
        if (str != null) {
            return str;
        }
        String strM130286m = this.f145403a.m130286m(null);
        return !TextUtils.isEmpty(strM130286m) ? strM130286m : str;
    }
}
