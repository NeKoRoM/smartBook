package ru.yoomoney.sdk.kassa.payments.userAuth;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.metrics.C27287a;
import ru.yoomoney.sdk.kassa.payments.metrics.C27288a0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27290b;
import ru.yoomoney.sdk.kassa.payments.metrics.C27291b0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27303c;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.f */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class C27838f implements Function2<AbstractC27837e, AbstractC27824c, Out<? extends AbstractC27837e, ? extends AbstractC27824c>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC27313f0 f194080b;

    /* JADX INFO: renamed from: c */
    public final Function2 f194081c;

    /* JADX INFO: renamed from: d */
    public final String f194082d;

    public C27838f(InterfaceC27313f0 reporter, C27857y businessLogic) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(businessLogic, "businessLogic");
        this.f194080b = reporter;
        this.f194081c = businessLogic;
        this.f194082d = "actionMoneyAuthLogin";
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List listQ;
        AbstractC27837e state = (AbstractC27837e) obj;
        AbstractC27824c action = (AbstractC27824c) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (action instanceof AbstractC27824c.d) {
            listQ = CollectionsKt.m151045q(new C27303c(), ((AbstractC27824c.d) action).f194037d);
        } else if (action instanceof AbstractC27824c.a) {
            listQ = CollectionsKt.m151045q(new C27287a(), new C27288a0());
        } else {
            listQ = action instanceof AbstractC27824c.b ? CollectionsKt.m151045q(new C27290b(), new C27291b0()) : null;
        }
        if (listQ != null) {
            this.f194080b.mo167020c(this.f194082d, listQ);
        }
        return (Out) this.f194081c.invoke(state, action);
    }
}
