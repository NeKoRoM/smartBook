package com.p346my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.my.target.t0 */
/* JADX INFO: loaded from: classes4.dex */
public class C18036t0 extends LinearLayoutManager {

    /* JADX INFO: renamed from: a */
    public a f129151a;

    /* JADX INFO: renamed from: com.my.target.t0$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116854a();
    }

    public C18036t0(Context context) {
        super(context, 0, false);
    }

    /* JADX INFO: renamed from: a */
    public void m117948a(a aVar) {
        this.f129151a = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i3, int i4) {
        int iM117156a = C17881ka.m117156a(10, view.getContext());
        if (getPosition(view) > 0) {
            ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin = iM117156a;
            ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin = 0;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(((int) (getWidth() * 0.7f)) - iM117156a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
        int measuredHeight = view.getMeasuredHeight();
        if (measuredHeight > getHeight()) {
            view.measure(View.MeasureSpec.makeMeasureSpec(((int) (getWidth() * (((getHeight() - (iM117156a * 2)) * 0.7f) / measuredHeight))) - iM117156a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        a aVar = this.f129151a;
        if (aVar != null) {
            aVar.mo116854a();
        }
    }
}
