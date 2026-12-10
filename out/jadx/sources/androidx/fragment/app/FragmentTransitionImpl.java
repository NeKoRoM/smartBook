package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"UnknownNullness"})
@RestrictTo
public abstract class FragmentTransitionImpl {
    /* JADX INFO: renamed from: d */
    protected static void m31168d(List list, View view) {
        int size = list.size();
        if (m31169g(list, view, size)) {
            return;
        }
        if (ViewCompat.m27888O(view) != null) {
            list.add(view);
        }
        for (int i3 = size; i3 < list.size(); i3++) {
            View view2 = (View) list.get(i3);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = viewGroup.getChildAt(i4);
                    if (!m31169g(list, childAt, size) && ViewCompat.m27888O(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m31169g(List list, View view, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (list.get(i4) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    protected static boolean m31170i(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo31152a(Object obj, View view);

    /* JADX INFO: renamed from: b */
    public abstract void mo31153b(Object obj, ArrayList arrayList);

    /* JADX INFO: renamed from: c */
    public abstract void mo31154c(ViewGroup viewGroup, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo31155e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract Object mo31156f(Object obj);

    /* JADX INFO: renamed from: h */
    protected void m31171h(View view, Rect rect) {
        if (ViewCompat.m27908Y(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo31157j(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: k */
    public abstract Object mo31158k(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: l */
    ArrayList m31172l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) arrayList.get(i3);
            arrayList2.add(ViewCompat.m27888O(view));
            ViewCompat.m27899T0(view, null);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo31159m(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: n */
    public abstract void mo31160n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3);

    /* JADX INFO: renamed from: o */
    public abstract void mo31161o(Object obj, Rect rect);

    /* JADX INFO: renamed from: p */
    public abstract void mo31162p(Object obj, View view);

    /* JADX INFO: renamed from: q */
    public void mo31163q(Fragment fragment, Object obj, CancellationSignal cancellationSignal, Runnable runnable) {
        runnable.run();
    }

    /* JADX INFO: renamed from: r */
    void m31173r(View view, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, Map map) {
        final int size = arrayList2.size();
        final ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = (View) arrayList.get(i3);
            String strM27888O = ViewCompat.m27888O(view2);
            arrayList4.add(strM27888O);
            if (strM27888O != null) {
                ViewCompat.m27899T0(view2, null);
                String str = (String) map.get(strM27888O);
                for (int i4 = 0; i4 < size; i4++) {
                    if (str.equals(arrayList3.get(i4))) {
                        ViewCompat.m27899T0((View) arrayList2.get(i4), strM27888O);
                        break;
                    }
                }
            }
        }
        OneShotPreDrawListener.m27830a(view, new Runnable() { // from class: androidx.fragment.app.FragmentTransitionImpl.1
            @Override // java.lang.Runnable
            public void run() {
                for (int i5 = 0; i5 < size; i5++) {
                    ViewCompat.m27899T0((View) arrayList2.get(i5), (String) arrayList3.get(i5));
                    ViewCompat.m27899T0((View) arrayList.get(i5), (String) arrayList4.get(i5));
                }
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo31164s(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: t */
    public abstract void mo31165t(Object obj, ArrayList arrayList, ArrayList arrayList2);

    /* JADX INFO: renamed from: u */
    public abstract Object mo31166u(Object obj);
}
