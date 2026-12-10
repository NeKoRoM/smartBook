package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.TintTypedArray;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public final class ExpandedMenuView extends ListView implements MenuBuilder.ItemInvoker, MenuView, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: d */
    private static final int[] f2734d = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: b */
    private MenuBuilder f2735b;

    /* JADX INFO: renamed from: c */
    private int f2736c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(context, attributeSet, f2734d, i3, 0);
        if (tintTypedArrayM1830v.m1849s(0)) {
            setBackgroundDrawable(tintTypedArrayM1830v.m1837g(0));
        }
        if (tintTypedArrayM1830v.m1849s(1)) {
            setDivider(tintTypedArrayM1830v.m1837g(1));
        }
        tintTypedArrayM1830v.m1850w();
    }

    @Override // androidx.appcompat.view.menu.MenuView
    /* JADX INFO: renamed from: d */
    public void mo1066d(MenuBuilder menuBuilder) {
        this.f2735b = menuBuilder;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.ItemInvoker
    /* JADX INFO: renamed from: e */
    public boolean mo1067e(MenuItemImpl menuItemImpl) {
        return this.f2735b.m1106N(menuItemImpl, 0);
    }

    public int getWindowAnimations() {
        return this.f2736c;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
        mo1067e((MenuItemImpl) getAdapter().getItem(i3));
    }
}
