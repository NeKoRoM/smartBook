package ru.yoomoney.sdk.kassa.payments.contract;

import android.widget.ViewAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.extensions.C27269j;
import ru.yoomoney.sdk.kassa.payments.model.C27368b;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p472ui.SharedElementTransitionUtilsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C27135m0 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC27097c f192163g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27101d0 f192164h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27135m0(AbstractC27097c abstractC27097c, C27101d0 c27101d0) {
        super(0);
        this.f192163g = abstractC27097c;
        this.f192164h = c27101d0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InterfaceC27425c interfaceC27425cM166962d0;
        AbstractC27426d.e eVar;
        AbstractC27097c abstractC27097c = this.f192163g;
        if (Intrinsics.m151739e(abstractC27097c, AbstractC27097c.c.f192028a)) {
            C27101d0 c27101d0 = this.f192164h;
            int i3 = C27101d0.f192037n;
            ViewAnimator viewAnimator = c27101d0.m166956Q().f192284n;
            Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
            LoadingView loadingView = c27101d0.m166956Q().f192280j;
            Intrinsics.m151743i(loadingView, "binding.loadingView");
            C27269j.m167007a(viewAnimator, loadingView);
        } else if (abstractC27097c instanceof AbstractC27097c.a) {
            C27101d0 c27101d1 = this.f192164h;
            AbstractC27097c.a aVar = (AbstractC27097c.a) this.f192163g;
            int i4 = C27101d0.f192037n;
            c27101d1.m166958T(aVar);
        } else if (abstractC27097c instanceof AbstractC27097c.b) {
            C27101d0 c27101d2 = this.f192164h;
            Throwable th = ((AbstractC27097c.b) this.f192163g).f192027a;
            C27132l0 c27132l0 = new C27132l0(c27101d2);
            int i5 = C27101d0.f192037n;
            c27101d2.getClass();
            if (th instanceof C27368b) {
                C27368b c27368b = (C27368b) th;
                int iOrdinal = c27368b.mo167029a().f192766a.ordinal();
                if (iOrdinal != 8) {
                    switch (iOrdinal) {
                        case 13:
                        case 14:
                        case 15:
                            interfaceC27425cM166962d0 = c27101d2.m166962d0();
                            eVar = new AbstractC27426d.e(null);
                            break;
                        default:
                            c27101d2.m166957R(c27368b, c27132l0);
                            break;
                    }
                } else {
                    interfaceC27425cM166962d0 = c27101d2.m166962d0();
                    eVar = new AbstractC27426d.e(null);
                }
                interfaceC27425cM166962d0.mo167043b(eVar);
            } else {
                c27101d2.m166957R(th, c27132l0);
            }
            ViewAnimator viewAnimator2 = c27101d2.m166956Q().f192284n;
            Intrinsics.m151743i(viewAnimator2, "binding.rootContainer");
            SharedElementTransitionUtilsKt.resumePostponedTransition(c27101d2, viewAnimator2);
        }
        return Unit.f175455a;
    }
}
