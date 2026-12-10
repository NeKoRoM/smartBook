package androidx.recyclerview.widget;

import android.R;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class DividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: d */
    private static final int[] f46577d = {R.attr.listDivider};

    /* JADX INFO: renamed from: a */
    private Drawable f46578a;

    /* JADX INFO: renamed from: b */
    private int f46579b;

    /* JADX INFO: renamed from: c */
    private final Rect f46580c;

    /* JADX INFO: renamed from: a */
    private void m39763a(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f46580c);
            int iRound = this.f46580c.right + Math.round(childAt.getTranslationX());
            this.f46578a.setBounds(iRound - this.f46578a.getIntrinsicWidth(), paddingTop, iRound, height);
            this.f46578a.draw(canvas);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    private void m39764b(Canvas canvas, RecyclerView recyclerView) {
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
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f46580c);
            int iRound = this.f46580c.bottom + Math.round(childAt.getTranslationY());
            this.f46578a.setBounds(paddingLeft, iRound - this.f46578a.getIntrinsicHeight(), width, iRound);
            this.f46578a.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Drawable drawable = this.f46578a;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f46579b == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getLayoutManager() == null || this.f46578a == null) {
            return;
        }
        if (this.f46579b == 1) {
            m39764b(canvas, recyclerView);
        } else {
            m39763a(canvas, recyclerView);
        }
    }
}
