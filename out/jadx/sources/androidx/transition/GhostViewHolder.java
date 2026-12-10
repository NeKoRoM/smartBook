package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
class GhostViewHolder extends FrameLayout {

    /* JADX INFO: renamed from: b */
    private ViewGroup f47729b;

    /* JADX INFO: renamed from: c */
    private boolean f47730c;

    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float m40928a(View view) {
            return view.getZ();
        }
    }

    GhostViewHolder(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        setClipChildren(false);
        this.f47729b = viewGroup;
        viewGroup.setTag(R.id.f47757b, this);
        this.f47729b.getOverlay().add(this);
        this.f47730c = true;
    }

    /* JADX INFO: renamed from: b */
    static GhostViewHolder m40921b(ViewGroup viewGroup) {
        return (GhostViewHolder) viewGroup.getTag(R.id.f47757b);
    }

    /* JADX INFO: renamed from: c */
    private int m40922c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int childCount = getChildCount() - 1;
        int i3 = 0;
        while (i3 <= childCount) {
            int i4 = (i3 + childCount) / 2;
            m40923d(((GhostViewPort) getChildAt(i4)).f47740d, arrayList2);
            if (m40925f(arrayList, arrayList2)) {
                i3 = i4 + 1;
            } else {
                childCount = i4 - 1;
            }
            arrayList2.clear();
        }
        return i3;
    }

    /* JADX INFO: renamed from: d */
    private static void m40923d(View view, ArrayList arrayList) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            m40923d((View) parent, arrayList);
        }
        arrayList.add(view);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m40924e(View view, View view2) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int childCount = viewGroup.getChildCount();
        if (Api21Impl.m40928a(view) != Api21Impl.m40928a(view2)) {
            return Api21Impl.m40928a(view) > Api21Impl.m40928a(view2);
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(ViewGroupUtils.m41073a(viewGroup, i3));
            if (childAt == view) {
                return false;
            }
            if (childAt == view2) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m40925f(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty() || arrayList2.isEmpty() || arrayList.get(0) != arrayList2.get(0)) {
            return true;
        }
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        for (int i3 = 1; i3 < iMin; i3++) {
            View view = (View) arrayList.get(i3);
            View view2 = (View) arrayList2.get(i3);
            if (view != view2) {
                return m40924e(view, view2);
            }
        }
        return arrayList2.size() == iMin;
    }

    /* JADX INFO: renamed from: a */
    void m40926a(GhostViewPort ghostViewPort) {
        ArrayList arrayList = new ArrayList();
        m40923d(ghostViewPort.f47740d, arrayList);
        int iM40922c = m40922c(arrayList);
        if (iM40922c < 0 || iM40922c >= getChildCount()) {
            addView(ghostViewPort);
        } else {
            addView(ghostViewPort, iM40922c);
        }
    }

    /* JADX INFO: renamed from: g */
    void m40927g() {
        if (!this.f47730c) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        this.f47729b.getOverlay().remove(this);
        this.f47729b.getOverlay().add(this);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (!this.f47730c) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            this.f47729b.setTag(R.id.f47757b, null);
            this.f47729b.getOverlay().remove(this);
            this.f47730c = false;
        }
    }
}
