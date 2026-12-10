package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wf */
/* JADX INFO: loaded from: classes5.dex */
public class C21105wf implements InterfaceC21060uo<String> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
    /* JADX INFO: renamed from: a */
    public C21006so mo130566a(@Nullable String str) {
        String str2 = str;
        if (str2 == null) {
            return C21006so.m132996a(this, "key is null");
        }
        if (str2.startsWith("appmetrica")) {
            return C21006so.m132996a(this, "key starts with appmetrica");
        }
        return str2.length() > 200 ? C21006so.m132996a(this, "key length more then 200 characters") : C21006so.m132995a(this);
    }
}
