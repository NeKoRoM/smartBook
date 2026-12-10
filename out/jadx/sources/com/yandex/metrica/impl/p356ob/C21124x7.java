package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.EnumMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x7 */
/* JADX INFO: loaded from: classes4.dex */
public class C21124x7 implements InterfaceC20614ea<C20126L7, C20134Lf> {

    /* JADX INFO: renamed from: a */
    private static final EnumMap<EnumC20201O7, Integer> f149192a;

    static {
        EnumMap<EnumC20201O7, Integer> enumMap = new EnumMap<>(EnumC20201O7.class);
        f149192a = enumMap;
        enumMap.put(EnumC20201O7.UNKNOWN, 0);
        enumMap.put(EnumC20201O7.BREAKPAD, 2);
        enumMap.put(EnumC20201O7.CRASHPAD, 3);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20134Lf mo130024b(@NonNull C20126L7 c20126l7) {
        C20134Lf c20134Lf = new C20134Lf();
        c20134Lf.f145608g = 1;
        C20134Lf.a aVar = new C20134Lf.a();
        c20134Lf.f145609h = aVar;
        aVar.f145613b = c20126l7.m130685a();
        C20101K7 c20101k7M130686b = c20126l7.m130686b();
        c20134Lf.f145609h.f145614c = new C20184Nf();
        Integer num = f149192a.get(c20101k7M130686b.m130644b());
        if (num != null) {
            c20134Lf.f145609h.f145614c.f145736b = num.intValue();
        }
        C20184Nf c20184Nf = c20134Lf.f145609h.f145614c;
        String strM130643a = c20101k7M130686b.m130643a();
        if (strM130643a == null) {
            strM130643a = "";
        }
        c20184Nf.f145737c = strM130643a;
        return c20134Lf;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20126L7 mo130023a(@NonNull C20134Lf c20134Lf) {
        throw new UnsupportedOperationException();
    }
}
