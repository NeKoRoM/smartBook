package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public abstract class BaseMenuPresenter implements MenuPresenter {

    /* JADX INFO: renamed from: b */
    protected Context f2684b;

    /* JADX INFO: renamed from: c */
    protected Context f2685c;

    /* JADX INFO: renamed from: d */
    protected MenuBuilder f2686d;

    /* JADX INFO: renamed from: f */
    protected LayoutInflater f2687f;

    /* JADX INFO: renamed from: g */
    protected LayoutInflater f2688g;

    /* JADX INFO: renamed from: h */
    private MenuPresenter.Callback f2689h;

    /* JADX INFO: renamed from: i */
    private int f2690i;

    /* JADX INFO: renamed from: j */
    private int f2691j;

    /* JADX INFO: renamed from: k */
    protected MenuView f2692k;

    /* JADX INFO: renamed from: l */
    private int f2693l;

    public BaseMenuPresenter(Context context, int i3, int i4) {
        this.f2684b = context;
        this.f2687f = LayoutInflater.from(context);
        this.f2690i = i3;
        this.f2691j = i4;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: b */
    public void mo1021b(MenuBuilder menuBuilder, boolean z2) {
        MenuPresenter.Callback callback = this.f2689h;
        if (callback != null) {
            callback.mo727b(menuBuilder, z2);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: c */
    public boolean mo1022c(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: e */
    public void mo1023e(boolean z2) {
        ViewGroup viewGroup = (ViewGroup) this.f2692k;
        if (viewGroup == null) {
            return;
        }
        MenuBuilder menuBuilder = this.f2686d;
        int i3 = 0;
        if (menuBuilder != null) {
            menuBuilder.m1137t();
            ArrayList arrayListM1099G = this.f2686d.m1099G();
            int size = arrayListM1099G.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                MenuItemImpl menuItemImpl = (MenuItemImpl) arrayListM1099G.get(i5);
                if (mo1037t(i4, menuItemImpl)) {
                    View childAt = viewGroup.getChildAt(i4);
                    MenuItemImpl itemData = childAt instanceof MenuView.ItemView ? ((MenuView.ItemView) childAt).getItemData() : null;
                    View viewMo1034q = mo1034q(menuItemImpl, childAt, viewGroup);
                    if (menuItemImpl != itemData) {
                        viewMo1034q.setPressed(false);
                        viewMo1034q.jumpDrawablesToCurrentState();
                    }
                    if (viewMo1034q != childAt) {
                        m1028j(viewMo1034q, i4);
                    }
                    i4++;
                }
            }
            i3 = i4;
        }
        while (i3 < viewGroup.getChildCount()) {
            if (!mo1032o(viewGroup, i3)) {
                i3++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: f */
    public boolean mo1024f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: g */
    public boolean mo1025g(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f2693l;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: h */
    public void mo1026h(Context context, MenuBuilder menuBuilder) {
        this.f2685c = context;
        this.f2688g = LayoutInflater.from(context);
        this.f2686d = menuBuilder;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: i */
    public void mo1027i(MenuPresenter.Callback callback) {
        this.f2689h = callback;
    }

    /* JADX INFO: renamed from: j */
    protected void m1028j(View view, int i3) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f2692k).addView(view, i3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: l */
    public boolean mo1029l(SubMenuBuilder subMenuBuilder) {
        MenuPresenter.Callback callback = this.f2689h;
        MenuBuilder menuBuilder = subMenuBuilder;
        if (callback == null) {
            return false;
        }
        if (subMenuBuilder == null) {
            menuBuilder = this.f2686d;
        }
        return callback.mo728c(menuBuilder);
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo1030m(MenuItemImpl menuItemImpl, MenuView.ItemView itemView);

    /* JADX INFO: renamed from: n */
    public MenuView.ItemView m1031n(ViewGroup viewGroup) {
        return (MenuView.ItemView) this.f2687f.inflate(this.f2691j, viewGroup, false);
    }

    /* JADX INFO: renamed from: o */
    protected boolean mo1032o(ViewGroup viewGroup, int i3) {
        viewGroup.removeViewAt(i3);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public MenuPresenter.Callback m1033p() {
        return this.f2689h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public View mo1034q(MenuItemImpl menuItemImpl, View view, ViewGroup viewGroup) {
        MenuView.ItemView itemViewM1031n = view instanceof MenuView.ItemView ? (MenuView.ItemView) view : m1031n(viewGroup);
        mo1030m(menuItemImpl, itemViewM1031n);
        return (View) itemViewM1031n;
    }

    /* JADX INFO: renamed from: r */
    public MenuView mo1035r(ViewGroup viewGroup) {
        if (this.f2692k == null) {
            MenuView menuView = (MenuView) this.f2687f.inflate(this.f2690i, viewGroup, false);
            this.f2692k = menuView;
            menuView.mo1066d(this.f2686d);
            mo1023e(true);
        }
        return this.f2692k;
    }

    /* JADX INFO: renamed from: s */
    public void m1036s(int i3) {
        this.f2693l = i3;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo1037t(int i3, MenuItemImpl menuItemImpl) {
        return true;
    }
}
