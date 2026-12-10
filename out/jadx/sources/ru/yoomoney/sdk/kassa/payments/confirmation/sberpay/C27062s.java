package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import android.widget.ViewAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.extensions.C27269j;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.s */
/* JADX INFO: loaded from: classes14.dex */
public final class C27062s extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC27059p f191888g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27060q f191889h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27062s(AbstractC27059p abstractC27059p, C27060q c27060q) {
        super(0);
        this.f191888g = abstractC27059p;
        this.f191889h = c27060q;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC27059p abstractC27059p = this.f191888g;
        if (abstractC27059p instanceof AbstractC27059p.b) {
            C27060q c27060q = this.f191889h;
            int i3 = C27060q.f191872l;
            ViewAnimator viewAnimator = c27060q.m166931Q().f192336d;
            Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
            LoadingView loadingView = this.f191889h.m166931Q().f192335c;
            Intrinsics.m151743i(loadingView, "binding.loadingView");
            C27269j.m167007a(viewAnimator, loadingView);
        } else if (abstractC27059p instanceof AbstractC27059p.a) {
            C27060q.m166930R(this.f191889h, ((AbstractC27059p.a) abstractC27059p).f191870a);
        }
        return Unit.f175455a;
    }
}
