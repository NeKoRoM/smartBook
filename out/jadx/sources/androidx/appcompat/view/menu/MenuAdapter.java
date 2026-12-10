package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class MenuAdapter extends BaseAdapter {

    /* JADX INFO: renamed from: b */
    MenuBuilder f2766b;

    /* JADX INFO: renamed from: c */
    private int f2767c = -1;

    /* JADX INFO: renamed from: d */
    private boolean f2768d;

    /* JADX INFO: renamed from: f */
    private final boolean f2769f;

    /* JADX INFO: renamed from: g */
    private final LayoutInflater f2770g;

    /* JADX INFO: renamed from: h */
    private final int f2771h;

    public MenuAdapter(MenuBuilder menuBuilder, LayoutInflater layoutInflater, boolean z2, int i3) {
        this.f2769f = z2;
        this.f2770g = layoutInflater;
        this.f2766b = menuBuilder;
        this.f2771h = i3;
        m1080a();
    }

    /* JADX INFO: renamed from: a */
    void m1080a() {
        MenuItemImpl menuItemImplM1141x = this.f2766b.m1141x();
        if (menuItemImplM1141x != null) {
            ArrayList arrayListM1095B = this.f2766b.m1095B();
            int size = arrayListM1095B.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((MenuItemImpl) arrayListM1095B.get(i3)) == menuItemImplM1141x) {
                    this.f2767c = i3;
                    return;
                }
            }
        }
        this.f2767c = -1;
    }

    /* JADX INFO: renamed from: b */
    public MenuBuilder m1081b() {
        return this.f2766b;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public MenuItemImpl getItem(int i3) {
        ArrayList arrayListM1095B = this.f2769f ? this.f2766b.m1095B() : this.f2766b.m1099G();
        int i4 = this.f2767c;
        if (i4 >= 0 && i3 >= i4) {
            i3++;
        }
        return (MenuItemImpl) arrayListM1095B.get(i3);
    }

    /* JADX INFO: renamed from: d */
    public void m1083d(boolean z2) {
        this.f2768d = z2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListM1095B = this.f2769f ? this.f2766b.m1095B() : this.f2766b.m1099G();
        return this.f2767c < 0 ? arrayListM1095B.size() : arrayListM1095B.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f2770g.inflate(this.f2771h, viewGroup, false);
        }
        int groupId = getItem(i3).getGroupId();
        int i4 = i3 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f2766b.mo1100H() && groupId != (i4 >= 0 ? getItem(i4).getGroupId() : groupId));
        MenuView.ItemView itemView = (MenuView.ItemView) view;
        if (this.f2768d) {
            listMenuItemView.setForceShowIcon(true);
        }
        itemView.mo1016k(getItem(i3), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m1080a();
        super.notifyDataSetChanged();
    }
}
