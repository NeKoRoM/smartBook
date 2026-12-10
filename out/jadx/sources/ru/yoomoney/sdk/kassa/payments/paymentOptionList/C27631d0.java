package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.d0 */
/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class C27631d0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.a, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC27646h.f f193492g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27649h2 f193493h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AbstractC27654j.e f193494i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27631d0(AbstractC27646h.f fVar, C27649h2 c27649h2, AbstractC27654j.e eVar) {
        super(1);
        this.f193492g = fVar;
        this.f193493h = c27649h2;
        this.f193494i = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 c27627c0;
        Object next;
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        AbstractC27686r abstractC27686r = this.f193492g.f193539a;
        if (abstractC27686r instanceof C27694t) {
            Iterator it = abstractC27686r.mo167135a().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((AbstractC27367a0) next) instanceof LinkedCard));
            if (next == null) {
                CoreKt.m167226g(invoke, new C27623b0(this.f193493h, this.f193494i, null));
                c27627c0 = this.f193493h.f193559d;
                CoreKt.m167223d(invoke, c27627c0);
            } else {
                C27649h2.m167111c(this.f193493h, invoke, this.f193492g);
            }
        } else if (abstractC27686r instanceof C27682q) {
            c27627c0 = new C27627c0(this.f193493h, invoke, null);
            CoreKt.m167223d(invoke, c27627c0);
        }
        return Unit.f175455a;
    }
}
