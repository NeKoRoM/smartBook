package com.p346my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.my.target.r0 */
/* JADX INFO: loaded from: classes4.dex */
public class C18002r0 extends LinearLayoutManager {

    /* JADX INFO: renamed from: a */
    public final float f129002a;

    /* JADX INFO: renamed from: b */
    public a f129003b;

    /* JADX INFO: renamed from: com.my.target.r0$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117482a();
    }

    public C18002r0(float f3, Context context) {
        super(context, 0, false);
        this.f129002a = AbstractC18020s1.m117868a(f3, -1.0f) == 0 ? 0.75f : f3;
    }

    /* JADX INFO: renamed from: a */
    public void m117711a(a aVar) {
        this.f129003b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m117712a(View view) {
        return findViewByPosition(findFirstCompletelyVisibleItemPosition()) == view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i3, int i4) {
        ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).width = (int) (getWidth() * this.f129002a);
        super.measureChildWithMargins(view, i3, i4);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        a aVar = this.f129003b;
        if (aVar != null) {
            aVar.mo117482a();
        }
    }
}
