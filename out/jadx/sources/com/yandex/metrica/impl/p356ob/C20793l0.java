package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.rtm.wrapper.InterfaceC21208d;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l0 */
/* JADX INFO: loaded from: classes14.dex */
public class C20793l0 extends AbstractC20068J {

    /* JADX INFO: renamed from: p */
    @NonNull
    private final C20374V6 f148107p;

    /* JADX INFO: renamed from: q */
    @NonNull
    private final C20584d7 f148108q;

    C20793l0(@NonNull Context context, @NonNull C20346U3 c20346u3, @NonNull C21199l c21199l, @NonNull C20849n2 c20849n2) {
        this(context, c20346u3, c21199l, c20849n2, new C20094K0(context));
    }

    private C20793l0(@NonNull Context context, @NonNull C20346U3 c20346u3, @NonNull C21199l c21199l, @NonNull C20849n2 c20849n2, @NonNull C20094K0 c20094k0) {
        this(context, c20849n2, new C20768k2(c20346u3, new CounterConfiguration(c21199l, CounterConfiguration.EnumC19767b.CRASH), c21199l.userProfileID), c20094k0, new C20374V6(context), new C20584d7(), C20442Y.m131616g().m131625j(), new C20999sh(), new C21107wh(null, null), new C19976F7(), new C19851A7(), new C21043u7(), new C20989s7(), new C20500a7(c20094k0));
    }

    @VisibleForTesting
    C20793l0(@NonNull Context context, @NonNull C20849n2 c20849n2, @NonNull C20768k2 c20768k2, @NonNull C20094K0 c20094k0, @NonNull C20374V6 c20374v6, @NonNull C20584d7 c20584d7, @NonNull InterfaceC20041Hm interfaceC20041Hm, @NonNull InterfaceC21208d interfaceC21208d, @NonNull C21107wh c21107wh, @NonNull C19976F7 c19976f7, @NonNull C19851A7 c19851a7, @NonNull C21043u7 c21043u7, @NonNull C20989s7 c20989s7, @NonNull C20500a7 c20500a7) {
        super(context, c20849n2, c20768k2, c20094k0, interfaceC20041Hm, interfaceC21208d, c21107wh, c19976f7, c19851a7, c21043u7, c20989s7, c20500a7);
        this.f148107p = c20374v6;
        this.f148108q = c20584d7;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20068J, com.yandex.metrica.impl.p356ob.InterfaceC20522b1
    /* JADX INFO: renamed from: a */
    public void mo130552a(@NonNull C20908p7 c20908p7) {
        this.f148107p.m131475a(this.f148108q.m131923a(c20908p7, this.f145419b));
        m130557b(c20908p7);
    }
}
