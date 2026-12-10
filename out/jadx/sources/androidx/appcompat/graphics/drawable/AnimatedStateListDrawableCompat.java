package androidx.appcompat.graphics.drawable;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.resources.Compatibility;
import androidx.appcompat.resources.R;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public class AnimatedStateListDrawableCompat extends StateListDrawableCompat implements TintAwareDrawable {

    /* JADX INFO: renamed from: q */
    private AnimatedStateListState f2480q;

    /* JADX INFO: renamed from: r */
    private Transition f2481r;

    /* JADX INFO: renamed from: s */
    private int f2482s;

    /* JADX INFO: renamed from: t */
    private int f2483t;

    /* JADX INFO: renamed from: u */
    private boolean f2484u;

    /* JADX INFO: loaded from: classes14.dex */
    private static class AnimatableTransition extends Transition {

        /* JADX INFO: renamed from: a */
        private final Animatable f2485a;

        AnimatableTransition(Animatable animatable) {
            super();
            this.f2485a = animatable;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: c */
        public void mo888c() {
            this.f2485a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: d */
        public void mo889d() {
            this.f2485a.stop();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class AnimatedStateListState extends StateListDrawableCompat.StateListState {

        /* JADX INFO: renamed from: K */
        LongSparseArray f2486K;

        /* JADX INFO: renamed from: L */
        SparseArrayCompat f2487L;

        AnimatedStateListState(AnimatedStateListState animatedStateListState, AnimatedStateListDrawableCompat animatedStateListDrawableCompat, Resources resources) {
            super(animatedStateListState, animatedStateListDrawableCompat, resources);
            if (animatedStateListState != null) {
                this.f2486K = animatedStateListState.f2486K;
                this.f2487L = animatedStateListState.f2487L;
            } else {
                this.f2486K = new LongSparseArray();
                this.f2487L = new SparseArrayCompat();
            }
        }

        /* JADX INFO: renamed from: E */
        private static long m890E(int i3, int i4) {
            return ((long) i4) | (((long) i3) << 32);
        }

        /* JADX INFO: renamed from: C */
        int m891C(int[] iArr, Drawable drawable, int i3) {
            int iM950A = super.m950A(iArr, drawable);
            this.f2487L.m2645o(iM950A, Integer.valueOf(i3));
            return iM950A;
        }

        /* JADX INFO: renamed from: D */
        int m892D(int i3, int i4, Drawable drawable, boolean z2) {
            int iM917a = super.m917a(drawable);
            long jM890E = m890E(i3, i4);
            long j3 = z2 ? 8589934592L : 0L;
            long j4 = iM917a;
            this.f2486K.m2327a(jM890E, Long.valueOf(j4 | j3));
            if (z2) {
                this.f2486K.m2327a(m890E(i4, i3), Long.valueOf(4294967296L | j4 | j3));
            }
            return iM917a;
        }

        /* JADX INFO: renamed from: F */
        int m893F(int i3) {
            if (i3 < 0) {
                return 0;
            }
            return ((Integer) this.f2487L.m2639f(i3, 0)).intValue();
        }

        /* JADX INFO: renamed from: G */
        int m894G(int[] iArr) {
            int iM951B = super.m951B(iArr);
            return iM951B >= 0 ? iM951B : super.m951B(StateSet.WILD_CARD);
        }

        /* JADX INFO: renamed from: H */
        int m895H(int i3, int i4) {
            return (int) ((Long) this.f2486K.m2332f(m890E(i3, i4), -1L)).longValue();
        }

        /* JADX INFO: renamed from: I */
        boolean m896I(int i3, int i4) {
            return (((Long) this.f2486K.m2332f(m890E(i3, i4), -1L)).longValue() & 4294967296L) != 0;
        }

        /* JADX INFO: renamed from: J */
        boolean m897J(int i3, int i4) {
            return (((Long) this.f2486K.m2332f(m890E(i3, i4), -1L)).longValue() & 8589934592L) != 0;
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat.StateListState, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new AnimatedStateListDrawableCompat(this, null);
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat.StateListState, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new AnimatedStateListDrawableCompat(this, resources);
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat.StateListState, androidx.appcompat.graphics.drawable.DrawableContainerCompat.DrawableContainerState
        /* JADX INFO: renamed from: s */
        void mo898s() {
            this.f2486K = this.f2486K.clone();
            this.f2487L = this.f2487L.clone();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class AnimatedVectorDrawableTransition extends Transition {

        /* JADX INFO: renamed from: a */
        private final AnimatedVectorDrawableCompat f2488a;

        AnimatedVectorDrawableTransition(AnimatedVectorDrawableCompat animatedVectorDrawableCompat) {
            super();
            this.f2488a = animatedVectorDrawableCompat;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: c */
        public void mo888c() {
            this.f2488a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: d */
        public void mo889d() {
            this.f2488a.stop();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class AnimationDrawableTransition extends Transition {

        /* JADX INFO: renamed from: a */
        private final ObjectAnimator f2489a;

        /* JADX INFO: renamed from: b */
        private final boolean f2490b;

        AnimationDrawableTransition(AnimationDrawable animationDrawable, boolean z2, boolean z3) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i3 = z2 ? numberOfFrames - 1 : 0;
            int i4 = z2 ? 0 : numberOfFrames - 1;
            FrameInterpolator frameInterpolator = new FrameInterpolator(animationDrawable, z2);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i3, i4);
            Compatibility.Api18Impl.m953a(objectAnimatorOfInt, true);
            objectAnimatorOfInt.setDuration(frameInterpolator.m901a());
            objectAnimatorOfInt.setInterpolator(frameInterpolator);
            this.f2490b = z3;
            this.f2489a = objectAnimatorOfInt;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: a */
        public boolean mo899a() {
            return this.f2490b;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: b */
        public void mo900b() {
            this.f2489a.reverse();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: c */
        public void mo888c() {
            this.f2489a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        /* JADX INFO: renamed from: d */
        public void mo889d() {
            this.f2489a.cancel();
        }
    }

    private static class FrameInterpolator implements TimeInterpolator {

        /* JADX INFO: renamed from: a */
        private int[] f2491a;

        /* JADX INFO: renamed from: b */
        private int f2492b;

        /* JADX INFO: renamed from: c */
        private int f2493c;

        FrameInterpolator(AnimationDrawable animationDrawable, boolean z2) {
            m902b(animationDrawable, z2);
        }

        /* JADX INFO: renamed from: a */
        int m901a() {
            return this.f2493c;
        }

        /* JADX INFO: renamed from: b */
        int m902b(AnimationDrawable animationDrawable, boolean z2) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f2492b = numberOfFrames;
            int[] iArr = this.f2491a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f2491a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f2491a;
            int i3 = 0;
            for (int i4 = 0; i4 < numberOfFrames; i4++) {
                int duration = animationDrawable.getDuration(z2 ? (numberOfFrames - i4) - 1 : i4);
                iArr2[i4] = duration;
                i3 += duration;
            }
            this.f2493c = i3;
            return i3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f3) {
            int i3 = (int) ((f3 * this.f2493c) + 0.5f);
            int i4 = this.f2492b;
            int[] iArr = this.f2491a;
            int i5 = 0;
            while (i5 < i4) {
                int i6 = iArr[i5];
                if (i3 < i6) {
                    break;
                }
                i3 -= i6;
                i5++;
            }
            return (i5 / i4) + (i5 < i4 ? i3 / this.f2493c : 0.0f);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static abstract class Transition {
        private Transition() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo899a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public void mo900b() {
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo888c();

        /* JADX INFO: renamed from: d */
        public abstract void mo889d();
    }

    public AnimatedStateListDrawableCompat() {
        this(null, null);
    }

    AnimatedStateListDrawableCompat(AnimatedStateListState animatedStateListState, Resources resources) {
        super(null);
        this.f2482s = -1;
        this.f2483t = -1;
        mo884h(new AnimatedStateListState(animatedStateListState, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX INFO: renamed from: m */
    public static AnimatedStateListDrawableCompat m876m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            AnimatedStateListDrawableCompat animatedStateListDrawableCompat = new AnimatedStateListDrawableCompat();
            animatedStateListDrawableCompat.m887n(context, resources, xmlPullParser, attributeSet, theme);
            return animatedStateListDrawableCompat;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* JADX INFO: renamed from: o */
    private void m877o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    m879q(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    m880r(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private void m878p() {
        onStateChange(getState());
    }

    /* JADX INFO: renamed from: q */
    private int m879q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, R.styleable.f2568h);
        int resourceId = typedArrayM27049k.getResourceId(R.styleable.f2569i, 0);
        int resourceId2 = typedArrayM27049k.getResourceId(R.styleable.f2570j, -1);
        Drawable drawableM1691j = resourceId2 > 0 ? ResourceManagerInternal.m1682h().m1691j(context, resourceId2) : null;
        typedArrayM27049k.recycle();
        int[] iArrM949k = m949k(attributeSet);
        if (drawableM1691j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM1691j = xmlPullParser.getName().equals("vector") ? VectorDrawableCompat.m41171c(resources, xmlPullParser, attributeSet, theme) : Compatibility.Api21Impl.m954a(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableM1691j != null) {
            return this.f2480q.m891C(iArrM949k, drawableM1691j, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    /* JADX INFO: renamed from: r */
    private int m880r(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, R.styleable.f2571k);
        int resourceId = typedArrayM27049k.getResourceId(R.styleable.f2574n, -1);
        int resourceId2 = typedArrayM27049k.getResourceId(R.styleable.f2573m, -1);
        int resourceId3 = typedArrayM27049k.getResourceId(R.styleable.f2572l, -1);
        Drawable drawableM1691j = resourceId3 > 0 ? ResourceManagerInternal.m1682h().m1691j(context, resourceId3) : null;
        boolean z2 = typedArrayM27049k.getBoolean(R.styleable.f2575o, false);
        typedArrayM27049k.recycle();
        if (drawableM1691j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM1691j = xmlPullParser.getName().equals("animated-vector") ? AnimatedVectorDrawableCompat.m41138b(context, resources, xmlPullParser, attributeSet, theme) : Compatibility.Api21Impl.m954a(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableM1691j == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f2480q.m892D(resourceId, resourceId2, drawableM1691j, z2);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    /* JADX INFO: renamed from: s */
    private boolean m881s(int i3) {
        int iM907c;
        int iM895H;
        Transition animatableTransition;
        Transition transition = this.f2481r;
        if (transition == null) {
            iM907c = m907c();
        } else {
            if (i3 == this.f2482s) {
                return true;
            }
            if (i3 == this.f2483t && transition.mo899a()) {
                transition.mo900b();
                this.f2482s = this.f2483t;
                this.f2483t = i3;
                return true;
            }
            iM907c = this.f2482s;
            transition.mo889d();
        }
        this.f2481r = null;
        this.f2483t = -1;
        this.f2482s = -1;
        AnimatedStateListState animatedStateListState = this.f2480q;
        int iM893F = animatedStateListState.m893F(iM907c);
        int iM893F2 = animatedStateListState.m893F(i3);
        if (iM893F2 == 0 || iM893F == 0 || (iM895H = animatedStateListState.m895H(iM893F, iM893F2)) < 0) {
            return false;
        }
        boolean zM897J = animatedStateListState.m897J(iM893F, iM893F2);
        m908g(iM895H);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            animatableTransition = new AnimationDrawableTransition((AnimationDrawable) current, animatedStateListState.m896I(iM893F, iM893F2), zM897J);
        } else {
            if (!(current instanceof AnimatedVectorDrawableCompat)) {
                if (current instanceof Animatable) {
                    animatableTransition = new AnimatableTransition((Animatable) current);
                }
                return false;
            }
            animatableTransition = new AnimatedVectorDrawableTransition((AnimatedVectorDrawableCompat) current);
        }
        animatableTransition.mo888c();
        this.f2481r = animatableTransition;
        this.f2483t = iM907c;
        this.f2482s = i3;
        return true;
    }

    /* JADX INFO: renamed from: t */
    private void m882t(TypedArray typedArray) {
        AnimatedStateListState animatedStateListState = this.f2480q;
        animatedStateListState.f2520d |= Compatibility.Api21Impl.m955b(typedArray);
        animatedStateListState.m938y(typedArray.getBoolean(R.styleable.f2564d, animatedStateListState.f2525i));
        animatedStateListState.m934u(typedArray.getBoolean(R.styleable.f2565e, animatedStateListState.f2528l));
        animatedStateListState.m935v(typedArray.getInt(R.styleable.f2566f, animatedStateListState.f2508A));
        animatedStateListState.m936w(typedArray.getInt(R.styleable.f2567g, animatedStateListState.f2509B));
        setDither(typedArray.getBoolean(R.styleable.f2562b, animatedStateListState.f2540x));
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat
    /* JADX INFO: renamed from: h */
    void mo884h(DrawableContainerCompat.DrawableContainerState drawableContainerState) {
        super.mo884h(drawableContainerState);
        if (drawableContainerState instanceof AnimatedStateListState) {
            this.f2480q = (AnimatedStateListState) drawableContainerState;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        Transition transition = this.f2481r;
        if (transition != null) {
            transition.mo889d();
            this.f2481r = null;
            m908g(this.f2482s);
            this.f2482s = -1;
            this.f2483t = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AnimatedStateListState mo883b() {
        return new AnimatedStateListState(this.f2480q, this, null);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2484u && super.mutate() == this) {
            this.f2480q.mo898s();
            this.f2484u = true;
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public void m887n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, R.styleable.f2561a);
        setVisible(typedArrayM27049k.getBoolean(R.styleable.f2563c, true), true);
        m882t(typedArrayM27049k);
        m909i(resources);
        typedArrayM27049k.recycle();
        m877o(context, resources, xmlPullParser, attributeSet, theme);
        m878p();
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int iM894G = this.f2480q.m894G(iArr);
        boolean z2 = iM894G != m907c() && (m881s(iM894G) || m908g(iM894G));
        Drawable current = getCurrent();
        return current != null ? z2 | current.setState(iArr) : z2;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        Transition transition = this.f2481r;
        if (transition != null && (visible || z3)) {
            if (z2) {
                transition.mo888c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
