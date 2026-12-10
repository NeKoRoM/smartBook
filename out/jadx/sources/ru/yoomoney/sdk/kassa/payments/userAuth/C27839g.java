package ru.yoomoney.sdk.kassa.payments.userAuth;

import com.json.InterfaceC13347c3;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.g */
/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.userAuth.MoneyAuthBusinessLogic", m151441f = "MoneyAuthBusinessLogic.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR}, m151443m = "authorized")
public final class C27839g extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f194083l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27857y f194084m;

    /* JADX INFO: renamed from: n */
    public int f194085n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27839g(C27857y c27857y, Continuation continuation) {
        super(continuation);
        this.f194084m = c27857y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194083l = obj;
        this.f194085n |= Integer.MIN_VALUE;
        return C27857y.m167187b(this.f194084m, null, this);
    }
}
