package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l5 */
/* JADX INFO: loaded from: classes13.dex */
public class C20798l5 extends AbstractC20690h5 {

    /* JADX INFO: renamed from: b */
    private final C20146M2 f148128b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19932Dd f148129c;

    public C20798l5(@NonNull C20471Z3 c20471z3, @NonNull C20146M2 c20146m2, @NonNull C19932Dd c19932Dd) {
        super(c20471z3);
        this.f148128b = c20146m2;
        this.f148129c = c19932Dd;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20690h5
    /* JADX INFO: renamed from: a */
    public boolean mo132213a(@NonNull C20766k0 c20766k0, @NonNull C20023H4 c20023h4) {
        C20421X3.a aVarM131701a = c20023h4.m130394b().m131701a();
        this.f148128b.m130768a(aVarM131701a.f146720l);
        Boolean bool = aVarM131701a.f146713e;
        Boolean bool2 = aVarM131701a.f146724p;
        Boolean bool3 = Boolean.TRUE;
        if (bool3.equals(bool) || (bool == null && bool3.equals(bool2))) {
            this.f148129c.m130171a(true);
        } else if (Boolean.FALSE.equals(bool)) {
            this.f148129c.m130171a(false);
        }
        return false;
    }
}
