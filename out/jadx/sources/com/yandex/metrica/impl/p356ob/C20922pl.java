package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pl */
/* JADX INFO: loaded from: classes4.dex */
public class C20922pl implements InterfaceC20707hm {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Pattern f148472a;

    C20922pl(@NonNull Pattern pattern) {
        this.f148472a = pattern;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20414Wl.b mo130146a() {
        return C20414Wl.b.BAD_REGEXP_MATCHED;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    /* JADX INFO: renamed from: a */
    public boolean mo130147a(@NonNull Object obj) {
        return this.f148472a.matcher((String) obj).matches();
    }
}
