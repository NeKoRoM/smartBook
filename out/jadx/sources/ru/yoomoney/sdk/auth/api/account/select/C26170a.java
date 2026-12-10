package ru.yoomoney.sdk.auth.api.account.select;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C26170a extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SelectAccountFragment f188300a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C26170a(SelectAccountFragment selectAccountFragment) {
        super(0);
        this.f188300a = selectAccountFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f188300a.getViewModel().m167267j(new SelectAccount.Action.CreateNewAccount(this.f188300a.getProcessId(), this.f188300a.getExpireAt()));
        return Unit.f175455a;
    }
}
