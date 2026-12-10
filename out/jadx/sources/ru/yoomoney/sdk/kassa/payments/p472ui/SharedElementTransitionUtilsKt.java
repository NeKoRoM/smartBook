package ru.yoomoney.sdk.kassa.payments.p472ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u001a\"\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0000\u001a\"\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0000\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\r"}, m150671d2 = {"changeHeightWithMobileAnimation", "", "Landroidx/fragment/app/Fragment;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/ViewGroup;", "heightBefore", "", "heightAfter", "changeViewWithAnimation", "changeView", "Lkotlin/Function0;", "changeViewWithMobileAnimation", "resumePostponedTransition", "library_metricaRealRelease"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SharedElementTransitionUtilsKt {
    public static final void changeHeightWithMobileAnimation(@NotNull Fragment fragment, @NotNull ViewGroup view, int i3, int i4) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(view, "view");
        if (fragment.isResumed() && !ContextExtensionsKt.isTablet(fragment)) {
            AnimateContentChangeKt.getHeightValueAnimator(view, i3, i4).start();
        }
    }

    public static final void changeViewWithAnimation(@NotNull Fragment fragment, @NotNull ViewGroup view, @NotNull Function0<Unit> changeView) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(changeView, "changeView");
        if (fragment.isResumed()) {
            AnimateContentChangeKt.animateHeightChange(view, changeView).start();
        } else {
            changeView.invoke();
        }
    }

    public static final void changeViewWithMobileAnimation(@NotNull Fragment fragment, @NotNull ViewGroup view, @NotNull Function0<Unit> changeView) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(changeView, "changeView");
        if (!fragment.isResumed()) {
            changeView.invoke();
        } else {
            if (ContextExtensionsKt.isTablet(fragment)) {
                return;
            }
            AnimateContentChangeKt.animateHeightChange(view, changeView).start();
        }
    }

    public static final void resumePostponedTransition(@NotNull final Fragment fragment, @NotNull final ViewGroup view) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(view, "view");
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.SharedElementTransitionUtilsKt$resumePostponedTransition$$inlined$doOnNextLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(@NotNull View view2, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                Intrinsics.m151744j(view2, "view");
                view2.removeOnLayoutChangeListener(this);
                final Fragment fragment2 = fragment;
                final ViewGroup viewGroup = view;
                view2.postDelayed(new Runnable() { // from class: ru.yoomoney.sdk.kassa.payments.ui.SharedElementTransitionUtilsKt$resumePostponedTransition$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        fragment2.startPostponedEnterTransition();
                        ViewGroup viewGroup2 = viewGroup;
                        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams.height = -2;
                        viewGroup2.setLayoutParams(layoutParams);
                    }
                }, 50L);
            }
        });
    }
}
