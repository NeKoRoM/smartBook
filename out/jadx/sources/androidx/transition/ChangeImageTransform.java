package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ChangeImageTransform extends Transition {

    /* JADX INFO: renamed from: S */
    private static final String[] f47667S = {"android:changeImageTransform:matrix", "android:changeImageTransform:bounds"};

    /* JADX INFO: renamed from: T */
    private static final TypeEvaluator f47668T = new TypeEvaluator<Matrix>() { // from class: androidx.transition.ChangeImageTransform.1
        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f3, Matrix matrix, Matrix matrix2) {
            return null;
        }
    };

    /* JADX INFO: renamed from: U */
    private static final Property f47669U = new Property<ImageView, Matrix>(Matrix.class, "animatedTransform") { // from class: androidx.transition.ChangeImageTransform.2
        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix get(ImageView imageView) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ImageView imageView, Matrix matrix) {
            ImageViewUtils.m40943a(imageView, matrix);
        }
    };

    /* JADX INFO: renamed from: androidx.transition.ChangeImageTransform$3 */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class C34283 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f47670a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f47670a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47670a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static class Listener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        private final ImageView f47671a;

        /* JADX INFO: renamed from: b */
        private final Matrix f47672b;

        /* JADX INFO: renamed from: c */
        private final Matrix f47673c;

        /* JADX INFO: renamed from: d */
        private boolean f47674d = true;

        Listener(ImageView imageView, Matrix matrix, Matrix matrix2) {
            this.f47671a = imageView;
            this.f47672b = matrix;
            this.f47673c = matrix2;
        }

        /* JADX INFO: renamed from: b */
        private void m40883b() {
            Matrix matrix = (Matrix) this.f47671a.getTag(R.id.f47762g);
            if (matrix != null) {
                ImageViewUtils.m40943a(this.f47671a, matrix);
                this.f47671a.setTag(R.id.f47762g, null);
            }
        }

        /* JADX INFO: renamed from: i */
        private void m40884i(Matrix matrix) {
            this.f47671a.setTag(R.id.f47762g, matrix);
            ImageViewUtils.m40943a(this.f47671a, this.f47673c);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
            m40883b();
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: c */
        public void mo40864c(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
            if (this.f47674d) {
                m40884i(this.f47672b);
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo40866e(Transition transition, boolean z2) {
            AbstractC3455d.m41123a(this, transition, z2);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: f */
        public void mo40867f(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: g */
        public void mo40868g(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo40869h(Transition transition, boolean z2) {
            AbstractC3455d.m41124b(this, transition, z2);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f47674d = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z2) {
            this.f47674d = z2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            m40884i((Matrix) ((ObjectAnimator) animator).getAnimatedValue());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            m40883b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f47674d = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z2) {
            this.f47674d = false;
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m40874s0(TransitionValues transitionValues, boolean z2) {
        View view = transitionValues.f47881b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() == null) {
                return;
            }
            Map map = transitionValues.f47880a;
            map.put("android:changeImageTransform:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            Matrix matrixM40876u0 = z2 ? (Matrix) imageView.getTag(R.id.f47762g) : null;
            if (matrixM40876u0 == null) {
                matrixM40876u0 = m40876u0(imageView);
            }
            map.put("android:changeImageTransform:matrix", matrixM40876u0);
        }
    }

    /* JADX INFO: renamed from: t0 */
    private static Matrix m40875t0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        float width = imageView.getWidth();
        float f3 = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float height = imageView.getHeight();
        float f4 = intrinsicHeight;
        float fMax = Math.max(width / f3, height / f4);
        int iRound = Math.round((width - (f3 * fMax)) / 2.0f);
        int iRound2 = Math.round((height - (f4 * fMax)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(iRound, iRound2);
        return matrix;
    }

    /* JADX INFO: renamed from: u0 */
    private static Matrix m40876u0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return new Matrix(imageView.getImageMatrix());
        }
        int i3 = C34283.f47670a[imageView.getScaleType().ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? new Matrix(imageView.getImageMatrix()) : m40875t0(imageView);
        }
        return m40879x0(imageView);
    }

    /* JADX INFO: renamed from: v0 */
    private ObjectAnimator m40877v0(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f47669U, new TransitionUtils.MatrixEvaluator(), matrix, matrix2);
    }

    /* JADX INFO: renamed from: w0 */
    private ObjectAnimator m40878w0(ImageView imageView) {
        Property property = f47669U;
        TypeEvaluator typeEvaluator = f47668T;
        Matrix matrix = MatrixUtils.f47746a;
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property, typeEvaluator, matrix, matrix);
    }

    /* JADX INFO: renamed from: x0 */
    private static Matrix m40879x0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: N */
    public String[] mo40849N() {
        return f47667S;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        m40874s0(transitionValues, false);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        m40874s0(transitionValues, true);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: q */
    public Animator mo40852q(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues != null && transitionValues2 != null) {
            Rect rect = (Rect) transitionValues.f47880a.get("android:changeImageTransform:bounds");
            Rect rect2 = (Rect) transitionValues2.f47880a.get("android:changeImageTransform:bounds");
            if (rect != null && rect2 != null) {
                Matrix matrix = (Matrix) transitionValues.f47880a.get("android:changeImageTransform:matrix");
                Matrix matrix2 = (Matrix) transitionValues2.f47880a.get("android:changeImageTransform:matrix");
                boolean z2 = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
                if (rect.equals(rect2) && z2) {
                    return null;
                }
                ImageView imageView = (ImageView) transitionValues2.f47881b;
                Drawable drawable = imageView.getDrawable();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    return m40878w0(imageView);
                }
                if (matrix == null) {
                    matrix = MatrixUtils.f47746a;
                }
                if (matrix2 == null) {
                    matrix2 = MatrixUtils.f47746a;
                }
                f47669U.set(imageView, matrix);
                ObjectAnimator objectAnimatorM40877v0 = m40877v0(imageView, matrix, matrix2);
                Listener listener = new Listener(imageView, matrix, matrix2);
                objectAnimatorM40877v0.addListener(listener);
                objectAnimatorM40877v0.addPauseListener(listener);
                mo40998a(listener);
                return objectAnimatorM40877v0;
            }
        }
        return null;
    }
}
