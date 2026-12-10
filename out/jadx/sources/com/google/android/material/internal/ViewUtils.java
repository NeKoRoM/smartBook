package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.google.android.material.drawable.DrawableUtils;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class ViewUtils {

    /* JADX INFO: renamed from: com.google.android.material.internal.ViewUtils$1 */
    /* JADX INFO: loaded from: classes4.dex */
    class C106991 implements OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f83782a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f83783b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f83784c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ OnApplyWindowInsetsListener f83785d;

        @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
        /* JADX INFO: renamed from: a */
        public WindowInsetsCompat mo75140a(View view, WindowInsetsCompat windowInsetsCompat, RelativePadding relativePadding) {
            if (this.f83782a) {
                relativePadding.f83791d += windowInsetsCompat.m28194j();
            }
            boolean zM77050o = ViewUtils.m77050o(view);
            if (this.f83783b) {
                if (zM77050o) {
                    relativePadding.f83790c += windowInsetsCompat.m28195k();
                } else {
                    relativePadding.f83788a += windowInsetsCompat.m28195k();
                }
            }
            if (this.f83784c) {
                if (zM77050o) {
                    relativePadding.f83788a += windowInsetsCompat.m28196l();
                } else {
                    relativePadding.f83790c += windowInsetsCompat.m28196l();
                }
            }
            relativePadding.m77058a(view);
            OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f83785d;
            return onApplyWindowInsetsListener != null ? onApplyWindowInsetsListener.mo75140a(view, windowInsetsCompat, relativePadding) : windowInsetsCompat;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface OnApplyWindowInsetsListener {
        /* JADX INFO: renamed from: a */
        WindowInsetsCompat mo75140a(View view, WindowInsetsCompat windowInsetsCompat, RelativePadding relativePadding);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class RelativePadding {

        /* JADX INFO: renamed from: a */
        public int f83788a;

        /* JADX INFO: renamed from: b */
        public int f83789b;

        /* JADX INFO: renamed from: c */
        public int f83790c;

        /* JADX INFO: renamed from: d */
        public int f83791d;

        public RelativePadding(int i3, int i4, int i5, int i6) {
            this.f83788a = i3;
            this.f83789b = i4;
            this.f83790c = i5;
            this.f83791d = i6;
        }

        public RelativePadding(RelativePadding relativePadding) {
            this.f83788a = relativePadding.f83788a;
            this.f83789b = relativePadding.f83789b;
            this.f83790c = relativePadding.f83790c;
            this.f83791d = relativePadding.f83791d;
        }

        /* JADX INFO: renamed from: a */
        public void m77058a(View view) {
            ViewCompat.m27889O0(view, this.f83788a, this.f83789b, this.f83790c, this.f83791d);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m77037b(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Rect m77038c(View view, View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i5 = i3 - iArr2[0];
        int i6 = i4 - iArr2[1];
        return new Rect(i5, i6, view2.getWidth() + i5, view2.getHeight() + i6);
    }

    /* JADX INFO: renamed from: d */
    public static Rect m77039d(View view) {
        return m77040e(view, 0);
    }

    /* JADX INFO: renamed from: e */
    public static Rect m77040e(View view, int i3) {
        return new Rect(view.getLeft(), view.getTop() + i3, view.getRight(), view.getBottom() + i3);
    }

    /* JADX INFO: renamed from: f */
    public static void m77041f(View view, final OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        final RelativePadding relativePadding = new RelativePadding(ViewCompat.m27880K(view), view.getPaddingTop(), ViewCompat.m27878J(view), view.getPaddingBottom());
        ViewCompat.m27887N0(view, new androidx.core.view.OnApplyWindowInsetsListener() { // from class: com.google.android.material.internal.ViewUtils.2
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* JADX INFO: renamed from: a */
            public WindowInsetsCompat mo721a(View view2, WindowInsetsCompat windowInsetsCompat) {
                return onApplyWindowInsetsListener.mo75140a(view2, windowInsetsCompat, new RelativePadding(relativePadding));
            }
        });
        m77055t(view);
    }

    /* JADX INFO: renamed from: g */
    public static float m77042g(Context context, int i3) {
        return TypedValue.applyDimension(1, i3, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: h */
    public static Integer m77043h(View view) {
        ColorStateList colorStateListM76552g = DrawableUtils.m76552g(view.getBackground());
        if (colorStateListM76552g != null) {
            return Integer.valueOf(colorStateListM76552g.getDefaultColor());
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static ViewGroup m77044i(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    /* JADX INFO: renamed from: j */
    public static ViewOverlayImpl m77045j(View view) {
        return m77047l(m77044i(view));
    }

    /* JADX INFO: renamed from: k */
    private static InputMethodManager m77046k(View view) {
        return (InputMethodManager) ContextCompat.getSystemService(view.getContext(), InputMethodManager.class);
    }

    /* JADX INFO: renamed from: l */
    public static ViewOverlayImpl m77047l(View view) {
        if (view == null) {
            return null;
        }
        return new ViewOverlayApi18(view);
    }

    /* JADX INFO: renamed from: m */
    public static float m77048m(View view) {
        float fM27963z = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fM27963z += ViewCompat.m27963z((View) parent);
        }
        return fM27963z;
    }

    /* JADX INFO: renamed from: n */
    public static void m77049n(View view, boolean z2) {
        WindowInsetsControllerCompat windowInsetsControllerCompatM27892Q;
        if (z2 && (windowInsetsControllerCompatM27892Q = ViewCompat.m27892Q(view)) != null) {
            windowInsetsControllerCompatM27892Q.m28261a(WindowInsetsCompat.Type.m28251c());
            return;
        }
        InputMethodManager inputMethodManagerM77046k = m77046k(view);
        if (inputMethodManagerM77046k != null) {
            inputMethodManagerM77046k.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m77050o(View view) {
        return ViewCompat.m27870F(view) == 1;
    }

    /* JADX INFO: renamed from: q */
    public static PorterDuff.Mode m77052q(int i3, PorterDuff.Mode mode) {
        if (i3 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i3 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i3 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i3) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m77053r(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            m77054s(view.getViewTreeObserver(), onGlobalLayoutListener);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m77054s(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    /* JADX INFO: renamed from: t */
    public static void m77055t(View view) {
        if (ViewCompat.m27908Y(view)) {
            ViewCompat.m27950s0(view);
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.google.android.material.internal.ViewUtils.3
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    view2.removeOnAttachStateChangeListener(this);
                    ViewCompat.m27950s0(view2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                }
            });
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m77056u(final View view, final boolean z2) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.e
            @Override // java.lang.Runnable
            public final void run() {
                ViewUtils.m77057v(view, z2);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public static void m77057v(View view, boolean z2) {
        WindowInsetsControllerCompat windowInsetsControllerCompatM27892Q;
        if (!z2 || (windowInsetsControllerCompatM27892Q = ViewCompat.m27892Q(view)) == null) {
            m77046k(view).showSoftInput(view, 1);
        } else {
            windowInsetsControllerCompatM27892Q.m28266f(WindowInsetsCompat.Type.m28251c());
        }
    }
}
