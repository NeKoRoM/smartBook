package ru.yoomoney.sdk.kassa.payments.model.mapper;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.config.InterfaceC27005a;
import ru.yoomoney.sdk.kassa.payments.model.C27390m;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27401n;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.e */
/* JADX INFO: loaded from: classes14.dex */
public final class C27396e {
    /* JADX INFO: renamed from: a */
    public static final C27390m m167037a(InterfaceC27005a interfaceC27005a) {
        Intrinsics.m151744j(interfaceC27005a, "<this>");
        if (interfaceC27005a instanceof InterfaceC27005a.b) {
            EnumC27401n enumC27401n = EnumC27401n.ILLEGAL_PARAMETERS;
            ((InterfaceC27005a.b) interfaceC27005a).getClass();
            return new C27390m(enumC27401n, (String) CollectionsKt.m151152w0(null), 22);
        }
        if (!(interfaceC27005a instanceof InterfaceC27005a.a)) {
            throw new NoWhenBranchMatchedException();
        }
        EnumC27401n enumC27401n2 = EnumC27401n.ILLEGAL_HEADERS;
        ((InterfaceC27005a.a) interfaceC27005a).getClass();
        return new C27390m(enumC27401n2, (String) CollectionsKt.m151152w0(null), 22);
    }
}
