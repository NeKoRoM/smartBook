package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.OneShotPreDrawListener;
import androidx.fragment.R;

/* JADX INFO: loaded from: classes10.dex */
class FragmentAnim {

    static class AnimationOrAnimator {

        /* JADX INFO: renamed from: a */
        public final Animation f37692a;

        /* JADX INFO: renamed from: b */
        public final Animator f37693b;

        AnimationOrAnimator(Animator animator) {
            this.f37692a = null;
            this.f37693b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        AnimationOrAnimator(Animation animation) {
            this.f37692a = animation;
            this.f37693b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class EndViewTransitionAnimation extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: b */
        private final ViewGroup f37694b;

        /* JADX INFO: renamed from: c */
        private final View f37695c;

        /* JADX INFO: renamed from: d */
        private boolean f37696d;

        /* JADX INFO: renamed from: f */
        private boolean f37697f;

        /* JADX INFO: renamed from: g */
        private boolean f37698g;

        EndViewTransitionAnimation(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f37698g = true;
            this.f37694b = viewGroup;
            this.f37695c = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j3, Transformation transformation) {
            this.f37698g = true;
            if (this.f37696d) {
                return !this.f37697f;
            }
            if (!super.getTransformation(j3, transformation)) {
                this.f37696d = true;
                OneShotPreDrawListener.m27830a(this.f37694b, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j3, Transformation transformation, float f3) {
            this.f37698g = true;
            if (this.f37696d) {
                return !this.f37697f;
            }
            if (!super.getTransformation(j3, transformation, f3)) {
                this.f37696d = true;
                OneShotPreDrawListener.m27830a(this.f37694b, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f37696d || !this.f37698g) {
                this.f37694b.endViewTransition(this.f37695c);
                this.f37697f = true;
            } else {
                this.f37698g = false;
                this.f37694b.post(this);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m30846a(Fragment fragment, boolean z2, boolean z3) {
        if (z3) {
            return z2 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        }
        return z2 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    /* JADX INFO: renamed from: b */
    static AnimationOrAnimator m30847b(Context context, Fragment fragment, boolean z2, boolean z3) {
        Animator animatorLoadAnimator;
        int nextTransition = fragment.getNextTransition();
        int iM30846a = m30846a(fragment, z2, z3);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(R.id.f37598c) != null) {
            fragment.mContainer.setTag(R.id.f37598c, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z2, iM30846a);
        if (animationOnCreateAnimation != null) {
            return new AnimationOrAnimator(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z2, iM30846a);
        if (animatorOnCreateAnimator != null) {
            return new AnimationOrAnimator(animatorOnCreateAnimator);
        }
        if (iM30846a == 0 && nextTransition != 0) {
            iM30846a = m30849d(context, nextTransition, z2);
        }
        if (iM30846a != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iM30846a));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iM30846a);
                    if (animationLoadAnimation != null) {
                        return new AnimationOrAnimator(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e3) {
                    throw e3;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM30846a);
                        if (animatorLoadAnimator != null) {
                            return new AnimationOrAnimator(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e4) {
                        if (zEquals) {
                            throw e4;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iM30846a);
                        if (animationLoadAnimation2 != null) {
                            return new AnimationOrAnimator(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM30846a);
                if (animatorLoadAnimator != null) {
                    return new AnimationOrAnimator(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static int m30848c(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i3});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: d */
    private static int m30849d(Context context, int i3, boolean z2) {
        if (i3 == 4097) {
            return z2 ? R.animator.f37594e : R.animator.f37595f;
        }
        if (i3 == 8194) {
            return z2 ? R.animator.f37590a : R.animator.f37591b;
        }
        if (i3 == 8197) {
            return z2 ? m30848c(context, android.R.attr.activityCloseEnterAnimation) : m30848c(context, android.R.attr.activityCloseExitAnimation);
        }
        if (i3 == 4099) {
            return z2 ? R.animator.f37592c : R.animator.f37593d;
        }
        if (i3 != 4100) {
            return -1;
        }
        return z2 ? m30848c(context, android.R.attr.activityOpenEnterAnimation) : m30848c(context, android.R.attr.activityOpenExitAnimation);
    }
}
