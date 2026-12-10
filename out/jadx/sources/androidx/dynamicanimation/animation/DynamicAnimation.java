package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public abstract class DynamicAnimation<T extends DynamicAnimation<T>> implements AnimationHandler.AnimationFrameCallback {

    /* JADX INFO: renamed from: m */
    public static final ViewProperty f37268m = new ViewProperty("translationX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getTranslationX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setTranslationX(f3);
        }
    };

    /* JADX INFO: renamed from: n */
    public static final ViewProperty f37269n = new ViewProperty("translationY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.2
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getTranslationY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setTranslationY(f3);
        }
    };

    /* JADX INFO: renamed from: o */
    public static final ViewProperty f37270o = new ViewProperty("translationZ") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.3
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return ViewCompat.m27890P(view);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            ViewCompat.m27901U0(view, f3);
        }
    };

    /* JADX INFO: renamed from: p */
    public static final ViewProperty f37271p = new ViewProperty("scaleX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.4
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getScaleX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setScaleX(f3);
        }
    };

    /* JADX INFO: renamed from: q */
    public static final ViewProperty f37272q = new ViewProperty("scaleY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.5
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getScaleY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setScaleY(f3);
        }
    };

    /* JADX INFO: renamed from: r */
    public static final ViewProperty f37273r = new ViewProperty("rotation") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.6
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getRotation();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setRotation(f3);
        }
    };

    /* JADX INFO: renamed from: s */
    public static final ViewProperty f37274s = new ViewProperty("rotationX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.7
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getRotationX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setRotationX(f3);
        }
    };

    /* JADX INFO: renamed from: t */
    public static final ViewProperty f37275t = new ViewProperty("rotationY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.8
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getRotationY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setRotationY(f3);
        }
    };

    /* JADX INFO: renamed from: u */
    public static final ViewProperty f37276u = new ViewProperty("x") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.9
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setX(f3);
        }
    };

    /* JADX INFO: renamed from: v */
    public static final ViewProperty f37277v = new ViewProperty("y") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.10
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setY(f3);
        }
    };

    /* JADX INFO: renamed from: w */
    public static final ViewProperty f37278w = new ViewProperty("z") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.11
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return ViewCompat.m27896S(view);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            ViewCompat.m27905W0(view, f3);
        }
    };

    /* JADX INFO: renamed from: x */
    public static final ViewProperty f37279x = new ViewProperty("alpha") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.12
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getAlpha();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setAlpha(f3);
        }
    };

    /* JADX INFO: renamed from: y */
    public static final ViewProperty f37280y = new ViewProperty("scrollX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.13
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getScrollX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setScrollX((int) f3);
        }
    };

    /* JADX INFO: renamed from: z */
    public static final ViewProperty f37281z = new ViewProperty("scrollY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.14
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(View view) {
            return view.getScrollY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(View view, float f3) {
            view.setScrollY((int) f3);
        }
    };

    /* JADX INFO: renamed from: a */
    float f37282a;

    /* JADX INFO: renamed from: b */
    float f37283b;

    /* JADX INFO: renamed from: c */
    boolean f37284c;

    /* JADX INFO: renamed from: d */
    final Object f37285d;

    /* JADX INFO: renamed from: e */
    final FloatPropertyCompat f37286e;

    /* JADX INFO: renamed from: f */
    boolean f37287f;

    /* JADX INFO: renamed from: g */
    float f37288g;

    /* JADX INFO: renamed from: h */
    float f37289h;

    /* JADX INFO: renamed from: i */
    private long f37290i;

    /* JADX INFO: renamed from: j */
    private float f37291j;

    /* JADX INFO: renamed from: k */
    private final ArrayList f37292k;

    /* JADX INFO: renamed from: l */
    private final ArrayList f37293l;

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.DynamicAnimation$15 */
    /* JADX INFO: loaded from: classes4.dex */
    class C226615 extends FloatPropertyCompat {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FloatValueHolder f37294b;

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: a */
        public float mo30344a(Object obj) {
            return this.f37294b.m30379a();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: b */
        public void mo30345b(Object obj, float f3) {
            this.f37294b.m30380b(f3);
        }
    }

    static class MassState {

        /* JADX INFO: renamed from: a */
        float f37295a;

        /* JADX INFO: renamed from: b */
        float f37296b;

        MassState() {
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface OnAnimationEndListener {
        /* JADX INFO: renamed from: a */
        void m30374a(DynamicAnimation dynamicAnimation, boolean z2, float f3, float f4);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface OnAnimationUpdateListener {
        /* JADX INFO: renamed from: b */
        void mo30375b(DynamicAnimation dynamicAnimation, float f3, float f4);
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class ViewProperty extends FloatPropertyCompat<View> {
        private ViewProperty(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m30334b(boolean z2) {
        this.f37287f = false;
        AnimationHandler.m30325d().m30330g(this);
        this.f37290i = 0L;
        this.f37284c = false;
        for (int i3 = 0; i3 < this.f37292k.size(); i3++) {
            if (this.f37292k.get(i3) != null) {
                ((OnAnimationEndListener) this.f37292k.get(i3)).m30374a(this, z2, this.f37283b, this.f37282a);
            }
        }
        m30336f(this.f37292k);
    }

    /* JADX INFO: renamed from: c */
    private float m30335c() {
        return this.f37286e.mo30344a(this.f37285d);
    }

    /* JADX INFO: renamed from: f */
    private static void m30336f(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m30337j() {
        if (this.f37287f) {
            return;
        }
        this.f37287f = true;
        if (!this.f37284c) {
            this.f37283b = m30335c();
        }
        float f3 = this.f37283b;
        if (f3 > this.f37288g || f3 < this.f37289h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        AnimationHandler.m30325d().m30327a(this, 0L);
    }

    @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallback
    /* JADX INFO: renamed from: a */
    public boolean mo30332a(long j3) {
        long j4 = this.f37290i;
        if (j4 == 0) {
            this.f37290i = j3;
            m30340g(this.f37283b);
            return false;
        }
        this.f37290i = j3;
        boolean zMo30343k = mo30343k(j3 - j4);
        float fMin = Math.min(this.f37283b, this.f37288g);
        this.f37283b = fMin;
        float fMax = Math.max(fMin, this.f37289h);
        this.f37283b = fMax;
        m30340g(fMax);
        if (zMo30343k) {
            m30334b(false);
        }
        return zMo30343k;
    }

    /* JADX INFO: renamed from: d */
    float m30338d() {
        return this.f37291j * 0.75f;
    }

    /* JADX INFO: renamed from: e */
    public boolean m30339e() {
        return this.f37287f;
    }

    /* JADX INFO: renamed from: g */
    void m30340g(float f3) {
        this.f37286e.mo30345b(this.f37285d, f3);
        for (int i3 = 0; i3 < this.f37293l.size(); i3++) {
            if (this.f37293l.get(i3) != null) {
                ((OnAnimationUpdateListener) this.f37293l.get(i3)).mo30375b(this, this.f37283b, this.f37282a);
            }
        }
        m30336f(this.f37293l);
    }

    /* JADX INFO: renamed from: h */
    public DynamicAnimation m30341h(float f3) {
        this.f37283b = f3;
        this.f37284c = true;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public void mo30342i() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f37287f) {
            return;
        }
        m30337j();
    }

    /* JADX INFO: renamed from: k */
    abstract boolean mo30343k(long j3);
}
