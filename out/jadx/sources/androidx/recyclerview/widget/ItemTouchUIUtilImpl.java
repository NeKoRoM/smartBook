package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.C3291R;

/* JADX INFO: loaded from: classes2.dex */
class ItemTouchUIUtilImpl implements ItemTouchUIUtil {

    /* JADX INFO: renamed from: a */
    static final ItemTouchUIUtil f46706a = new ItemTouchUIUtilImpl();

    ItemTouchUIUtilImpl() {
    }

    /* JADX INFO: renamed from: e */
    private static float m39893e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f3 = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            if (childAt != view) {
                float fM27963z = ViewCompat.m27963z(childAt);
                if (fM27963z > f3) {
                    f3 = fM27963z;
                }
            }
        }
        return f3;
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    /* JADX INFO: renamed from: a */
    public void mo39889a(View view) {
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    /* JADX INFO: renamed from: b */
    public void mo39890b(Canvas canvas, RecyclerView recyclerView, View view, float f3, float f4, int i3, boolean z2) {
        if (z2 && view.getTag(C3291R.id.item_touch_helper_previous_elevation) == null) {
            Float fValueOf = Float.valueOf(ViewCompat.m27963z(view));
            ViewCompat.m27869E0(view, m39893e(recyclerView, view) + 1.0f);
            view.setTag(C3291R.id.item_touch_helper_previous_elevation, fValueOf);
        }
        view.setTranslationX(f3);
        view.setTranslationY(f4);
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    /* JADX INFO: renamed from: c */
    public void mo39891c(View view) {
        Object tag = view.getTag(C3291R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            ViewCompat.m27869E0(view, ((Float) tag).floatValue());
        }
        view.setTag(C3291R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    /* JADX INFO: renamed from: d */
    public void mo39892d(Canvas canvas, RecyclerView recyclerView, View view, float f3, float f4, int i3, boolean z2) {
    }
}
