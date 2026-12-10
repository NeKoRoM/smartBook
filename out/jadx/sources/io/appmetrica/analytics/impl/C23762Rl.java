package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Rl */
/* JADX INFO: loaded from: classes4.dex */
public final class C23762Rl {

    /* JADX INFO: renamed from: a */
    public final HashMap f163802a;

    public C23762Rl() {
        HashMap map = new HashMap();
        this.f163802a = map;
        C23619Ll c23619Ll = new C23619Ll();
        C23643Ml c23643Ml = new C23643Ml();
        C23667Nl c23667Nl = new C23667Nl();
        C23691Ol c23691Ol = new C23691Ol();
        C23715Pl c23715Pl = new C23715Pl();
        map.put(C24246kl.class, c23619Ll);
        map.put(C23814U1.class, c23643Ml);
        map.put(C24499ue.class, c23667Nl);
        map.put(C24409r2.class, c23691Ol);
        map.put(C23553J3.class, c23715Pl);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC23786Sl m144537a(Class cls) {
        return (AbstractC23786Sl) AbstractC23739Ql.f163767a.f163802a.get(cls);
    }
}
