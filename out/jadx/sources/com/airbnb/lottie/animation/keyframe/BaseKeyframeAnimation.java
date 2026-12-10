package com.airbnb.lottie.animation.keyframe;

import android.view.animation.Interpolator;
import com.airbnb.lottie.C3826L;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public abstract class BaseKeyframeAnimation<K, A> {

    /* JADX INFO: renamed from: c */
    private final KeyframesWrapper f51261c;

    /* JADX INFO: renamed from: e */
    protected LottieValueCallback f51263e;

    /* JADX INFO: renamed from: a */
    final List f51259a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    private boolean f51260b = false;

    /* JADX INFO: renamed from: d */
    protected float f51262d = 0.0f;

    /* JADX INFO: renamed from: f */
    private Object f51264f = null;

    /* JADX INFO: renamed from: g */
    private float f51265g = -1.0f;

    /* JADX INFO: renamed from: h */
    private float f51266h = -1.0f;

    /* JADX INFO: loaded from: classes12.dex */
    public interface AnimationListener {
        /* JADX INFO: renamed from: d */
        void mo43798d();
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class EmptyKeyframeWrapper<T> implements KeyframesWrapper<T> {
        private EmptyKeyframeWrapper() {
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: a */
        public Keyframe mo43855a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: b */
        public float mo43856b() {
            return 0.0f;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: c */
        public boolean mo43857c(float f3) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: d */
        public boolean mo43858d(float f3) {
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: e */
        public float mo43859e() {
            return 1.0f;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean isEmpty() {
            return true;
        }
    }

    private interface KeyframesWrapper<T> {
        /* JADX INFO: renamed from: a */
        Keyframe mo43855a();

        /* JADX INFO: renamed from: b */
        float mo43856b();

        /* JADX INFO: renamed from: c */
        boolean mo43857c(float f3);

        /* JADX INFO: renamed from: d */
        boolean mo43858d(float f3);

        /* JADX INFO: renamed from: e */
        float mo43859e();

        boolean isEmpty();
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class KeyframesWrapperImpl<T> implements KeyframesWrapper<T> {

        /* JADX INFO: renamed from: a */
        private final List f51267a;

        /* JADX INFO: renamed from: c */
        private Keyframe f51269c = null;

        /* JADX INFO: renamed from: d */
        private float f51270d = -1.0f;

        /* JADX INFO: renamed from: b */
        private Keyframe f51268b = m43860f(0.0f);

        KeyframesWrapperImpl(List list) {
            this.f51267a = list;
        }

        /* JADX INFO: renamed from: f */
        private Keyframe m43860f(float f3) {
            List list = this.f51267a;
            Keyframe keyframe = (Keyframe) list.get(list.size() - 1);
            if (f3 >= keyframe.m44370e()) {
                return keyframe;
            }
            for (int size = this.f51267a.size() - 2; size >= 1; size--) {
                Keyframe keyframe2 = (Keyframe) this.f51267a.get(size);
                if (this.f51268b != keyframe2 && keyframe2.m44366a(f3)) {
                    return keyframe2;
                }
            }
            return (Keyframe) this.f51267a.get(0);
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: a */
        public Keyframe mo43855a() {
            return this.f51268b;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: b */
        public float mo43856b() {
            return ((Keyframe) this.f51267a.get(0)).m44370e();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: c */
        public boolean mo43857c(float f3) {
            Keyframe keyframe = this.f51269c;
            Keyframe keyframe2 = this.f51268b;
            if (keyframe == keyframe2 && this.f51270d == f3) {
                return true;
            }
            this.f51269c = keyframe2;
            this.f51270d = f3;
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: d */
        public boolean mo43858d(float f3) {
            if (this.f51268b.m44366a(f3)) {
                return !this.f51268b.m44373h();
            }
            this.f51268b = m43860f(f3);
            return true;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: e */
        public float mo43859e() {
            List list = this.f51267a;
            return ((Keyframe) list.get(list.size() - 1)).m44367b();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class SingleKeyframeWrapper<T> implements KeyframesWrapper<T> {

        /* JADX INFO: renamed from: a */
        private final Keyframe f51271a;

        /* JADX INFO: renamed from: b */
        private float f51272b = -1.0f;

        SingleKeyframeWrapper(List list) {
            this.f51271a = (Keyframe) list.get(0);
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: a */
        public Keyframe mo43855a() {
            return this.f51271a;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: b */
        public float mo43856b() {
            return this.f51271a.m44370e();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: c */
        public boolean mo43857c(float f3) {
            if (this.f51272b == f3) {
                return true;
            }
            this.f51272b = f3;
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: d */
        public boolean mo43858d(float f3) {
            return !this.f51271a.m44373h();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        /* JADX INFO: renamed from: e */
        public float mo43859e() {
            return this.f51271a.m44367b();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean isEmpty() {
            return false;
        }
    }

    BaseKeyframeAnimation(List list) {
        this.f51261c = m43841o(list);
    }

    /* JADX INFO: renamed from: g */
    private float m43840g() {
        if (this.f51265g == -1.0f) {
            this.f51265g = this.f51261c.mo43856b();
        }
        return this.f51265g;
    }

    /* JADX INFO: renamed from: o */
    private static KeyframesWrapper m43841o(List list) {
        if (list.isEmpty()) {
            return new EmptyKeyframeWrapper();
        }
        return list.size() == 1 ? new SingleKeyframeWrapper(list) : new KeyframesWrapperImpl(list);
    }

    /* JADX INFO: renamed from: a */
    public void m43842a(AnimationListener animationListener) {
        this.f51259a.add(animationListener);
    }

    /* JADX INFO: renamed from: b */
    protected Keyframe m43843b() {
        C3826L.m43569a("BaseKeyframeAnimation#getCurrentKeyframe");
        Keyframe keyframeMo43855a = this.f51261c.mo43855a();
        C3826L.m43570b("BaseKeyframeAnimation#getCurrentKeyframe");
        return keyframeMo43855a;
    }

    /* JADX INFO: renamed from: c */
    float mo43844c() {
        if (this.f51266h == -1.0f) {
            this.f51266h = this.f51261c.mo43859e();
        }
        return this.f51266h;
    }

    /* JADX INFO: renamed from: d */
    protected float m43845d() {
        Keyframe keyframeM43843b = m43843b();
        if (keyframeM43843b == null || keyframeM43843b.m44373h()) {
            return 0.0f;
        }
        return keyframeM43843b.f51827d.getInterpolation(m43846e());
    }

    /* JADX INFO: renamed from: e */
    float m43846e() {
        if (this.f51260b) {
            return 0.0f;
        }
        Keyframe keyframeM43843b = m43843b();
        if (keyframeM43843b.m44373h()) {
            return 0.0f;
        }
        return (this.f51262d - keyframeM43843b.m44370e()) / (keyframeM43843b.m44367b() - keyframeM43843b.m44370e());
    }

    /* JADX INFO: renamed from: f */
    public float m43847f() {
        return this.f51262d;
    }

    /* JADX INFO: renamed from: h */
    public Object mo43848h() {
        float fM43846e = m43846e();
        if (this.f51263e == null && this.f51261c.mo43857c(fM43846e)) {
            return this.f51264f;
        }
        Keyframe keyframeM43843b = m43843b();
        Interpolator interpolator = keyframeM43843b.f51828e;
        Object objMo43849i = (interpolator == null || keyframeM43843b.f51829f == null) ? mo43849i(keyframeM43843b, m43845d()) : mo43850j(keyframeM43843b, fM43846e, interpolator.getInterpolation(fM43846e), keyframeM43843b.f51829f.getInterpolation(fM43846e));
        this.f51264f = objMo43849i;
        return objMo43849i;
    }

    /* JADX INFO: renamed from: i */
    abstract Object mo43849i(Keyframe keyframe, float f3);

    /* JADX INFO: renamed from: j */
    protected Object mo43850j(Keyframe keyframe, float f3, float f4, float f5) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* JADX INFO: renamed from: k */
    public void mo43851k() {
        for (int i3 = 0; i3 < this.f51259a.size(); i3++) {
            ((AnimationListener) this.f51259a.get(i3)).mo43798d();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m43852l() {
        this.f51260b = true;
    }

    /* JADX INFO: renamed from: m */
    public void mo43853m(float f3) {
        if (this.f51261c.isEmpty()) {
            return;
        }
        if (f3 < m43840g()) {
            f3 = m43840g();
        } else if (f3 > mo43844c()) {
            f3 = mo43844c();
        }
        if (f3 == this.f51262d) {
            return;
        }
        this.f51262d = f3;
        if (this.f51261c.mo43858d(f3)) {
            mo43851k();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m43854n(LottieValueCallback lottieValueCallback) {
        LottieValueCallback lottieValueCallback2 = this.f51263e;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.m44393c(null);
        }
        this.f51263e = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.m44393c(this);
        }
    }
}
