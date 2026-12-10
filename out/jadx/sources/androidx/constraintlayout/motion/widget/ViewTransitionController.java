package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.SharedValues;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class ViewTransitionController {

    /* JADX INFO: renamed from: a */
    private final MotionLayout f33838a;

    /* JADX INFO: renamed from: c */
    private HashSet f33840c;

    /* JADX INFO: renamed from: e */
    ArrayList f33842e;

    /* JADX INFO: renamed from: b */
    private ArrayList f33839b = new ArrayList();

    /* JADX INFO: renamed from: d */
    private String f33841d = "ViewTransitionController";

    /* JADX INFO: renamed from: f */
    ArrayList f33843f = new ArrayList();

    public ViewTransitionController(MotionLayout motionLayout) {
        this.f33838a = motionLayout;
    }

    /* JADX INFO: renamed from: f */
    private void m26065f(final ViewTransition viewTransition, final boolean z2) {
        final int iM26056h = viewTransition.m26056h();
        final int iM26055g = viewTransition.m26055g();
        ConstraintLayout.getSharedValues().m26213a(viewTransition.m26056h(), new SharedValues.SharedValuesListener() { // from class: androidx.constraintlayout.motion.widget.ViewTransitionController.1
        });
    }

    /* JADX INFO: renamed from: j */
    private void m26066j(ViewTransition viewTransition, View... viewArr) {
        int currentState = this.f33838a.getCurrentState();
        if (viewTransition.f33804e == 2) {
            viewTransition.m26051c(this, this.f33838a, currentState, null, viewArr);
            return;
        }
        if (currentState != -1) {
            ConstraintSet constraintSetM25848W = this.f33838a.m25848W(currentState);
            if (constraintSetM25848W == null) {
                return;
            }
            viewTransition.m26051c(this, this.f33838a, currentState, constraintSetM25848W, viewArr);
            return;
        }
        Log.w(this.f33841d, "No support for ViewTransition within transition yet. Currently: " + this.f33838a.toString());
    }

    /* JADX INFO: renamed from: a */
    public void m26067a(ViewTransition viewTransition) {
        this.f33839b.add(viewTransition);
        this.f33840c = null;
        if (viewTransition.m26057i() == 4) {
            m26065f(viewTransition, true);
        } else if (viewTransition.m26057i() == 5) {
            m26065f(viewTransition, false);
        }
    }

    /* JADX INFO: renamed from: b */
    void m26068b(ViewTransition.Animate animate) {
        if (this.f33842e == null) {
            this.f33842e = new ArrayList();
        }
        this.f33842e.add(animate);
    }

    /* JADX INFO: renamed from: c */
    void m26069c() {
        ArrayList arrayList = this.f33842e;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ViewTransition.Animate) it.next()).m26060a();
        }
        this.f33842e.removeAll(this.f33843f);
        this.f33843f.clear();
        if (this.f33842e.isEmpty()) {
            this.f33842e = null;
        }
    }

    /* JADX INFO: renamed from: d */
    boolean m26070d(int i3, MotionController motionController) {
        for (ViewTransition viewTransition : this.f33839b) {
            if (viewTransition.m26053e() == i3) {
                viewTransition.f33805f.m25693a(motionController);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    void m26071e() {
        this.f33838a.invalidate();
    }

    /* JADX INFO: renamed from: g */
    void m26072g(ViewTransition.Animate animate) {
        this.f33843f.add(animate);
    }

    /* JADX INFO: renamed from: h */
    void m26073h(MotionEvent motionEvent) {
        int currentState = this.f33838a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.f33840c == null) {
            this.f33840c = new HashSet();
            for (ViewTransition viewTransition : this.f33839b) {
                int childCount = this.f33838a.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.f33838a.getChildAt(i3);
                    if (viewTransition.m26058k(childAt)) {
                        childAt.getId();
                        this.f33840c.add(childAt);
                    }
                }
            }
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f33842e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.f33842e.iterator();
            while (it.hasNext()) {
                ((ViewTransition.Animate) it.next()).m26063d(action, x2, y2);
            }
        }
        if (action == 0 || action == 1) {
            ConstraintSet constraintSetM25848W = this.f33838a.m25848W(currentState);
            for (ViewTransition viewTransition2 : this.f33839b) {
                if (viewTransition2.m26059m(action)) {
                    for (View view : this.f33840c) {
                        if (viewTransition2.m26058k(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x2, (int) y2)) {
                                viewTransition2.m26051c(this, this.f33838a, currentState, constraintSetM25848W, view);
                            }
                            viewTransition2 = viewTransition2;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    void m26074i(int i3, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        ViewTransition viewTransition = null;
        for (ViewTransition viewTransition2 : this.f33839b) {
            if (viewTransition2.m26053e() == i3) {
                for (View view : viewArr) {
                    if (viewTransition2.m26052d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    m26066j(viewTransition2, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                viewTransition = viewTransition2;
            }
        }
        if (viewTransition == null) {
            Log.e(this.f33841d, " Could not find ViewTransition");
        }
    }
}
