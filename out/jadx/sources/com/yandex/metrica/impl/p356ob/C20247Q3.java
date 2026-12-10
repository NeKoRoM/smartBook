package com.yandex.metrica.impl.p356ob;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Q3 */
/* JADX INFO: loaded from: classes14.dex */
public final class C20247Q3 extends AbstractC19919D0<C20222P3.a> {
    @Override // com.yandex.metrica.impl.p356ob.AbstractC19919D0
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo130151a(@NotNull C20222P3.a aVar, @NotNull C20222P3.a aVar2) {
        if (!C20345U2.m131424b(aVar2.m130935b())) {
            if (C20345U2.m131424b(aVar.m130935b())) {
                return false;
            }
            if (aVar.mo130228a() == EnumC19944E0.APP) {
                int iIntValue = m130150a().m130319a(aVar.mo130228a()).intValue();
                Integer numM130319a = m130150a().m130319a(aVar2.mo130228a());
                Intrinsics.m151743i(numM130319a, "priorities[oldData.source]");
                if (Intrinsics.m151746l(iIntValue, numM130319a.intValue()) < 0) {
                    return false;
                }
            } else {
                int iIntValue2 = m130150a().m130319a(aVar.mo130228a()).intValue();
                Integer numM130319a2 = m130150a().m130319a(aVar2.mo130228a());
                Intrinsics.m151743i(numM130319a2, "priorities[oldData.source]");
                if (Intrinsics.m151746l(iIntValue2, numM130319a2.intValue()) <= 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
