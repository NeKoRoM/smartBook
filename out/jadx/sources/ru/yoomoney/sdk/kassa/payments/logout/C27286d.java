package ru.yoomoney.sdk.kassa.payments.logout;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.logout.d */
/* JADX INFO: loaded from: classes8.dex */
public final class C27286d implements InterfaceC27285c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27283a f192625a;

    public C27286d(InterfaceC27283a logoutRepository) {
        Intrinsics.m151744j(logoutRepository, "logoutRepository");
        this.f192625a = logoutRepository;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c
    /* JADX INFO: renamed from: a */
    public final Object mo167022a(Continuation continuation) {
        Unit unitMo167021a = this.f192625a.mo167021a();
        return unitMo167021a == IntrinsicsKt.m151432f() ? unitMo167021a : Unit.f175455a;
    }
}
