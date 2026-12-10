package ru.yoomoney.sdk.auth.api.account.select;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.c */
/* JADX INFO: loaded from: classes7.dex */
public final class C26175c extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SelectAccountFragment f188307a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C26175c(SelectAccountFragment selectAccountFragment) {
        super(1);
        this.f188307a = selectAccountFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.m151744j(it, "it");
        this.f188307a.getViewModel().m167267j(new SelectAccount.Action.MigrateAccount(it, this.f188307a.getProcessType(), this.f188307a.getProcessId(), this.f188307a.getExpireAt()));
        return Unit.f175455a;
    }
}
