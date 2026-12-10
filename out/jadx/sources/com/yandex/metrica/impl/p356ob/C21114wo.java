package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wo */
/* JADX INFO: loaded from: classes9.dex */
public class C21114wo implements InterfaceC21060uo<String> {

    /* JADX INFO: renamed from: a */
    private final Map<String, ?> f149169a;

    public C21114wo(@NonNull Map<String, ?> map) {
        this.f149169a = map;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
    /* JADX INFO: renamed from: a */
    public C21006so mo130566a(@Nullable String str) {
        String str2 = str;
        return this.f149169a.containsKey(str2) ? C21006so.m132996a(this, String.format("Failed to activate AppMetrica with provided apiKey ApiKey %s has already been used by another reporter.", str2)) : C21006so.m132995a(this);
    }
}
