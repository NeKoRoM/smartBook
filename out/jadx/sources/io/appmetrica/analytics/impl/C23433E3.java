package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.E3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23433E3 implements InterfaceC23907Xm {
    @Override // io.appmetrica.analytics.impl.InterfaceC23907Xm, kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C23529I3> invoke(@NotNull List<C23529I3> list, @NotNull C23529I3 c23529i3) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                EnumC23701P7 enumC23701P7 = ((C23529I3) it.next()).f163365b;
                EnumC23701P7 enumC23701P8 = c23529i3.f163365b;
                if (enumC23701P7 == enumC23701P8) {
                    if (enumC23701P8 != EnumC23701P7.f163702c) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((C23529I3) obj).f163365b != EnumC23701P7.f163702c) {
                            arrayList.add(obj);
                        }
                    }
                    return CollectionsKt.m151107U0(arrayList, c23529i3);
                }
            }
        }
        return CollectionsKt.m151107U0(list, c23529i3);
    }
}
