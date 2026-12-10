package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes13.dex */
public abstract class SimpleItemAnimator extends RecyclerView.ItemAnimator {

    /* JADX INFO: renamed from: g */
    boolean f46862g = true;

    /* JADX INFO: renamed from: A */
    public abstract boolean mo39695A(RecyclerView.ViewHolder viewHolder);

    /* JADX INFO: renamed from: B */
    public final void m40134B(RecyclerView.ViewHolder viewHolder) {
        m40142J(viewHolder);
        m40011h(viewHolder);
    }

    /* JADX INFO: renamed from: C */
    public final void m40135C(RecyclerView.ViewHolder viewHolder) {
        m40143K(viewHolder);
    }

    /* JADX INFO: renamed from: D */
    public final void m40136D(RecyclerView.ViewHolder viewHolder, boolean z2) {
        m40144L(viewHolder, z2);
        m40011h(viewHolder);
    }

    /* JADX INFO: renamed from: E */
    public final void m40137E(RecyclerView.ViewHolder viewHolder, boolean z2) {
        m40145M(viewHolder, z2);
    }

    /* JADX INFO: renamed from: F */
    public final void m40138F(RecyclerView.ViewHolder viewHolder) {
        m40146N(viewHolder);
        m40011h(viewHolder);
    }

    /* JADX INFO: renamed from: G */
    public final void m40139G(RecyclerView.ViewHolder viewHolder) {
        m40147O(viewHolder);
    }

    /* JADX INFO: renamed from: H */
    public final void m40140H(RecyclerView.ViewHolder viewHolder) {
        m40148P(viewHolder);
        m40011h(viewHolder);
    }

    /* JADX INFO: renamed from: I */
    public final void m40141I(RecyclerView.ViewHolder viewHolder) {
        m40149Q(viewHolder);
    }

    /* JADX INFO: renamed from: J */
    public void m40142J(RecyclerView.ViewHolder viewHolder) {
    }

    /* JADX INFO: renamed from: K */
    public void m40143K(RecyclerView.ViewHolder viewHolder) {
    }

    /* JADX INFO: renamed from: L */
    public void m40144L(RecyclerView.ViewHolder viewHolder, boolean z2) {
    }

    /* JADX INFO: renamed from: M */
    public void m40145M(RecyclerView.ViewHolder viewHolder, boolean z2) {
    }

    /* JADX INFO: renamed from: N */
    public void m40146N(RecyclerView.ViewHolder viewHolder) {
    }

    /* JADX INFO: renamed from: O */
    public void m40147O(RecyclerView.ViewHolder viewHolder) {
    }

    /* JADX INFO: renamed from: P */
    public void m40148P(RecyclerView.ViewHolder viewHolder) {
    }

    /* JADX INFO: renamed from: Q */
    public void m40149Q(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: a */
    public boolean mo40006a(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i3;
        int i4;
        return (itemHolderInfo == null || ((i3 = itemHolderInfo.f46794a) == (i4 = itemHolderInfo2.f46794a) && itemHolderInfo.f46795b == itemHolderInfo2.f46795b)) ? mo39706x(viewHolder) : mo39708z(viewHolder, i3, itemHolderInfo.f46795b, i4, itemHolderInfo2.f46795b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: b */
    public boolean mo40007b(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i3;
        int i4;
        int i5 = itemHolderInfo.f46794a;
        int i6 = itemHolderInfo.f46795b;
        if (viewHolder2.shouldIgnore()) {
            int i7 = itemHolderInfo.f46794a;
            i4 = itemHolderInfo.f46795b;
            i3 = i7;
        } else {
            i3 = itemHolderInfo2.f46794a;
            i4 = itemHolderInfo2.f46795b;
        }
        return mo39707y(viewHolder, viewHolder2, i5, i6, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: c */
    public boolean mo40008c(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i3 = itemHolderInfo.f46794a;
        int i4 = itemHolderInfo.f46795b;
        View view = viewHolder.itemView;
        int left = itemHolderInfo2 == null ? view.getLeft() : itemHolderInfo2.f46794a;
        int top = itemHolderInfo2 == null ? view.getTop() : itemHolderInfo2.f46795b;
        if (viewHolder.isRemoved() || (i3 == left && i4 == top)) {
            return mo39695A(viewHolder);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo39708z(viewHolder, i3, i4, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: d */
    public boolean mo40009d(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int i3 = itemHolderInfo.f46794a;
        int i4 = itemHolderInfo2.f46794a;
        if (i3 != i4 || itemHolderInfo.f46795b != itemHolderInfo2.f46795b) {
            return mo39708z(viewHolder, i3, itemHolderInfo.f46795b, i4, itemHolderInfo2.f46795b);
        }
        m40138F(viewHolder);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* JADX INFO: renamed from: f */
    public boolean mo40010f(RecyclerView.ViewHolder viewHolder) {
        return !this.f46862g || viewHolder.isInvalid();
    }

    /* JADX INFO: renamed from: x */
    public abstract boolean mo39706x(RecyclerView.ViewHolder viewHolder);

    /* JADX INFO: renamed from: y */
    public abstract boolean mo39707y(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i3, int i4, int i5, int i6);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo39708z(RecyclerView.ViewHolder viewHolder, int i3, int i4, int i5, int i6);
}
