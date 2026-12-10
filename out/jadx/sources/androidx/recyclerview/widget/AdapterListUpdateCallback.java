package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes11.dex */
public final class AdapterListUpdateCallback implements ListUpdateCallback {

    /* JADX INFO: renamed from: b */
    private final RecyclerView.Adapter f46418b;

    public AdapterListUpdateCallback(RecyclerView.Adapter adapter) {
        this.f46418b = adapter;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: a */
    public void mo39580a(int i3, int i4, Object obj) {
        this.f46418b.notifyItemRangeChanged(i3, i4, obj);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: b */
    public void mo39581b(int i3, int i4) {
        this.f46418b.notifyItemRangeInserted(i3, i4);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: c */
    public void mo39582c(int i3, int i4) {
        this.f46418b.notifyItemRangeRemoved(i3, i4);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: d */
    public void mo39583d(int i3, int i4) {
        this.f46418b.notifyItemMoved(i3, i4);
    }
}
