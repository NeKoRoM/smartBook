package com.yandex.metrica.impl.p356ob;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ie */
/* JADX INFO: loaded from: classes14.dex */
public final class C20058Ie extends AbstractC19919D0<C20133Le> {
    @Override // com.yandex.metrica.impl.p356ob.AbstractC19919D0
    /* JADX INFO: renamed from: a */
    public boolean mo130151a(C20133Le c20133Le, C20133Le c20133Le2) {
        C20133Le c20133Le3 = c20133Le;
        C20133Le c20133Le4 = c20133Le2;
        if (c20133Le3.f145598c) {
            if (c20133Le4.f145598c) {
                int iIntValue = m130150a().m130319a(c20133Le3.f145600e).intValue();
                Integer numM130319a = m130150a().m130319a(c20133Le4.f145600e);
                Intrinsics.m151743i(numM130319a, "priorities[oldData.source]");
                if (Intrinsics.m151746l(iIntValue, numM130319a.intValue()) > 0) {
                }
            }
            return true;
        }
        return false;
    }
}
