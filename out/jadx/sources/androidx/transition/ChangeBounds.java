package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.json.C14170v8;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ChangeBounds extends Transition {

    /* JADX INFO: renamed from: U */
    private static final Property f47630U;

    /* JADX INFO: renamed from: V */
    private static final Property f47631V;

    /* JADX INFO: renamed from: W */
    private static final Property f47632W;

    /* JADX INFO: renamed from: X */
    private static final Property f47633X;

    /* JADX INFO: renamed from: Y */
    private static final Property f47634Y;

    /* JADX INFO: renamed from: S */
    private boolean f47636S = false;

    /* JADX INFO: renamed from: T */
    private static final String[] f47629T = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: Z */
    private static final RectEvaluator f47635Z = new RectEvaluator();

    /* JADX INFO: loaded from: classes7.dex */
    private static class ClipListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        private final View f47639a;

        /* JADX INFO: renamed from: b */
        private final Rect f47640b;

        /* JADX INFO: renamed from: c */
        private final boolean f47641c;

        /* JADX INFO: renamed from: d */
        private final Rect f47642d;

        /* JADX INFO: renamed from: e */
        private final boolean f47643e;

        /* JADX INFO: renamed from: f */
        private final int f47644f;

        /* JADX INFO: renamed from: g */
        private final int f47645g;

        /* JADX INFO: renamed from: h */
        private final int f47646h;

        /* JADX INFO: renamed from: i */
        private final int f47647i;

        /* JADX INFO: renamed from: j */
        private final int f47648j;

        /* JADX INFO: renamed from: k */
        private final int f47649k;

        /* JADX INFO: renamed from: l */
        private final int f47650l;

        /* JADX INFO: renamed from: m */
        private final int f47651m;

        /* JADX INFO: renamed from: n */
        private boolean f47652n;

        ClipListener(View view, Rect rect, boolean z2, Rect rect2, boolean z3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f47639a = view;
            this.f47640b = rect;
            this.f47641c = z2;
            this.f47642d = rect2;
            this.f47643e = z3;
            this.f47644f = i3;
            this.f47645g = i4;
            this.f47646h = i5;
            this.f47647i = i6;
            this.f47648j = i7;
            this.f47649k = i8;
            this.f47650l = i9;
            this.f47651m = i10;
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
            Rect rect = (Rect) this.f47639a.getTag(R.id.f47760e);
            this.f47639a.setTag(R.id.f47760e, null);
            this.f47639a.setClipBounds(rect);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: c */
        public void mo40864c(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
            this.f47639a.setTag(R.id.f47760e, this.f47639a.getClipBounds());
            this.f47639a.setClipBounds(this.f47643e ? null : this.f47642d);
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
            this.f47652n = true;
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
            if (this.f47652n) {
                return;
            }
            Rect rect = null;
            if (z2) {
                if (!this.f47641c) {
                    rect = this.f47640b;
                }
            } else if (!this.f47643e) {
                rect = this.f47642d;
            }
            this.f47639a.setClipBounds(rect);
            if (z2) {
                ViewUtils.m41082e(this.f47639a, this.f47644f, this.f47645g, this.f47646h, this.f47647i);
            } else {
                ViewUtils.m41082e(this.f47639a, this.f47648j, this.f47649k, this.f47650l, this.f47651m);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z2) {
            int iMax = Math.max(this.f47646h - this.f47644f, this.f47650l - this.f47648j);
            int iMax2 = Math.max(this.f47647i - this.f47645g, this.f47651m - this.f47649k);
            int i3 = z2 ? this.f47648j : this.f47644f;
            int i4 = z2 ? this.f47649k : this.f47645g;
            ViewUtils.m41082e(this.f47639a, i3, i4, iMax + i3, iMax2 + i4);
            this.f47639a.setClipBounds(z2 ? this.f47642d : this.f47640b);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class SuppressLayoutListener extends TransitionListenerAdapter {

        /* JADX INFO: renamed from: a */
        boolean f47653a = false;

        /* JADX INFO: renamed from: b */
        final ViewGroup f47654b;

        SuppressLayoutListener(ViewGroup viewGroup) {
            this.f47654b = viewGroup;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
            ViewGroupUtils.m41075c(this.f47654b, true);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
            ViewGroupUtils.m41075c(this.f47654b, false);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: f */
        public void mo40867f(Transition transition) {
            if (!this.f47653a) {
                ViewGroupUtils.m41075c(this.f47654b, false);
            }
            transition.mo41004d0(this);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: g */
        public void mo40868g(Transition transition) {
            ViewGroupUtils.m41075c(this.f47654b, false);
            this.f47653a = true;
        }
    }

    private static class ViewBounds {

        /* JADX INFO: renamed from: a */
        private int f47655a;

        /* JADX INFO: renamed from: b */
        private int f47656b;

        /* JADX INFO: renamed from: c */
        private int f47657c;

        /* JADX INFO: renamed from: d */
        private int f47658d;

        /* JADX INFO: renamed from: e */
        private final View f47659e;

        /* JADX INFO: renamed from: f */
        private int f47660f;

        /* JADX INFO: renamed from: g */
        private int f47661g;

        ViewBounds(View view) {
            this.f47659e = view;
        }

        /* JADX INFO: renamed from: b */
        private void m40870b() {
            ViewUtils.m41082e(this.f47659e, this.f47655a, this.f47656b, this.f47657c, this.f47658d);
            this.f47660f = 0;
            this.f47661g = 0;
        }

        /* JADX INFO: renamed from: a */
        void m40871a(PointF pointF) {
            this.f47657c = Math.round(pointF.x);
            this.f47658d = Math.round(pointF.y);
            int i3 = this.f47661g + 1;
            this.f47661g = i3;
            if (this.f47660f == i3) {
                m40870b();
            }
        }

        /* JADX INFO: renamed from: c */
        void m40872c(PointF pointF) {
            this.f47655a = Math.round(pointF.x);
            this.f47656b = Math.round(pointF.y);
            int i3 = this.f47660f + 1;
            this.f47660f = i3;
            if (i3 == this.f47661g) {
                m40870b();
            }
        }
    }

    static {
        Class<PointF> cls = PointF.class;
        String str = "topLeft";
        f47630U = new Property<ViewBounds, PointF>(cls, str) { // from class: androidx.transition.ChangeBounds.1
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PointF get(ViewBounds viewBounds) {
                return null;
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(ViewBounds viewBounds, PointF pointF) {
                viewBounds.m40872c(pointF);
            }
        };
        String str2 = "bottomRight";
        f47631V = new Property<ViewBounds, PointF>(cls, str2) { // from class: androidx.transition.ChangeBounds.2
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PointF get(ViewBounds viewBounds) {
                return null;
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(ViewBounds viewBounds, PointF pointF) {
                viewBounds.m40871a(pointF);
            }
        };
        f47632W = new Property<View, PointF>(cls, str2) { // from class: androidx.transition.ChangeBounds.3
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PointF get(View view) {
                return null;
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(View view, PointF pointF) {
                ViewUtils.m41082e(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
            }
        };
        f47633X = new Property<View, PointF>(cls, str) { // from class: androidx.transition.ChangeBounds.4
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PointF get(View view) {
                return null;
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(View view, PointF pointF) {
                ViewUtils.m41082e(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
            }
        };
        f47634Y = new Property<View, PointF>(cls, C14170v8.h.f104147L) { // from class: androidx.transition.ChangeBounds.5
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PointF get(View view) {
                return null;
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(View view, PointF pointF) {
                int iRound = Math.round(pointF.x);
                int iRound2 = Math.round(pointF.y);
                ViewUtils.m41082e(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
            }
        };
    }

    /* JADX INFO: renamed from: s0 */
    private void m40848s0(TransitionValues transitionValues) {
        View view = transitionValues.f47881b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        transitionValues.f47880a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        transitionValues.f47880a.put("android:changeBounds:parent", transitionValues.f47881b.getParent());
        if (this.f47636S) {
            transitionValues.f47880a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: N */
    public String[] mo40849N() {
        return f47629T;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        m40848s0(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        Rect rect;
        m40848s0(transitionValues);
        if (!this.f47636S || (rect = (Rect) transitionValues.f47881b.getTag(R.id.f47760e)) == null) {
            return;
        }
        transitionValues.f47880a.put("android:changeBounds:clip", rect);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: q */
    public Animator mo40852q(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int i3;
        View view;
        int i4;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorM41068c;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        Map map = transitionValues.f47880a;
        Map map2 = transitionValues2.f47880a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = transitionValues2.f47881b;
        Rect rect = (Rect) transitionValues.f47880a.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) transitionValues2.f47880a.get("android:changeBounds:bounds");
        int i5 = rect.left;
        int i6 = rect2.left;
        int i7 = rect.top;
        int i8 = rect2.top;
        int i9 = rect.right;
        int i10 = rect2.right;
        int i11 = rect.bottom;
        int i12 = rect2.bottom;
        int i13 = i9 - i5;
        int i14 = i11 - i7;
        int i15 = i10 - i6;
        int i16 = i12 - i8;
        Rect rect3 = (Rect) transitionValues.f47880a.get("android:changeBounds:clip");
        Rect rect4 = (Rect) transitionValues2.f47880a.get("android:changeBounds:clip");
        if ((i13 == 0 || i14 == 0) && (i15 == 0 || i16 == 0)) {
            i3 = 0;
        } else {
            i3 = (i5 == i6 && i7 == i8) ? 0 : 1;
            if (i9 != i10 || i11 != i12) {
                i3++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i3++;
        }
        if (i3 <= 0) {
            return null;
        }
        if (this.f47636S) {
            view = view2;
            ViewUtils.m41082e(view, i5, i7, Math.max(i13, i15) + i5, i7 + Math.max(i14, i16));
            ObjectAnimator objectAnimatorM40947a = (i5 == i6 && i7 == i8) ? null : ObjectAnimatorUtils.m40947a(view, f47634Y, m40984D().mo40843a(i5, i7, i6, i8));
            boolean z2 = rect3 == null;
            if (z2) {
                i4 = 0;
                rect3 = new Rect(0, 0, i13, i14);
            } else {
                i4 = 0;
            }
            Rect rect5 = rect3;
            boolean z3 = rect4 == null;
            Rect rect6 = z3 ? new Rect(i4, i4, i15, i16) : rect4;
            if (rect5.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect5);
                RectEvaluator rectEvaluator = f47635Z;
                Object[] objArr = new Object[2];
                objArr[i4] = rect5;
                objArr[1] = rect6;
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", rectEvaluator, objArr);
                ClipListener clipListener = new ClipListener(view, rect5, z2, rect6, z3, i5, i7, i9, i11, i6, i8, i10, i12);
                objectAnimatorOfObject.addListener(clipListener);
                mo40998a(clipListener);
            }
            animatorM41068c = TransitionUtils.m41068c(objectAnimatorM40947a, objectAnimatorOfObject);
        } else {
            view = view2;
            ViewUtils.m41082e(view, i5, i7, i9, i11);
            if (i3 != 2) {
                animatorM41068c = (i5 == i6 && i7 == i8) ? ObjectAnimatorUtils.m40947a(view, f47632W, m40984D().mo40843a(i9, i11, i10, i12)) : ObjectAnimatorUtils.m40947a(view, f47633X, m40984D().mo40843a(i5, i7, i6, i8));
            } else if (i13 == i15 && i14 == i16) {
                animatorM41068c = ObjectAnimatorUtils.m40947a(view, f47634Y, m40984D().mo40843a(i5, i7, i6, i8));
            } else {
                ViewBounds viewBounds = new ViewBounds(view);
                ObjectAnimator objectAnimatorM40947a2 = ObjectAnimatorUtils.m40947a(viewBounds, f47630U, m40984D().mo40843a(i5, i7, i6, i8));
                ObjectAnimator objectAnimatorM40947a3 = ObjectAnimatorUtils.m40947a(viewBounds, f47631V, m40984D().mo40843a(i9, i11, i10, i12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorM40947a2, objectAnimatorM40947a3);
                animatorSet.addListener(new AnimatorListenerAdapter(viewBounds) { // from class: androidx.transition.ChangeBounds.6

                    /* JADX INFO: renamed from: a */
                    final /* synthetic */ ViewBounds f47637a;
                    private final ViewBounds mViewBounds;

                    {
                        this.f47637a = viewBounds;
                        this.mViewBounds = viewBounds;
                    }
                });
                animatorM41068c = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            ViewGroupUtils.m41075c(viewGroup4, true);
            m40986F().mo40998a(new SuppressLayoutListener(viewGroup4));
        }
        return animatorM41068c;
    }
}
