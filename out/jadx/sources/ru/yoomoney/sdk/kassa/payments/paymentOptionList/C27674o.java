package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.p472ui.DialogTopBar;
import ru.yoomoney.sdk.kassa.payments.p472ui.ViewExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C27674o extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC27654j f193662g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27666m f193663h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27674o(AbstractC27654j abstractC27654j, C27666m c27666m) {
        super(0);
        this.f193662g = abstractC27654j;
        this.f193663h = c27666m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC27654j abstractC27654j = this.f193662g;
        LoadingView loadingView = null;
        if (abstractC27654j instanceof AbstractC27654j.d) {
            C27666m c27666m = this.f193663h;
            int i3 = C27666m.f193633n;
            DialogTopBar dialogTopBar = c27666m.m167124Q().f192309c;
            UiParameters uiParameters = c27666m.f193634b;
            if (uiParameters == null) {
                Intrinsics.m151734B("uiParameters");
                uiParameters = null;
            }
            dialogTopBar.setLogoVisible(uiParameters.getShowLogo());
            LoadingView loadingView2 = c27666m.f193641j;
            if (loadingView2 == null) {
                Intrinsics.m151734B("loadingView");
            } else {
                loadingView = loadingView2;
            }
            View childAt = c27666m.m167124Q().f192308b.getChildAt(0);
            if (childAt == null) {
                c27666m.m167124Q().f192308b.addView(loadingView);
            } else if (childAt != loadingView) {
                c27666m.m167124Q().f192308b.removeView(childAt);
                c27666m.m167124Q().f192308b.addView(loadingView);
            }
        } else if (abstractC27654j instanceof AbstractC27654j.a) {
            C27666m c27666m2 = this.f193663h;
            AbstractC27686r abstractC27686r = ((AbstractC27654j.a) abstractC27654j).f193586b;
            int i4 = C27666m.f193633n;
            c27666m2.m167128Y(abstractC27686r);
        } else if (abstractC27654j instanceof AbstractC27654j.c) {
            C27666m c27666m3 = this.f193663h;
            AbstractC27654j.c cVar = (AbstractC27654j.c) abstractC27654j;
            int i5 = C27666m.f193633n;
            DialogTopBar dialogTopBar2 = c27666m3.m167124Q().f192309c;
            UiParameters uiParameters2 = c27666m3.f193634b;
            if (uiParameters2 == null) {
                Intrinsics.m151734B("uiParameters");
                uiParameters2 = null;
            }
            dialogTopBar2.setLogoVisible(uiParameters2.getShowLogo());
            c27666m3.m167125R(cVar.f193594b);
            LoadingView loadingView3 = c27666m3.f193641j;
            if (loadingView3 == null) {
                Intrinsics.m151734B("loadingView");
            } else {
                loadingView = loadingView3;
            }
            ViewGroup.LayoutParams layoutParams = loadingView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            FrameLayout frameLayout = c27666m3.m167124Q().f192308b;
            Intrinsics.m151743i(frameLayout, "binding.contentContainer");
            layoutParams.height = ViewExtensionsKt.getViewHeight(frameLayout);
            loadingView.setLayoutParams(layoutParams);
        } else if (abstractC27654j instanceof AbstractC27654j.b) {
            C27666m c27666m4 = this.f193663h;
            AbstractC27654j.b bVar = (AbstractC27654j.b) abstractC27654j;
            int i6 = C27666m.f193633n;
            c27666m4.getClass();
            c27666m4.m167128Y(bVar.f193589c);
            c27666m4.m167127T(bVar);
        }
        return Unit.f175455a;
    }
}
