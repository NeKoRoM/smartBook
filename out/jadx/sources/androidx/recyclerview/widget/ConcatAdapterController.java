package androidx.recyclerview.widget;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ConcatAdapterController implements NestedAdapterWrapper.Callback {

    /* JADX INFO: renamed from: a */
    private final ConcatAdapter f46486a;

    /* JADX INFO: renamed from: b */
    private final ViewTypeStorage f46487b;

    /* JADX INFO: renamed from: c */
    private List f46488c;

    /* JADX INFO: renamed from: d */
    private final IdentityHashMap f46489d;

    /* JADX INFO: renamed from: e */
    private List f46490e;

    /* JADX INFO: renamed from: f */
    private WrapperAndLocalPosition f46491f;

    /* JADX INFO: loaded from: classes3.dex */
    static class WrapperAndLocalPosition {

        /* JADX INFO: renamed from: a */
        NestedAdapterWrapper f46492a;

        /* JADX INFO: renamed from: b */
        int f46493b;

        /* JADX INFO: renamed from: c */
        boolean f46494c;

        WrapperAndLocalPosition() {
        }
    }

    /* JADX INFO: renamed from: g */
    private void m39665g() {
        RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicyM39666h = m39666h();
        if (stateRestorationPolicyM39666h != this.f46486a.getStateRestorationPolicy()) {
            this.f46486a.m39664h(stateRestorationPolicyM39666h);
        }
    }

    /* JADX INFO: renamed from: h */
    private RecyclerView.Adapter.StateRestorationPolicy m39666h() {
        for (NestedAdapterWrapper nestedAdapterWrapper : this.f46490e) {
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy = nestedAdapterWrapper.f46767c.getStateRestorationPolicy();
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy2 = RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            if (stateRestorationPolicy == stateRestorationPolicy2) {
                return stateRestorationPolicy2;
            }
            if (stateRestorationPolicy == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY && nestedAdapterWrapper.m39956a() == 0) {
                return stateRestorationPolicy2;
            }
        }
        return RecyclerView.Adapter.StateRestorationPolicy.ALLOW;
    }

    /* JADX INFO: renamed from: i */
    private int m39667i(NestedAdapterWrapper nestedAdapterWrapper) {
        NestedAdapterWrapper nestedAdapterWrapper2;
        Iterator it = this.f46490e.iterator();
        int iM39956a = 0;
        while (it.hasNext() && (nestedAdapterWrapper2 = (NestedAdapterWrapper) it.next()) != nestedAdapterWrapper) {
            iM39956a += nestedAdapterWrapper2.m39956a();
        }
        return iM39956a;
    }

    /* JADX INFO: renamed from: j */
    private WrapperAndLocalPosition m39668j(int i3) {
        WrapperAndLocalPosition wrapperAndLocalPosition = this.f46491f;
        if (wrapperAndLocalPosition.f46494c) {
            wrapperAndLocalPosition = new WrapperAndLocalPosition();
        } else {
            wrapperAndLocalPosition.f46494c = true;
        }
        int iM39956a = i3;
        for (NestedAdapterWrapper nestedAdapterWrapper : this.f46490e) {
            if (nestedAdapterWrapper.m39956a() > iM39956a) {
                wrapperAndLocalPosition.f46492a = nestedAdapterWrapper;
                wrapperAndLocalPosition.f46493b = iM39956a;
                break;
            }
            iM39956a -= nestedAdapterWrapper.m39956a();
        }
        if (wrapperAndLocalPosition.f46492a != null) {
            return wrapperAndLocalPosition;
        }
        throw new IllegalArgumentException("Cannot find wrapper for " + i3);
    }

    /* JADX INFO: renamed from: o */
    private NestedAdapterWrapper m39669o(RecyclerView.ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.f46489d.get(viewHolder);
        if (nestedAdapterWrapper != null) {
            return nestedAdapterWrapper;
        }
        throw new IllegalStateException("Cannot find wrapper for " + viewHolder + ", seems like it is not bound by this adapter: " + this);
    }

    /* JADX INFO: renamed from: p */
    private boolean m39670p(RecyclerView recyclerView) {
        Iterator it = this.f46488c.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == recyclerView) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    private void m39671y(WrapperAndLocalPosition wrapperAndLocalPosition) {
        wrapperAndLocalPosition.f46494c = false;
        wrapperAndLocalPosition.f46492a = null;
        wrapperAndLocalPosition.f46493b = -1;
        this.f46491f = wrapperAndLocalPosition;
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: a */
    public void mo39672a(NestedAdapterWrapper nestedAdapterWrapper, int i3, int i4, Object obj) {
        this.f46486a.notifyItemRangeChanged(i3 + m39667i(nestedAdapterWrapper), i4, obj);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: b */
    public void mo39673b(NestedAdapterWrapper nestedAdapterWrapper, int i3, int i4) {
        int iM39667i = m39667i(nestedAdapterWrapper);
        this.f46486a.notifyItemMoved(i3 + iM39667i, i4 + iM39667i);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: c */
    public void mo39674c(NestedAdapterWrapper nestedAdapterWrapper) {
        m39665g();
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: d */
    public void mo39675d(NestedAdapterWrapper nestedAdapterWrapper, int i3, int i4) {
        this.f46486a.notifyItemRangeRemoved(i3 + m39667i(nestedAdapterWrapper), i4);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: e */
    public void mo39676e(NestedAdapterWrapper nestedAdapterWrapper, int i3, int i4) {
        this.f46486a.notifyItemRangeInserted(i3 + m39667i(nestedAdapterWrapper), i4);
    }

    @Override // androidx.recyclerview.widget.NestedAdapterWrapper.Callback
    /* JADX INFO: renamed from: f */
    public void mo39677f(NestedAdapterWrapper nestedAdapterWrapper) {
        this.f46486a.notifyDataSetChanged();
        m39665g();
    }

    /* JADX INFO: renamed from: k */
    public long m39678k(int i3) {
        WrapperAndLocalPosition wrapperAndLocalPositionM39668j = m39668j(i3);
        long jM39957b = wrapperAndLocalPositionM39668j.f46492a.m39957b(wrapperAndLocalPositionM39668j.f46493b);
        m39671y(wrapperAndLocalPositionM39668j);
        return jM39957b;
    }

    /* JADX INFO: renamed from: l */
    public int m39679l(int i3) {
        WrapperAndLocalPosition wrapperAndLocalPositionM39668j = m39668j(i3);
        int iM39958c = wrapperAndLocalPositionM39668j.f46492a.m39958c(wrapperAndLocalPositionM39668j.f46493b);
        m39671y(wrapperAndLocalPositionM39668j);
        return iM39958c;
    }

    /* JADX INFO: renamed from: m */
    public int m39680m(RecyclerView.Adapter adapter, RecyclerView.ViewHolder viewHolder, int i3) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.f46489d.get(viewHolder);
        if (nestedAdapterWrapper == null) {
            return -1;
        }
        int iM39667i = i3 - m39667i(nestedAdapterWrapper);
        int itemCount = nestedAdapterWrapper.f46767c.getItemCount();
        if (iM39667i >= 0 && iM39667i < itemCount) {
            return nestedAdapterWrapper.f46767c.findRelativeAdapterPositionIn(adapter, viewHolder, iM39667i);
        }
        throw new IllegalStateException("Detected inconsistent adapter updates. The local position of the view holder maps to " + iM39667i + " which is out of bounds for the adapter with size " + itemCount + ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:" + viewHolder + "adapter:" + adapter);
    }

    /* JADX INFO: renamed from: n */
    public int m39681n() {
        Iterator it = this.f46490e.iterator();
        int iM39956a = 0;
        while (it.hasNext()) {
            iM39956a += ((NestedAdapterWrapper) it.next()).m39956a();
        }
        return iM39956a;
    }

    /* JADX INFO: renamed from: q */
    public void m39682q(RecyclerView recyclerView) {
        if (m39670p(recyclerView)) {
            return;
        }
        this.f46488c.add(new WeakReference(recyclerView));
        Iterator it = this.f46490e.iterator();
        while (it.hasNext()) {
            ((NestedAdapterWrapper) it.next()).f46767c.onAttachedToRecyclerView(recyclerView);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m39683r(RecyclerView.ViewHolder viewHolder, int i3) {
        WrapperAndLocalPosition wrapperAndLocalPositionM39668j = m39668j(i3);
        this.f46489d.put(viewHolder, wrapperAndLocalPositionM39668j.f46492a);
        wrapperAndLocalPositionM39668j.f46492a.m39959d(viewHolder, wrapperAndLocalPositionM39668j.f46493b);
        m39671y(wrapperAndLocalPositionM39668j);
    }

    /* JADX INFO: renamed from: s */
    public RecyclerView.ViewHolder m39684s(ViewGroup viewGroup, int i3) {
        return this.f46487b.mo40298a(i3).m39960e(viewGroup, i3);
    }

    /* JADX INFO: renamed from: t */
    public void m39685t(RecyclerView recyclerView) {
        for (int size = this.f46488c.size() - 1; size >= 0; size--) {
            WeakReference weakReference = (WeakReference) this.f46488c.get(size);
            if (weakReference.get() != null) {
                if (weakReference.get() == recyclerView) {
                    this.f46488c.remove(size);
                    break;
                }
            } else {
                this.f46488c.remove(size);
            }
        }
        Iterator it = this.f46490e.iterator();
        while (it.hasNext()) {
            ((NestedAdapterWrapper) it.next()).f46767c.onDetachedFromRecyclerView(recyclerView);
        }
    }

    /* JADX INFO: renamed from: u */
    public boolean m39686u(RecyclerView.ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.f46489d.get(viewHolder);
        if (nestedAdapterWrapper != null) {
            boolean zOnFailedToRecycleView = nestedAdapterWrapper.f46767c.onFailedToRecycleView(viewHolder);
            this.f46489d.remove(viewHolder);
            return zOnFailedToRecycleView;
        }
        throw new IllegalStateException("Cannot find wrapper for " + viewHolder + ", seems like it is not bound by this adapter: " + this);
    }

    /* JADX INFO: renamed from: v */
    public void m39687v(RecyclerView.ViewHolder viewHolder) {
        m39669o(viewHolder).f46767c.onViewAttachedToWindow(viewHolder);
    }

    /* JADX INFO: renamed from: w */
    public void m39688w(RecyclerView.ViewHolder viewHolder) {
        m39669o(viewHolder).f46767c.onViewDetachedFromWindow(viewHolder);
    }

    /* JADX INFO: renamed from: x */
    public void m39689x(RecyclerView.ViewHolder viewHolder) {
        NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.f46489d.get(viewHolder);
        if (nestedAdapterWrapper != null) {
            nestedAdapterWrapper.f46767c.onViewRecycled(viewHolder);
            this.f46489d.remove(viewHolder);
            return;
        }
        throw new IllegalStateException("Cannot find wrapper for " + viewHolder + ", seems like it is not bound by this adapter: " + this);
    }
}
