package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Transition implements Cloneable {

    /* JADX INFO: renamed from: O */
    private static final Animator[] f47795O = new Animator[0];

    /* JADX INFO: renamed from: P */
    private static final int[] f47796P = {2, 1, 3, 4};

    /* JADX INFO: renamed from: Q */
    private static final PathMotion f47797Q = new PathMotion() { // from class: androidx.transition.Transition.1
        @Override // androidx.transition.PathMotion
        /* JADX INFO: renamed from: a */
        public Path mo40843a(float f3, float f4, float f5, float f6) {
            Path path = new Path();
            path.moveTo(f3, f4);
            path.lineTo(f5, f6);
            return path;
        }
    };

    /* JADX INFO: renamed from: R */
    private static ThreadLocal f47798R = new ThreadLocal();

    /* JADX INFO: renamed from: H */
    TransitionPropagation f47806H;

    /* JADX INFO: renamed from: I */
    private EpicenterCallback f47807I;

    /* JADX INFO: renamed from: J */
    private ArrayMap f47808J;

    /* JADX INFO: renamed from: L */
    long f47810L;

    /* JADX INFO: renamed from: M */
    SeekController f47811M;

    /* JADX INFO: renamed from: N */
    long f47812N;

    /* JADX INFO: renamed from: v */
    private ArrayList f47832v;

    /* JADX INFO: renamed from: w */
    private ArrayList f47833w;

    /* JADX INFO: renamed from: x */
    private TransitionListener[] f47834x;

    /* JADX INFO: renamed from: b */
    private String f47813b = getClass().getName();

    /* JADX INFO: renamed from: c */
    private long f47814c = -1;

    /* JADX INFO: renamed from: d */
    long f47815d = -1;

    /* JADX INFO: renamed from: f */
    private TimeInterpolator f47816f = null;

    /* JADX INFO: renamed from: g */
    ArrayList f47817g = new ArrayList();

    /* JADX INFO: renamed from: h */
    ArrayList f47818h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private ArrayList f47819i = null;

    /* JADX INFO: renamed from: j */
    private ArrayList f47820j = null;

    /* JADX INFO: renamed from: k */
    private ArrayList f47821k = null;

    /* JADX INFO: renamed from: l */
    private ArrayList f47822l = null;

    /* JADX INFO: renamed from: m */
    private ArrayList f47823m = null;

    /* JADX INFO: renamed from: n */
    private ArrayList f47824n = null;

    /* JADX INFO: renamed from: o */
    private ArrayList f47825o = null;

    /* JADX INFO: renamed from: p */
    private ArrayList f47826p = null;

    /* JADX INFO: renamed from: q */
    private ArrayList f47827q = null;

    /* JADX INFO: renamed from: r */
    private TransitionValuesMaps f47828r = new TransitionValuesMaps();

    /* JADX INFO: renamed from: s */
    private TransitionValuesMaps f47829s = new TransitionValuesMaps();

    /* JADX INFO: renamed from: t */
    TransitionSet f47830t = null;

    /* JADX INFO: renamed from: u */
    private int[] f47831u = f47796P;

    /* JADX INFO: renamed from: y */
    boolean f47835y = false;

    /* JADX INFO: renamed from: z */
    ArrayList f47836z = new ArrayList();

    /* JADX INFO: renamed from: A */
    private Animator[] f47799A = f47795O;

    /* JADX INFO: renamed from: B */
    int f47800B = 0;

    /* JADX INFO: renamed from: C */
    private boolean f47801C = false;

    /* JADX INFO: renamed from: D */
    boolean f47802D = false;

    /* JADX INFO: renamed from: E */
    private Transition f47803E = null;

    /* JADX INFO: renamed from: F */
    private ArrayList f47804F = null;

    /* JADX INFO: renamed from: G */
    ArrayList f47805G = new ArrayList();

    /* JADX INFO: renamed from: K */
    private PathMotion f47809K = f47797Q;

    /* JADX INFO: loaded from: classes14.dex */
    private static class AnimationInfo {

        /* JADX INFO: renamed from: a */
        View f47840a;

        /* JADX INFO: renamed from: b */
        String f47841b;

        /* JADX INFO: renamed from: c */
        TransitionValues f47842c;

        /* JADX INFO: renamed from: d */
        WindowId f47843d;

        /* JADX INFO: renamed from: e */
        Transition f47844e;

        /* JADX INFO: renamed from: f */
        Animator f47845f;

        AnimationInfo(View view, String str, Transition transition, WindowId windowId, TransitionValues transitionValues, Animator animator) {
            this.f47840a = view;
            this.f47841b = str;
            this.f47842c = transitionValues;
            this.f47843d = windowId;
            this.f47844e = transition;
            this.f47845f = animator;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class ArrayListManager {
        /* JADX INFO: renamed from: a */
        static ArrayList m41031a(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(obj)) {
                arrayList.add(obj);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        static ArrayList m41032b(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(obj);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class EpicenterCallback {
        /* JADX INFO: renamed from: a */
        public abstract Rect mo40919a(Transition transition);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private static class Impl26 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static long m41033a(Animator animator) {
            return animator.getTotalDuration();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m41034b(Animator animator, long j3) {
            ((AnimatorSet) animator).setCurrentPlayTime(j3);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface MatchOrder {
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    class SeekController extends TransitionListenerAdapter implements TransitionSeekController, DynamicAnimation.OnAnimationUpdateListener {

        /* JADX INFO: renamed from: a */
        private long f47846a;

        /* JADX INFO: renamed from: b */
        private ArrayList f47847b;

        /* JADX INFO: renamed from: c */
        private ArrayList f47848c;

        /* JADX INFO: renamed from: d */
        private boolean f47849d;

        /* JADX INFO: renamed from: e */
        private boolean f47850e;

        /* JADX INFO: renamed from: f */
        private Consumer[] f47851f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ Transition f47852g;

        /* JADX INFO: renamed from: i */
        private void m41035i() {
            ArrayList arrayList = this.f47848c;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.f47848c.size();
            if (this.f47851f == null) {
                this.f47851f = new Consumer[size];
            }
            Consumer[] consumerArr = (Consumer[]) this.f47848c.toArray(this.f47851f);
            this.f47851f = null;
            for (int i3 = 0; i3 < size; i3++) {
                consumerArr[i3].accept(this);
                consumerArr[i3] = null;
            }
            this.f47851f = consumerArr;
        }

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
        /* JADX INFO: renamed from: b */
        public void mo30375b(DynamicAnimation dynamicAnimation, float f3, float f4) {
            long jMax = Math.max(-1L, Math.min(m41036j() + 1, Math.round(f3)));
            this.f47852g.mo41010j0(jMax, this.f47846a);
            this.f47846a = jMax;
            m41035i();
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: g */
        public void mo40868g(Transition transition) {
            this.f47850e = true;
        }

        /* JADX INFO: renamed from: j */
        public long m41036j() {
            return this.f47852g.m40992M();
        }

        /* JADX INFO: renamed from: k */
        void m41037k() {
            long j3 = m41036j() == 0 ? 1L : 0L;
            this.f47852g.mo41010j0(j3, this.f47846a);
            this.f47846a = j3;
        }

        /* JADX INFO: renamed from: l */
        public void m41038l() {
            this.f47849d = true;
            ArrayList arrayList = this.f47847b;
            if (arrayList != null) {
                this.f47847b = null;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((Consumer) arrayList.get(i3)).accept(this);
                }
            }
            m41035i();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface TransitionListener {
        /* JADX INFO: renamed from: a */
        void mo40863a(Transition transition);

        /* JADX INFO: renamed from: c */
        void mo40864c(Transition transition);

        /* JADX INFO: renamed from: d */
        void mo40865d(Transition transition);

        /* JADX INFO: renamed from: e */
        void mo40866e(Transition transition, boolean z2);

        /* JADX INFO: renamed from: f */
        void mo40867f(Transition transition);

        /* JADX INFO: renamed from: g */
        void mo40868g(Transition transition);

        /* JADX INFO: renamed from: h */
        void mo40869h(Transition transition, boolean z2);
    }

    /* JADX INFO: loaded from: classes14.dex */
    interface TransitionNotification {

        /* JADX INFO: renamed from: a */
        public static final TransitionNotification f47853a = new TransitionNotification() { // from class: androidx.transition.e
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: a */
            public final void mo41039a(Transition.TransitionListener transitionListener, Transition transition, boolean z2) {
                transitionListener.mo40869h(transition, z2);
            }
        };

        /* JADX INFO: renamed from: b */
        public static final TransitionNotification f47854b = new TransitionNotification() { // from class: androidx.transition.f
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: a */
            public final void mo41039a(Transition.TransitionListener transitionListener, Transition transition, boolean z2) {
                transitionListener.mo40866e(transition, z2);
            }
        };

        /* JADX INFO: renamed from: c */
        public static final TransitionNotification f47855c = new TransitionNotification() { // from class: androidx.transition.g
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: a */
            public final void mo41039a(Transition.TransitionListener transitionListener, Transition transition, boolean z2) {
                transitionListener.mo40868g(transition);
            }
        };

        /* JADX INFO: renamed from: d */
        public static final TransitionNotification f47856d = new TransitionNotification() { // from class: androidx.transition.h
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: a */
            public final void mo41039a(Transition.TransitionListener transitionListener, Transition transition, boolean z2) {
                transitionListener.mo40865d(transition);
            }
        };

        /* JADX INFO: renamed from: e */
        public static final TransitionNotification f47857e = new TransitionNotification() { // from class: androidx.transition.i
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: a */
            public final void mo41039a(Transition.TransitionListener transitionListener, Transition transition, boolean z2) {
                transitionListener.mo40863a(transition);
            }
        };

        /* JADX INFO: renamed from: a */
        void mo41039a(TransitionListener transitionListener, Transition transition, boolean z2);
    }

    /* JADX INFO: renamed from: G */
    private static ArrayMap m40968G() {
        ArrayMap arrayMap = (ArrayMap) f47798R.get();
        if (arrayMap != null) {
            return arrayMap;
        }
        ArrayMap arrayMap2 = new ArrayMap();
        f47798R.set(arrayMap2);
        return arrayMap2;
    }

    /* JADX INFO: renamed from: S */
    private static boolean m40969S(TransitionValues transitionValues, TransitionValues transitionValues2, String str) {
        Object obj = transitionValues.f47880a.get(str);
        Object obj2 = transitionValues2.f47880a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: T */
    private void m40970T(ArrayMap arrayMap, ArrayMap arrayMap2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = (View) sparseArray.valueAt(i3);
            if (view2 != null && m40996R(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i3))) != null && m40996R(view)) {
                TransitionValues transitionValues = (TransitionValues) arrayMap.get(view2);
                TransitionValues transitionValues2 = (TransitionValues) arrayMap2.get(view);
                if (transitionValues != null && transitionValues2 != null) {
                    this.f47832v.add(transitionValues);
                    this.f47833w.add(transitionValues2);
                    arrayMap.remove(view2);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: U */
    private void m40971U(ArrayMap arrayMap, ArrayMap arrayMap2) {
        TransitionValues transitionValues;
        for (int size = arrayMap.getSize() - 1; size >= 0; size--) {
            View view = (View) arrayMap.m2629g(size);
            if (view != null && m40996R(view) && (transitionValues = (TransitionValues) arrayMap2.remove(view)) != null && m40996R(transitionValues.f47881b)) {
                this.f47832v.add((TransitionValues) arrayMap.m2631i(size));
                this.f47833w.add(transitionValues);
            }
        }
    }

    /* JADX INFO: renamed from: V */
    private void m40972V(ArrayMap arrayMap, ArrayMap arrayMap2, LongSparseArray longSparseArray, LongSparseArray longSparseArray2) {
        View view;
        int iM2339p = longSparseArray.m2339p();
        for (int i3 = 0; i3 < iM2339p; i3++) {
            View view2 = (View) longSparseArray.m2340q(i3);
            if (view2 != null && m40996R(view2) && (view = (View) longSparseArray2.m2331e(longSparseArray.m2335l(i3))) != null && m40996R(view)) {
                TransitionValues transitionValues = (TransitionValues) arrayMap.get(view2);
                TransitionValues transitionValues2 = (TransitionValues) arrayMap2.get(view);
                if (transitionValues != null && transitionValues2 != null) {
                    this.f47832v.add(transitionValues);
                    this.f47833w.add(transitionValues2);
                    arrayMap.remove(view2);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: W */
    private void m40973W(ArrayMap arrayMap, ArrayMap arrayMap2, ArrayMap arrayMap3, ArrayMap arrayMap4) {
        View view;
        int size = arrayMap3.getSize();
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = (View) arrayMap3.m2633k(i3);
            if (view2 != null && m40996R(view2) && (view = (View) arrayMap4.get(arrayMap3.m2629g(i3))) != null && m40996R(view)) {
                TransitionValues transitionValues = (TransitionValues) arrayMap.get(view2);
                TransitionValues transitionValues2 = (TransitionValues) arrayMap2.get(view);
                if (transitionValues != null && transitionValues2 != null) {
                    this.f47832v.add(transitionValues);
                    this.f47833w.add(transitionValues2);
                    arrayMap.remove(view2);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: X */
    private void m40974X(TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2) {
        ArrayMap arrayMap = new ArrayMap(transitionValuesMaps.f47883a);
        ArrayMap arrayMap2 = new ArrayMap(transitionValuesMaps2.f47883a);
        int i3 = 0;
        while (true) {
            int[] iArr = this.f47831u;
            if (i3 >= iArr.length) {
                m40976d(arrayMap, arrayMap2);
                return;
            }
            int i4 = iArr[i3];
            if (i4 == 1) {
                m40971U(arrayMap, arrayMap2);
            } else if (i4 == 2) {
                m40973W(arrayMap, arrayMap2, transitionValuesMaps.f47886d, transitionValuesMaps2.f47886d);
            } else if (i4 == 3) {
                m40970T(arrayMap, arrayMap2, transitionValuesMaps.f47884b, transitionValuesMaps2.f47884b);
            } else if (i4 == 4) {
                m40972V(arrayMap, arrayMap2, transitionValuesMaps.f47885c, transitionValuesMaps2.f47885c);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m40975Y(Transition transition, TransitionNotification transitionNotification, boolean z2) {
        Transition transition2 = this.f47803E;
        if (transition2 != null) {
            transition2.m40975Y(transition, transitionNotification, z2);
        }
        ArrayList arrayList = this.f47804F;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f47804F.size();
        TransitionListener[] transitionListenerArr = this.f47834x;
        if (transitionListenerArr == null) {
            transitionListenerArr = new TransitionListener[size];
        }
        this.f47834x = null;
        TransitionListener[] transitionListenerArr2 = (TransitionListener[]) this.f47804F.toArray(transitionListenerArr);
        for (int i3 = 0; i3 < size; i3++) {
            transitionNotification.mo41039a(transitionListenerArr2[i3], transition, z2);
            transitionListenerArr2[i3] = null;
        }
        this.f47834x = transitionListenerArr2;
    }

    /* JADX INFO: renamed from: d */
    private void m40976d(ArrayMap arrayMap, ArrayMap arrayMap2) {
        for (int i3 = 0; i3 < arrayMap.getSize(); i3++) {
            TransitionValues transitionValues = (TransitionValues) arrayMap.m2633k(i3);
            if (m40996R(transitionValues.f47881b)) {
                this.f47832v.add(transitionValues);
                this.f47833w.add(null);
            }
        }
        for (int i4 = 0; i4 < arrayMap2.getSize(); i4++) {
            TransitionValues transitionValues2 = (TransitionValues) arrayMap2.m2633k(i4);
            if (m40996R(transitionValues2.f47881b)) {
                this.f47833w.add(transitionValues2);
                this.f47832v.add(null);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m40977e(TransitionValuesMaps transitionValuesMaps, View view, TransitionValues transitionValues) {
        transitionValuesMaps.f47883a.put(view, transitionValues);
        int id = view.getId();
        if (id >= 0) {
            if (transitionValuesMaps.f47884b.indexOfKey(id) >= 0) {
                transitionValuesMaps.f47884b.put(id, null);
            } else {
                transitionValuesMaps.f47884b.put(id, view);
            }
        }
        String strM27888O = ViewCompat.m27888O(view);
        if (strM27888O != null) {
            if (transitionValuesMaps.f47886d.containsKey(strM27888O)) {
                transitionValuesMaps.f47886d.put(strM27888O, null);
            } else {
                transitionValuesMaps.f47886d.put(strM27888O, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (transitionValuesMaps.f47885c.m2333h(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    transitionValuesMaps.f47885c.m2336m(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) transitionValuesMaps.f47885c.m2331e(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    transitionValuesMaps.f47885c.m2336m(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m40978g0(Animator animator, final ArrayMap arrayMap) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    arrayMap.remove(animator2);
                    Transition.this.f47836z.remove(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f47836z.add(animator2);
                }
            });
            m41006f(animator);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m40979i(View view, boolean z2) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.f47821k;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.f47822l;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f47823m;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        if (((Class) this.f47823m.get(i3)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    TransitionValues transitionValues = new TransitionValues(view);
                    if (z2) {
                        mo40851m(transitionValues);
                    } else {
                        mo40850h(transitionValues);
                    }
                    transitionValues.f47882c.add(this);
                    mo41012l(transitionValues);
                    if (z2) {
                        m40977e(this.f47828r, view, transitionValues);
                    } else {
                        m40977e(this.f47829s, view, transitionValues);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f47825o;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.f47826p;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f47827q;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i4 = 0; i4 < size2; i4++) {
                                    if (((Class) this.f47827q.get(i4)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                                m40979i(viewGroup.getChildAt(i5), z2);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private ArrayList m40980v(ArrayList arrayList, View view, boolean z2) {
        if (view != null) {
            return z2 ? ArrayListManager.m41031a(arrayList, view) : ArrayListManager.m41032b(arrayList, view);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: A */
    public TimeInterpolator m40981A() {
        return this.f47816f;
    }

    /* JADX INFO: renamed from: B */
    TransitionValues m40982B(View view, boolean z2) {
        TransitionSet transitionSet = this.f47830t;
        if (transitionSet != null) {
            return transitionSet.m40982B(view, z2);
        }
        ArrayList arrayList = z2 ? this.f47832v : this.f47833w;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            }
            TransitionValues transitionValues = (TransitionValues) arrayList.get(i3);
            if (transitionValues == null) {
                return null;
            }
            if (transitionValues.f47881b == view) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            return (TransitionValues) (z2 ? this.f47833w : this.f47832v).get(i3);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public String m40983C() {
        return this.f47813b;
    }

    /* JADX INFO: renamed from: D */
    public PathMotion m40984D() {
        return this.f47809K;
    }

    /* JADX INFO: renamed from: E */
    public TransitionPropagation m40985E() {
        return this.f47806H;
    }

    /* JADX INFO: renamed from: F */
    public final Transition m40986F() {
        TransitionSet transitionSet = this.f47830t;
        return transitionSet != null ? transitionSet.m40986F() : this;
    }

    /* JADX INFO: renamed from: H */
    public long m40987H() {
        return this.f47814c;
    }

    /* JADX INFO: renamed from: I */
    public List m40988I() {
        return this.f47817g;
    }

    /* JADX INFO: renamed from: J */
    public List m40989J() {
        return this.f47819i;
    }

    /* JADX INFO: renamed from: K */
    public List m40990K() {
        return this.f47820j;
    }

    /* JADX INFO: renamed from: L */
    public List m40991L() {
        return this.f47818h;
    }

    /* JADX INFO: renamed from: M */
    final long m40992M() {
        return this.f47810L;
    }

    /* JADX INFO: renamed from: N */
    public String[] mo40849N() {
        return null;
    }

    /* JADX INFO: renamed from: O */
    public TransitionValues m40993O(View view, boolean z2) {
        TransitionSet transitionSet = this.f47830t;
        if (transitionSet != null) {
            return transitionSet.m40993O(view, z2);
        }
        return (TransitionValues) (z2 ? this.f47828r : this.f47829s).f47883a.get(view);
    }

    /* JADX INFO: renamed from: P */
    boolean mo40994P() {
        return !this.f47836z.isEmpty();
    }

    /* JADX INFO: renamed from: Q */
    public boolean mo40995Q(TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null) {
            return false;
        }
        String[] strArrMo40849N = mo40849N();
        if (strArrMo40849N == null) {
            Iterator it = transitionValues.f47880a.keySet().iterator();
            while (it.hasNext()) {
                if (m40969S(transitionValues, transitionValues2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrMo40849N) {
            if (!m40969S(transitionValues, transitionValues2, str)) {
            }
        }
        return false;
        return true;
    }

    /* JADX INFO: renamed from: R */
    boolean m40996R(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f47821k;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f47822l;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f47823m;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((Class) this.f47823m.get(i3)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f47824n != null && ViewCompat.m27888O(view) != null && this.f47824n.contains(ViewCompat.m27888O(view))) {
            return false;
        }
        if ((this.f47817g.size() == 0 && this.f47818h.size() == 0 && (((arrayList = this.f47820j) == null || arrayList.isEmpty()) && ((arrayList2 = this.f47819i) == null || arrayList2.isEmpty()))) || this.f47817g.contains(Integer.valueOf(id)) || this.f47818h.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f47819i;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.m27888O(view))) {
            return true;
        }
        if (this.f47820j != null) {
            for (int i4 = 0; i4 < this.f47820j.size(); i4++) {
                if (((Class) this.f47820j.get(i4)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Z */
    void m40997Z(TransitionNotification transitionNotification, boolean z2) {
        m40975Y(this, transitionNotification, z2);
    }

    /* JADX INFO: renamed from: a */
    public Transition mo40998a(TransitionListener transitionListener) {
        if (this.f47804F == null) {
            this.f47804F = new ArrayList();
        }
        this.f47804F.add(transitionListener);
        return this;
    }

    /* JADX INFO: renamed from: a0 */
    public void mo40999a0(View view) {
        if (this.f47802D) {
            return;
        }
        int size = this.f47836z.size();
        Animator[] animatorArr = (Animator[]) this.f47836z.toArray(this.f47799A);
        this.f47799A = f47795O;
        for (int i3 = size - 1; i3 >= 0; i3--) {
            Animator animator = animatorArr[i3];
            animatorArr[i3] = null;
            animator.pause();
        }
        this.f47799A = animatorArr;
        m40997Z(TransitionNotification.f47856d, false);
        this.f47801C = true;
    }

    /* JADX INFO: renamed from: b */
    public Transition mo41000b(int i3) {
        if (i3 != 0) {
            this.f47817g.add(Integer.valueOf(i3));
        }
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    void m41001b0(ViewGroup viewGroup) {
        AnimationInfo animationInfo;
        this.f47832v = new ArrayList();
        this.f47833w = new ArrayList();
        m40974X(this.f47828r, this.f47829s);
        ArrayMap arrayMapM40968G = m40968G();
        int size = arrayMapM40968G.getSize();
        WindowId windowId = viewGroup.getWindowId();
        for (int i3 = size - 1; i3 >= 0; i3--) {
            Animator animator = (Animator) arrayMapM40968G.m2629g(i3);
            if (animator != null && (animationInfo = (AnimationInfo) arrayMapM40968G.get(animator)) != null && animationInfo.f47840a != null && windowId.equals(animationInfo.f47843d)) {
                TransitionValues transitionValues = animationInfo.f47842c;
                View view = animationInfo.f47840a;
                TransitionValues transitionValuesM40993O = m40993O(view, true);
                TransitionValues transitionValuesM40982B = m40982B(view, true);
                if (transitionValuesM40993O == null && transitionValuesM40982B == null) {
                    transitionValuesM40982B = (TransitionValues) this.f47829s.f47883a.get(view);
                }
                if ((transitionValuesM40993O != null || transitionValuesM40982B != null) && animationInfo.f47844e.mo40995Q(transitionValues, transitionValuesM40982B)) {
                    Transition transition = animationInfo.f47844e;
                    if (transition.m40986F().f47811M != null) {
                        animator.cancel();
                        transition.f47836z.remove(animator);
                        arrayMapM40968G.remove(animator);
                        if (transition.f47836z.size() == 0) {
                            transition.m40997Z(TransitionNotification.f47855c, false);
                            if (!transition.f47802D) {
                                transition.f47802D = true;
                                transition.m40997Z(TransitionNotification.f47854b, false);
                            }
                        }
                    } else if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        arrayMapM40968G.remove(animator);
                    }
                }
            }
        }
        mo41022r(viewGroup, this.f47828r, this.f47829s, this.f47832v, this.f47833w);
        if (this.f47811M == null) {
            mo41008h0();
        } else if (Build.VERSION.SDK_INT >= 34) {
            mo41003c0();
            this.f47811M.m41037k();
            this.f47811M.m41038l();
        }
    }

    /* JADX INFO: renamed from: c */
    public Transition mo41002c(View view) {
        this.f47818h.add(view);
        return this;
    }

    /* JADX INFO: renamed from: c0 */
    void mo41003c0() {
        ArrayMap arrayMapM40968G = m40968G();
        this.f47810L = 0L;
        for (int i3 = 0; i3 < this.f47805G.size(); i3++) {
            Animator animator = (Animator) this.f47805G.get(i3);
            AnimationInfo animationInfo = (AnimationInfo) arrayMapM40968G.get(animator);
            if (animator != null && animationInfo != null) {
                if (m41028x() >= 0) {
                    animationInfo.f47845f.setDuration(m41028x());
                }
                if (m40987H() >= 0) {
                    animationInfo.f47845f.setStartDelay(m40987H() + animationInfo.f47845f.getStartDelay());
                }
                if (m40981A() != null) {
                    animationInfo.f47845f.setInterpolator(m40981A());
                }
                this.f47836z.add(animator);
                this.f47810L = Math.max(this.f47810L, Impl26.m41033a(animator));
            }
        }
        this.f47805G.clear();
    }

    protected void cancel() {
        int size = this.f47836z.size();
        Animator[] animatorArr = (Animator[]) this.f47836z.toArray(this.f47799A);
        this.f47799A = f47795O;
        for (int i3 = size - 1; i3 >= 0; i3--) {
            Animator animator = animatorArr[i3];
            animatorArr[i3] = null;
            animator.cancel();
        }
        this.f47799A = animatorArr;
        m40997Z(TransitionNotification.f47855c, false);
    }

    /* JADX INFO: renamed from: d0 */
    public Transition mo41004d0(TransitionListener transitionListener) {
        Transition transition;
        ArrayList arrayList = this.f47804F;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(transitionListener) && (transition = this.f47803E) != null) {
            transition.mo41004d0(transitionListener);
        }
        if (this.f47804F.size() == 0) {
            this.f47804F = null;
        }
        return this;
    }

    /* JADX INFO: renamed from: e0 */
    public Transition mo41005e0(View view) {
        this.f47818h.remove(view);
        return this;
    }

    /* JADX INFO: renamed from: f */
    protected void m41006f(Animator animator) {
        if (animator == null) {
            m41024s();
            return;
        }
        if (m41028x() >= 0) {
            animator.setDuration(m41028x());
        }
        if (m40987H() >= 0) {
            animator.setStartDelay(m40987H() + animator.getStartDelay());
        }
        if (m40981A() != null) {
            animator.setInterpolator(m40981A());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m41024s();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* JADX INFO: renamed from: f0 */
    public void mo41007f0(View view) {
        if (this.f47801C) {
            if (!this.f47802D) {
                int size = this.f47836z.size();
                Animator[] animatorArr = (Animator[]) this.f47836z.toArray(this.f47799A);
                this.f47799A = f47795O;
                for (int i3 = size - 1; i3 >= 0; i3--) {
                    Animator animator = animatorArr[i3];
                    animatorArr[i3] = null;
                    animator.resume();
                }
                this.f47799A = animatorArr;
                m40997Z(TransitionNotification.f47857e, false);
            }
            this.f47801C = false;
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo40850h(TransitionValues transitionValues);

    /* JADX INFO: renamed from: h0 */
    protected void mo41008h0() {
        m41021q0();
        ArrayMap arrayMapM40968G = m40968G();
        for (Animator animator : this.f47805G) {
            if (arrayMapM40968G.containsKey(animator)) {
                m41021q0();
                m40978g0(animator, arrayMapM40968G);
            }
        }
        this.f47805G.clear();
        m41024s();
    }

    /* JADX INFO: renamed from: i0 */
    void mo41009i0(boolean z2) {
        this.f47835y = z2;
    }

    /* JADX INFO: renamed from: j0 */
    void mo41010j0(long j3, long j4) {
        long jM40992M = m40992M();
        int i3 = 0;
        boolean z2 = j3 < j4;
        if ((j4 < 0 && j3 >= 0) || (j4 > jM40992M && j3 <= jM40992M)) {
            this.f47802D = false;
            m40997Z(TransitionNotification.f47853a, z2);
        }
        int size = this.f47836z.size();
        Animator[] animatorArr = (Animator[]) this.f47836z.toArray(this.f47799A);
        this.f47799A = f47795O;
        while (i3 < size) {
            Animator animator = animatorArr[i3];
            animatorArr[i3] = null;
            Impl26.m41034b(animator, Math.min(Math.max(0L, j3), Impl26.m41033a(animator)));
            i3++;
            z2 = z2;
        }
        boolean z3 = z2;
        this.f47799A = animatorArr;
        if ((j3 <= jM40992M || j4 > jM40992M) && (j3 >= 0 || j4 < 0)) {
            return;
        }
        if (j3 > jM40992M) {
            this.f47802D = true;
        }
        m40997Z(TransitionNotification.f47854b, z3);
    }

    /* JADX INFO: renamed from: k0 */
    public Transition mo41011k0(long j3) {
        this.f47815d = j3;
        return this;
    }

    /* JADX INFO: renamed from: l */
    void mo41012l(TransitionValues transitionValues) {
        String[] strArrMo41050b;
        if (this.f47806H == null || transitionValues.f47880a.isEmpty() || (strArrMo41050b = this.f47806H.mo41050b()) == null) {
            return;
        }
        for (String str : strArrMo41050b) {
            if (!transitionValues.f47880a.containsKey(str)) {
                this.f47806H.mo41049a(transitionValues);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    public void mo41013l0(EpicenterCallback epicenterCallback) {
        this.f47807I = epicenterCallback;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo40851m(TransitionValues transitionValues);

    /* JADX INFO: renamed from: m0 */
    public Transition mo41014m0(TimeInterpolator timeInterpolator) {
        this.f47816f = timeInterpolator;
        return this;
    }

    /* JADX INFO: renamed from: n */
    void m41015n(ViewGroup viewGroup, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayMap arrayMap;
        m41017o(z2);
        if ((this.f47817g.size() > 0 || this.f47818h.size() > 0) && (((arrayList = this.f47819i) == null || arrayList.isEmpty()) && ((arrayList2 = this.f47820j) == null || arrayList2.isEmpty()))) {
            for (int i3 = 0; i3 < this.f47817g.size(); i3++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f47817g.get(i3)).intValue());
                if (viewFindViewById != null) {
                    TransitionValues transitionValues = new TransitionValues(viewFindViewById);
                    if (z2) {
                        mo40851m(transitionValues);
                    } else {
                        mo40850h(transitionValues);
                    }
                    transitionValues.f47882c.add(this);
                    mo41012l(transitionValues);
                    if (z2) {
                        m40977e(this.f47828r, viewFindViewById, transitionValues);
                    } else {
                        m40977e(this.f47829s, viewFindViewById, transitionValues);
                    }
                }
            }
            for (int i4 = 0; i4 < this.f47818h.size(); i4++) {
                View view = (View) this.f47818h.get(i4);
                TransitionValues transitionValues2 = new TransitionValues(view);
                if (z2) {
                    mo40851m(transitionValues2);
                } else {
                    mo40850h(transitionValues2);
                }
                transitionValues2.f47882c.add(this);
                mo41012l(transitionValues2);
                if (z2) {
                    m40977e(this.f47828r, view, transitionValues2);
                } else {
                    m40977e(this.f47829s, view, transitionValues2);
                }
            }
        } else {
            m40979i(viewGroup, z2);
        }
        if (z2 || (arrayMap = this.f47808J) == null) {
            return;
        }
        int size = arrayMap.getSize();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i5 = 0; i5 < size; i5++) {
            arrayList3.add((View) this.f47828r.f47886d.remove((String) this.f47808J.m2629g(i5)));
        }
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = (View) arrayList3.get(i6);
            if (view2 != null) {
                this.f47828r.f47886d.put((String) this.f47808J.m2633k(i6), view2);
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    public void mo41016n0(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.f47809K = f47797Q;
        } else {
            this.f47809K = pathMotion;
        }
    }

    /* JADX INFO: renamed from: o */
    void m41017o(boolean z2) {
        if (z2) {
            this.f47828r.f47883a.clear();
            this.f47828r.f47884b.clear();
            this.f47828r.f47885c.m2328b();
        } else {
            this.f47829s.f47883a.clear();
            this.f47829s.f47884b.clear();
            this.f47829s.f47885c.m2328b();
        }
    }

    /* JADX INFO: renamed from: o0 */
    public void mo41018o0(TransitionPropagation transitionPropagation) {
        this.f47806H = transitionPropagation;
    }

    @Override // 
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f47805G = new ArrayList();
            transition.f47828r = new TransitionValuesMaps();
            transition.f47829s = new TransitionValuesMaps();
            transition.f47832v = null;
            transition.f47833w = null;
            transition.f47811M = null;
            transition.f47803E = this;
            transition.f47804F = null;
            return transition;
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: p0 */
    public Transition mo41020p0(long j3) {
        this.f47814c = j3;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public Animator mo40852q(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    protected void m41021q0() {
        if (this.f47800B == 0) {
            m40997Z(TransitionNotification.f47853a, false);
            this.f47802D = false;
        }
        this.f47800B++;
    }

    /* JADX INFO: renamed from: r */
    void mo41022r(ViewGroup viewGroup, TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorMo40852q;
        int i3;
        int i4;
        View view;
        Animator animator;
        TransitionValues transitionValues;
        ArrayMap arrayMapM40968G = m40968G();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z2 = m40986F().f47811M != null;
        long jMin = Long.MAX_VALUE;
        int i5 = 0;
        while (i5 < size) {
            TransitionValues transitionValues2 = (TransitionValues) arrayList.get(i5);
            TransitionValues transitionValues3 = (TransitionValues) arrayList2.get(i5);
            if (transitionValues2 != null && !transitionValues2.f47882c.contains(this)) {
                transitionValues2 = null;
            }
            if (transitionValues3 != null && !transitionValues3.f47882c.contains(this)) {
                transitionValues3 = null;
            }
            if (!(transitionValues2 == null && transitionValues3 == null) && ((transitionValues2 == null || transitionValues3 == null || mo40995Q(transitionValues2, transitionValues3)) && (animatorMo40852q = mo40852q(viewGroup, transitionValues2, transitionValues3)) != null)) {
                if (transitionValues3 != null) {
                    view = transitionValues3.f47881b;
                    String[] strArrMo40849N = mo40849N();
                    Animator animator2 = animatorMo40852q;
                    if (strArrMo40849N != null && strArrMo40849N.length > 0) {
                        transitionValues = new TransitionValues(view);
                        i3 = size;
                        TransitionValues transitionValues4 = (TransitionValues) transitionValuesMaps2.f47883a.get(view);
                        if (transitionValues4 != null) {
                            int i6 = 0;
                            while (i6 < strArrMo40849N.length) {
                                Map map = transitionValues.f47880a;
                                int i7 = i5;
                                String str = strArrMo40849N[i6];
                                map.put(str, transitionValues4.f47880a.get(str));
                                i6++;
                                i5 = i7;
                                strArrMo40849N = strArrMo40849N;
                            }
                        }
                        i4 = i5;
                        int size2 = arrayMapM40968G.getSize();
                        for (int i8 = 0; i8 < size2; i8++) {
                            AnimationInfo animationInfo = (AnimationInfo) arrayMapM40968G.get((Animator) arrayMapM40968G.m2629g(i8));
                            if (animationInfo.f47842c != null && animationInfo.f47840a == view && animationInfo.f47841b.equals(m40983C()) && animationInfo.f47842c.equals(transitionValues)) {
                                animator2 = null;
                                break;
                            }
                        }
                    } else {
                        i3 = size;
                        i4 = i5;
                        transitionValues = null;
                    }
                    animator = animator2;
                } else {
                    i3 = size;
                    i4 = i5;
                    view = transitionValues2.f47881b;
                    animator = animatorMo40852q;
                    transitionValues = null;
                }
                if (animator != null) {
                    TransitionPropagation transitionPropagation = this.f47806H;
                    if (transitionPropagation != null) {
                        long jMo40904c = transitionPropagation.mo40904c(viewGroup, this, transitionValues2, transitionValues3);
                        sparseIntArray.put(this.f47805G.size(), (int) jMo40904c);
                        jMin = Math.min(jMo40904c, jMin);
                    }
                    long j3 = jMin;
                    AnimationInfo animationInfo2 = new AnimationInfo(view, m40983C(), this, viewGroup.getWindowId(), transitionValues, animator);
                    Object obj = animator;
                    if (z2) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(animator);
                        obj = animatorSet;
                    }
                    arrayMapM40968G.put(obj, animationInfo2);
                    this.f47805G.add(obj);
                    jMin = j3;
                }
            } else {
                i3 = size;
                i4 = i5;
            }
            i5 = i4 + 1;
            size = i3;
        }
        if (sparseIntArray.size() != 0) {
            for (int i9 = 0; i9 < sparseIntArray.size(); i9++) {
                AnimationInfo animationInfo3 = (AnimationInfo) arrayMapM40968G.get((Animator) this.f47805G.get(sparseIntArray.keyAt(i9)));
                animationInfo3.f47845f.setStartDelay((((long) sparseIntArray.valueAt(i9)) - jMin) + animationInfo3.f47845f.getStartDelay());
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    String mo41023r0(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f47815d != -1) {
            sb.append("dur(");
            sb.append(this.f47815d);
            sb.append(") ");
        }
        if (this.f47814c != -1) {
            sb.append("dly(");
            sb.append(this.f47814c);
            sb.append(") ");
        }
        if (this.f47816f != null) {
            sb.append("interp(");
            sb.append(this.f47816f);
            sb.append(") ");
        }
        if (this.f47817g.size() > 0 || this.f47818h.size() > 0) {
            sb.append("tgts(");
            if (this.f47817g.size() > 0) {
                for (int i3 = 0; i3 < this.f47817g.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f47817g.get(i3));
                }
            }
            if (this.f47818h.size() > 0) {
                for (int i4 = 0; i4 < this.f47818h.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f47818h.get(i4));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: s */
    protected void m41024s() {
        int i3 = this.f47800B - 1;
        this.f47800B = i3;
        if (i3 == 0) {
            m40997Z(TransitionNotification.f47854b, false);
            for (int i4 = 0; i4 < this.f47828r.f47885c.m2339p(); i4++) {
                View view = (View) this.f47828r.f47885c.m2340q(i4);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i5 = 0; i5 < this.f47829s.f47885c.m2339p(); i5++) {
                View view2 = (View) this.f47829s.f47885c.m2340q(i5);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f47802D = true;
        }
    }

    /* JADX INFO: renamed from: t */
    public Transition m41025t(View view, boolean z2) {
        this.f47826p = m40980v(this.f47826p, view, z2);
        return this;
    }

    public String toString() {
        return mo41023r0("");
    }

    /* JADX INFO: renamed from: u */
    public Transition m41026u(View view, boolean z2) {
        this.f47822l = m40980v(this.f47822l, view, z2);
        return this;
    }

    /* JADX INFO: renamed from: w */
    void mo41027w(ViewGroup viewGroup) {
        ArrayMap arrayMapM40968G = m40968G();
        int size = arrayMapM40968G.getSize();
        if (viewGroup == null || size == 0) {
            return;
        }
        WindowId windowId = viewGroup.getWindowId();
        ArrayMap arrayMap = new ArrayMap(arrayMapM40968G);
        arrayMapM40968G.clear();
        for (int i3 = size - 1; i3 >= 0; i3--) {
            AnimationInfo animationInfo = (AnimationInfo) arrayMap.m2633k(i3);
            if (animationInfo.f47840a != null && windowId.equals(animationInfo.f47843d)) {
                ((Animator) arrayMap.m2629g(i3)).end();
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public long m41028x() {
        return this.f47815d;
    }

    /* JADX INFO: renamed from: y */
    public Rect m41029y() {
        EpicenterCallback epicenterCallback = this.f47807I;
        if (epicenterCallback == null) {
            return null;
        }
        return epicenterCallback.mo40919a(this);
    }

    /* JADX INFO: renamed from: z */
    public EpicenterCallback m41030z() {
        return this.f47807I;
    }
}
