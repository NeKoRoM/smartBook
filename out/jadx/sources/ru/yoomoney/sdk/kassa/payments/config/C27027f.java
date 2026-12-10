package ru.yoomoney.sdk.kassa.payments.config;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.Config;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.config.f */
/* JADX INFO: loaded from: classes12.dex */
public final class C27027f implements InterfaceC27026e {

    /* JADX INFO: renamed from: a */
    public final Config f191797a;

    public C27027f(Config getDefaultConfig) {
        Intrinsics.m151744j(getDefaultConfig, "getDefaultConfig");
        this.f191797a = getDefaultConfig;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e
    /* JADX INFO: renamed from: a */
    public final Object mo166925a(Continuation continuation) {
        Result.Companion companion = Result.INSTANCE;
        return Result.m150685b(this.f191797a);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e
    /* JADX INFO: renamed from: a */
    public final Config mo166926a() {
        return this.f191797a;
    }
}
