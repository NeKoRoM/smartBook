package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xo */
/* JADX INFO: loaded from: classes12.dex */
class C21141xo implements InterfaceC21060uo<Integer> {
    C21141xo() {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C21006so mo130566a(@Nullable Integer num) {
        if (num == null || num.intValue() > 0) {
            return C21006so.m132995a(this);
        }
        return C21006so.m132996a(this, "Invalid quantity value " + num);
    }
}
