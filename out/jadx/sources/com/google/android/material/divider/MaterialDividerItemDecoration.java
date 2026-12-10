package com.google.android.material.divider;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: loaded from: classes6.dex */
public class MaterialDividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: h */
    private static final int f83343h = R.style.f81577P;

    /* JADX INFO: renamed from: a */
    private Drawable f83344a;

    /* JADX INFO: renamed from: b */
    private int f83345b;

    /* JADX INFO: renamed from: c */
    private int f83346c;

    /* JADX INFO: renamed from: d */
    private int f83347d;

    /* JADX INFO: renamed from: e */
    private int f83348e;

    /* JADX INFO: renamed from: f */
    private boolean f83349f;

    /* JADX INFO: renamed from: g */
    private final Rect f83350g;

    /* JADX INFO: renamed from: a */
    private void m76542a(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        int i3;
        int i4;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int i5 = paddingTop + this.f83347d;
        int i6 = height - this.f83348e;
        boolean zM77050o = ViewUtils.m77050o(recyclerView);
        int childCount = recyclerView.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = recyclerView.getChildAt(i7);
            if (m76544d(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f83350g);
                int iRound = Math.round(childAt.getTranslationX());
                if (zM77050o) {
                    i4 = this.f83350g.left + iRound;
                    i3 = this.f83345b + i4;
                } else {
                    i3 = iRound + this.f83350g.right;
                    i4 = i3 - this.f83345b;
                }
                this.f83344a.setBounds(i4, i5, i3, i6);
                this.f83344a.setAlpha(Math.round(childAt.getAlpha() * 255.0f));
                this.f83344a.draw(canvas);
            }
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    private void m76543b(Canvas canvas, RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        boolean zM77050o = ViewUtils.m77050o(recyclerView);
        int i3 = paddingLeft + (zM77050o ? this.f83348e : this.f83347d);
        int i4 = width - (zM77050o ? this.f83347d : this.f83348e);
        int childCount = recyclerView.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = recyclerView.getChildAt(i5);
            if (m76544d(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f83350g);
                int iRound = this.f83350g.bottom + Math.round(childAt.getTranslationY());
                this.f83344a.setBounds(i3, iRound - this.f83345b, i4, iRound);
                this.f83344a.setAlpha(Math.round(childAt.getAlpha() * 255.0f));
                this.f83344a.draw(canvas);
            }
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: d */
    private boolean m76544d(RecyclerView recyclerView, View view) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        boolean z2 = adapter != null && childAdapterPosition == adapter.getItemCount() - 1;
        if (childAdapterPosition != -1) {
            return (!z2 || this.f83349f) && m76545c(childAdapterPosition, adapter);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    protected boolean m76545c(int i3, RecyclerView.Adapter adapter) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.set(0, 0, 0, 0);
        if (m76544d(recyclerView, view)) {
            if (this.f83346c == 1) {
                rect.bottom = this.f83345b;
            } else if (ViewUtils.m77050o(recyclerView)) {
                rect.left = this.f83345b;
            } else {
                rect.right = this.f83345b;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        if (this.f83346c == 1) {
            m76543b(canvas, recyclerView);
        } else {
            m76542a(canvas, recyclerView);
        }
    }
}
