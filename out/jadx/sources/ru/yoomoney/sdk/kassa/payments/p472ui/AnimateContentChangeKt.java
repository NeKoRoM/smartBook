package ru.yoomoney.sdk.kassa.payments.p472ui;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000\u001a\u001c\u0010\u0006\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0000¨\u0006\u000b"}, m150671d2 = {"animateHeightChange", "Landroid/animation/ValueAnimator;", "Landroid/view/ViewGroup;", "changeView", "Lkotlin/Function0;", "", "getHeightValueAnimator", "Landroid/view/View;", "heightBefore", "", "heightAfter", "library_metricaRealRelease"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnimateContentChangeKt {
    @NotNull
    public static final ValueAnimator animateHeightChange(@NotNull ViewGroup viewGroup, @NotNull Function0<Unit> changeView) {
        Intrinsics.m151744j(viewGroup, "<this>");
        Intrinsics.m151744j(changeView, "changeView");
        int viewHeight = ViewExtensionsKt.getViewHeight(viewGroup);
        changeView.invoke();
        return getHeightValueAnimator(viewGroup, viewHeight, ViewExtensionsKt.getViewHeight(viewGroup));
    }

    @NotNull
    public static final ValueAnimator getHeightValueAnimator(@NotNull final View view, int i3, int i4) {
        Intrinsics.m151744j(view, "<this>");
        ValueAnimator getHeightValueAnimator$lambda$6 = ValueAnimator.ofInt(i3, i4);
        getHeightValueAnimator$lambda$6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimateContentChangeKt.getHeightValueAnimator$lambda$6$lambda$1(view, valueAnimator);
            }
        });
        Intrinsics.m151743i(getHeightValueAnimator$lambda$6, "getHeightValueAnimator$lambda$6");
        getHeightValueAnimator$lambda$6.addListener(new Animator.AnimatorListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.AnimateContentChangeKt$getHeightValueAnimator$lambda$6$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
                Intrinsics.m151744j(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                Intrinsics.m151744j(animator, "animator");
                View view2 = view;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = -2;
                view2.setLayoutParams(layoutParams);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
                Intrinsics.m151744j(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
                Intrinsics.m151744j(animator, "animator");
            }
        });
        getHeightValueAnimator$lambda$6.addListener(new Animator.AnimatorListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.AnimateContentChangeKt$getHeightValueAnimator$lambda$6$$inlined$doOnCancel$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
                Intrinsics.m151744j(animator, "animator");
                View view2 = view;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = -2;
                view2.setLayoutParams(layoutParams);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                Intrinsics.m151744j(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
                Intrinsics.m151744j(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
                Intrinsics.m151744j(animator, "animator");
            }
        });
        getHeightValueAnimator$lambda$6.setDuration(view.getResources().getInteger(R.integer.config_mediumAnimTime));
        Intrinsics.m151743i(getHeightValueAnimator$lambda$6, "ofInt(heightBefore, heig…mAnimTime).toLong()\n    }");
        return getHeightValueAnimator$lambda$6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getHeightValueAnimator$lambda$6$lambda$1(View this_getHeightValueAnimator, ValueAnimator animation) {
        Intrinsics.m151744j(this_getHeightValueAnimator, "$this_getHeightValueAnimator");
        Intrinsics.m151744j(animation, "animation");
        ViewGroup.LayoutParams layoutParams = this_getHeightValueAnimator.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.m151742h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        this_getHeightValueAnimator.setLayoutParams(layoutParams);
    }
}
