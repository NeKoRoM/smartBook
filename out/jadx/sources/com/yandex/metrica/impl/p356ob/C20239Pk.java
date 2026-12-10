package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pk */
/* JADX INFO: loaded from: classes14.dex */
public class C20239Pk implements InterfaceC20707hm {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Pattern f145921a;

    C20239Pk(@NonNull Pattern pattern) {
        this.f145921a = pattern;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20414Wl.b mo130146a() {
        return C20414Wl.b.REGEXP_NOT_MATCHED;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    /* JADX INFO: renamed from: a */
    public boolean mo130147a(@NonNull Object obj) {
        return !this.f145921a.matcher((String) obj).matches();
    }
}
