package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class w92 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final ha2 f160459a = new ha2(new u91(), new ia2());

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f160460b = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w92$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class ViewTreeObserverOnPreDrawListenerC22679a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewTreeObserver.OnPreDrawListener f160461a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f160462b;

        ViewTreeObserverOnPreDrawListenerC22679a(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            this.f160461a = onPreDrawListener;
            this.f160462b = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            this.f160461a.onPreDraw();
            this.f160462b.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final int m142362a(int i3, float f3) {
        return Color.argb(RangesKt.m151903d(0, RangesKt.m151907h(255, (int) ((255 * (100 - f3)) / 100.0f))), Color.red(i3), Color.green(i3), Color.blue(i3));
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final int m142363a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return context.getResources().getDisplayMetrics().densityDpi;
    }

    @Deprecated
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final int m142364a(@NotNull Context context, float f3) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        return MathKt.m151831d(TypedValue.applyDimension(1, f3, context.getResources().getDisplayMetrics()));
    }

    @Deprecated
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final int m142365a(@NotNull Context context, int i3) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        return MathKt.m151831d(i3 / context.getResources().getDisplayMetrics().density);
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final int m142366a(@NotNull Context context, @NotNull n91 requestedOrientation) {
        n91 n91Var;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(requestedOrientation, "requestedOrientation");
        n91 n91VarM143307a = C22853yp.m143307a(context);
        return (n91VarM143307a == requestedOrientation || n91VarM143307a == (n91Var = n91.f155840e) || (requestedOrientation == n91Var && n91VarM143307a != n91.f155838c)) ? m142371b(context) : m142373c(context);
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final int m142367a(@Nullable View view) {
        int iM142372b;
        if (view == null || !view.isShown() || (iM142372b = m142372b(view)) <= 0) {
            return 0;
        }
        int width = view.getLayoutParams().width > 0 ? view.getLayoutParams().width : view.getWidth();
        int height = view.getLayoutParams().height > 0 ? view.getLayoutParams().height : view.getHeight();
        if (height <= 0 || width <= 0) {
            return 0;
        }
        return (iM142372b * 100) / (height * width);
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m142368a(@NotNull View view, @NotNull ViewTreeObserver.OnPreDrawListener callback) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(callback, "callback");
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC22679a(view, callback));
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m142369a(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null) {
            try {
                if (viewGroup.getParent() instanceof ViewGroup) {
                    ViewParent parent = viewGroup.getParent();
                    Intrinsics.m151742h(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) parent).removeView(viewGroup);
                }
            } catch (Exception unused) {
            }
            try {
                viewGroup.removeAllViews();
            } catch (Exception unused2) {
            }
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m142370a(@Nullable View view, int i3) {
        return m142367a(view) >= i3;
    }

    @JvmStatic
    /* JADX INFO: renamed from: b */
    public static final int m142371b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        float f3 = context.getResources().getDisplayMetrics().heightPixels + 0.0f;
        Intrinsics.m151744j(context, "context");
        return (int) ((f3 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @JvmStatic
    /* JADX INFO: renamed from: b */
    public static final int m142372b(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        if (view.isShown()) {
            return f160459a.m136937a(view);
        }
        return 0;
    }

    @JvmStatic
    /* JADX INFO: renamed from: c */
    public static final int m142373c(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        float f3 = context.getResources().getDisplayMetrics().widthPixels + 0.0f;
        Intrinsics.m151744j(context, "context");
        return (int) ((f3 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @JvmStatic
    /* JADX INFO: renamed from: c */
    public static final boolean m142374c(@Nullable View view) {
        if (view == null) {
            return false;
        }
        Intrinsics.m151744j(view, "view");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i3 = iArr[0];
        int width = view.getWidth() + i3;
        int i4 = iArr[1];
        Rect rect = new Rect(i3, i4, width, view.getHeight() + i4);
        Rect rect2 = new Rect();
        try {
            view.getWindowVisibleDisplayFrame(rect2);
        } catch (NullPointerException unused) {
        }
        return !((rect.bottom <= rect2.top || rect.top >= rect2.bottom) || (rect.right <= rect2.left || rect.left >= rect2.right));
    }

    @JvmStatic
    /* JADX INFO: renamed from: d */
    public static final boolean m142375d(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        if (view.isShown()) {
            return (view.getAlpha() > 0.0f ? 1 : (view.getAlpha() == 0.0f ? 0 : -1)) == 0;
        }
        return true;
    }

    @JvmStatic
    /* JADX INFO: renamed from: e */
    public static final boolean m142376e(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        Drawable background = view.getBackground();
        return (background == null || ((float) background.getAlpha()) == 0.0f) ? false : true;
    }
}
