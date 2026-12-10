package ru.yoomoney.sdk.auth.api.account.select;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C26174b extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SelectAccountFragment f188306a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C26174b(SelectAccountFragment selectAccountFragment) {
        super(1);
        this.f188306a = selectAccountFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.m151744j(it, "it");
        this.f188306a.getViewModel().m167267j(new SelectAccount.Action.SelectAccount(it, this.f188306a.getProcessType(), this.f188306a.getProcessId(), this.f188306a.getExpireAt()));
        return Unit.f175455a;
    }
}
