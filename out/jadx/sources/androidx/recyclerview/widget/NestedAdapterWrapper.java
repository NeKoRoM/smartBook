package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
class NestedAdapterWrapper {

    /* JADX INFO: renamed from: a */
    private final ViewTypeStorage.ViewTypeLookup f46765a;

    /* JADX INFO: renamed from: b */
    private final StableIdStorage.StableIdLookup f46766b;

    /* JADX INFO: renamed from: c */
    public final RecyclerView.Adapter f46767c;

    /* JADX INFO: renamed from: d */
    final Callback f46768d;

    /* JADX INFO: renamed from: e */
    int f46769e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.NestedAdapterWrapper$1 */
    /* JADX INFO: loaded from: classes3.dex */
    class C33191 extends RecyclerView.AdapterDataObserver {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ NestedAdapterWrapper f46770b;

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            NestedAdapterWrapper nestedAdapterWrapper = this.f46770b;
            nestedAdapterWrapper.f46769e = nestedAdapterWrapper.f46767c.getItemCount();
            NestedAdapterWrapper nestedAdapterWrapper2 = this.f46770b;
            nestedAdapterWrapper2.f46768d.mo39677f(nestedAdapterWrapper2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i3, int i4) {
            NestedAdapterWrapper nestedAdapterWrapper = this.f46770b;
            nestedAdapterWrapper.f46768d.mo39672a(nestedAdapterWrapper, i3, i4, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i3, int i4, Object obj) {
            NestedAdapterWrapper nestedAdapterWrapper = this.f46770b;
            nestedAdapterWrapper.f46768d.mo39672a(nestedAdapterWrapper, i3, i4, obj);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i3, int i4) {
            NestedAdapterWrapper nestedAdapterWrapper = this.f46770b;
            nestedAdapterWrapper.f46769e += i4;
            nestedAdapterWrapper.f46768d.mo39676e(nestedAdapterWrapper, i3, i4);
            NestedAdapterWrapper nestedAdapterWrapper2 = this.f46770b;
            if (nestedAdapterWrapper2.f46769e <= 0 || nestedAdapterWrapper2.f46767c.getStateRestorationPolicy() != RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                return;
            }
            NestedAdapterWrapper nestedAdapterWrapper3 = this.f46770b;
            nestedAdapterWrapper3.f46768d.mo39674c(nestedAdapterWrapper3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i3, int i4, int i5) {
            Preconditions.m27664b(i5 == 1, "moving more than 1 item is not supported in RecyclerView");
            NestedAdapterWrapper nestedAdapterWrapper = this.f46770b;
            nestedAdapterWrapper.f46768d.mo39673b(nestedAdapterWrapper, i3, i4);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i3, int i4) {
            NestedAdapterWrapper nestedAdapterWrapper = this.f46770b;
            nestedAdapterWrapper.f46769e -= i4;
            nestedAdapterWrapper.f46768d.mo39675d(nestedAdapterWrapper, i3, i4);
            NestedAdapterWrapper nestedAdapterWrapper2 = this.f46770b;
            if (nestedAdapterWrapper2.f46769e >= 1 || nestedAdapterWrapper2.f46767c.getStateRestorationPolicy() != RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                return;
            }
            NestedAdapterWrapper nestedAdapterWrapper3 = this.f46770b;
            nestedAdapterWrapper3.f46768d.mo39674c(nestedAdapterWrapper3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onStateRestorationPolicyChanged() {
            NestedAdapterWrapper nestedAdapterWrapper = this.f46770b;
            nestedAdapterWrapper.f46768d.mo39674c(nestedAdapterWrapper);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    interface Callback {
        /* JADX INFO: renamed from: a */
        void mo39672a(NestedAdapterWrapper nestedAdapterWrapper, int i3, int i4, Object obj);

        /* JADX INFO: renamed from: b */
        void mo39673b(NestedAdapterWrapper nestedAdapterWrapper, int i3, int i4);

        /* JADX INFO: renamed from: c */
        void mo39674c(NestedAdapterWrapper nestedAdapterWrapper);

        /* JADX INFO: renamed from: d */
        void mo39675d(NestedAdapterWrapper nestedAdapterWrapper, int i3, int i4);

        /* JADX INFO: renamed from: e */
        void mo39676e(NestedAdapterWrapper nestedAdapterWrapper, int i3, int i4);

        /* JADX INFO: renamed from: f */
        void mo39677f(NestedAdapterWrapper nestedAdapterWrapper);
    }

    /* JADX INFO: renamed from: a */
    int m39956a() {
        return this.f46769e;
    }

    /* JADX INFO: renamed from: b */
    public long m39957b(int i3) {
        return this.f46766b.mo40155a(this.f46767c.getItemId(i3));
    }

    /* JADX INFO: renamed from: c */
    int m39958c(int i3) {
        return this.f46765a.mo40300a(this.f46767c.getItemViewType(i3));
    }

    /* JADX INFO: renamed from: d */
    void m39959d(RecyclerView.ViewHolder viewHolder, int i3) {
        this.f46767c.bindViewHolder(viewHolder, i3);
    }

    /* JADX INFO: renamed from: e */
    RecyclerView.ViewHolder m39960e(ViewGroup viewGroup, int i3) {
        return this.f46767c.onCreateViewHolder(viewGroup, this.f46765a.mo40301b(i3));
    }
}
