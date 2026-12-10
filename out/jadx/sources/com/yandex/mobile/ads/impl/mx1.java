package com.yandex.mobile.ads.impl;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class mx1<T extends TextView> implements InterfaceC21596fc<T> {

    /* JADX INFO: renamed from: a */
    private final int f155738a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ArgbEvaluator f155739b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private ValueAnimator f155740c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mx1$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class C22097a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final TextView f155741a;

        public C22097a(@NotNull TextView textView) {
            Intrinsics.m151744j(textView, "textView");
            this.f155741a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NotNull ValueAnimator valueAnimator) {
            Intrinsics.m151744j(valueAnimator, "valueAnimator");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue instanceof Integer) {
                this.f155741a.setTextColor(((Number) animatedValue).intValue());
            }
        }
    }

    public /* synthetic */ mx1(int i3) {
        this(i3, new ArgbEvaluator());
    }

    @JvmOverloads
    public mx1(@ColorInt int i3, @NotNull ArgbEvaluator argbEvaluator) {
        Intrinsics.m151744j(argbEvaluator, "argbEvaluator");
        this.f155738a = i3;
        this.f155739b = argbEvaluator;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21596fc
    /* JADX INFO: renamed from: a */
    public final void mo136133a(View view) {
        TextView textView = (TextView) view;
        Intrinsics.m151744j(textView, "textView");
        this.f155740c = ValueAnimator.ofObject(this.f155739b, Integer.valueOf(textView.getCurrentTextColor()), Integer.valueOf(this.f155738a));
        C22097a c22097a = new C22097a(textView);
        ValueAnimator valueAnimator = this.f155740c;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(c22097a);
        }
        ValueAnimator valueAnimator2 = this.f155740c;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        }
        ValueAnimator valueAnimator3 = this.f155740c;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21596fc
    public final void cancel() {
        ValueAnimator valueAnimator = this.f155740c;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.f155740c;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }
}
