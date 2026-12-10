package com.thoughtbot.expandablerecyclerview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.thoughtbot.expandablerecyclerview.listeners.ExpandCollapseListener;
import com.thoughtbot.expandablerecyclerview.listeners.GroupExpandCollapseListener;
import com.thoughtbot.expandablerecyclerview.listeners.OnGroupClickListener;
import com.thoughtbot.expandablerecyclerview.models.ExpandableGroup;
import com.thoughtbot.expandablerecyclerview.models.ExpandableList;
import com.thoughtbot.expandablerecyclerview.models.ExpandableListPosition;
import com.thoughtbot.expandablerecyclerview.viewholders.ChildViewHolder;
import com.thoughtbot.expandablerecyclerview.viewholders.GroupViewHolder;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public abstract class ExpandableRecyclerViewAdapter<GVH extends GroupViewHolder, CVH extends ChildViewHolder> extends RecyclerView.Adapter implements ExpandCollapseListener, OnGroupClickListener {

    /* JADX INFO: renamed from: j */
    protected ExpandableList f131172j;

    /* JADX INFO: renamed from: k */
    private ExpandCollapseController f131173k;

    /* JADX INFO: renamed from: l */
    private OnGroupClickListener f131174l;

    /* JADX INFO: renamed from: m */
    private GroupExpandCollapseListener f131175m;

    public ExpandableRecyclerViewAdapter(List list) {
        ExpandableList expandableList = new ExpandableList(list);
        this.f131172j = expandableList;
        this.f131173k = new ExpandCollapseController(expandableList, this);
    }

    @Override // com.thoughtbot.expandablerecyclerview.listeners.ExpandCollapseListener
    /* JADX INFO: renamed from: a */
    public void mo119689a(int i3, int i4) {
        int i5 = i3 - 1;
        notifyItemChanged(i5);
        if (i4 > 0) {
            notifyItemRangeRemoved(i3, i4);
            if (this.f131175m != null) {
                this.f131175m.m119699a((ExpandableGroup) m119692h().get(this.f131172j.m119709d(i5).f131181a));
            }
        }
    }

    @Override // com.thoughtbot.expandablerecyclerview.listeners.OnGroupClickListener
    /* JADX INFO: renamed from: b */
    public boolean mo119690b(int i3) {
        OnGroupClickListener onGroupClickListener = this.f131174l;
        if (onGroupClickListener != null) {
            onGroupClickListener.mo119690b(i3);
        }
        return this.f131173k.m119687d(i3);
    }

    @Override // com.thoughtbot.expandablerecyclerview.listeners.ExpandCollapseListener
    /* JADX INFO: renamed from: g */
    public void mo119691g(int i3, int i4) {
        notifyItemChanged(i3 - 1);
        if (i4 > 0) {
            notifyItemRangeInserted(i3, i4);
            if (this.f131175m != null) {
                this.f131175m.m119700b((ExpandableGroup) m119692h().get(this.f131172j.m119709d(i3).f131181a));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f131172j.m119710e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i3) {
        return this.f131172j.m119709d(i3).f131184d;
    }

    /* JADX INFO: renamed from: h */
    public List m119692h() {
        return this.f131172j.f131178a;
    }

    /* JADX INFO: renamed from: i */
    public boolean m119693i(ExpandableGroup expandableGroup) {
        return this.f131173k.m119686c(expandableGroup);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo107417j(ChildViewHolder childViewHolder, int i3, ExpandableGroup expandableGroup, int i4);

    /* JADX INFO: renamed from: k */
    public abstract void mo107418k(GroupViewHolder groupViewHolder, int i3, ExpandableGroup expandableGroup);

    /* JADX INFO: renamed from: l */
    public abstract ChildViewHolder mo107419l(ViewGroup viewGroup, int i3);

    /* JADX INFO: renamed from: m */
    public abstract GroupViewHolder mo107420m(ViewGroup viewGroup, int i3);

    /* JADX INFO: renamed from: n */
    public boolean m119694n(ExpandableGroup expandableGroup) {
        return this.f131173k.m119688e(expandableGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
        ExpandableListPosition expandableListPositionM119709d = this.f131172j.m119709d(i3);
        ExpandableGroup expandableGroupM119706a = this.f131172j.m119706a(expandableListPositionM119709d);
        int i4 = expandableListPositionM119709d.f131184d;
        if (i4 == 1) {
            mo107417j((ChildViewHolder) viewHolder, i3, expandableGroupM119706a, expandableListPositionM119709d.f131182b);
            return;
        }
        if (i4 != 2) {
            return;
        }
        GroupViewHolder groupViewHolder = (GroupViewHolder) viewHolder;
        mo107418k(groupViewHolder, i3, expandableGroupM119706a);
        if (m119693i(expandableGroupM119706a)) {
            groupViewHolder.m119715g();
        } else {
            groupViewHolder.m119714f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
        if (i3 == 1) {
            return mo107419l(viewGroup, i3);
        }
        if (i3 != 2) {
            throw new IllegalArgumentException("viewType is not valid");
        }
        GroupViewHolder groupViewHolderMo107420m = mo107420m(viewGroup, i3);
        groupViewHolderMo107420m.m119716h(this);
        return groupViewHolderMo107420m;
    }
}
