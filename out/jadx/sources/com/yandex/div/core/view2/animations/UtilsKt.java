package com.yandex.div.core.view2.animations;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import androidx.core.content.ContextCompat;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.R;
import com.yandex.div.core.animation.ReverseInterpolatorKt;
import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAnimation;
import com.yandex.div2.DivAnimationInterpolator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\u001a3\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0015*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010&\u001a\u0004\u0018\u00010\u001f*\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010(\u001a\u0004\u0018\u00010\u001f*\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b(\u0010'\"\u001a\u0010,\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, m150671d2 = {"Landroidx/transition/Transition;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/ViewGroup;", "sceneRoot", "Landroidx/transition/TransitionValues;", "values", "", "positionKey", "f", "(Landroidx/transition/Transition;Landroid/view/View;Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;Ljava/lang/String;)Landroid/view/View;", "transitionValues", "Lkotlin/Function1;", "", "", "savePosition", "c", "(Landroidx/transition/TransitionValues;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivAnimation;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "expressionResolver", "Lkotlin/Function2;", "Landroid/view/MotionEvent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivAnimation;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/view/View;)Lkotlin/jvm/functions/Function2;", "resolver", "", "reverse", "Landroid/view/animation/Animation;", "h", "(Lcom/yandex/div2/DivAnimation;Lcom/yandex/div/json/expressions/ExpressionResolver;ZLandroid/view/View;)Landroid/view/animation/Animation;", "", "startValue", "endValue", "Landroid/view/animation/ScaleAnimation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FF)Landroid/view/animation/ScaleAnimation;", "", "a", "(Ljava/lang/Double;)Ljava/lang/Float;", "g", "Lcom/yandex/div2/DivAnimation;", "e", "()Lcom/yandex/div2/DivAnimation;", "DEFAULT_CLICK_ANIMATION", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class UtilsKt {

    /* JADX INFO: renamed from: a */
    private static final DivAnimation f132780a;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132781a;

        static {
            int[] iArr = new int[DivAnimation.Name.values().length];
            try {
                iArr[DivAnimation.Name.SET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivAnimation.Name.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivAnimation.Name.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DivAnimation.Name.NO_ANIMATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f132781a = iArr;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f132780a = new DivAnimation(companion.m124188a(100L), companion.m124188a(Double.valueOf(0.6d)), null, null, companion.m124188a(DivAnimation.Name.FADE), null, null, companion.m124188a(Double.valueOf(1.0d)), 108, null);
    }

    /* JADX INFO: renamed from: a */
    private static final Float m121274a(Double d3) {
        if (d3 != null) {
            return Float.valueOf(RangesKt.m151911l((float) d3.doubleValue(), 0.0f, 1.0f));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Function2 m121275b(DivAnimation divAnimation, ExpressionResolver expressionResolver, View view) {
        Intrinsics.m151744j(divAnimation, "<this>");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        Intrinsics.m151744j(view, "view");
        final Animation animationM121282i = m121282i(divAnimation, expressionResolver, false, view, 2, null);
        final Animation animationM121282i2 = m121282i(divAnimation, expressionResolver, true, null, 4, null);
        if (animationM121282i == null && animationM121282i2 == null) {
            return null;
        }
        return new Function2<View, MotionEvent, Unit>() { // from class: com.yandex.div.core.view2.animations.UtilsKt$asTouchListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m121283b(View v2, MotionEvent event) {
                Animation animation;
                Intrinsics.m151744j(v2, "v");
                Intrinsics.m151744j(event, "event");
                if (v2.isEnabled() && v2.isClickable() && v2.hasOnClickListeners()) {
                    int action = event.getAction();
                    if (action == 0) {
                        Animation animation2 = animationM121282i;
                        if (animation2 != null) {
                            v2.startAnimation(animation2);
                            return;
                        }
                        return;
                    }
                    if ((action == 1 || action == 3) && (animation = animationM121282i2) != null) {
                        v2.startAnimation(animation);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m121283b((View) obj, (MotionEvent) obj2);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static final void m121276c(TransitionValues transitionValues, Function1 savePosition) {
        Intrinsics.m151744j(transitionValues, "transitionValues");
        Intrinsics.m151744j(savePosition, "savePosition");
        int[] iArr = new int[2];
        transitionValues.f47881b.getLocationOnScreen(iArr);
        savePosition.invoke(iArr);
    }

    /* JADX INFO: renamed from: d */
    private static final ScaleAnimation m121277d(float f3, float f4) {
        return new ScaleAnimation(f3, f4, f3, f4, 1, 0.5f, 1, 0.5f);
    }

    /* JADX INFO: renamed from: e */
    public static final DivAnimation m121278e() {
        return f132780a;
    }

    /* JADX INFO: renamed from: f */
    public static final View m121279f(Transition transition, View view, ViewGroup sceneRoot, TransitionValues values, String positionKey) {
        Intrinsics.m151744j(transition, "<this>");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(sceneRoot, "sceneRoot");
        Intrinsics.m151744j(values, "values");
        Intrinsics.m151744j(positionKey, "positionKey");
        if (Intrinsics.m151739e(values.f47881b, view) || !ViewsKt.m120820d(view)) {
            return view;
        }
        Object obj = values.f47880a.get(positionKey);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.IntArray");
        return ViewCopiesKt.m121291b(view, sceneRoot, transition, (int[]) obj);
    }

    /* JADX INFO: renamed from: g */
    private static final Float m121280g(Double d3) {
        if (d3 != null) {
            return Float.valueOf(RangesKt.m151902c((float) d3.doubleValue(), 0.0f));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8 A[LOOP:1: B:61:0x00d6->B:62:0x00d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ff  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    private static final Animation m121281h(DivAnimation divAnimation, ExpressionResolver expressionResolver, boolean z2, View view) {
        AnimationSet animationSet;
        float fFloatValue;
        ScaleAnimation scaleAnimationM121277d;
        ArrayList arrayList;
        Drawable drawable;
        int numberOfLayers;
        int i3;
        AlphaAnimation alphaAnimation;
        DivAnimation.Name name = (DivAnimation.Name) divAnimation.name.mo124184c(expressionResolver);
        int i4 = WhenMappings.f132781a[name.ordinal()];
        if (i4 != 1) {
            animationSet = 0;
            animationSet = 0;
            animationSet = 0;
            animationSet = 0;
            if (i4 == 2) {
                if (z2) {
                    Expression expression = divAnimation.endValue;
                    Float fM121280g = m121280g(expression != null ? (Double) expression.mo124184c(expressionResolver) : null);
                    float fFloatValue2 = fM121280g != null ? fM121280g.floatValue() : 0.95f;
                    Expression expression2 = divAnimation.startValue;
                    Float fM121280g2 = m121280g(expression2 != null ? (Double) expression2.mo124184c(expressionResolver) : null);
                    scaleAnimationM121277d = m121277d(fFloatValue2, fM121280g2 != null ? fM121280g2.floatValue() : 1.0f);
                } else {
                    Expression expression3 = divAnimation.startValue;
                    Float fM121280g3 = m121280g(expression3 != null ? (Double) expression3.mo124184c(expressionResolver) : null);
                    fFloatValue = fM121280g3 != null ? fM121280g3.floatValue() : 1.0f;
                    Expression expression4 = divAnimation.endValue;
                    Float fM121280g4 = m121280g(expression4 != null ? (Double) expression4.mo124184c(expressionResolver) : null);
                    scaleAnimationM121277d = m121277d(fFloatValue, fM121280g4 != null ? fM121280g4.floatValue() : 0.95f);
                }
                animationSet = scaleAnimationM121277d;
            } else if (i4 != 3) {
                if (i4 != 4) {
                    if (z2) {
                        Expression expression5 = divAnimation.endValue;
                        Float fM121274a = m121274a(expression5 != null ? (Double) expression5.mo124184c(expressionResolver) : null);
                        float fFloatValue3 = fM121274a != null ? fM121274a.floatValue() : 0.6f;
                        Expression expression6 = divAnimation.startValue;
                        Float fM121274a2 = m121274a(expression6 != null ? (Double) expression6.mo124184c(expressionResolver) : null);
                        alphaAnimation = new AlphaAnimation(fFloatValue3, fM121274a2 != null ? fM121274a2.floatValue() : 1.0f);
                    } else {
                        Expression expression7 = divAnimation.startValue;
                        Float fM121274a3 = m121274a(expression7 != null ? (Double) expression7.mo124184c(expressionResolver) : null);
                        fFloatValue = fM121274a3 != null ? fM121274a3.floatValue() : 1.0f;
                        Expression expression8 = divAnimation.endValue;
                        Float fM121274a4 = m121274a(expression8 != null ? (Double) expression8.mo124184c(expressionResolver) : null);
                        alphaAnimation = new AlphaAnimation(fFloatValue, fM121274a4 != null ? fM121274a4.floatValue() : 0.6f);
                    }
                    animationSet = alphaAnimation;
                }
            } else if (view != null) {
                Drawable background = view.getBackground();
                LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
                if (layerDrawable != null) {
                    IntRange intRangeU = RangesKt.m151920u(0, layerDrawable.getNumberOfLayers());
                    if ((intRangeU instanceof Collection) && ((Collection) intRangeU).isEmpty()) {
                        arrayList = new ArrayList();
                        if (layerDrawable != null) {
                            numberOfLayers = layerDrawable.getNumberOfLayers();
                            for (i3 = 0; i3 < numberOfLayers; i3++) {
                                Drawable drawable2 = layerDrawable.getDrawable(i3);
                                Intrinsics.m151743i(drawable2, "it.getDrawable(i)");
                                arrayList.add(drawable2);
                            }
                        } else {
                            Drawable background2 = view.getBackground();
                            Intrinsics.m151743i(background2, "view.background");
                            arrayList.add(background2);
                        }
                        drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.f131611c);
                        if (drawable != null) {
                            arrayList.add(drawable);
                        }
                        LayerDrawable layerDrawable2 = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[0]));
                        layerDrawable2.setId(arrayList.size() - 1, R.drawable.f131611c);
                        view.setBackground(layerDrawable2);
                    } else {
                        Iterator it = intRangeU.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                arrayList = new ArrayList();
                                if (layerDrawable != null) {
                                    numberOfLayers = layerDrawable.getNumberOfLayers();
                                    while (i3 < numberOfLayers) {
                                        Drawable drawable3 = layerDrawable.getDrawable(i3);
                                        Intrinsics.m151743i(drawable3, "it.getDrawable(i)");
                                        arrayList.add(drawable3);
                                    }
                                } else {
                                    Drawable background3 = view.getBackground();
                                    Intrinsics.m151743i(background3, "view.background");
                                    arrayList.add(background3);
                                }
                                drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.f131611c);
                                if (drawable != null) {
                                    arrayList.add(drawable);
                                }
                                LayerDrawable layerDrawable3 = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[0]));
                                layerDrawable3.setId(arrayList.size() - 1, R.drawable.f131611c);
                                view.setBackground(layerDrawable3);
                            } else if (layerDrawable.getId(((IntIterator) it).mo2657a()) == R.drawable.f131611c) {
                            }
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                    if (layerDrawable != null) {
                        numberOfLayers = layerDrawable.getNumberOfLayers();
                        while (i3 < numberOfLayers) {
                            Drawable drawable4 = layerDrawable.getDrawable(i3);
                            Intrinsics.m151743i(drawable4, "it.getDrawable(i)");
                            arrayList.add(drawable4);
                        }
                    } else {
                        Drawable background4 = view.getBackground();
                        Intrinsics.m151743i(background4, "view.background");
                        arrayList.add(background4);
                    }
                    drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.f131611c);
                    if (drawable != null) {
                        arrayList.add(drawable);
                    }
                    LayerDrawable layerDrawable4 = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[0]));
                    layerDrawable4.setId(arrayList.size() - 1, R.drawable.f131611c);
                    view.setBackground(layerDrawable4);
                }
            }
        } else {
            animationSet = new AnimationSet(false);
            List list = divAnimation.items;
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Animation animationM121281h = m121281h((DivAnimation) it2.next(), expressionResolver, z2, view);
                    if (animationM121281h != null) {
                        animationSet.addAnimation(animationM121281h);
                    }
                }
            }
        }
        if (name != DivAnimation.Name.SET) {
            if (animationSet != 0) {
                animationSet.setInterpolator(z2 ? ReverseInterpolatorKt.m120138a(DivUtilKt.m120769c((DivAnimationInterpolator) divAnimation.interpolator.mo124184c(expressionResolver))) : DivUtilKt.m120769c((DivAnimationInterpolator) divAnimation.interpolator.mo124184c(expressionResolver)));
            }
            if (animationSet != 0) {
                animationSet.setDuration(((Number) divAnimation.duration.mo124184c(expressionResolver)).longValue());
            }
        }
        if (animationSet != 0) {
            animationSet.setStartOffset(((Number) divAnimation.startDelay.mo124184c(expressionResolver)).longValue());
        }
        if (animationSet != 0) {
            animationSet.setFillAfter(true);
        }
        return animationSet;
    }

    /* JADX INFO: renamed from: i */
    static /* synthetic */ Animation m121282i(DivAnimation divAnimation, ExpressionResolver expressionResolver, boolean z2, View view, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            view = null;
        }
        return m121281h(divAnimation, expressionResolver, z2, view);
    }
}
