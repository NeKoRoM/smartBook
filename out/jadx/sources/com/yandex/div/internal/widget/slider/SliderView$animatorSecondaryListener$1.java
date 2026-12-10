package com.yandex.div.internal.widget.slider;

import android.animation.Animator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006R$\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"com/yandex/div/internal/widget/slider/SliderView$animatorSecondaryListener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationStart", "onAnimationRepeat", "", "a", "Ljava/lang/Float;", "()Ljava/lang/Float;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Float;)V", "prevThumbSecondaryValue", "", "Z", "hasCanceled", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SliderView$animatorSecondaryListener$1 implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Float prevThumbSecondaryValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean hasCanceled;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ SliderView f136103c;

    SliderView$animatorSecondaryListener$1(SliderView sliderView) {
        this.f136103c = sliderView;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Float getPrevThumbSecondaryValue() {
        return this.prevThumbSecondaryValue;
    }

    /* JADX INFO: renamed from: b */
    public final void m123955b(Float f3) {
        this.prevThumbSecondaryValue = f3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        Intrinsics.m151744j(animation, "animation");
        this.hasCanceled = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Intrinsics.m151744j(animation, "animation");
        this.f136103c.sliderSecondaryAnimator = null;
        if (this.hasCanceled) {
            return;
        }
        SliderView sliderView = this.f136103c;
        sliderView.m123889G(this.prevThumbSecondaryValue, sliderView.getThumbSecondaryValue());
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        Intrinsics.m151744j(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        Intrinsics.m151744j(animation, "animation");
        this.hasCanceled = false;
    }
}
