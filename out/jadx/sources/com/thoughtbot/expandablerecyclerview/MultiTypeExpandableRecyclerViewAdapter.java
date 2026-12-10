package com.thoughtbot.expandablerecyclerview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.thoughtbot.expandablerecyclerview.models.ExpandableGroup;
import com.thoughtbot.expandablerecyclerview.models.ExpandableListPosition;
import com.thoughtbot.expandablerecyclerview.viewholders.ChildViewHolder;
import com.thoughtbot.expandablerecyclerview.viewholders.GroupViewHolder;

/* JADX INFO: loaded from: classes14.dex */
public abstract class MultiTypeExpandableRecyclerViewAdapter<GVH extends GroupViewHolder, CVH extends ChildViewHolder> extends ExpandableRecyclerViewAdapter<GVH, CVH> {
    @Override // com.thoughtbot.expandablerecyclerview.ExpandableRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i3) {
        ExpandableListPosition expandableListPositionM119709d = this.f131172j.m119709d(i3);
        ExpandableGroup expandableGroupM119706a = this.f131172j.m119706a(expandableListPositionM119709d);
        int i4 = expandableListPositionM119709d.f131184d;
        if (i4 != 1) {
            return i4 != 2 ? i4 : m119696p(i3, expandableGroupM119706a);
        }
        return m119695o(i3, expandableGroupM119706a, expandableListPositionM119709d.f131182b);
    }

    /* JADX INFO: renamed from: o */
    public int m119695o(int i3, ExpandableGroup expandableGroup, int i4) {
        return super.getItemViewType(i3);
    }

    @Override // com.thoughtbot.expandablerecyclerview.ExpandableRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
        ExpandableListPosition expandableListPositionM119709d = this.f131172j.m119709d(i3);
        ExpandableGroup expandableGroupM119706a = this.f131172j.m119706a(expandableListPositionM119709d);
        if (!m119698r(getItemViewType(i3))) {
            if (m119697q(getItemViewType(i3))) {
                mo107417j((ChildViewHolder) viewHolder, i3, expandableGroupM119706a, expandableListPositionM119709d.f131182b);
            }
        } else {
            GroupViewHolder groupViewHolder = (GroupViewHolder) viewHolder;
            mo107418k(groupViewHolder, i3, expandableGroupM119706a);
            if (m119693i(expandableGroupM119706a)) {
                groupViewHolder.m119715g();
            } else {
                groupViewHolder.m119714f();
            }
        }
    }

    @Override // com.thoughtbot.expandablerecyclerview.ExpandableRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
        if (m119698r(i3)) {
            GroupViewHolder groupViewHolderMo107420m = mo107420m(viewGroup, i3);
            groupViewHolderMo107420m.m119716h(this);
            return groupViewHolderMo107420m;
        }
        if (m119697q(i3)) {
            return mo107419l(viewGroup, i3);
        }
        throw new IllegalArgumentException("viewType is not valid");
    }

    /* JADX INFO: renamed from: p */
    public int m119696p(int i3, ExpandableGroup expandableGroup) {
        return super.getItemViewType(i3);
    }

    /* JADX INFO: renamed from: q */
    public boolean m119697q(int i3) {
        return i3 == 1;
    }

    /* JADX INFO: renamed from: r */
    public boolean m119698r(int i3) {
        return i3 == 2;
    }
}
