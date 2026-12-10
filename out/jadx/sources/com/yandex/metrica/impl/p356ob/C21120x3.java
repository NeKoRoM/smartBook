package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import com.yandex.metrica.billing.p353v3.library.C19790c;
import com.yandex.metrica.billing.p354v4.library.C19801c;
import com.yandex.metrica.billing_interface.EnumC19803b;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C21120x3 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC20954r m133370a(@NotNull Context context, @NotNull Executor executor, @NotNull Executor executor2, @NotNull EnumC19803b enumC19803b, @NotNull InterfaceC21035u interfaceC21035u, @NotNull InterfaceC21008t interfaceC21008t) {
        int iOrdinal = enumC19803b.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? new C19847A3() : new C19801c(context, executor, executor2, interfaceC21035u, interfaceC21008t, new C20819m(interfaceC21035u), new C20873o(null, 1));
        }
        return new C19790c(context, executor, executor2, new C20738j(interfaceC21035u), new C20765k(), interfaceC21008t);
    }
}
