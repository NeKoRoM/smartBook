package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes14.dex */
public class ChangeTransform extends Transition {

    /* JADX INFO: renamed from: V */
    private static final String[] f47676V = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};

    /* JADX INFO: renamed from: W */
    private static final Property f47677W = new Property<PathAnimatorMatrix, float[]>(float[].class, "nonTranslations") { // from class: androidx.transition.ChangeTransform.1
        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] get(PathAnimatorMatrix pathAnimatorMatrix) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(PathAnimatorMatrix pathAnimatorMatrix, float[] fArr) {
            pathAnimatorMatrix.m40901d(fArr);
        }
    };

    /* JADX INFO: renamed from: X */
    private static final Property f47678X = new Property<PathAnimatorMatrix, PointF>(PointF.class, "translations") { // from class: androidx.transition.ChangeTransform.2
        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(PathAnimatorMatrix pathAnimatorMatrix) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(PathAnimatorMatrix pathAnimatorMatrix, PointF pointF) {
            pathAnimatorMatrix.m40900c(pointF);
        }
    };

    /* JADX INFO: renamed from: Y */
    private static final boolean f47679Y = true;

    /* JADX INFO: renamed from: S */
    boolean f47680S;

    /* JADX INFO: renamed from: T */
    private boolean f47681T;

    /* JADX INFO: renamed from: U */
    private Matrix f47682U;

    /* JADX INFO: loaded from: classes.dex */
    private static class GhostListener extends TransitionListenerAdapter {

        /* JADX INFO: renamed from: a */
        private View f47683a;

        /* JADX INFO: renamed from: b */
        private GhostView f47684b;

        GhostListener(View view, GhostView ghostView) {
            this.f47683a = view;
            this.f47684b = ghostView;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
            this.f47684b.setVisibility(0);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
            this.f47684b.setVisibility(4);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: f */
        public void mo40867f(Transition transition) {
            transition.mo41004d0(this);
            GhostViewUtils.m40942b(this.f47683a);
            this.f47683a.setTag(R.id.f47765j, null);
            this.f47683a.setTag(R.id.f47758c, null);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class Listener extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        private boolean f47685a;

        /* JADX INFO: renamed from: b */
        private final Matrix f47686b = new Matrix();

        /* JADX INFO: renamed from: c */
        private final boolean f47687c;

        /* JADX INFO: renamed from: d */
        private final boolean f47688d;

        /* JADX INFO: renamed from: e */
        private final View f47689e;

        /* JADX INFO: renamed from: f */
        private final Transforms f47690f;

        /* JADX INFO: renamed from: g */
        private final PathAnimatorMatrix f47691g;

        /* JADX INFO: renamed from: h */
        private final Matrix f47692h;

        Listener(View view, Transforms transforms, PathAnimatorMatrix pathAnimatorMatrix, Matrix matrix, boolean z2, boolean z3) {
            this.f47687c = z2;
            this.f47688d = z3;
            this.f47689e = view;
            this.f47690f = transforms;
            this.f47691g = pathAnimatorMatrix;
            this.f47692h = matrix;
        }

        /* JADX INFO: renamed from: a */
        private void m40897a(Matrix matrix) {
            this.f47686b.set(matrix);
            this.f47689e.setTag(R.id.f47765j, this.f47686b);
            this.f47690f.m40902a(this.f47689e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f47685a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f47685a) {
                if (this.f47687c && this.f47688d) {
                    m40897a(this.f47692h);
                } else {
                    this.f47689e.setTag(R.id.f47765j, null);
                    this.f47689e.setTag(R.id.f47758c, null);
                }
            }
            ViewUtils.m41081d(this.f47689e, null);
            this.f47690f.m40902a(this.f47689e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            m40897a(this.f47691g.m40899a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.m40890w0(this.f47689e);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class PathAnimatorMatrix {

        /* JADX INFO: renamed from: a */
        private final Matrix f47693a = new Matrix();

        /* JADX INFO: renamed from: b */
        private final View f47694b;

        /* JADX INFO: renamed from: c */
        private final float[] f47695c;

        /* JADX INFO: renamed from: d */
        private float f47696d;

        /* JADX INFO: renamed from: e */
        private float f47697e;

        PathAnimatorMatrix(View view, float[] fArr) {
            this.f47694b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f47695c = fArr2;
            this.f47696d = fArr2[2];
            this.f47697e = fArr2[5];
            m40898b();
        }

        /* JADX INFO: renamed from: b */
        private void m40898b() {
            float[] fArr = this.f47695c;
            fArr[2] = this.f47696d;
            fArr[5] = this.f47697e;
            this.f47693a.setValues(fArr);
            ViewUtils.m41081d(this.f47694b, this.f47693a);
        }

        /* JADX INFO: renamed from: a */
        Matrix m40899a() {
            return this.f47693a;
        }

        /* JADX INFO: renamed from: c */
        void m40900c(PointF pointF) {
            this.f47696d = pointF.x;
            this.f47697e = pointF.y;
            m40898b();
        }

        /* JADX INFO: renamed from: d */
        void m40901d(float[] fArr) {
            System.arraycopy(fArr, 0, this.f47695c, 0, fArr.length);
            m40898b();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class Transforms {

        /* JADX INFO: renamed from: a */
        final float f47698a;

        /* JADX INFO: renamed from: b */
        final float f47699b;

        /* JADX INFO: renamed from: c */
        final float f47700c;

        /* JADX INFO: renamed from: d */
        final float f47701d;

        /* JADX INFO: renamed from: e */
        final float f47702e;

        /* JADX INFO: renamed from: f */
        final float f47703f;

        /* JADX INFO: renamed from: g */
        final float f47704g;

        /* JADX INFO: renamed from: h */
        final float f47705h;

        Transforms(View view) {
            this.f47698a = view.getTranslationX();
            this.f47699b = view.getTranslationY();
            this.f47700c = ViewCompat.m27890P(view);
            this.f47701d = view.getScaleX();
            this.f47702e = view.getScaleY();
            this.f47703f = view.getRotationX();
            this.f47704g = view.getRotationY();
            this.f47705h = view.getRotation();
        }

        /* JADX INFO: renamed from: a */
        public void m40902a(View view) {
            ChangeTransform.m40892y0(view, this.f47698a, this.f47699b, this.f47700c, this.f47701d, this.f47702e, this.f47703f, this.f47704g, this.f47705h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Transforms)) {
                return false;
            }
            Transforms transforms = (Transforms) obj;
            return transforms.f47698a == this.f47698a && transforms.f47699b == this.f47699b && transforms.f47700c == this.f47700c && transforms.f47701d == this.f47701d && transforms.f47702e == this.f47702e && transforms.f47703f == this.f47703f && transforms.f47704g == this.f47704g && transforms.f47705h == this.f47705h;
        }

        public int hashCode() {
            float f3 = this.f47698a;
            int iFloatToIntBits = (f3 != 0.0f ? Float.floatToIntBits(f3) : 0) * 31;
            float f4 = this.f47699b;
            int iFloatToIntBits2 = (iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.f47700c;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f47701d;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f47702e;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.f47703f;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
            float f9 = this.f47704g;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0)) * 31;
            float f10 = this.f47705h;
            return iFloatToIntBits7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m40886s0(TransitionValues transitionValues) {
        View view = transitionValues.f47881b;
        if (view.getVisibility() == 8) {
            return;
        }
        transitionValues.f47880a.put("android:changeTransform:parent", view.getParent());
        transitionValues.f47880a.put("android:changeTransform:transforms", new Transforms(view));
        Matrix matrix = view.getMatrix();
        transitionValues.f47880a.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.f47681T) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            ViewUtils.m41085h(viewGroup, matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            transitionValues.f47880a.put("android:changeTransform:parentMatrix", matrix2);
            transitionValues.f47880a.put("android:changeTransform:intermediateMatrix", view.getTag(R.id.f47765j));
            transitionValues.f47880a.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.f47758c));
        }
    }

    /* JADX INFO: renamed from: t0 */
    private void m40887t0(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        View view = transitionValues2.f47881b;
        Matrix matrix = new Matrix((Matrix) transitionValues2.f47880a.get("android:changeTransform:parentMatrix"));
        ViewUtils.m41086i(viewGroup, matrix);
        GhostView ghostViewM40941a = GhostViewUtils.m40941a(view, viewGroup, matrix);
        if (ghostViewM40941a == null) {
            return;
        }
        ghostViewM40941a.mo40920a((ViewGroup) transitionValues.f47880a.get("android:changeTransform:parent"), transitionValues.f47881b);
        Transition transition = this;
        while (true) {
            TransitionSet transitionSet = transition.f47830t;
            if (transitionSet == null) {
                break;
            } else {
                transition = transitionSet;
            }
        }
        transition.mo40998a(new GhostListener(view, ghostViewM40941a));
        if (f47679Y) {
            View view2 = transitionValues.f47881b;
            if (view2 != transitionValues2.f47881b) {
                ViewUtils.m41083f(view2, 0.0f);
            }
            ViewUtils.m41083f(view, 1.0f);
        }
    }

    /* JADX INFO: renamed from: u0 */
    private ObjectAnimator m40888u0(TransitionValues transitionValues, TransitionValues transitionValues2, boolean z2) {
        Matrix matrix = (Matrix) transitionValues.f47880a.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) transitionValues2.f47880a.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = MatrixUtils.f47746a;
        }
        if (matrix2 == null) {
            matrix2 = MatrixUtils.f47746a;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        Transforms transforms = (Transforms) transitionValues2.f47880a.get("android:changeTransform:transforms");
        View view = transitionValues2.f47881b;
        m40890w0(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        PathAnimatorMatrix pathAnimatorMatrix = new PathAnimatorMatrix(view, fArr);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(pathAnimatorMatrix, PropertyValuesHolder.ofObject(f47677W, new FloatArrayEvaluator(new float[9]), fArr, fArr2), PropertyValuesHolderUtils.m40953a(f47678X, m40984D().mo40843a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        Listener listener = new Listener(view, transforms, pathAnimatorMatrix, matrix3, z2, this.f47680S);
        objectAnimatorOfPropertyValuesHolder.addListener(listener);
        objectAnimatorOfPropertyValuesHolder.addPauseListener(listener);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    /* JADX INFO: renamed from: v0 */
    private boolean m40889v0(ViewGroup viewGroup, ViewGroup viewGroup2) {
        boolean z2 = true;
        if (m40996R(viewGroup) && m40996R(viewGroup2)) {
            TransitionValues transitionValuesM40982B = m40982B(viewGroup, true);
            if (transitionValuesM40982B == null) {
                return false;
            }
            if (viewGroup2 != transitionValuesM40982B.f47881b) {
                z2 = false;
            }
        } else if (viewGroup != viewGroup2) {
            z2 = false;
        }
        return z2;
    }

    /* JADX INFO: renamed from: w0 */
    static void m40890w0(View view) {
        m40892y0(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: x0 */
    private void m40891x0(TransitionValues transitionValues, TransitionValues transitionValues2) {
        Matrix matrix = (Matrix) transitionValues2.f47880a.get("android:changeTransform:parentMatrix");
        transitionValues2.f47881b.setTag(R.id.f47758c, matrix);
        Matrix matrix2 = this.f47682U;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) transitionValues.f47880a.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            transitionValues.f47880a.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) transitionValues.f47880a.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }

    /* JADX INFO: renamed from: y0 */
    static void m40892y0(View view, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        view.setTranslationX(f3);
        view.setTranslationY(f4);
        ViewCompat.m27901U0(view, f5);
        view.setScaleX(f6);
        view.setScaleY(f7);
        view.setRotationX(f8);
        view.setRotationY(f9);
        view.setRotation(f10);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: N */
    public String[] mo40849N() {
        return f47676V;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        m40886s0(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        m40886s0(transitionValues);
        if (f47679Y) {
            return;
        }
        ((ViewGroup) transitionValues.f47881b.getParent()).startViewTransition(transitionValues.f47881b);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: q */
    public Animator mo40852q(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null || !transitionValues.f47880a.containsKey("android:changeTransform:parent") || !transitionValues2.f47880a.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) transitionValues.f47880a.get("android:changeTransform:parent");
        boolean z2 = this.f47681T && !m40889v0(viewGroup2, (ViewGroup) transitionValues2.f47880a.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) transitionValues.f47880a.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            transitionValues.f47880a.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) transitionValues.f47880a.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            transitionValues.f47880a.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z2) {
            m40891x0(transitionValues, transitionValues2);
        }
        ObjectAnimator objectAnimatorM40888u0 = m40888u0(transitionValues, transitionValues2, z2);
        if (z2 && objectAnimatorM40888u0 != null && this.f47680S) {
            m40887t0(viewGroup, transitionValues, transitionValues2);
        } else if (!f47679Y) {
            viewGroup2.endViewTransition(transitionValues.f47881b);
        }
        return objectAnimatorM40888u0;
    }
}
