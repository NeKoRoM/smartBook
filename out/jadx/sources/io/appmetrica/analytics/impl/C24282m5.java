package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.m5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C24282m5 {

    /* JADX INFO: renamed from: a */
    public final HashMap f165295a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f165296b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Context f165297c;

    public C24282m5(Context context) {
        this.f165297c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC23415Da m145451a(C23937Z4 c23937z4, C23409D4 c23409d4, InterfaceC23605L7 interfaceC23605L7, HashMap map) {
        InterfaceC23415Da interfaceC23415Da = (InterfaceC23415Da) map.get(c23937z4.toString());
        if (interfaceC23415Da != null) {
            interfaceC23415Da.mo144072a(c23409d4);
            return interfaceC23415Da;
        }
        InterfaceC23415Da interfaceC23415DaMo144344a = interfaceC23605L7.mo144344a(this.f165297c, c23937z4, c23409d4);
        map.put(c23937z4.toString(), interfaceC23415DaMo144344a);
        return interfaceC23415DaMo144344a;
    }
}
