package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.math.BigDecimal;
import kotlin.Pair;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kb */
/* JADX INFO: loaded from: classes.dex */
public class C20777kb implements InterfaceC20614ea<BigDecimal, C20283Rf.e> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20283Rf.e mo130024b(@NonNull BigDecimal bigDecimal) {
        Pair pairM133075a = C21031tm.m133075a(bigDecimal);
        C21004sm c21004sm = new C21004sm(((Number) pairM133075a.m150681e()).longValue(), ((Number) pairM133075a.m150682f()).intValue());
        C20283Rf.e eVar = new C20283Rf.e();
        eVar.f146102b = c21004sm.m132994b();
        eVar.f146103c = c21004sm.m132993a();
        return eVar;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public BigDecimal mo130023a(@NonNull C20283Rf.e eVar) {
        throw new UnsupportedOperationException();
    }
}
