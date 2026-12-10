package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bo */
/* JADX INFO: loaded from: classes11.dex */
public class C20545bo<T, R> implements InterfaceC20655fo<T, R> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20655fo
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20763jo<Map<T, R>> mo131799a(@NonNull Map<T, R> map) {
        return new C20763jo<>(C20763jo.a.NEW, map);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20682go
    @NonNull
    public C20763jo get(@NonNull Object obj) {
        return new C20763jo(C20763jo.a.NEW, (Map) obj);
    }
}
