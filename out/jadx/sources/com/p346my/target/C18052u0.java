package com.p346my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.my.target.u0 */
/* JADX INFO: loaded from: classes14.dex */
public class C18052u0 extends LinearLayoutManager {

    /* JADX INFO: renamed from: a */
    public final int f129247a;

    /* JADX INFO: renamed from: b */
    public int f129248b;

    /* JADX INFO: renamed from: c */
    public a f129249c;

    /* JADX INFO: renamed from: d */
    public int f129250d;

    /* JADX INFO: renamed from: e */
    public int f129251e;

    /* JADX INFO: renamed from: f */
    public int f129252f;

    /* JADX INFO: renamed from: g */
    public int f129253g;

    /* JADX INFO: renamed from: com.my.target.u0$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117996a();
    }

    public C18052u0(Context context) {
        super(context, 0, false);
        this.f129247a = C17881ka.m117180e(context).m117183b(4);
    }

    /* JADX INFO: renamed from: a */
    public void m117993a(int i3) {
        this.f129248b = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m117994a(a aVar) {
        this.f129249c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m117995a(View view) {
        int iFindFirstCompletelyVisibleItemPosition = findFirstCompletelyVisibleItemPosition();
        int position = getPosition(view);
        return iFindFirstCompletelyVisibleItemPosition <= position && position <= findLastCompletelyVisibleItemPosition();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i3, int i4) {
        int height = getHeight();
        int width = getWidth();
        if (height != this.f129253g || width != this.f129252f || this.f129250d <= 0 || this.f129251e <= 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
            float width2 = getWidth() / view.getMeasuredWidth();
            this.f129250d = width2 > 1.0f ? (int) (((double) width) / (Math.floor(width2) + 0.5d)) : (int) (width / 1.5f);
            this.f129251e = height;
            this.f129252f = width;
            this.f129253g = height;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (view != getChildAt(0)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = C17881ka.m117156a(this.f129248b / 2, view.getContext());
        }
        if (view != getChildAt(getChildCount())) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = C17881ka.m117156a(this.f129248b / 2, view.getContext());
        }
        int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(width, getWidthMode(), 0, this.f129250d, canScrollHorizontally());
        int heightMode = getHeightMode();
        int i5 = this.f129247a;
        view.measure(childMeasureSpec, RecyclerView.LayoutManager.getChildMeasureSpec(height, heightMode, i5, height - (i5 * 2), canScrollVertically()));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        a aVar = this.f129249c;
        if (aVar != null) {
            aVar.mo117996a();
        }
    }
}
