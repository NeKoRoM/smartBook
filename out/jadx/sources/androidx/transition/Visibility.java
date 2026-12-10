package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes9.dex */
public abstract class Visibility extends Transition {

    /* JADX INFO: renamed from: T */
    private static final String[] f47912T = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: S */
    private int f47913S = 3;

    /* JADX INFO: loaded from: classes10.dex */
    private static class DisappearListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        private final View f47914a;

        /* JADX INFO: renamed from: b */
        private final int f47915b;

        /* JADX INFO: renamed from: c */
        private final ViewGroup f47916c;

        /* JADX INFO: renamed from: d */
        private final boolean f47917d;

        /* JADX INFO: renamed from: e */
        private boolean f47918e;

        /* JADX INFO: renamed from: f */
        boolean f47919f = false;

        DisappearListener(View view, int i3, boolean z2) {
            this.f47914a = view;
            this.f47915b = i3;
            this.f47916c = (ViewGroup) view.getParent();
            this.f47917d = z2;
            m41115i(true);
        }

        /* JADX INFO: renamed from: b */
        private void m41114b() {
            if (!this.f47919f) {
                ViewUtils.m41084g(this.f47914a, this.f47915b);
                ViewGroup viewGroup = this.f47916c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m41115i(false);
        }

        /* JADX INFO: renamed from: i */
        private void m41115i(boolean z2) {
            ViewGroup viewGroup;
            if (!this.f47917d || this.f47918e == z2 || (viewGroup = this.f47916c) == null) {
                return;
            }
            this.f47918e = z2;
            ViewGroupUtils.m41075c(viewGroup, z2);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
            m41115i(true);
            if (this.f47919f) {
                return;
            }
            ViewUtils.m41084g(this.f47914a, 0);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: c */
        public void mo40864c(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
            m41115i(false);
            if (this.f47919f) {
                return;
            }
            ViewUtils.m41084g(this.f47914a, this.f47915b);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo40866e(Transition transition, boolean z2) {
            AbstractC3455d.m41123a(this, transition, z2);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: f */
        public void mo40867f(Transition transition) {
            transition.mo41004d0(this);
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
        public void onAnimationCancel(Animator animator) {
            this.f47919f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m41114b();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z2) {
            if (z2) {
                return;
            }
            m41114b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z2) {
            if (z2) {
                ViewUtils.m41084g(this.f47914a, 0);
                ViewGroup viewGroup = this.f47916c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }
    }

    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Mode {
    }

    private class OverlayListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        private final ViewGroup f47920a;

        /* JADX INFO: renamed from: b */
        private final View f47921b;

        /* JADX INFO: renamed from: c */
        private final View f47922c;

        /* JADX INFO: renamed from: d */
        private boolean f47923d = true;

        OverlayListener(ViewGroup viewGroup, View view, View view2) {
            this.f47920a = viewGroup;
            this.f47921b = view;
            this.f47922c = view2;
        }

        /* JADX INFO: renamed from: b */
        private void m41116b() {
            this.f47922c.setTag(R.id.f47759d, null);
            this.f47920a.getOverlay().remove(this.f47921b);
            this.f47923d = false;
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: c */
        public void mo40864c(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo40866e(Transition transition, boolean z2) {
            AbstractC3455d.m41123a(this, transition, z2);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: f */
        public void mo40867f(Transition transition) {
            transition.mo41004d0(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: g */
        public void mo40868g(Transition transition) {
            if (this.f47923d) {
                m41116b();
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo40869h(Transition transition, boolean z2) {
            AbstractC3455d.m41124b(this, transition, z2);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m41116b();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z2) {
            if (z2) {
                return;
            }
            m41116b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f47920a.getOverlay().remove(this.f47921b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f47921b.getParent() == null) {
                this.f47920a.getOverlay().add(this.f47921b);
            } else {
                Visibility.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z2) {
            if (z2) {
                this.f47922c.setTag(R.id.f47759d, this.f47921b);
                this.f47920a.getOverlay().add(this.f47921b);
                this.f47923d = true;
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class VisibilityInfo {

        /* JADX INFO: renamed from: a */
        boolean f47925a;

        /* JADX INFO: renamed from: b */
        boolean f47926b;

        /* JADX INFO: renamed from: c */
        int f47927c;

        /* JADX INFO: renamed from: d */
        int f47928d;

        /* JADX INFO: renamed from: e */
        ViewGroup f47929e;

        /* JADX INFO: renamed from: f */
        ViewGroup f47930f;

        VisibilityInfo() {
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m41108s0(TransitionValues transitionValues) {
        transitionValues.f47880a.put("android:visibility:visibility", Integer.valueOf(transitionValues.f47881b.getVisibility()));
        transitionValues.f47880a.put("android:visibility:parent", transitionValues.f47881b.getParent());
        int[] iArr = new int[2];
        transitionValues.f47881b.getLocationOnScreen(iArr);
        transitionValues.f47880a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX INFO: renamed from: u0 */
    private VisibilityInfo m41109u0(TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityInfo = new VisibilityInfo();
        visibilityInfo.f47925a = false;
        visibilityInfo.f47926b = false;
        if (transitionValues == null || !transitionValues.f47880a.containsKey("android:visibility:visibility")) {
            visibilityInfo.f47927c = -1;
            visibilityInfo.f47929e = null;
        } else {
            visibilityInfo.f47927c = ((Integer) transitionValues.f47880a.get("android:visibility:visibility")).intValue();
            visibilityInfo.f47929e = (ViewGroup) transitionValues.f47880a.get("android:visibility:parent");
        }
        if (transitionValues2 == null || !transitionValues2.f47880a.containsKey("android:visibility:visibility")) {
            visibilityInfo.f47928d = -1;
            visibilityInfo.f47930f = null;
        } else {
            visibilityInfo.f47928d = ((Integer) transitionValues2.f47880a.get("android:visibility:visibility")).intValue();
            visibilityInfo.f47930f = (ViewGroup) transitionValues2.f47880a.get("android:visibility:parent");
        }
        if (transitionValues != null && transitionValues2 != null) {
            int i3 = visibilityInfo.f47927c;
            int i4 = visibilityInfo.f47928d;
            if (i3 == i4 && visibilityInfo.f47929e == visibilityInfo.f47930f) {
                return visibilityInfo;
            }
            if (i3 != i4) {
                if (i3 == 0) {
                    visibilityInfo.f47926b = false;
                    visibilityInfo.f47925a = true;
                } else if (i4 == 0) {
                    visibilityInfo.f47926b = true;
                    visibilityInfo.f47925a = true;
                }
            } else if (visibilityInfo.f47930f == null) {
                visibilityInfo.f47926b = false;
                visibilityInfo.f47925a = true;
            } else if (visibilityInfo.f47929e == null) {
                visibilityInfo.f47926b = true;
                visibilityInfo.f47925a = true;
            }
        } else if (transitionValues == null && visibilityInfo.f47928d == 0) {
            visibilityInfo.f47926b = true;
            visibilityInfo.f47925a = true;
        } else if (transitionValues2 == null && visibilityInfo.f47927c == 0) {
            visibilityInfo.f47926b = false;
            visibilityInfo.f47925a = true;
        }
        return visibilityInfo;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: N */
    public String[] mo40849N() {
        return f47912T;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: Q */
    public boolean mo40995Q(TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null && transitionValues2 == null) {
            return false;
        }
        if (transitionValues != null && transitionValues2 != null && transitionValues2.f47880a.containsKey("android:visibility:visibility") != transitionValues.f47880a.containsKey("android:visibility:visibility")) {
            return false;
        }
        VisibilityInfo visibilityInfoM41109u0 = m41109u0(transitionValues, transitionValues2);
        if (visibilityInfoM41109u0.f47925a) {
            return visibilityInfoM41109u0.f47927c == 0 || visibilityInfoM41109u0.f47928d == 0;
        }
        return false;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        m41108s0(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        m41108s0(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: q */
    public Animator mo40852q(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityInfoM41109u0 = m41109u0(transitionValues, transitionValues2);
        if (!visibilityInfoM41109u0.f47925a) {
            return null;
        }
        if (visibilityInfoM41109u0.f47929e == null && visibilityInfoM41109u0.f47930f == null) {
            return null;
        }
        return visibilityInfoM41109u0.f47926b ? mo41111w0(viewGroup, transitionValues, visibilityInfoM41109u0.f47927c, transitionValues2, visibilityInfoM41109u0.f47928d) : mo41112y0(viewGroup, transitionValues, visibilityInfoM41109u0.f47927c, transitionValues2, visibilityInfoM41109u0.f47928d);
    }

    /* JADX INFO: renamed from: t0 */
    public int m41110t0() {
        return this.f47913S;
    }

    /* JADX INFO: renamed from: v0 */
    public Animator mo40909v0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public Animator mo41111w0(ViewGroup viewGroup, TransitionValues transitionValues, int i3, TransitionValues transitionValues2, int i4) {
        if ((this.f47913S & 1) != 1 || transitionValues2 == null) {
            return null;
        }
        if (transitionValues == null) {
            View view = (View) transitionValues2.f47881b.getParent();
            if (m41109u0(m40982B(view, false), m40993O(view, false)).f47925a) {
                return null;
            }
        }
        return mo40909v0(viewGroup, transitionValues2.f47881b, transitionValues, transitionValues2);
    }

    /* JADX INFO: renamed from: x0 */
    public Animator mo40910x0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX INFO: renamed from: y0 */
    public Animator mo41112y0(ViewGroup viewGroup, TransitionValues transitionValues, int i3, TransitionValues transitionValues2, int i4) {
        View view;
        boolean z2;
        boolean z3;
        View view2;
        if ((this.f47913S & 2) != 2 || transitionValues == null) {
            return null;
        }
        View view3 = transitionValues.f47881b;
        View viewM41066a = transitionValues2 != null ? transitionValues2.f47881b : null;
        View view4 = (View) view3.getTag(R.id.f47759d);
        if (view4 != null) {
            view2 = null;
            z3 = true;
        } else {
            if (viewM41066a == null || viewM41066a.getParent() == null) {
                if (viewM41066a != null) {
                    view = null;
                    z2 = false;
                } else {
                    viewM41066a = null;
                    view = null;
                    z2 = true;
                }
            } else if (i4 == 4 || view3 == viewM41066a) {
                view = viewM41066a;
                z2 = false;
                viewM41066a = null;
            } else {
                viewM41066a = null;
                view = null;
                z2 = true;
            }
            if (z2) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (m41109u0(m40993O(view5, true), m40982B(view5, true)).f47925a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f47835y) {
                            }
                        } else {
                            viewM41066a = TransitionUtils.m41066a(viewGroup, view3, view5);
                        }
                    }
                    z3 = false;
                    View view6 = view;
                    view4 = viewM41066a;
                    view2 = view6;
                }
                view2 = view;
                z3 = false;
                view4 = view3;
            } else {
                z3 = false;
                View view7 = view;
                view4 = viewM41066a;
                view2 = view7;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            ViewUtils.m41084g(view2, 0);
            Animator animatorMo40910x0 = mo40910x0(viewGroup, view2, transitionValues, transitionValues2);
            if (animatorMo40910x0 != null) {
                DisappearListener disappearListener = new DisappearListener(view2, i4, true);
                animatorMo40910x0.addListener(disappearListener);
                m40986F().mo40998a(disappearListener);
            } else {
                ViewUtils.m41084g(view2, visibility);
            }
            return animatorMo40910x0;
        }
        if (!z3) {
            int[] iArr = (int[]) transitionValues.f47880a.get("android:visibility:screenLocation");
            int i5 = iArr[0];
            int i6 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i5 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i6 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorMo40910x1 = mo40910x0(viewGroup, view4, transitionValues, transitionValues2);
        if (!z3) {
            if (animatorMo40910x1 == null) {
                viewGroup.getOverlay().remove(view4);
            } else {
                view3.setTag(R.id.f47759d, view4);
                OverlayListener overlayListener = new OverlayListener(viewGroup, view4, view3);
                animatorMo40910x1.addListener(overlayListener);
                animatorMo40910x1.addPauseListener(overlayListener);
                m40986F().mo40998a(overlayListener);
            }
        }
        return animatorMo40910x1;
    }

    /* JADX INFO: renamed from: z0 */
    public void m41113z0(int i3) {
        if ((i3 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f47913S = i3;
    }
}
