package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes8.dex */
public class ChangeClipBounds extends Transition {

    /* JADX INFO: renamed from: S */
    private static final String[] f47662S = {"android:clipBounds:clip"};

    /* JADX INFO: renamed from: T */
    static final Rect f47663T = new Rect();

    /* JADX INFO: loaded from: classes.dex */
    private static class Listener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        private final Rect f47664a;

        /* JADX INFO: renamed from: b */
        private final Rect f47665b;

        /* JADX INFO: renamed from: c */
        private final View f47666c;

        Listener(View view, Rect rect, Rect rect2) {
            this.f47666c = view;
            this.f47664a = rect;
            this.f47665b = rect2;
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
            this.f47666c.setClipBounds((Rect) this.f47666c.getTag(R.id.f47760e));
            this.f47666c.setTag(R.id.f47760e, null);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: c */
        public void mo40864c(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
            Rect clipBounds = this.f47666c.getClipBounds();
            if (clipBounds == null) {
                clipBounds = ChangeClipBounds.f47663T;
            }
            this.f47666c.setTag(R.id.f47760e, clipBounds);
            this.f47666c.setClipBounds(this.f47665b);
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
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z2) {
            if (z2) {
                this.f47666c.setClipBounds(this.f47664a);
            } else {
                this.f47666c.setClipBounds(this.f47665b);
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m40873s0(TransitionValues transitionValues, boolean z2) {
        View view = transitionValues.f47881b;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect clipBounds = z2 ? (Rect) view.getTag(R.id.f47760e) : null;
        if (clipBounds == null) {
            clipBounds = view.getClipBounds();
        }
        Rect rect = clipBounds != f47663T ? clipBounds : null;
        transitionValues.f47880a.put("android:clipBounds:clip", rect);
        if (rect == null) {
            transitionValues.f47880a.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: N */
    public String[] mo40849N() {
        return f47662S;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        m40873s0(transitionValues, false);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        m40873s0(transitionValues, true);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: q */
    public Animator mo40852q(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null || !transitionValues.f47880a.containsKey("android:clipBounds:clip") || !transitionValues2.f47880a.containsKey("android:clipBounds:clip")) {
            return null;
        }
        Rect rect = (Rect) transitionValues.f47880a.get("android:clipBounds:clip");
        Rect rect2 = (Rect) transitionValues2.f47880a.get("android:clipBounds:clip");
        if (rect == null && rect2 == null) {
            return null;
        }
        Rect rect3 = rect == null ? (Rect) transitionValues.f47880a.get("android:clipBounds:bounds") : rect;
        Rect rect4 = rect2 == null ? (Rect) transitionValues2.f47880a.get("android:clipBounds:bounds") : rect2;
        if (rect3.equals(rect4)) {
            return null;
        }
        transitionValues2.f47881b.setClipBounds(rect);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(transitionValues2.f47881b, (Property<View, V>) ViewUtils.f47900c, new RectEvaluator(new Rect()), rect3, rect4);
        Listener listener = new Listener(transitionValues2.f47881b, rect, rect2);
        objectAnimatorOfObject.addListener(listener);
        mo40998a(listener);
        return objectAnimatorOfObject;
    }
}
