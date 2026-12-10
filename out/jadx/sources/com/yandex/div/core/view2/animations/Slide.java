package com.yandex.div.core.view2.animations;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.AbstractC3455d;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.R;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 /2\u00020\u0001:\u000501234B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006Jc\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ5\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\"\u0010#J5\u0010$\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b$\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00065"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/Slide;", "Lcom/yandex/div/core/view2/animations/OutlineAwareVisibility;", "", "distance", "slideEdge", "<init>", "(II)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroidx/transition/Transition;", "transition", "Landroidx/transition/TransitionValues;", "values", "viewPositionX", "viewPositionY", "", "startX", "startY", "endX", "endY", "Landroid/animation/TimeInterpolator;", "interpolator", "Landroid/animation/Animator;", "A0", "(Landroid/view/View;Landroidx/transition/Transition;Landroidx/transition/TransitionValues;IIFFFFLandroid/animation/TimeInterpolator;)Landroid/animation/Animator;", "transitionValues", "", "m", "(Landroidx/transition/TransitionValues;)V", "h", "Landroid/view/ViewGroup;", "sceneRoot", "startValues", "endValues", "v0", "(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator;", "x0", "U", "I", "getDistance", "()I", "V", "getSlideEdge", "Lcom/yandex/div/core/view2/animations/Slide$SlideCalculator;", "W", "Lcom/yandex/div/core/view2/animations/Slide$SlideCalculator;", "slideCalculator", "X", "Companion", "HorizontalSlideCalculator", "SlideCalculator", "TransitionPositionListener", "VerticalSlideCalculator", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class Slide extends OutlineAwareVisibility {

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Y */
    private static final Slide$Companion$calculatorLeft$1 f132760Y = new HorizontalSlideCalculator() { // from class: com.yandex.div.core.view2.animations.Slide$Companion$calculatorLeft$1
        @Override // com.yandex.div.core.view2.animations.Slide.SlideCalculator
        /* JADX INFO: renamed from: b */
        public float mo121270b(ViewGroup sceneRoot, View view, int distance) {
            Intrinsics.m151744j(sceneRoot, "sceneRoot");
            Intrinsics.m151744j(view, "view");
            return view.getTranslationX() - Slide.INSTANCE.m121268b(distance, view.getRight());
        }
    };

    /* JADX INFO: renamed from: Z */
    private static final Slide$Companion$calculatorTop$1 f132761Z = new VerticalSlideCalculator() { // from class: com.yandex.div.core.view2.animations.Slide$Companion$calculatorTop$1
        @Override // com.yandex.div.core.view2.animations.Slide.SlideCalculator
        /* JADX INFO: renamed from: a */
        public float mo121269a(ViewGroup sceneRoot, View view, int distance) {
            Intrinsics.m151744j(sceneRoot, "sceneRoot");
            Intrinsics.m151744j(view, "view");
            return view.getTranslationY() - Slide.INSTANCE.m121268b(distance, view.getBottom());
        }
    };

    /* JADX INFO: renamed from: a0 */
    private static final Slide$Companion$calculatorRight$1 f132762a0 = new HorizontalSlideCalculator() { // from class: com.yandex.div.core.view2.animations.Slide$Companion$calculatorRight$1
        @Override // com.yandex.div.core.view2.animations.Slide.SlideCalculator
        /* JADX INFO: renamed from: b */
        public float mo121270b(ViewGroup sceneRoot, View view, int distance) {
            Intrinsics.m151744j(sceneRoot, "sceneRoot");
            Intrinsics.m151744j(view, "view");
            return view.getTranslationX() + Slide.INSTANCE.m121268b(distance, sceneRoot.getWidth() - view.getLeft());
        }
    };

    /* JADX INFO: renamed from: b0 */
    private static final Slide$Companion$calculatorBottom$1 f132763b0 = new VerticalSlideCalculator() { // from class: com.yandex.div.core.view2.animations.Slide$Companion$calculatorBottom$1
        @Override // com.yandex.div.core.view2.animations.Slide.SlideCalculator
        /* JADX INFO: renamed from: a */
        public float mo121269a(ViewGroup sceneRoot, View view, int distance) {
            Intrinsics.m151744j(sceneRoot, "sceneRoot");
            Intrinsics.m151744j(view, "view");
            return view.getTranslationY() + Slide.INSTANCE.m121268b(distance, sceneRoot.getHeight() - view.getTop());
        }
    };

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final int distance;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final int slideEdge;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final SlideCalculator slideCalculator;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0004\r\u0010\u0013\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/Slide$Companion;", "", "<init>", "()V", "", "edgeDistance", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)I", "DISTANCE_TO_EDGE", "I", "", "PROPNAME_SCREEN_POSITION", "Ljava/lang/String;", "com/yandex/div/core/view2/animations/Slide$Companion$calculatorBottom$1", "calculatorBottom", "Lcom/yandex/div/core/view2/animations/Slide$Companion$calculatorBottom$1;", "com/yandex/div/core/view2/animations/Slide$Companion$calculatorLeft$1", "calculatorLeft", "Lcom/yandex/div/core/view2/animations/Slide$Companion$calculatorLeft$1;", "com/yandex/div/core/view2/animations/Slide$Companion$calculatorRight$1", "calculatorRight", "Lcom/yandex/div/core/view2/animations/Slide$Companion$calculatorRight$1;", "com/yandex/div/core/view2/animations/Slide$Companion$calculatorTop$1", "calculatorTop", "Lcom/yandex/div/core/view2/animations/Slide$Companion$calculatorTop$1;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final int m121268b(int i3, int i4) {
            return i3 == -1 ? i4 : i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\"\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/Slide$HorizontalSlideCalculator;", "Lcom/yandex/div/core/view2/animations/Slide$SlideCalculator;", "<init>", "()V", "Landroid/view/ViewGroup;", "sceneRoot", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "distance", "", "a", "(Landroid/view/ViewGroup;Landroid/view/View;I)F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    static abstract class HorizontalSlideCalculator implements SlideCalculator {
        @Override // com.yandex.div.core.view2.animations.Slide.SlideCalculator
        /* JADX INFO: renamed from: a */
        public float mo121269a(ViewGroup sceneRoot, View view, int distance) {
            Intrinsics.m151744j(sceneRoot, "sceneRoot");
            Intrinsics.m151744j(view, "view");
            return view.getTranslationY();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\bb\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/Slide$SlideCalculator;", "", "Landroid/view/ViewGroup;", "sceneRoot", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "distance", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/ViewGroup;Landroid/view/View;I)F", "a", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private interface SlideCalculator {
        /* JADX INFO: renamed from: a */
        float mo121269a(ViewGroup sceneRoot, View view, int distance);

        /* JADX INFO: renamed from: b */
        float mo121270b(ViewGroup sceneRoot, View view, int distance);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b#\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0016\u0010*\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010 R\u0016\u0010,\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010 ¨\u0006-"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/Slide$TransitionPositionListener;", "Landroid/animation/AnimatorListenerAdapter;", "Landroidx/transition/Transition$TransitionListener;", "Landroid/view/View;", "originalView", "movingView", "", "startX", "startY", "", "terminalX", "terminalY", "<init>", "(Landroid/view/View;Landroid/view/View;IIFF)V", "Landroid/animation/Animator;", "animation", "", "onAnimationCancel", "(Landroid/animation/Animator;)V", "animator", "onAnimationPause", "onAnimationResume", "Landroidx/transition/Transition;", "transition", "c", "(Landroidx/transition/Transition;)V", "f", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getTerminalX", "()F", "getTerminalY", "e", "I", "", "[I", "transitionPosition", "h", "pausedX", "i", "pausedY", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class TransitionPositionListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final View originalView;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final View movingView;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final float terminalX;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final float terminalY;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int startX;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int startY;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private int[] transitionPosition;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private float pausedX;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private float pausedY;

        public TransitionPositionListener(View originalView, View movingView, int i3, int i4, float f3, float f4) {
            Intrinsics.m151744j(originalView, "originalView");
            Intrinsics.m151744j(movingView, "movingView");
            this.originalView = originalView;
            this.movingView = movingView;
            this.terminalX = f3;
            this.terminalY = f4;
            this.startX = i3 - MathKt.m151831d(movingView.getTranslationX());
            this.startY = i4 - MathKt.m151831d(movingView.getTranslationY());
            Object tag = originalView.getTag(R.id.f131632s);
            int[] iArr = tag instanceof int[] ? (int[]) tag : null;
            this.transitionPosition = iArr;
            if (iArr != null) {
                originalView.setTag(R.id.f131632s, null);
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
            Intrinsics.m151744j(transition, "transition");
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: c */
        public void mo40864c(Transition transition) {
            Intrinsics.m151744j(transition, "transition");
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
            Intrinsics.m151744j(transition, "transition");
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo40866e(Transition transition, boolean z2) {
            AbstractC3455d.m41123a(this, transition, z2);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: f */
        public void mo40867f(Transition transition) {
            Intrinsics.m151744j(transition, "transition");
            this.movingView.setTranslationX(this.terminalX);
            this.movingView.setTranslationY(this.terminalY);
            transition.mo41004d0(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: g */
        public void mo40868g(Transition transition) {
            Intrinsics.m151744j(transition, "transition");
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo40869h(Transition transition, boolean z2) {
            AbstractC3455d.m41124b(this, transition, z2);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.m151744j(animation, "animation");
            if (this.transitionPosition == null) {
                this.transitionPosition = new int[]{this.startX + MathKt.m151831d(this.movingView.getTranslationX()), this.startY + MathKt.m151831d(this.movingView.getTranslationY())};
            }
            this.originalView.setTag(R.id.f131632s, this.transitionPosition);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            Intrinsics.m151744j(animator, "animator");
            this.pausedX = this.movingView.getTranslationX();
            this.pausedY = this.movingView.getTranslationY();
            this.movingView.setTranslationX(this.terminalX);
            this.movingView.setTranslationY(this.terminalY);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            Intrinsics.m151744j(animator, "animator");
            this.movingView.setTranslationX(this.pausedX);
            this.movingView.setTranslationY(this.pausedY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\"\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/Slide$VerticalSlideCalculator;", "Lcom/yandex/div/core/view2/animations/Slide$SlideCalculator;", "<init>", "()V", "Landroid/view/ViewGroup;", "sceneRoot", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "distance", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/ViewGroup;Landroid/view/View;I)F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    static abstract class VerticalSlideCalculator implements SlideCalculator {
        @Override // com.yandex.div.core.view2.animations.Slide.SlideCalculator
        /* JADX INFO: renamed from: b */
        public float mo121270b(ViewGroup sceneRoot, View view, int distance) {
            Intrinsics.m151744j(sceneRoot, "sceneRoot");
            Intrinsics.m151744j(view, "view");
            return view.getTranslationX();
        }
    }

    public Slide(int i3, int i4) {
        this.distance = i3;
        this.slideEdge = i4;
        this.slideCalculator = i4 != 3 ? i4 != 5 ? i4 != 48 ? f132763b0 : f132761Z : f132762a0 : f132760Y;
    }

    /* JADX INFO: renamed from: A0 */
    private final Animator m121266A0(View view, Transition transition, TransitionValues values, int viewPositionX, int viewPositionY, float startX, float startY, float endX, float endY, TimeInterpolator interpolator) {
        float f3;
        float f4;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        Object tag = values.f47881b.getTag(R.id.f131632s);
        int[] iArr = tag instanceof int[] ? (int[]) tag : null;
        if (iArr != null) {
            f3 = (iArr[0] - viewPositionX) + translationX;
            f4 = (iArr[1] - viewPositionY) + translationY;
        } else {
            f3 = startX;
            f4 = startY;
        }
        int iD = viewPositionX + MathKt.m151831d(f3 - translationX);
        int iD2 = viewPositionY + MathKt.m151831d(f4 - translationY);
        view.setTranslationX(f3);
        view.setTranslationY(f4);
        if (f3 == endX && f4 == endY) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f3, endX), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f4, endY));
        Intrinsics.m151743i(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(\n…, startY, endY)\n        )");
        View view2 = values.f47881b;
        Intrinsics.m151743i(view2, "values.view");
        TransitionPositionListener transitionPositionListener = new TransitionPositionListener(view2, view, iD, iD2, translationX, translationY);
        transition.mo40998a(transitionPositionListener);
        objectAnimatorOfPropertyValuesHolder.addListener(transitionPositionListener);
        objectAnimatorOfPropertyValuesHolder.addPauseListener(transitionPositionListener);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(interpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(final TransitionValues transitionValues) {
        Intrinsics.m151744j(transitionValues, "transitionValues");
        super.mo40850h(transitionValues);
        UtilsKt.m121276c(transitionValues, new Function1<int[], Unit>() { // from class: com.yandex.div.core.view2.animations.Slide$captureEndValues$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121271b(int[] position) {
                Intrinsics.m151744j(position, "position");
                Map map = transitionValues.f47880a;
                Intrinsics.m151743i(map, "transitionValues.values");
                map.put("yandex:slide:screenPosition", position);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121271b((int[]) obj);
                return Unit.f175455a;
            }
        });
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(final TransitionValues transitionValues) {
        Intrinsics.m151744j(transitionValues, "transitionValues");
        super.mo40851m(transitionValues);
        UtilsKt.m121276c(transitionValues, new Function1<int[], Unit>() { // from class: com.yandex.div.core.view2.animations.Slide$captureStartValues$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121272b(int[] position) {
                Intrinsics.m151744j(position, "position");
                Map map = transitionValues.f47880a;
                Intrinsics.m151743i(map, "transitionValues.values");
                map.put("yandex:slide:screenPosition", position);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121272b((int[]) obj);
                return Unit.f175455a;
            }
        });
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: v0 */
    public Animator mo40909v0(ViewGroup sceneRoot, View view, TransitionValues startValues, TransitionValues endValues) {
        Intrinsics.m151744j(sceneRoot, "sceneRoot");
        Intrinsics.m151744j(view, "view");
        if (endValues == null) {
            return null;
        }
        Object obj = endValues.f47880a.get("yandex:slide:screenPosition");
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.IntArray");
        int[] iArr = (int[]) obj;
        return m121266A0(ViewCopiesKt.m121291b(view, sceneRoot, this, iArr), this, endValues, iArr[0], iArr[1], this.slideCalculator.mo121270b(sceneRoot, view, this.distance), this.slideCalculator.mo121269a(sceneRoot, view, this.distance), view.getTranslationX(), view.getTranslationY(), m40981A());
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: x0 */
    public Animator mo40910x0(ViewGroup sceneRoot, View view, TransitionValues startValues, TransitionValues endValues) {
        Intrinsics.m151744j(sceneRoot, "sceneRoot");
        Intrinsics.m151744j(view, "view");
        if (startValues == null) {
            return null;
        }
        Object obj = startValues.f47880a.get("yandex:slide:screenPosition");
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.IntArray");
        int[] iArr = (int[]) obj;
        return m121266A0(UtilsKt.m121279f(this, view, sceneRoot, startValues, "yandex:slide:screenPosition"), this, startValues, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.slideCalculator.mo121270b(sceneRoot, view, this.distance), this.slideCalculator.mo121269a(sceneRoot, view, this.distance), m40981A());
    }
}
