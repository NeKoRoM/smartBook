package com.yandex.div.core.view2.animations;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.TransitionValues;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 (2\u00020\u0001:\u0002)*B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u000f\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J9\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\fJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\fJ5\u0010!\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"J5\u0010#\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b#\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%¨\u0006+"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/Scale;", "Lcom/yandex/div/core/view2/animations/OutlineAwareVisibility;", "", "scaleFactor", "pivotX", "pivotY", "<init>", "(FFF)V", "Landroidx/transition/TransitionValues;", "transitionValues", "", "D0", "(Landroidx/transition/TransitionValues;)V", "C0", "fallbackValue", "F0", "(Landroidx/transition/TransitionValues;F)F", "G0", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "startScaleX", "startScaleY", "endScaleX", "endScaleY", "Landroid/animation/Animator;", "E0", "(Landroid/view/View;FFFF)Landroid/animation/Animator;", "m", "h", "Landroid/view/ViewGroup;", "sceneRoot", "startValues", "endValues", "v0", "(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator;", "x0", "U", "F", "V", "W", "X", "Companion", "ScaleAnimatorListener", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class Scale extends OutlineAwareVisibility {

    /* JADX INFO: renamed from: X */
    private static final Companion f132748X = new Companion(null);

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final float scaleFactor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final float pivotX;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final float pivotY;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/Scale$Companion;", "", "()V", "NO_SCALE", "", "PIVOT_CENTER", "PROPNAME_SCALE_X", "", "PROPNAME_SCALE_Y", "PROPNAME_SCREEN_POSITION", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/Scale$ScaleAnimatorListener;", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "nonTransitionScaleX", "nonTransitionScaleY", "<init>", "(Lcom/yandex/div/core/view2/animations/Scale;Landroid/view/View;FF)V", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "a", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isPivotSet", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private final class ScaleAnimatorListener extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final View view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final float nonTransitionScaleX;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final float nonTransitionScaleY;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean isPivotSet;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Scale f132756e;

        public ScaleAnimatorListener(Scale scale, View view, float f3, float f4) {
            Intrinsics.m151744j(view, "view");
            this.f132756e = scale;
            this.view = view;
            this.nonTransitionScaleX = f3;
            this.nonTransitionScaleY = f4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.m151744j(animation, "animation");
            this.view.setScaleX(this.nonTransitionScaleX);
            this.view.setScaleY(this.nonTransitionScaleY);
            if (this.isPivotSet) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.view.resetPivot();
                } else {
                    View view = this.view;
                    view.setPivotX(view.getWidth() * 0.5f);
                    View view2 = this.view;
                    view2.setPivotY(view2.getHeight() * 0.5f);
                }
            }
            animation.removeListener(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.m151744j(animation, "animation");
            this.view.setVisibility(0);
            if (this.f132756e.pivotX == 0.5f && this.f132756e.pivotY == 0.5f) {
                return;
            }
            this.isPivotSet = true;
            View view = this.view;
            view.setPivotX(view.getWidth() * this.f132756e.pivotX);
            View view2 = this.view;
            view2.setPivotY(view2.getHeight() * this.f132756e.pivotY);
        }
    }

    public Scale(float f3, float f4, float f5) {
        this.scaleFactor = f3;
        this.pivotX = f4;
        this.pivotY = f5;
    }

    public /* synthetic */ Scale(float f3, float f4, float f5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, (i3 & 2) != 0 ? 0.5f : f4, (i3 & 4) != 0 ? 0.5f : f5);
    }

    /* JADX INFO: renamed from: C0 */
    private final void m121259C0(TransitionValues transitionValues) {
        int iM41110t0 = m41110t0();
        if (iM41110t0 == 1) {
            Map map = transitionValues.f47880a;
            Intrinsics.m151743i(map, "transitionValues.values");
            map.put("yandex:scale:scaleX", Float.valueOf(1.0f));
            Map map2 = transitionValues.f47880a;
            Intrinsics.m151743i(map2, "transitionValues.values");
            map2.put("yandex:scale:scaleY", Float.valueOf(1.0f));
            return;
        }
        if (iM41110t0 != 2) {
            return;
        }
        Map map3 = transitionValues.f47880a;
        Intrinsics.m151743i(map3, "transitionValues.values");
        map3.put("yandex:scale:scaleX", Float.valueOf(this.scaleFactor));
        Map map4 = transitionValues.f47880a;
        Intrinsics.m151743i(map4, "transitionValues.values");
        map4.put("yandex:scale:scaleY", Float.valueOf(this.scaleFactor));
    }

    /* JADX INFO: renamed from: D0 */
    private final void m121260D0(TransitionValues transitionValues) {
        View view = transitionValues.f47881b;
        int iM41110t0 = m41110t0();
        if (iM41110t0 == 1) {
            Map map = transitionValues.f47880a;
            Intrinsics.m151743i(map, "transitionValues.values");
            map.put("yandex:scale:scaleX", Float.valueOf(this.scaleFactor));
            Map map2 = transitionValues.f47880a;
            Intrinsics.m151743i(map2, "transitionValues.values");
            map2.put("yandex:scale:scaleY", Float.valueOf(this.scaleFactor));
            return;
        }
        if (iM41110t0 != 2) {
            return;
        }
        Map map3 = transitionValues.f47880a;
        Intrinsics.m151743i(map3, "transitionValues.values");
        map3.put("yandex:scale:scaleX", Float.valueOf(view.getScaleX()));
        Map map4 = transitionValues.f47880a;
        Intrinsics.m151743i(map4, "transitionValues.values");
        map4.put("yandex:scale:scaleY", Float.valueOf(view.getScaleY()));
    }

    /* JADX INFO: renamed from: E0 */
    private final Animator m121261E0(View view, float startScaleX, float startScaleY, float endScaleX, float endScaleY) {
        if (startScaleX == endScaleX && startScaleY == endScaleY) {
            return null;
        }
        view.setVisibility(4);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, startScaleX, endScaleX), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, startScaleY, endScaleY));
        objectAnimatorOfPropertyValuesHolder.addListener(new ScaleAnimatorListener(this, view, view.getScaleX(), view.getScaleY()));
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: renamed from: F0 */
    private final float m121262F0(TransitionValues transitionValues, float fallbackValue) {
        Map map;
        Object obj = (transitionValues == null || (map = transitionValues.f47880a) == null) ? null : map.get("yandex:scale:scaleX");
        Float f3 = obj instanceof Float ? (Float) obj : null;
        return f3 != null ? f3.floatValue() : fallbackValue;
    }

    /* JADX INFO: renamed from: G0 */
    private final float m121263G0(TransitionValues transitionValues, float fallbackValue) {
        Map map;
        Object obj = (transitionValues == null || (map = transitionValues.f47880a) == null) ? null : map.get("yandex:scale:scaleY");
        Float f3 = obj instanceof Float ? (Float) obj : null;
        return f3 != null ? f3.floatValue() : fallbackValue;
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(final TransitionValues transitionValues) {
        Intrinsics.m151744j(transitionValues, "transitionValues");
        float scaleX = transitionValues.f47881b.getScaleX();
        float scaleY = transitionValues.f47881b.getScaleY();
        transitionValues.f47881b.setScaleX(1.0f);
        transitionValues.f47881b.setScaleY(1.0f);
        super.mo40850h(transitionValues);
        transitionValues.f47881b.setScaleX(scaleX);
        transitionValues.f47881b.setScaleY(scaleY);
        m121259C0(transitionValues);
        UtilsKt.m121276c(transitionValues, new Function1<int[], Unit>() { // from class: com.yandex.div.core.view2.animations.Scale$captureEndValues$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121264b(int[] position) {
                Intrinsics.m151744j(position, "position");
                Map map = transitionValues.f47880a;
                Intrinsics.m151743i(map, "transitionValues.values");
                map.put("yandex:scale:screenPosition", position);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121264b((int[]) obj);
                return Unit.f175455a;
            }
        });
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(final TransitionValues transitionValues) {
        Intrinsics.m151744j(transitionValues, "transitionValues");
        float scaleX = transitionValues.f47881b.getScaleX();
        float scaleY = transitionValues.f47881b.getScaleY();
        transitionValues.f47881b.setScaleX(1.0f);
        transitionValues.f47881b.setScaleY(1.0f);
        super.mo40851m(transitionValues);
        transitionValues.f47881b.setScaleX(scaleX);
        transitionValues.f47881b.setScaleY(scaleY);
        m121260D0(transitionValues);
        UtilsKt.m121276c(transitionValues, new Function1<int[], Unit>() { // from class: com.yandex.div.core.view2.animations.Scale$captureStartValues$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121265b(int[] position) {
                Intrinsics.m151744j(position, "position");
                Map map = transitionValues.f47880a;
                Intrinsics.m151743i(map, "transitionValues.values");
                map.put("yandex:scale:screenPosition", position);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121265b((int[]) obj);
                return Unit.f175455a;
            }
        });
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: v0 */
    public Animator mo40909v0(ViewGroup sceneRoot, View view, TransitionValues startValues, TransitionValues endValues) {
        Intrinsics.m151744j(sceneRoot, "sceneRoot");
        Intrinsics.m151744j(endValues, "endValues");
        if (view == null) {
            return null;
        }
        float fM121262F0 = m121262F0(startValues, this.scaleFactor);
        float fM121263G0 = m121263G0(startValues, this.scaleFactor);
        float fM121262F1 = m121262F0(endValues, 1.0f);
        float fM121263G1 = m121263G0(endValues, 1.0f);
        Object obj = endValues.f47880a.get("yandex:scale:screenPosition");
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.IntArray");
        return m121261E0(ViewCopiesKt.m121291b(view, sceneRoot, this, (int[]) obj), fM121262F0, fM121263G0, fM121262F1, fM121263G1);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: x0 */
    public Animator mo40910x0(ViewGroup sceneRoot, View view, TransitionValues startValues, TransitionValues endValues) {
        Intrinsics.m151744j(sceneRoot, "sceneRoot");
        Intrinsics.m151744j(startValues, "startValues");
        if (view == null) {
            return null;
        }
        return m121261E0(UtilsKt.m121279f(this, view, sceneRoot, startValues, "yandex:scale:screenPosition"), m121262F0(startValues, 1.0f), m121263G0(startValues, 1.0f), m121262F0(endValues, this.scaleFactor), m121263G0(endValues, this.scaleFactor));
    }
}
