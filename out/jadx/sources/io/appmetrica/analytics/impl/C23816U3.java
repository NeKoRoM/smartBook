package io.appmetrica.analytics.impl;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.U3 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23816U3 implements InterfaceC23595Kl {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23553J3 m144633a(@NotNull C23529I3 c23529i3, @NotNull List<C23529I3> list) {
        return new C23553J3(c23529i3, list);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23595Kl, kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C23553J3((C23529I3) obj, (List) obj2);
    }
}
