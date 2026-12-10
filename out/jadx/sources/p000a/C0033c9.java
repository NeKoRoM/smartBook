package p000a;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a.c9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0033c9 extends Lambda implements Function1<Long, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC0195t f254g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0033c9(InterfaceC0195t interfaceC0195t) {
        super(1);
        this.f254g = interfaceC0195t;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f254g.mo102a().invoke(Long.valueOf(((Number) obj).longValue()));
        return Unit.f175455a;
    }
}
