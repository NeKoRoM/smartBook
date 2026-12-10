package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.Insets;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public class WindowInsetsCompat {

    /* JADX INFO: renamed from: b */
    public static final WindowInsetsCompat f36055b;

    /* JADX INFO: renamed from: a */
    private final Impl f36056a;

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    @SuppressLint({"SoonBlockedPrivateApi"})
    static class Api21ReflectionHolder {

        /* JADX INFO: renamed from: a */
        private static Field f36057a;

        /* JADX INFO: renamed from: b */
        private static Field f36058b;

        /* JADX INFO: renamed from: c */
        private static Field f36059c;

        /* JADX INFO: renamed from: d */
        private static boolean f36060d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f36057a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f36058b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f36059c = declaredField3;
                declaredField3.setAccessible(true);
                f36060d = true;
            } catch (ReflectiveOperationException e3) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e3.getMessage(), e3);
            }
        }

        /* JADX INFO: renamed from: a */
        public static WindowInsetsCompat m28208a(View view) {
            if (f36060d && view.isAttachedToWindow()) {
                try {
                    Object obj = f36057a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f36058b.get(obj);
                        Rect rect2 = (Rect) f36059c.get(obj);
                        if (rect != null && rect2 != null) {
                            WindowInsetsCompat windowInsetsCompatM28209a = new Builder().m28211c(Insets.m27092c(rect)).m28212d(Insets.m27092c(rect2)).m28209a();
                            windowInsetsCompatM28209a.m28205v(windowInsetsCompatM28209a);
                            windowInsetsCompatM28209a.m28188d(view.getRootView());
                            return windowInsetsCompatM28209a;
                        }
                    }
                } catch (IllegalAccessException e3) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e3.getMessage(), e3);
                }
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final BuilderImpl f36061a;

        public Builder() {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                this.f36061a = new BuilderImpl30();
            } else if (i3 >= 29) {
                this.f36061a = new BuilderImpl29();
            } else {
                this.f36061a = new BuilderImpl20();
            }
        }

        public Builder(WindowInsetsCompat windowInsetsCompat) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                this.f36061a = new BuilderImpl30(windowInsetsCompat);
            } else if (i3 >= 29) {
                this.f36061a = new BuilderImpl29(windowInsetsCompat);
            } else {
                this.f36061a = new BuilderImpl20(windowInsetsCompat);
            }
        }

        /* JADX INFO: renamed from: a */
        public WindowInsetsCompat m28209a() {
            return this.f36061a.mo28214b();
        }

        /* JADX INFO: renamed from: b */
        public Builder m28210b(int i3, Insets insets) {
            this.f36061a.mo28215c(i3, insets);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m28211c(Insets insets) {
            this.f36061a.mo28217e(insets);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m28212d(Insets insets) {
            this.f36061a.mo28219g(insets);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class BuilderImpl {

        /* JADX INFO: renamed from: a */
        private final WindowInsetsCompat f36062a;

        /* JADX INFO: renamed from: b */
        Insets[] f36063b;

        BuilderImpl() {
            this(new WindowInsetsCompat((WindowInsetsCompat) null));
        }

        BuilderImpl(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f36062a = windowInsetsCompat;
        }

        /* JADX INFO: renamed from: a */
        protected final void m28213a() {
            Insets[] insetsArr = this.f36063b;
            if (insetsArr != null) {
                Insets insetsM28190f = insetsArr[Type.m28252d(1)];
                Insets insetsM28190f2 = this.f36063b[Type.m28252d(2)];
                if (insetsM28190f2 == null) {
                    insetsM28190f2 = this.f36062a.m28190f(2);
                }
                if (insetsM28190f == null) {
                    insetsM28190f = this.f36062a.m28190f(1);
                }
                mo28219g(Insets.m27090a(insetsM28190f, insetsM28190f2));
                Insets insets = this.f36063b[Type.m28252d(16)];
                if (insets != null) {
                    mo28218f(insets);
                }
                Insets insets2 = this.f36063b[Type.m28252d(32)];
                if (insets2 != null) {
                    mo28216d(insets2);
                }
                Insets insets3 = this.f36063b[Type.m28252d(64)];
                if (insets3 != null) {
                    mo28220h(insets3);
                }
            }
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        WindowInsetsCompat mo28214b() {
            m28213a();
            return this.f36062a;
        }

        /* JADX INFO: renamed from: c */
        void mo28215c(int i3, @NonNull Insets insets) {
            if (this.f36063b == null) {
                this.f36063b = new Insets[9];
            }
            for (int i4 = 1; i4 <= 256; i4 <<= 1) {
                if ((i3 & i4) != 0) {
                    this.f36063b[Type.m28252d(i4)] = insets;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void mo28216d(@NonNull Insets insets) {
        }

        /* JADX INFO: renamed from: e */
        void mo28217e(@NonNull Insets insets) {
        }

        /* JADX INFO: renamed from: f */
        void mo28218f(@NonNull Insets insets) {
        }

        /* JADX INFO: renamed from: g */
        void mo28219g(@NonNull Insets insets) {
        }

        /* JADX INFO: renamed from: h */
        void mo28220h(@NonNull Insets insets) {
        }
    }

    @RequiresApi
    private static class BuilderImpl20 extends BuilderImpl {

        /* JADX INFO: renamed from: e */
        private static Field f36064e;

        /* JADX INFO: renamed from: f */
        private static boolean f36065f;

        /* JADX INFO: renamed from: g */
        private static Constructor f36066g;

        /* JADX INFO: renamed from: h */
        private static boolean f36067h;

        /* JADX INFO: renamed from: c */
        private WindowInsets f36068c;

        /* JADX INFO: renamed from: d */
        private Insets f36069d;

        BuilderImpl20() {
            this.f36068c = m28221i();
        }

        BuilderImpl20(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            this.f36068c = windowInsetsCompat.m28207x();
        }

        @Nullable
        /* JADX INFO: renamed from: i */
        private static WindowInsets m28221i() {
            if (!f36065f) {
                try {
                    f36064e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e3);
                }
                f36065f = true;
            }
            Field field = f36064e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e4);
                }
            }
            if (!f36067h) {
                try {
                    f36066g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e5);
                }
                f36067h = true;
            }
            Constructor constructor = f36066g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e6);
                }
            }
            return null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        @NonNull
        /* JADX INFO: renamed from: b */
        WindowInsetsCompat mo28214b() {
            m28213a();
            WindowInsetsCompat windowInsetsCompatM28183y = WindowInsetsCompat.m28183y(this.f36068c);
            windowInsetsCompatM28183y.m28203t(this.f36063b);
            windowInsetsCompatM28183y.m28206w(this.f36069d);
            return windowInsetsCompatM28183y;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: e */
        void mo28217e(@Nullable Insets insets) {
            this.f36069d = insets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: g */
        void mo28219g(@NonNull Insets insets) {
            WindowInsets windowInsets = this.f36068c;
            if (windowInsets != null) {
                this.f36068c = windowInsets.replaceSystemWindowInsets(insets.f35484a, insets.f35485b, insets.f35486c, insets.f35487d);
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static class BuilderImpl29 extends BuilderImpl {

        /* JADX INFO: renamed from: c */
        final WindowInsets.Builder f36070c;

        BuilderImpl29() {
            this.f36070c = AbstractC2147v0.m28607a();
        }

        BuilderImpl29(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            WindowInsets windowInsetsM28207x = windowInsetsCompat.m28207x();
            this.f36070c = windowInsetsM28207x != null ? AbstractC2145u0.m28606a(windowInsetsM28207x) : AbstractC2147v0.m28607a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        @NonNull
        /* JADX INFO: renamed from: b */
        WindowInsetsCompat mo28214b() {
            m28213a();
            WindowInsetsCompat windowInsetsCompatM28183y = WindowInsetsCompat.m28183y(this.f36070c.build());
            windowInsetsCompatM28183y.m28203t(this.f36063b);
            return windowInsetsCompatM28183y;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: d */
        void mo28216d(@NonNull Insets insets) {
            this.f36070c.setMandatorySystemGestureInsets(insets.m27094e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: e */
        void mo28217e(@NonNull Insets insets) {
            this.f36070c.setStableInsets(insets.m27094e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: f */
        void mo28218f(@NonNull Insets insets) {
            this.f36070c.setSystemGestureInsets(insets.m27094e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: g */
        void mo28219g(@NonNull Insets insets) {
            this.f36070c.setSystemWindowInsets(insets.m27094e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: h */
        void mo28220h(@NonNull Insets insets) {
            this.f36070c.setTappableElementInsets(insets.m27094e());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private static class BuilderImpl30 extends BuilderImpl29 {
        BuilderImpl30() {
        }

        BuilderImpl30(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        /* JADX INFO: renamed from: c */
        void mo28215c(int i3, @NonNull Insets insets) {
            this.f36070c.setInsets(TypeImpl30.m28259a(i3), insets.m27094e());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class Impl {

        /* JADX INFO: renamed from: b */
        static final WindowInsetsCompat f36071b = new Builder().m28209a().m28185a().m28186b().m28187c();

        /* JADX INFO: renamed from: a */
        final WindowInsetsCompat f36072a;

        Impl(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f36072a = windowInsetsCompat;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        WindowInsetsCompat mo28222a() {
            return this.f36072a;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        WindowInsetsCompat mo28223b() {
            return this.f36072a;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        WindowInsetsCompat mo28224c() {
            return this.f36072a;
        }

        /* JADX INFO: renamed from: d */
        void mo28225d(@NonNull View view) {
        }

        /* JADX INFO: renamed from: e */
        void mo28226e(@NonNull WindowInsetsCompat windowInsetsCompat) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl)) {
                return false;
            }
            Impl impl = (Impl) obj;
            return mo28237p() == impl.mo28237p() && mo28236o() == impl.mo28236o() && ObjectsCompat.m27654a(mo28233l(), impl.mo28233l()) && ObjectsCompat.m27654a(mo28231j(), impl.mo28231j()) && ObjectsCompat.m27654a(mo28227f(), impl.mo28227f());
        }

        @Nullable
        /* JADX INFO: renamed from: f */
        DisplayCutoutCompat mo28227f() {
            return null;
        }

        @NonNull
        /* JADX INFO: renamed from: g */
        Insets mo28228g(int i3) {
            return Insets.f35483e;
        }

        @NonNull
        /* JADX INFO: renamed from: h */
        Insets mo28229h(int i3) {
            if ((i3 & 8) == 0) {
                return Insets.f35483e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return ObjectsCompat.m27655b(Boolean.valueOf(mo28237p()), Boolean.valueOf(mo28236o()), mo28233l(), mo28231j(), mo28227f());
        }

        @NonNull
        /* JADX INFO: renamed from: i */
        Insets mo28230i() {
            return mo28233l();
        }

        @NonNull
        /* JADX INFO: renamed from: j */
        Insets mo28231j() {
            return Insets.f35483e;
        }

        @NonNull
        /* JADX INFO: renamed from: k */
        Insets mo28232k() {
            return mo28233l();
        }

        @NonNull
        /* JADX INFO: renamed from: l */
        Insets mo28233l() {
            return Insets.f35483e;
        }

        @NonNull
        /* JADX INFO: renamed from: m */
        Insets mo28234m() {
            return mo28233l();
        }

        @NonNull
        /* JADX INFO: renamed from: n */
        WindowInsetsCompat mo28235n(int i3, int i4, int i5, int i6) {
            return f36071b;
        }

        /* JADX INFO: renamed from: o */
        boolean mo28236o() {
            return false;
        }

        /* JADX INFO: renamed from: p */
        boolean mo28237p() {
            return false;
        }

        /* JADX INFO: renamed from: q */
        boolean mo28238q(int i3) {
            return true;
        }

        /* JADX INFO: renamed from: r */
        public void mo28239r(Insets[] insetsArr) {
        }

        /* JADX INFO: renamed from: s */
        void mo28240s(@NonNull Insets insets) {
        }

        /* JADX INFO: renamed from: t */
        void mo28241t(@Nullable WindowInsetsCompat windowInsetsCompat) {
        }

        /* JADX INFO: renamed from: u */
        public void mo28242u(Insets insets) {
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    private static class Impl20 extends Impl {

        /* JADX INFO: renamed from: h */
        private static boolean f36073h;

        /* JADX INFO: renamed from: i */
        private static Method f36074i;

        /* JADX INFO: renamed from: j */
        private static Class f36075j;

        /* JADX INFO: renamed from: k */
        private static Field f36076k;

        /* JADX INFO: renamed from: l */
        private static Field f36077l;

        /* JADX INFO: renamed from: c */
        final WindowInsets f36078c;

        /* JADX INFO: renamed from: d */
        private Insets[] f36079d;

        /* JADX INFO: renamed from: e */
        private Insets f36080e;

        /* JADX INFO: renamed from: f */
        private WindowInsetsCompat f36081f;

        /* JADX INFO: renamed from: g */
        Insets f36082g;

        Impl20(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.f36080e = null;
            this.f36078c = windowInsets;
        }

        Impl20(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl20 impl20) {
            this(windowInsetsCompat, new WindowInsets(impl20.f36078c));
        }

        @SuppressLint({"PrivateApi"})
        /* JADX INFO: renamed from: A */
        private static void m28243A() {
            try {
                f36074i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f36075j = cls;
                f36076k = cls.getDeclaredField("mVisibleInsets");
                f36077l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f36076k.setAccessible(true);
                f36077l.setAccessible(true);
            } catch (ReflectiveOperationException e3) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e3.getMessage(), e3);
            }
            f36073h = true;
        }

        @NonNull
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: v */
        private Insets m28244v(int i3, boolean z2) {
            Insets insetsM27090a = Insets.f35483e;
            for (int i4 = 1; i4 <= 256; i4 <<= 1) {
                if ((i3 & i4) != 0) {
                    insetsM27090a = Insets.m27090a(insetsM27090a, m28247w(i4, z2));
                }
            }
            return insetsM27090a;
        }

        /* JADX INFO: renamed from: x */
        private Insets m28245x() {
            WindowInsetsCompat windowInsetsCompat = this.f36081f;
            return windowInsetsCompat != null ? windowInsetsCompat.m28192h() : Insets.f35483e;
        }

        @Nullable
        /* JADX INFO: renamed from: y */
        private Insets m28246y(@NonNull View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f36073h) {
                m28243A();
            }
            Method method = f36074i;
            if (method != null && f36075j != null && f36076k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f36076k.get(f36077l.get(objInvoke));
                    if (rect != null) {
                        return Insets.m27092c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e3) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e3.getMessage(), e3);
                }
            }
            return null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: d */
        void mo28225d(@NonNull View view) {
            Insets insetsM28246y = m28246y(view);
            if (insetsM28246y == null) {
                insetsM28246y = Insets.f35483e;
            }
            mo28240s(insetsM28246y);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: e */
        void mo28226e(@NonNull WindowInsetsCompat windowInsetsCompat) {
            windowInsetsCompat.m28205v(this.f36081f);
            windowInsetsCompat.m28204u(this.f36082g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f36082g, ((Impl20) obj).f36082g);
            }
            return false;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: g */
        public Insets mo28228g(int i3) {
            return m28244v(i3, false);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: h */
        public Insets mo28229h(int i3) {
            return m28244v(i3, true);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: l */
        final Insets mo28233l() {
            if (this.f36080e == null) {
                this.f36080e = Insets.m27091b(this.f36078c.getSystemWindowInsetLeft(), this.f36078c.getSystemWindowInsetTop(), this.f36078c.getSystemWindowInsetRight(), this.f36078c.getSystemWindowInsetBottom());
            }
            return this.f36080e;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: n */
        WindowInsetsCompat mo28235n(int i3, int i4, int i5, int i6) {
            Builder builder = new Builder(WindowInsetsCompat.m28183y(this.f36078c));
            builder.m28212d(WindowInsetsCompat.m28182p(mo28233l(), i3, i4, i5, i6));
            builder.m28211c(WindowInsetsCompat.m28182p(mo28231j(), i3, i4, i5, i6));
            return builder.m28209a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: p */
        boolean mo28237p() {
            return this.f36078c.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: q */
        boolean mo28238q(int i3) {
            for (int i4 = 1; i4 <= 256; i4 <<= 1) {
                if ((i3 & i4) != 0 && !m28248z(i4)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: r */
        public void mo28239r(Insets[] insetsArr) {
            this.f36079d = insetsArr;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: s */
        void mo28240s(@NonNull Insets insets) {
            this.f36082g = insets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: t */
        void mo28241t(@Nullable WindowInsetsCompat windowInsetsCompat) {
            this.f36081f = windowInsetsCompat;
        }

        @NonNull
        /* JADX INFO: renamed from: w */
        protected Insets m28247w(int i3, boolean z2) {
            Insets insetsM28192h;
            int i4;
            if (i3 == 1) {
                return z2 ? Insets.m27091b(0, Math.max(m28245x().f35485b, mo28233l().f35485b), 0, 0) : Insets.m27091b(0, mo28233l().f35485b, 0, 0);
            }
            if (i3 == 2) {
                if (z2) {
                    Insets insetsM28245x = m28245x();
                    Insets insetsMo28231j = mo28231j();
                    return Insets.m27091b(Math.max(insetsM28245x.f35484a, insetsMo28231j.f35484a), 0, Math.max(insetsM28245x.f35486c, insetsMo28231j.f35486c), Math.max(insetsM28245x.f35487d, insetsMo28231j.f35487d));
                }
                Insets insetsMo28233l = mo28233l();
                WindowInsetsCompat windowInsetsCompat = this.f36081f;
                insetsM28192h = windowInsetsCompat != null ? windowInsetsCompat.m28192h() : null;
                int iMin = insetsMo28233l.f35487d;
                if (insetsM28192h != null) {
                    iMin = Math.min(iMin, insetsM28192h.f35487d);
                }
                return Insets.m27091b(insetsMo28233l.f35484a, 0, insetsMo28233l.f35486c, iMin);
            }
            if (i3 != 8) {
                if (i3 == 16) {
                    return mo28232k();
                }
                if (i3 == 32) {
                    return mo28230i();
                }
                if (i3 == 64) {
                    return mo28234m();
                }
                if (i3 != 128) {
                    return Insets.f35483e;
                }
                WindowInsetsCompat windowInsetsCompat2 = this.f36081f;
                DisplayCutoutCompat displayCutoutCompatM28189e = windowInsetsCompat2 != null ? windowInsetsCompat2.m28189e() : mo28227f();
                return displayCutoutCompatM28189e != null ? Insets.m27091b(displayCutoutCompatM28189e.m27734b(), displayCutoutCompatM28189e.m27736d(), displayCutoutCompatM28189e.m27735c(), displayCutoutCompatM28189e.m27733a()) : Insets.f35483e;
            }
            Insets[] insetsArr = this.f36079d;
            insetsM28192h = insetsArr != null ? insetsArr[Type.m28252d(8)] : null;
            if (insetsM28192h != null) {
                return insetsM28192h;
            }
            Insets insetsMo28233l2 = mo28233l();
            Insets insetsM28245x2 = m28245x();
            int i5 = insetsMo28233l2.f35487d;
            if (i5 > insetsM28245x2.f35487d) {
                return Insets.m27091b(0, 0, 0, i5);
            }
            Insets insets = this.f36082g;
            return (insets == null || insets.equals(Insets.f35483e) || (i4 = this.f36082g.f35487d) <= insetsM28245x2.f35487d) ? Insets.f35483e : Insets.m27091b(0, 0, 0, i4);
        }

        /* JADX INFO: renamed from: z */
        protected boolean m28248z(int i3) {
            if (i3 != 1 && i3 != 2) {
                if (i3 == 4) {
                    return false;
                }
                if (i3 != 8 && i3 != 128) {
                    return true;
                }
            }
            return !m28247w(i3, false).equals(Insets.f35483e);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private static class Impl21 extends Impl20 {

        /* JADX INFO: renamed from: m */
        private Insets f36083m;

        Impl21(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f36083m = null;
        }

        Impl21(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl21 impl21) {
            super(windowInsetsCompat, impl21);
            this.f36083m = null;
            this.f36083m = impl21.f36083m;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: b */
        WindowInsetsCompat mo28223b() {
            return WindowInsetsCompat.m28183y(this.f36078c.consumeStableInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: c */
        WindowInsetsCompat mo28224c() {
            return WindowInsetsCompat.m28183y(this.f36078c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: j */
        final Insets mo28231j() {
            if (this.f36083m == null) {
                this.f36083m = Insets.m27091b(this.f36078c.getStableInsetLeft(), this.f36078c.getStableInsetTop(), this.f36078c.getStableInsetRight(), this.f36078c.getStableInsetBottom());
            }
            return this.f36083m;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: o */
        boolean mo28236o() {
            return this.f36078c.isConsumed();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: u */
        public void mo28242u(@Nullable Insets insets) {
            this.f36083m = insets;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class Impl28 extends Impl21 {
        Impl28(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        Impl28(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl28 impl28) {
            super(windowInsetsCompat, impl28);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: a */
        WindowInsetsCompat mo28222a() {
            return WindowInsetsCompat.m28183y(this.f36078c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl28)) {
                return false;
            }
            Impl28 impl28 = (Impl28) obj;
            return Objects.equals(this.f36078c, impl28.f36078c) && Objects.equals(this.f36082g, impl28.f36082g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @Nullable
        /* JADX INFO: renamed from: f */
        DisplayCutoutCompat mo28227f() {
            return DisplayCutoutCompat.m27732f(this.f36078c.getDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public int hashCode() {
            return this.f36078c.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static class Impl29 extends Impl28 {

        /* JADX INFO: renamed from: n */
        private Insets f36084n;

        /* JADX INFO: renamed from: o */
        private Insets f36085o;

        /* JADX INFO: renamed from: p */
        private Insets f36086p;

        Impl29(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f36084n = null;
            this.f36085o = null;
            this.f36086p = null;
        }

        Impl29(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl29 impl29) {
            super(windowInsetsCompat, impl29);
            this.f36084n = null;
            this.f36085o = null;
            this.f36086p = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: i */
        Insets mo28230i() {
            if (this.f36085o == null) {
                this.f36085o = Insets.m27093d(this.f36078c.getMandatorySystemGestureInsets());
            }
            return this.f36085o;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: k */
        Insets mo28232k() {
            if (this.f36084n == null) {
                this.f36084n = Insets.m27093d(this.f36078c.getSystemGestureInsets());
            }
            return this.f36084n;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: m */
        Insets mo28234m() {
            if (this.f36086p == null) {
                this.f36086p = Insets.m27093d(this.f36078c.getTappableElementInsets());
            }
            return this.f36086p;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: n */
        WindowInsetsCompat mo28235n(int i3, int i4, int i5, int i6) {
            return WindowInsetsCompat.m28183y(this.f36078c.inset(i3, i4, i5, i6));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl21, androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: u */
        public void mo28242u(@Nullable Insets insets) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Impl30 extends Impl29 {

        /* JADX INFO: renamed from: q */
        static final WindowInsetsCompat f36087q = WindowInsetsCompat.m28183y(WindowInsets.CONSUMED);

        Impl30(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        Impl30(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Impl30 impl30) {
            super(windowInsetsCompat, impl30);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: d */
        final void mo28225d(@NonNull View view) {
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: g */
        public Insets mo28228g(int i3) {
            return Insets.m27093d(this.f36078c.getInsets(TypeImpl30.m28259a(i3)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        @NonNull
        /* JADX INFO: renamed from: h */
        public Insets mo28229h(int i3) {
            return Insets.m27093d(this.f36078c.getInsetsIgnoringVisibility(TypeImpl30.m28259a(i3)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        /* JADX INFO: renamed from: q */
        public boolean mo28238q(int i3) {
            return this.f36078c.isVisible(TypeImpl30.m28259a(i3));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Type {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface InsetsType {
        }

        /* JADX INFO: renamed from: a */
        public static int m28249a() {
            return 4;
        }

        /* JADX INFO: renamed from: b */
        public static int m28250b() {
            return 128;
        }

        /* JADX INFO: renamed from: c */
        public static int m28251c() {
            return 8;
        }

        /* JADX INFO: renamed from: d */
        static int m28252d(int i3) {
            if (i3 == 1) {
                return 0;
            }
            if (i3 == 2) {
                return 1;
            }
            if (i3 == 4) {
                return 2;
            }
            if (i3 == 8) {
                return 3;
            }
            if (i3 == 16) {
                return 4;
            }
            if (i3 == 32) {
                return 5;
            }
            if (i3 == 64) {
                return 6;
            }
            if (i3 == 128) {
                return 7;
            }
            if (i3 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i3);
        }

        /* JADX INFO: renamed from: e */
        public static int m28253e() {
            return 32;
        }

        /* JADX INFO: renamed from: f */
        public static int m28254f() {
            return 2;
        }

        /* JADX INFO: renamed from: g */
        public static int m28255g() {
            return 1;
        }

        /* JADX INFO: renamed from: h */
        public static int m28256h() {
            return 7;
        }

        /* JADX INFO: renamed from: i */
        public static int m28257i() {
            return 16;
        }

        /* JADX INFO: renamed from: j */
        public static int m28258j() {
            return 64;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static final class TypeImpl30 {
        /* JADX INFO: renamed from: a */
        static int m28259a(int i3) {
            int iStatusBars;
            int i4 = 0;
            for (int i5 = 1; i5 <= 256; i5 <<= 1) {
                if ((i3 & i5) != 0) {
                    if (i5 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i5 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i5 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i5 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i5 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i5 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i5 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i5 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i4 |= iStatusBars;
                }
            }
            return i4;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f36055b = Impl30.f36087q;
        } else {
            f36055b = Impl.f36071b;
        }
    }

    private WindowInsetsCompat(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            this.f36056a = new Impl30(this, windowInsets);
            return;
        }
        if (i3 >= 29) {
            this.f36056a = new Impl29(this, windowInsets);
        } else if (i3 >= 28) {
            this.f36056a = new Impl28(this, windowInsets);
        } else {
            this.f36056a = new Impl21(this, windowInsets);
        }
    }

    public WindowInsetsCompat(WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat == null) {
            this.f36056a = new Impl(this);
            return;
        }
        Impl impl = windowInsetsCompat.f36056a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30 && (impl instanceof Impl30)) {
            this.f36056a = new Impl30(this, (Impl30) impl);
        } else if (i3 >= 29 && (impl instanceof Impl29)) {
            this.f36056a = new Impl29(this, (Impl29) impl);
        } else if (i3 >= 28 && (impl instanceof Impl28)) {
            this.f36056a = new Impl28(this, (Impl28) impl);
        } else if (impl instanceof Impl21) {
            this.f36056a = new Impl21(this, (Impl21) impl);
        } else if (impl instanceof Impl20) {
            this.f36056a = new Impl20(this, (Impl20) impl);
        } else {
            this.f36056a = new Impl(this);
        }
        impl.mo28226e(this);
    }

    /* JADX INFO: renamed from: p */
    static Insets m28182p(Insets insets, int i3, int i4, int i5, int i6) {
        int iMax = Math.max(0, insets.f35484a - i3);
        int iMax2 = Math.max(0, insets.f35485b - i4);
        int iMax3 = Math.max(0, insets.f35486c - i5);
        int iMax4 = Math.max(0, insets.f35487d - i6);
        return (iMax == i3 && iMax2 == i4 && iMax3 == i5 && iMax4 == i6) ? insets : Insets.m27091b(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: y */
    public static WindowInsetsCompat m28183y(WindowInsets windowInsets) {
        return m28184z(windowInsets, null);
    }

    /* JADX INFO: renamed from: z */
    public static WindowInsetsCompat m28184z(WindowInsets windowInsets, View view) {
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat((WindowInsets) Preconditions.m27670h(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            windowInsetsCompat.m28205v(ViewCompat.m27884M(view));
            windowInsetsCompat.m28188d(view.getRootView());
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: a */
    public WindowInsetsCompat m28185a() {
        return this.f36056a.mo28222a();
    }

    /* JADX INFO: renamed from: b */
    public WindowInsetsCompat m28186b() {
        return this.f36056a.mo28223b();
    }

    /* JADX INFO: renamed from: c */
    public WindowInsetsCompat m28187c() {
        return this.f36056a.mo28224c();
    }

    /* JADX INFO: renamed from: d */
    void m28188d(View view) {
        this.f36056a.mo28225d(view);
    }

    /* JADX INFO: renamed from: e */
    public DisplayCutoutCompat m28189e() {
        return this.f36056a.mo28227f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WindowInsetsCompat) {
            return ObjectsCompat.m27654a(this.f36056a, ((WindowInsetsCompat) obj).f36056a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Insets m28190f(int i3) {
        return this.f36056a.mo28228g(i3);
    }

    /* JADX INFO: renamed from: g */
    public Insets m28191g(int i3) {
        return this.f36056a.mo28229h(i3);
    }

    /* JADX INFO: renamed from: h */
    public Insets m28192h() {
        return this.f36056a.mo28231j();
    }

    public int hashCode() {
        Impl impl = this.f36056a;
        if (impl == null) {
            return 0;
        }
        return impl.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Insets m28193i() {
        return this.f36056a.mo28232k();
    }

    /* JADX INFO: renamed from: j */
    public int m28194j() {
        return this.f36056a.mo28233l().f35487d;
    }

    /* JADX INFO: renamed from: k */
    public int m28195k() {
        return this.f36056a.mo28233l().f35484a;
    }

    /* JADX INFO: renamed from: l */
    public int m28196l() {
        return this.f36056a.mo28233l().f35486c;
    }

    /* JADX INFO: renamed from: m */
    public int m28197m() {
        return this.f36056a.mo28233l().f35485b;
    }

    /* JADX INFO: renamed from: n */
    public boolean m28198n() {
        return !this.f36056a.mo28233l().equals(Insets.f35483e);
    }

    /* JADX INFO: renamed from: o */
    public WindowInsetsCompat m28199o(int i3, int i4, int i5, int i6) {
        return this.f36056a.mo28235n(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: q */
    public boolean m28200q() {
        return this.f36056a.mo28236o();
    }

    /* JADX INFO: renamed from: r */
    public boolean m28201r(int i3) {
        return this.f36056a.mo28238q(i3);
    }

    /* JADX INFO: renamed from: s */
    public WindowInsetsCompat m28202s(int i3, int i4, int i5, int i6) {
        return new Builder(this).m28212d(Insets.m27091b(i3, i4, i5, i6)).m28209a();
    }

    /* JADX INFO: renamed from: t */
    void m28203t(Insets[] insetsArr) {
        this.f36056a.mo28239r(insetsArr);
    }

    /* JADX INFO: renamed from: u */
    void m28204u(Insets insets) {
        this.f36056a.mo28240s(insets);
    }

    /* JADX INFO: renamed from: v */
    void m28205v(WindowInsetsCompat windowInsetsCompat) {
        this.f36056a.mo28241t(windowInsetsCompat);
    }

    /* JADX INFO: renamed from: w */
    void m28206w(Insets insets) {
        this.f36056a.mo28242u(insets);
    }

    /* JADX INFO: renamed from: x */
    public WindowInsets m28207x() {
        Impl impl = this.f36056a;
        if (impl instanceof Impl20) {
            return ((Impl20) impl).f36078c;
        }
        return null;
    }
}
