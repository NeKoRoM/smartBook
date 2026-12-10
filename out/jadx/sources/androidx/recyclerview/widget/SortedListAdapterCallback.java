package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public abstract class SortedListAdapterCallback<T2> extends SortedList.Callback<T2> {

    /* JADX INFO: renamed from: b */
    final RecyclerView.Adapter f46868b;

    @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: a */
    public void mo39580a(int i3, int i4, Object obj) {
        this.f46868b.notifyItemRangeChanged(i3, i4, obj);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: b */
    public void mo39581b(int i3, int i4) {
        this.f46868b.notifyItemRangeInserted(i3, i4);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: c */
    public void mo39582c(int i3, int i4) {
        this.f46868b.notifyItemRangeRemoved(i3, i4);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: d */
    public void mo39583d(int i3, int i4) {
        this.f46868b.notifyItemMoved(i3, i4);
    }

    @Override // androidx.recyclerview.widget.SortedList.Callback
    /* JADX INFO: renamed from: e */
    public void mo40153e(int i3, int i4) {
        this.f46868b.notifyItemRangeChanged(i3, i4);
    }
}
