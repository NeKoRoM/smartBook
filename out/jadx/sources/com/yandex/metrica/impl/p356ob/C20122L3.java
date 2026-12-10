package com.yandex.metrica.impl.p356ob;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.L3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20122L3 implements InterfaceC20320T2<C20222P3.a, C20222P3.a> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20320T2, kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<C20222P3.a> invoke(@NotNull List<C20222P3.a> list, @NotNull C20222P3.a aVar) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C20222P3.a) it.next()).mo130228a() == aVar.mo130228a()) {
                    if (aVar.mo130228a() != EnumC19944E0.APP) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((C20222P3.a) obj).mo130228a() != EnumC19944E0.APP) {
                            arrayList.add(obj);
                        }
                    }
                    return CollectionsKt.m151107U0(arrayList, aVar);
                }
            }
        }
        return CollectionsKt.m151107U0(list, aVar);
    }
}
