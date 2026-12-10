package com.google.android.material.transition.platform;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.transition.PathMotion;
import android.transition.PatternPathMotion;
import android.transition.Transition;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.PathParser;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.RelativeCornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
class TransitionUtils {

    /* JADX INFO: renamed from: a */
    private static final RectF f85501a = new RectF();

    /* JADX INFO: loaded from: classes2.dex */
    interface CornerSizeBinaryOperator {
        /* JADX INFO: renamed from: a */
        CornerSize mo78902a(CornerSize cornerSize, CornerSize cornerSize2);
    }

    /* JADX INFO: renamed from: b */
    static float m78879b(RectF rectF) {
        return rectF.width() * rectF.height();
    }

    /* JADX INFO: renamed from: c */
    static ShapeAppearanceModel m78880c(ShapeAppearanceModel shapeAppearanceModel, final RectF rectF) {
        return shapeAppearanceModel.m77618y(new ShapeAppearanceModel.CornerSizeUnaryOperator() { // from class: com.google.android.material.transition.platform.a
            @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
            /* JADX INFO: renamed from: a */
            public final CornerSize mo75614a(CornerSize cornerSize) {
                return RelativeCornerSize.m77592b(rectF, cornerSize);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    static Shader m78881d(int i3) {
        return new LinearGradient(0.0f, 0.0f, 0.0f, 0.0f, i3, i3, Shader.TileMode.CLAMP);
    }

    /* JADX INFO: renamed from: e */
    static Object m78882e(Object obj, Object obj2) {
        return obj != null ? obj : obj2;
    }

    /* JADX INFO: renamed from: f */
    static View m78883f(View view, int i3) {
        String resourceName = view.getResources().getResourceName(i3);
        while (view != null) {
            if (view.getId() != i3) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        throw new IllegalArgumentException(resourceName + " is not a valid ancestor");
    }

    /* JADX INFO: renamed from: g */
    static View m78884g(View view, int i3) {
        View viewFindViewById = view.findViewById(i3);
        return viewFindViewById != null ? viewFindViewById : m78883f(view, i3);
    }

    /* JADX INFO: renamed from: h */
    static RectF m78885h(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return new RectF(i3, i4, view.getWidth() + i3, view.getHeight() + i4);
    }

    /* JADX INFO: renamed from: i */
    static RectF m78886i(View view) {
        return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    /* JADX INFO: renamed from: j */
    static Rect m78887j(View view) {
        return new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    /* JADX INFO: renamed from: k */
    private static boolean m78888k(ShapeAppearanceModel shapeAppearanceModel, RectF rectF) {
        return (shapeAppearanceModel.m77611r().mo77508a(rectF) == 0.0f && shapeAppearanceModel.m77613t().mo77508a(rectF) == 0.0f && shapeAppearanceModel.m77606l().mo77508a(rectF) == 0.0f && shapeAppearanceModel.m77604j().mo77508a(rectF) == 0.0f) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    static float m78890m(float f3, float f4, float f5) {
        return f3 + (f5 * (f4 - f3));
    }

    /* JADX INFO: renamed from: n */
    static float m78891n(float f3, float f4, float f5, float f6, float f7) {
        return m78892o(f3, f4, f5, f6, f7, false);
    }

    /* JADX INFO: renamed from: o */
    static float m78892o(float f3, float f4, float f5, float f6, float f7, boolean z2) {
        if (z2 && (f7 < 0.0f || f7 > 1.0f)) {
            return m78890m(f3, f4, f7);
        }
        if (f7 < f5) {
            return f3;
        }
        return f7 > f6 ? f4 : m78890m(f3, f4, (f7 - f5) / (f6 - f5));
    }

    /* JADX INFO: renamed from: p */
    static int m78893p(int i3, int i4, float f3, float f4, float f5) {
        if (f5 < f3) {
            return i3;
        }
        return f5 > f4 ? i4 : (int) m78890m(i3, i4, (f5 - f3) / (f4 - f3));
    }

    /* JADX INFO: renamed from: q */
    static ShapeAppearanceModel m78894q(ShapeAppearanceModel shapeAppearanceModel, ShapeAppearanceModel shapeAppearanceModel2, final RectF rectF, final RectF rectF2, final float f3, final float f4, final float f5) {
        if (f5 < f3) {
            return shapeAppearanceModel;
        }
        return f5 > f4 ? shapeAppearanceModel2 : m78901x(shapeAppearanceModel, shapeAppearanceModel2, rectF, new CornerSizeBinaryOperator() { // from class: com.google.android.material.transition.platform.TransitionUtils.1
            @Override // com.google.android.material.transition.platform.TransitionUtils.CornerSizeBinaryOperator
            /* JADX INFO: renamed from: a */
            public CornerSize mo78902a(CornerSize cornerSize, CornerSize cornerSize2) {
                return new AbsoluteCornerSize(TransitionUtils.m78891n(cornerSize.mo77508a(rectF), cornerSize2.mo77508a(rectF2), f3, f4, f5));
            }
        });
    }

    /* JADX INFO: renamed from: r */
    static boolean m78895r(Transition transition, Context context, int i3) {
        int iM77123f;
        if (i3 == 0 || transition.getDuration() != -1 || (iM77123f = MotionUtils.m77123f(context, i3, -1)) == -1) {
            return false;
        }
        transition.setDuration(iM77123f);
        return true;
    }

    /* JADX INFO: renamed from: s */
    static boolean m78896s(Transition transition, Context context, int i3, TimeInterpolator timeInterpolator) {
        if (i3 == 0 || transition.getInterpolator() != null) {
            return false;
        }
        transition.setInterpolator(MotionUtils.m77124g(context, i3, timeInterpolator));
        return true;
    }

    /* JADX INFO: renamed from: t */
    static boolean m78897t(Transition transition, Context context, int i3) {
        PathMotion pathMotionM78898u;
        if (i3 == 0 || (pathMotionM78898u = m78898u(context, i3)) == null) {
            return false;
        }
        transition.setPathMotion(pathMotionM78898u);
        return true;
    }

    /* JADX INFO: renamed from: u */
    static PathMotion m78898u(Context context, int i3) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i3, typedValue, true)) {
            return null;
        }
        int i4 = typedValue.type;
        if (i4 != 16) {
            if (i4 == 3) {
                return new PatternPathMotion(PathParser.m27104e(String.valueOf(typedValue.string)));
            }
            throw new IllegalArgumentException("Motion path theme attribute must either be an enum value or path data string");
        }
        int i5 = typedValue.data;
        if (i5 == 0) {
            return null;
        }
        if (i5 == 1) {
            return new MaterialArcMotion();
        }
        throw new IllegalArgumentException("Invalid motion path type: " + i5);
    }

    /* JADX INFO: renamed from: v */
    private static int m78899v(Canvas canvas, Rect rect, int i3) {
        RectF rectF = f85501a;
        rectF.set(rect);
        return canvas.saveLayerAlpha(rectF, i3);
    }

    /* JADX INFO: renamed from: w */
    static void m78900w(Canvas canvas, Rect rect, float f3, float f4, float f5, int i3, CanvasCompat.CanvasOperation canvasOperation) {
        if (i3 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(f3, f4);
        canvas.scale(f5, f5);
        if (i3 < 255) {
            m78899v(canvas, rect, i3);
        }
        canvasOperation.mo75372a(canvas);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: x */
    static ShapeAppearanceModel m78901x(ShapeAppearanceModel shapeAppearanceModel, ShapeAppearanceModel shapeAppearanceModel2, RectF rectF, CornerSizeBinaryOperator cornerSizeBinaryOperator) {
        return (m78888k(shapeAppearanceModel, rectF) ? shapeAppearanceModel : shapeAppearanceModel2).m77615v().m77636E(cornerSizeBinaryOperator.mo78902a(shapeAppearanceModel.m77611r(), shapeAppearanceModel2.m77611r())).m77640I(cornerSizeBinaryOperator.mo78902a(shapeAppearanceModel.m77613t(), shapeAppearanceModel2.m77613t())).m77650w(cornerSizeBinaryOperator.mo78902a(shapeAppearanceModel.m77604j(), shapeAppearanceModel2.m77604j())).m77632A(cornerSizeBinaryOperator.mo78902a(shapeAppearanceModel.m77606l(), shapeAppearanceModel2.m77606l())).m77641m();
    }
}
