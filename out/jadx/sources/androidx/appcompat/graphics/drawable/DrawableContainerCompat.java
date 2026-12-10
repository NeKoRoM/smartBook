package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: loaded from: classes9.dex */
public class DrawableContainerCompat extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: b */
    private DrawableContainerState f2494b;

    /* JADX INFO: renamed from: c */
    private Rect f2495c;

    /* JADX INFO: renamed from: d */
    private Drawable f2496d;

    /* JADX INFO: renamed from: f */
    private Drawable f2497f;

    /* JADX INFO: renamed from: h */
    private boolean f2499h;

    /* JADX INFO: renamed from: j */
    private boolean f2501j;

    /* JADX INFO: renamed from: k */
    private Runnable f2502k;

    /* JADX INFO: renamed from: l */
    private long f2503l;

    /* JADX INFO: renamed from: m */
    private long f2504m;

    /* JADX INFO: renamed from: n */
    private BlockInvalidateCallback f2505n;

    /* JADX INFO: renamed from: g */
    private int f2498g = 255;

    /* JADX INFO: renamed from: i */
    private int f2500i = -1;

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static class Api21Impl {
        /* JADX INFO: renamed from: a */
        public static boolean m910a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        /* JADX INFO: renamed from: b */
        public static void m911b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        /* JADX INFO: renamed from: c */
        public static Resources m912c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static class BlockInvalidateCallback implements Drawable.Callback {

        /* JADX INFO: renamed from: b */
        private Drawable.Callback f2507b;

        BlockInvalidateCallback() {
        }

        /* JADX INFO: renamed from: a */
        public Drawable.Callback m913a() {
            Drawable.Callback callback = this.f2507b;
            this.f2507b = null;
            return callback;
        }

        /* JADX INFO: renamed from: b */
        public BlockInvalidateCallback m914b(Drawable.Callback callback) {
            this.f2507b = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
            Drawable.Callback callback = this.f2507b;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j3);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f2507b;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static abstract class DrawableContainerState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: A */
        int f2508A;

        /* JADX INFO: renamed from: B */
        int f2509B;

        /* JADX INFO: renamed from: C */
        boolean f2510C;

        /* JADX INFO: renamed from: D */
        ColorFilter f2511D;

        /* JADX INFO: renamed from: E */
        boolean f2512E;

        /* JADX INFO: renamed from: F */
        ColorStateList f2513F;

        /* JADX INFO: renamed from: G */
        PorterDuff.Mode f2514G;

        /* JADX INFO: renamed from: H */
        boolean f2515H;

        /* JADX INFO: renamed from: I */
        boolean f2516I;

        /* JADX INFO: renamed from: a */
        final DrawableContainerCompat f2517a;

        /* JADX INFO: renamed from: b */
        Resources f2518b;

        /* JADX INFO: renamed from: c */
        int f2519c;

        /* JADX INFO: renamed from: d */
        int f2520d;

        /* JADX INFO: renamed from: e */
        int f2521e;

        /* JADX INFO: renamed from: f */
        SparseArray f2522f;

        /* JADX INFO: renamed from: g */
        Drawable[] f2523g;

        /* JADX INFO: renamed from: h */
        int f2524h;

        /* JADX INFO: renamed from: i */
        boolean f2525i;

        /* JADX INFO: renamed from: j */
        boolean f2526j;

        /* JADX INFO: renamed from: k */
        Rect f2527k;

        /* JADX INFO: renamed from: l */
        boolean f2528l;

        /* JADX INFO: renamed from: m */
        boolean f2529m;

        /* JADX INFO: renamed from: n */
        int f2530n;

        /* JADX INFO: renamed from: o */
        int f2531o;

        /* JADX INFO: renamed from: p */
        int f2532p;

        /* JADX INFO: renamed from: q */
        int f2533q;

        /* JADX INFO: renamed from: r */
        boolean f2534r;

        /* JADX INFO: renamed from: s */
        int f2535s;

        /* JADX INFO: renamed from: t */
        boolean f2536t;

        /* JADX INFO: renamed from: u */
        boolean f2537u;

        /* JADX INFO: renamed from: v */
        boolean f2538v;

        /* JADX INFO: renamed from: w */
        boolean f2539w;

        /* JADX INFO: renamed from: x */
        boolean f2540x;

        /* JADX INFO: renamed from: y */
        boolean f2541y;

        /* JADX INFO: renamed from: z */
        int f2542z;

        DrawableContainerState(DrawableContainerState drawableContainerState, DrawableContainerCompat drawableContainerCompat, Resources resources) {
            this.f2525i = false;
            this.f2528l = false;
            this.f2540x = true;
            this.f2508A = 0;
            this.f2509B = 0;
            this.f2517a = drawableContainerCompat;
            this.f2518b = resources != null ? resources : drawableContainerState != null ? drawableContainerState.f2518b : null;
            int iM905f = DrawableContainerCompat.m905f(resources, drawableContainerState != null ? drawableContainerState.f2519c : 0);
            this.f2519c = iM905f;
            if (drawableContainerState == null) {
                this.f2523g = new Drawable[10];
                this.f2524h = 0;
                return;
            }
            this.f2520d = drawableContainerState.f2520d;
            this.f2521e = drawableContainerState.f2521e;
            this.f2538v = true;
            this.f2539w = true;
            this.f2525i = drawableContainerState.f2525i;
            this.f2528l = drawableContainerState.f2528l;
            this.f2540x = drawableContainerState.f2540x;
            this.f2541y = drawableContainerState.f2541y;
            this.f2542z = drawableContainerState.f2542z;
            this.f2508A = drawableContainerState.f2508A;
            this.f2509B = drawableContainerState.f2509B;
            this.f2510C = drawableContainerState.f2510C;
            this.f2511D = drawableContainerState.f2511D;
            this.f2512E = drawableContainerState.f2512E;
            this.f2513F = drawableContainerState.f2513F;
            this.f2514G = drawableContainerState.f2514G;
            this.f2515H = drawableContainerState.f2515H;
            this.f2516I = drawableContainerState.f2516I;
            if (drawableContainerState.f2519c == iM905f) {
                if (drawableContainerState.f2526j) {
                    this.f2527k = drawableContainerState.f2527k != null ? new Rect(drawableContainerState.f2527k) : null;
                    this.f2526j = true;
                }
                if (drawableContainerState.f2529m) {
                    this.f2530n = drawableContainerState.f2530n;
                    this.f2531o = drawableContainerState.f2531o;
                    this.f2532p = drawableContainerState.f2532p;
                    this.f2533q = drawableContainerState.f2533q;
                    this.f2529m = true;
                }
            }
            if (drawableContainerState.f2534r) {
                this.f2535s = drawableContainerState.f2535s;
                this.f2534r = true;
            }
            if (drawableContainerState.f2536t) {
                this.f2537u = drawableContainerState.f2537u;
                this.f2536t = true;
            }
            Drawable[] drawableArr = drawableContainerState.f2523g;
            this.f2523g = new Drawable[drawableArr.length];
            this.f2524h = drawableContainerState.f2524h;
            SparseArray sparseArray = drawableContainerState.f2522f;
            if (sparseArray != null) {
                this.f2522f = sparseArray.clone();
            } else {
                this.f2522f = new SparseArray(this.f2524h);
            }
            int i3 = this.f2524h;
            for (int i4 = 0; i4 < i3; i4++) {
                Drawable drawable = drawableArr[i4];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f2522f.put(i4, constantState);
                    } else {
                        this.f2523g[i4] = drawableArr[i4];
                    }
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private void m915e() {
            SparseArray sparseArray = this.f2522f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i3 = 0; i3 < size; i3++) {
                    this.f2523g[this.f2522f.keyAt(i3)] = m916t(((Drawable.ConstantState) this.f2522f.valueAt(i3)).newDrawable(this.f2518b));
                }
                this.f2522f = null;
            }
        }

        /* JADX INFO: renamed from: t */
        private Drawable m916t(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                DrawableCompat.m27194m(drawable, this.f2542z);
            }
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f2517a);
            return drawableMutate;
        }

        /* JADX INFO: renamed from: a */
        public final int m917a(Drawable drawable) {
            int i3 = this.f2524h;
            if (i3 >= this.f2523g.length) {
                mo930o(i3, i3 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f2517a);
            this.f2523g[i3] = drawable;
            this.f2524h++;
            this.f2521e = drawable.getChangingConfigurations() | this.f2521e;
            m931p();
            this.f2527k = null;
            this.f2526j = false;
            this.f2529m = false;
            this.f2538v = false;
            return i3;
        }

        /* JADX INFO: renamed from: b */
        final void m918b(Resources.Theme theme) {
            if (theme != null) {
                m915e();
                int i3 = this.f2524h;
                Drawable[] drawableArr = this.f2523g;
                for (int i4 = 0; i4 < i3; i4++) {
                    Drawable drawable = drawableArr[i4];
                    if (drawable != null && DrawableCompat.m27183b(drawable)) {
                        DrawableCompat.m27182a(drawableArr[i4], theme);
                        this.f2521e |= drawableArr[i4].getChangingConfigurations();
                    }
                }
                m939z(Api21Impl.m912c(theme));
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m919c() {
            if (this.f2538v) {
                return this.f2539w;
            }
            m915e();
            this.f2538v = true;
            int i3 = this.f2524h;
            Drawable[] drawableArr = this.f2523g;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4].getConstantState() == null) {
                    this.f2539w = false;
                    return false;
                }
            }
            this.f2539w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i3 = this.f2524h;
            Drawable[] drawableArr = this.f2523g;
            for (int i4 = 0; i4 < i3; i4++) {
                Drawable drawable = drawableArr[i4];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f2522f.get(i4);
                    if (constantState != null && Api21Impl.m910a(constantState)) {
                        return true;
                    }
                } else if (DrawableCompat.m27183b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        protected void m920d() {
            this.f2529m = true;
            m915e();
            int i3 = this.f2524h;
            Drawable[] drawableArr = this.f2523g;
            this.f2531o = -1;
            this.f2530n = -1;
            this.f2533q = 0;
            this.f2532p = 0;
            for (int i4 = 0; i4 < i3; i4++) {
                Drawable drawable = drawableArr[i4];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f2530n) {
                    this.f2530n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f2531o) {
                    this.f2531o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f2532p) {
                    this.f2532p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f2533q) {
                    this.f2533q = minimumHeight;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        final int m921f() {
            return this.f2523g.length;
        }

        /* JADX INFO: renamed from: g */
        public final Drawable m922g(int i3) {
            int iIndexOfKey;
            Drawable drawable = this.f2523g[i3];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f2522f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i3)) < 0) {
                return null;
            }
            Drawable drawableM916t = m916t(((Drawable.ConstantState) this.f2522f.valueAt(iIndexOfKey)).newDrawable(this.f2518b));
            this.f2523g[i3] = drawableM916t;
            this.f2522f.removeAt(iIndexOfKey);
            if (this.f2522f.size() == 0) {
                this.f2522f = null;
            }
            return drawableM916t;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2520d | this.f2521e;
        }

        /* JADX INFO: renamed from: h */
        public final int m923h() {
            return this.f2524h;
        }

        /* JADX INFO: renamed from: i */
        public final int m924i() {
            if (!this.f2529m) {
                m920d();
            }
            return this.f2531o;
        }

        /* JADX INFO: renamed from: j */
        public final int m925j() {
            if (!this.f2529m) {
                m920d();
            }
            return this.f2533q;
        }

        /* JADX INFO: renamed from: k */
        public final int m926k() {
            if (!this.f2529m) {
                m920d();
            }
            return this.f2532p;
        }

        /* JADX INFO: renamed from: l */
        public final Rect m927l() {
            Rect rect = null;
            if (this.f2525i) {
                return null;
            }
            Rect rect2 = this.f2527k;
            if (rect2 != null || this.f2526j) {
                return rect2;
            }
            m915e();
            Rect rect3 = new Rect();
            int i3 = this.f2524h;
            Drawable[] drawableArr = this.f2523g;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i5 = rect3.left;
                    if (i5 > rect.left) {
                        rect.left = i5;
                    }
                    int i6 = rect3.top;
                    if (i6 > rect.top) {
                        rect.top = i6;
                    }
                    int i7 = rect3.right;
                    if (i7 > rect.right) {
                        rect.right = i7;
                    }
                    int i8 = rect3.bottom;
                    if (i8 > rect.bottom) {
                        rect.bottom = i8;
                    }
                }
            }
            this.f2526j = true;
            this.f2527k = rect;
            return rect;
        }

        /* JADX INFO: renamed from: m */
        public final int m928m() {
            if (!this.f2529m) {
                m920d();
            }
            return this.f2530n;
        }

        /* JADX INFO: renamed from: n */
        public final int m929n() {
            if (this.f2534r) {
                return this.f2535s;
            }
            m915e();
            int i3 = this.f2524h;
            Drawable[] drawableArr = this.f2523g;
            int opacity = i3 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i4 = 1; i4 < i3; i4++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i4].getOpacity());
            }
            this.f2535s = opacity;
            this.f2534r = true;
            return opacity;
        }

        /* JADX INFO: renamed from: o */
        public void mo930o(int i3, int i4) {
            Drawable[] drawableArr = new Drawable[i4];
            Drawable[] drawableArr2 = this.f2523g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i3);
            }
            this.f2523g = drawableArr;
        }

        /* JADX INFO: renamed from: p */
        void m931p() {
            this.f2534r = false;
            this.f2536t = false;
        }

        /* JADX INFO: renamed from: q */
        public final boolean m932q() {
            return this.f2528l;
        }

        /* JADX INFO: renamed from: r */
        public final boolean m933r() {
            if (this.f2536t) {
                return this.f2537u;
            }
            m915e();
            int i3 = this.f2524h;
            Drawable[] drawableArr = this.f2523g;
            boolean z2 = false;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4].isStateful()) {
                    z2 = true;
                    break;
                }
            }
            this.f2537u = z2;
            this.f2536t = true;
            return z2;
        }

        /* JADX INFO: renamed from: s */
        void mo898s() {
            int i3 = this.f2524h;
            Drawable[] drawableArr = this.f2523g;
            for (int i4 = 0; i4 < i3; i4++) {
                Drawable drawable = drawableArr[i4];
                if (drawable != null) {
                    drawable.mutate();
                }
            }
            this.f2541y = true;
        }

        /* JADX INFO: renamed from: u */
        public final void m934u(boolean z2) {
            this.f2528l = z2;
        }

        /* JADX INFO: renamed from: v */
        public final void m935v(int i3) {
            this.f2508A = i3;
        }

        /* JADX INFO: renamed from: w */
        public final void m936w(int i3) {
            this.f2509B = i3;
        }

        /* JADX INFO: renamed from: x */
        final boolean m937x(int i3, int i4) {
            int i5 = this.f2524h;
            Drawable[] drawableArr = this.f2523g;
            boolean z2 = false;
            for (int i6 = 0; i6 < i5; i6++) {
                Drawable drawable = drawableArr[i6];
                if (drawable != null) {
                    boolean zM27194m = Build.VERSION.SDK_INT >= 23 ? DrawableCompat.m27194m(drawable, i3) : false;
                    if (i6 == i4) {
                        z2 = zM27194m;
                    }
                }
            }
            this.f2542z = i3;
            return z2;
        }

        /* JADX INFO: renamed from: y */
        public final void m938y(boolean z2) {
            this.f2525i = z2;
        }

        /* JADX INFO: renamed from: z */
        final void m939z(Resources resources) {
            if (resources != null) {
                this.f2518b = resources;
                int iM905f = DrawableContainerCompat.m905f(resources, this.f2519c);
                int i3 = this.f2519c;
                this.f2519c = iM905f;
                if (i3 != iM905f) {
                    this.f2529m = false;
                    this.f2526j = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m903d(Drawable drawable) {
        if (this.f2505n == null) {
            this.f2505n = new BlockInvalidateCallback();
        }
        drawable.setCallback(this.f2505n.m914b(drawable.getCallback()));
        try {
            if (this.f2494b.f2508A <= 0 && this.f2499h) {
                drawable.setAlpha(this.f2498g);
            }
            DrawableContainerState drawableContainerState = this.f2494b;
            if (drawableContainerState.f2512E) {
                drawable.setColorFilter(drawableContainerState.f2511D);
            } else {
                if (drawableContainerState.f2515H) {
                    DrawableCompat.m27196o(drawable, drawableContainerState.f2513F);
                }
                DrawableContainerState drawableContainerState2 = this.f2494b;
                if (drawableContainerState2.f2516I) {
                    DrawableCompat.m27197p(drawable, drawableContainerState2.f2514G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f2494b.f2540x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                DrawableCompat.m27194m(drawable, DrawableCompat.m27187f(this));
            }
            DrawableCompat.m27191j(drawable, this.f2494b.f2510C);
            Rect rect = this.f2495c;
            if (rect != null) {
                DrawableCompat.m27193l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f2505n.m913a());
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m904e() {
        return isAutoMirrored() && DrawableCompat.m27187f(this) == 1;
    }

    /* JADX INFO: renamed from: f */
    static int m905f(Resources resources, int i3) {
        if (resources != null) {
            i3 = resources.getDisplayMetrics().densityDpi;
        }
        if (i3 == 0) {
            return 160;
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    void m906a(boolean z2) {
        boolean z3;
        Drawable drawable;
        long j3;
        boolean z4 = true;
        this.f2499h = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f2496d;
        if (drawable2 != null) {
            long j4 = this.f2503l;
            if (j4 != 0) {
                if (j4 <= jUptimeMillis) {
                    drawable2.setAlpha(this.f2498g);
                    this.f2503l = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j4 - jUptimeMillis) * 255)) / this.f2494b.f2508A)) * this.f2498g) / 255);
                    z3 = true;
                }
            }
            drawable = this.f2497f;
            if (drawable != null) {
                j3 = this.f2504m;
                if (j3 == 0) {
                    if (j3 <= jUptimeMillis) {
                        drawable.setVisible(false, false);
                        this.f2497f = null;
                        this.f2504m = 0L;
                    } else {
                        drawable.setAlpha(((((int) ((j3 - jUptimeMillis) * 255)) / this.f2494b.f2509B) * this.f2498g) / 255);
                    }
                }
                if (z2 || !z4) {
                }
                scheduleSelf(this.f2502k, jUptimeMillis + 16);
                return;
            }
            this.f2504m = 0L;
            z4 = z3;
            if (z2) {
            }
        }
        this.f2503l = 0L;
        z3 = false;
        drawable = this.f2497f;
        if (drawable != null) {
            j3 = this.f2504m;
            if (j3 == 0) {
                if (j3 <= jUptimeMillis) {
                    drawable.setVisible(false, false);
                    this.f2497f = null;
                    this.f2504m = 0L;
                } else {
                    drawable.setAlpha(((((int) ((j3 - jUptimeMillis) * 255)) / this.f2494b.f2509B) * this.f2498g) / 255);
                }
            }
            if (z2) {
            }
        }
        this.f2504m = 0L;
        z4 = z3;
        if (z2) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f2494b.m918b(theme);
    }

    /* JADX INFO: renamed from: b */
    DrawableContainerState mo883b() {
        return this.f2494b;
    }

    /* JADX INFO: renamed from: c */
    int m907c() {
        return this.f2500i;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f2494b.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f2496d;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f2497f;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX INFO: renamed from: g */
    boolean m908g(int i3) {
        if (i3 == this.f2500i) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f2494b.f2509B > 0) {
            Drawable drawable = this.f2497f;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f2496d;
            if (drawable2 != null) {
                this.f2497f = drawable2;
                this.f2504m = ((long) this.f2494b.f2509B) + jUptimeMillis;
            } else {
                this.f2497f = null;
                this.f2504m = 0L;
            }
        } else {
            Drawable drawable3 = this.f2496d;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i3 >= 0) {
            DrawableContainerState drawableContainerState = this.f2494b;
            if (i3 < drawableContainerState.f2524h) {
                Drawable drawableM922g = drawableContainerState.m922g(i3);
                this.f2496d = drawableM922g;
                this.f2500i = i3;
                if (drawableM922g != null) {
                    int i4 = this.f2494b.f2508A;
                    if (i4 > 0) {
                        this.f2503l = jUptimeMillis + ((long) i4);
                    }
                    m903d(drawableM922g);
                }
            } else {
                this.f2496d = null;
                this.f2500i = -1;
            }
        } else {
            this.f2496d = null;
            this.f2500i = -1;
        }
        if (this.f2503l != 0 || this.f2504m != 0) {
            Runnable runnable = this.f2502k;
            if (runnable == null) {
                this.f2502k = new Runnable() { // from class: androidx.appcompat.graphics.drawable.DrawableContainerCompat.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DrawableContainerCompat.this.m906a(true);
                        DrawableContainerCompat.this.invalidateSelf();
                    }
                };
            } else {
                unscheduleSelf(runnable);
            }
            m906a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2498g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f2494b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f2494b.m919c()) {
            return null;
        }
        this.f2494b.f2520d = getChangingConfigurations();
        return this.f2494b;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f2496d;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f2495c;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f2494b.m932q()) {
            return this.f2494b.m924i();
        }
        Drawable drawable = this.f2496d;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f2494b.m932q()) {
            return this.f2494b.m928m();
        }
        Drawable drawable = this.f2496d;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f2494b.m932q()) {
            return this.f2494b.m925j();
        }
        Drawable drawable = this.f2496d;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f2494b.m932q()) {
            return this.f2494b.m926k();
        }
        Drawable drawable = this.f2496d;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f2496d;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f2494b.m929n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f2496d;
        if (drawable != null) {
            Api21Impl.m911b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectM927l = this.f2494b.m927l();
        if (rectM927l != null) {
            rect.set(rectM927l);
            padding = (rectM927l.right | ((rectM927l.left | rectM927l.top) | rectM927l.bottom)) != 0;
        } else {
            Drawable drawable = this.f2496d;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (m904e()) {
            int i3 = rect.left;
            rect.left = rect.right;
            rect.right = i3;
        }
        return padding;
    }

    /* JADX INFO: renamed from: h */
    void mo884h(DrawableContainerState drawableContainerState) {
        this.f2494b = drawableContainerState;
        int i3 = this.f2500i;
        if (i3 >= 0) {
            Drawable drawableM922g = drawableContainerState.m922g(i3);
            this.f2496d = drawableM922g;
            if (drawableM922g != null) {
                m903d(drawableM922g);
            }
        }
        this.f2497f = null;
    }

    /* JADX INFO: renamed from: i */
    final void m909i(Resources resources) {
        this.f2494b.m939z(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        DrawableContainerState drawableContainerState = this.f2494b;
        if (drawableContainerState != null) {
            drawableContainerState.m931p();
        }
        if (drawable != this.f2496d || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f2494b.f2510C;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f2494b.m933r();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z2;
        Drawable drawable = this.f2497f;
        boolean z3 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f2497f = null;
            z2 = true;
        } else {
            z2 = false;
        }
        Drawable drawable2 = this.f2496d;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f2499h) {
                this.f2496d.setAlpha(this.f2498g);
            }
        }
        if (this.f2504m != 0) {
            this.f2504m = 0L;
            z2 = true;
        }
        if (this.f2503l != 0) {
            this.f2503l = 0L;
        } else {
            z3 = z2;
        }
        if (z3) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2501j && super.mutate() == this) {
            DrawableContainerState drawableContainerStateMo883b = mo883b();
            drawableContainerStateMo883b.mo898s();
            mo884h(drawableContainerStateMo883b);
            this.f2501j = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2497f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f2496d;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i3) {
        return this.f2494b.m937x(i3, m907c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i3) {
        Drawable drawable = this.f2497f;
        if (drawable != null) {
            return drawable.setLevel(i3);
        }
        Drawable drawable2 = this.f2496d;
        if (drawable2 != null) {
            return drawable2.setLevel(i3);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f2497f;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f2496d;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
        if (drawable != this.f2496d || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        if (this.f2499h && this.f2498g == i3) {
            return;
        }
        this.f2499h = true;
        this.f2498g = i3;
        Drawable drawable = this.f2496d;
        if (drawable != null) {
            if (this.f2503l == 0) {
                drawable.setAlpha(i3);
            } else {
                m906a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z2) {
        DrawableContainerState drawableContainerState = this.f2494b;
        if (drawableContainerState.f2510C != z2) {
            drawableContainerState.f2510C = z2;
            Drawable drawable = this.f2496d;
            if (drawable != null) {
                DrawableCompat.m27191j(drawable, z2);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        DrawableContainerState drawableContainerState = this.f2494b;
        drawableContainerState.f2512E = true;
        if (drawableContainerState.f2511D != colorFilter) {
            drawableContainerState.f2511D = colorFilter;
            Drawable drawable = this.f2496d;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z2) {
        DrawableContainerState drawableContainerState = this.f2494b;
        if (drawableContainerState.f2540x != z2) {
            drawableContainerState.f2540x = z2;
            Drawable drawable = this.f2496d;
            if (drawable != null) {
                drawable.setDither(z2);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f3, float f4) {
        Drawable drawable = this.f2496d;
        if (drawable != null) {
            DrawableCompat.m27192k(drawable, f3, f4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i3, int i4, int i5, int i6) {
        Rect rect = this.f2495c;
        if (rect == null) {
            this.f2495c = new Rect(i3, i4, i5, i6);
        } else {
            rect.set(i3, i4, i5, i6);
        }
        Drawable drawable = this.f2496d;
        if (drawable != null) {
            DrawableCompat.m27193l(drawable, i3, i4, i5, i6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        setTintList(ColorStateList.valueOf(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        DrawableContainerState drawableContainerState = this.f2494b;
        drawableContainerState.f2515H = true;
        if (drawableContainerState.f2513F != colorStateList) {
            drawableContainerState.f2513F = colorStateList;
            DrawableCompat.m27196o(this.f2496d, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        DrawableContainerState drawableContainerState = this.f2494b;
        drawableContainerState.f2516I = true;
        if (drawableContainerState.f2514G != mode) {
            drawableContainerState.f2514G = mode;
            DrawableCompat.m27197p(this.f2496d, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        Drawable drawable = this.f2497f;
        if (drawable != null) {
            drawable.setVisible(z2, z3);
        }
        Drawable drawable2 = this.f2496d;
        if (drawable2 != null) {
            drawable2.setVisible(z2, z3);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f2496d || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
