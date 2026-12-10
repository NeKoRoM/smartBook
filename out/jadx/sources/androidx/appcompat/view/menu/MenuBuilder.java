package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewConfigurationCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class MenuBuilder implements SupportMenu {

    /* JADX INFO: renamed from: A */
    private static final int[] f2772A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    private final Context f2773a;

    /* JADX INFO: renamed from: b */
    private final Resources f2774b;

    /* JADX INFO: renamed from: c */
    private boolean f2775c;

    /* JADX INFO: renamed from: d */
    private boolean f2776d;

    /* JADX INFO: renamed from: e */
    private Callback f2777e;

    /* JADX INFO: renamed from: m */
    private ContextMenu.ContextMenuInfo f2785m;

    /* JADX INFO: renamed from: n */
    CharSequence f2786n;

    /* JADX INFO: renamed from: o */
    Drawable f2787o;

    /* JADX INFO: renamed from: p */
    View f2788p;

    /* JADX INFO: renamed from: x */
    private MenuItemImpl f2796x;

    /* JADX INFO: renamed from: z */
    private boolean f2798z;

    /* JADX INFO: renamed from: l */
    private int f2784l = 0;

    /* JADX INFO: renamed from: q */
    private boolean f2789q = false;

    /* JADX INFO: renamed from: r */
    private boolean f2790r = false;

    /* JADX INFO: renamed from: s */
    private boolean f2791s = false;

    /* JADX INFO: renamed from: t */
    private boolean f2792t = false;

    /* JADX INFO: renamed from: u */
    private boolean f2793u = false;

    /* JADX INFO: renamed from: v */
    private ArrayList f2794v = new ArrayList();

    /* JADX INFO: renamed from: w */
    private CopyOnWriteArrayList f2795w = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: y */
    private boolean f2797y = false;

    /* JADX INFO: renamed from: f */
    private ArrayList f2778f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private ArrayList f2779g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private boolean f2780h = true;

    /* JADX INFO: renamed from: i */
    private ArrayList f2781i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private ArrayList f2782j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private boolean f2783k = true;

    /* JADX INFO: loaded from: classes4.dex */
    @RestrictTo
    public interface Callback {
        /* JADX INFO: renamed from: a */
        boolean mo699a(MenuBuilder menuBuilder, MenuItem menuItem);

        /* JADX INFO: renamed from: b */
        void mo700b(MenuBuilder menuBuilder);
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RestrictTo
    public interface ItemInvoker {
        /* JADX INFO: renamed from: e */
        boolean mo1067e(MenuItemImpl menuItemImpl);
    }

    public MenuBuilder(Context context) {
        this.f2773a = context;
        this.f2774b = context.getResources();
        m1087f0(true);
    }

    /* JADX INFO: renamed from: D */
    private static int m1084D(int i3) {
        int i4 = ((-65536) & i3) >> 16;
        if (i4 >= 0) {
            int[] iArr = f2772A;
            if (i4 < iArr.length) {
                return (i3 & Settings.DEFAULT_INITIAL_WINDOW_SIZE) | (iArr[i4] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX INFO: renamed from: P */
    private void m1085P(int i3, boolean z2) {
        if (i3 < 0 || i3 >= this.f2778f.size()) {
            return;
        }
        this.f2778f.remove(i3);
        if (z2) {
            mo1105M(true);
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m1086a0(int i3, CharSequence charSequence, int i4, Drawable drawable, View view) {
        Resources resourcesM1097E = m1097E();
        if (view != null) {
            this.f2788p = view;
            this.f2786n = null;
            this.f2787o = null;
        } else {
            if (i3 > 0) {
                this.f2786n = resourcesM1097E.getText(i3);
            } else if (charSequence != null) {
                this.f2786n = charSequence;
            }
            if (i4 > 0) {
                this.f2787o = ContextCompat.getDrawable(m1140w(), i4);
            } else if (drawable != null) {
                this.f2787o = drawable;
            }
            this.f2788p = null;
        }
        mo1105M(false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: f0 */
    private void m1087f0(boolean z2) {
        boolean z3;
        if (z2) {
            z3 = this.f2774b.getConfiguration().keyboard != 1 && ViewConfigurationCompat.m28087l(ViewConfiguration.get(this.f2773a), this.f2773a);
        }
        this.f2776d = z3;
    }

    /* JADX INFO: renamed from: g */
    private MenuItemImpl m1088g(int i3, int i4, int i5, int i6, CharSequence charSequence, int i7) {
        return new MenuItemImpl(this, i3, i4, i5, i6, charSequence, i7);
    }

    /* JADX INFO: renamed from: i */
    private void m1089i(boolean z2) {
        if (this.f2795w.isEmpty()) {
            return;
        }
        m1130h0();
        for (WeakReference weakReference : this.f2795w) {
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f2795w.remove(weakReference);
            } else {
                menuPresenter.mo1023e(z2);
            }
        }
        m1128g0();
    }

    /* JADX INFO: renamed from: j */
    private void m1090j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.f2795w.isEmpty()) {
            return;
        }
        for (WeakReference weakReference : this.f2795w) {
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f2795w.remove(weakReference);
            } else {
                int id = menuPresenter.getId();
                if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    menuPresenter.mo1053k(parcelable);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m1091k(Bundle bundle) {
        Parcelable parcelableMo1051d;
        if (this.f2795w.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : this.f2795w) {
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f2795w.remove(weakReference);
            } else {
                int id = menuPresenter.getId();
                if (id > 0 && (parcelableMo1051d = menuPresenter.mo1051d()) != null) {
                    sparseArray.put(id, parcelableMo1051d);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* JADX INFO: renamed from: l */
    private boolean m1092l(SubMenuBuilder subMenuBuilder, MenuPresenter menuPresenter) {
        if (this.f2795w.isEmpty()) {
            return false;
        }
        boolean zMo1029l = menuPresenter != null ? menuPresenter.mo1029l(subMenuBuilder) : false;
        for (WeakReference weakReference : this.f2795w) {
            MenuPresenter menuPresenter2 = (MenuPresenter) weakReference.get();
            if (menuPresenter2 == null) {
                this.f2795w.remove(weakReference);
            } else if (!zMo1029l) {
                zMo1029l = menuPresenter2.mo1029l(subMenuBuilder);
            }
        }
        return zMo1029l;
    }

    /* JADX INFO: renamed from: p */
    private static int m1093p(ArrayList arrayList, int i3) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((MenuItemImpl) arrayList.get(size)).m1151f() <= i3) {
                return size + 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: A */
    public View m1094A() {
        return this.f2788p;
    }

    /* JADX INFO: renamed from: B */
    public ArrayList m1095B() {
        m1137t();
        return this.f2782j;
    }

    /* JADX INFO: renamed from: C */
    boolean m1096C() {
        return this.f2792t;
    }

    /* JADX INFO: renamed from: E */
    Resources m1097E() {
        return this.f2774b;
    }

    /* JADX INFO: renamed from: F */
    public MenuBuilder mo1098F() {
        return this;
    }

    /* JADX INFO: renamed from: G */
    public ArrayList m1099G() {
        if (!this.f2780h) {
            return this.f2779g;
        }
        this.f2779g.clear();
        int size = this.f2778f.size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f2778f.get(i3);
            if (menuItemImpl.isVisible()) {
                this.f2779g.add(menuItemImpl);
            }
        }
        this.f2780h = false;
        this.f2783k = true;
        return this.f2779g;
    }

    /* JADX INFO: renamed from: H */
    public boolean mo1100H() {
        return this.f2797y;
    }

    /* JADX INFO: renamed from: I */
    boolean mo1101I() {
        return this.f2775c;
    }

    /* JADX INFO: renamed from: J */
    public boolean mo1102J() {
        return this.f2776d;
    }

    /* JADX INFO: renamed from: K */
    void m1103K(MenuItemImpl menuItemImpl) {
        this.f2783k = true;
        mo1105M(true);
    }

    /* JADX INFO: renamed from: L */
    void m1104L(MenuItemImpl menuItemImpl) {
        this.f2780h = true;
        mo1105M(true);
    }

    /* JADX INFO: renamed from: M */
    public void mo1105M(boolean z2) {
        if (this.f2789q) {
            this.f2790r = true;
            if (z2) {
                this.f2791s = true;
                return;
            }
            return;
        }
        if (z2) {
            this.f2780h = true;
            this.f2783k = true;
        }
        m1089i(z2);
    }

    /* JADX INFO: renamed from: N */
    public boolean m1106N(MenuItem menuItem, int i3) {
        return m1107O(menuItem, null, i3);
    }

    /* JADX INFO: renamed from: O */
    public boolean m1107O(MenuItem menuItem, MenuPresenter menuPresenter, int i3) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) menuItem;
        if (menuItemImpl == null || !menuItemImpl.isEnabled()) {
            return false;
        }
        boolean zM1156k = menuItemImpl.m1156k();
        ActionProvider actionProviderMo1006a = menuItemImpl.mo1006a();
        boolean z2 = actionProviderMo1006a != null && actionProviderMo1006a.mo1173a();
        if (menuItemImpl.m1155j()) {
            zM1156k |= menuItemImpl.expandActionView();
            if (zM1156k) {
                m1125e(true);
            }
        } else if (menuItemImpl.hasSubMenu() || z2) {
            if ((i3 & 4) == 0) {
                m1125e(false);
            }
            if (!menuItemImpl.hasSubMenu()) {
                menuItemImpl.m1169x(new SubMenuBuilder(m1140w(), this, menuItemImpl));
            }
            SubMenuBuilder subMenuBuilder = (SubMenuBuilder) menuItemImpl.getSubMenu();
            if (z2) {
                actionProviderMo1006a.mo1176f(subMenuBuilder);
            }
            zM1156k |= m1092l(subMenuBuilder, menuPresenter);
            if (!zM1156k) {
                m1125e(true);
            }
        } else if ((i3 & 1) == 0) {
            m1125e(true);
        }
        return zM1156k;
    }

    /* JADX INFO: renamed from: Q */
    public void m1108Q(MenuPresenter menuPresenter) {
        for (WeakReference weakReference : this.f2795w) {
            MenuPresenter menuPresenter2 = (MenuPresenter) weakReference.get();
            if (menuPresenter2 == null || menuPresenter2 == menuPresenter) {
                this.f2795w.remove(weakReference);
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public void m1109R(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo1139v());
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuBuilder) item.getSubMenu()).m1109R(bundle);
            }
        }
        int i4 = bundle.getInt("android:menu:expandedactionview");
        if (i4 <= 0 || (menuItemFindItem = findItem(i4)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    /* JADX INFO: renamed from: S */
    public void m1110S(Bundle bundle) {
        m1090j(bundle);
    }

    /* JADX INFO: renamed from: T */
    public void m1111T(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuBuilder) item.getSubMenu()).m1111T(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo1139v(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: U */
    public void m1112U(Bundle bundle) {
        m1091k(bundle);
    }

    /* JADX INFO: renamed from: V */
    public void mo1113V(Callback callback) {
        this.f2777e = callback;
    }

    /* JADX INFO: renamed from: W */
    public MenuBuilder m1114W(int i3) {
        this.f2784l = i3;
        return this;
    }

    /* JADX INFO: renamed from: X */
    void m1115X(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f2778f.size();
        m1130h0();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f2778f.get(i3);
            if (menuItemImpl.getGroupId() == groupId && menuItemImpl.m1158m() && menuItemImpl.isCheckable()) {
                menuItemImpl.m1164s(menuItemImpl == menuItem);
            }
        }
        m1128g0();
    }

    /* JADX INFO: renamed from: Y */
    protected MenuBuilder m1116Y(int i3) {
        m1086a0(0, null, i3, null, null);
        return this;
    }

    /* JADX INFO: renamed from: Z */
    protected MenuBuilder m1117Z(Drawable drawable) {
        m1086a0(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: renamed from: a */
    protected MenuItem mo1118a(int i3, int i4, int i5, CharSequence charSequence) {
        int iM1084D = m1084D(i5);
        MenuItemImpl menuItemImplM1088g = m1088g(i3, i4, i5, iM1084D, charSequence, this.f2784l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f2785m;
        if (contextMenuInfo != null) {
            menuItemImplM1088g.m1167v(contextMenuInfo);
        }
        ArrayList arrayList = this.f2778f;
        arrayList.add(m1093p(arrayList, iM1084D), menuItemImplM1088g);
        mo1105M(true);
        return menuItemImplM1088g;
    }

    @Override // android.view.Menu
    public MenuItem add(int i3) {
        return mo1118a(0, 0, 0, this.f2774b.getString(i3));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i4, int i5, int i6) {
        return mo1118a(i3, i4, i5, this.f2774b.getString(i6));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i4, int i5, CharSequence charSequence) {
        return mo1118a(i3, i4, i5, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo1118a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i3, int i4, int i5, ComponentName componentName, Intent[] intentArr, Intent intent, int i6, MenuItem[] menuItemArr) {
        int i7;
        PackageManager packageManager = this.f2773a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i6 & 1) == 0) {
            removeGroup(i3);
        }
        for (int i8 = 0; i8 < size; i8++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i8);
            int i9 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i9 < 0 ? intent : intentArr[i9]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i3, i4, i5, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i7 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i7] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3) {
        return addSubMenu(0, 0, 0, this.f2774b.getString(i3));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, int i6) {
        return addSubMenu(i3, i4, i5, this.f2774b.getString(i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, CharSequence charSequence) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) mo1118a(i3, i4, i5, charSequence);
        SubMenuBuilder subMenuBuilder = new SubMenuBuilder(this.f2773a, this, menuItemImpl);
        menuItemImpl.m1169x(subMenuBuilder);
        return subMenuBuilder;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public void m1119b(MenuPresenter menuPresenter) {
        m1121c(menuPresenter, this.f2773a);
    }

    /* JADX INFO: renamed from: b0 */
    protected MenuBuilder m1120b0(int i3) {
        m1086a0(i3, null, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m1121c(MenuPresenter menuPresenter, Context context) {
        this.f2795w.add(new WeakReference(menuPresenter));
        menuPresenter.mo1026h(context, this);
        this.f2783k = true;
    }

    /* JADX INFO: renamed from: c0 */
    protected MenuBuilder m1122c0(CharSequence charSequence) {
        m1086a0(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        MenuItemImpl menuItemImpl = this.f2796x;
        if (menuItemImpl != null) {
            mo1127f(menuItemImpl);
        }
        this.f2778f.clear();
        mo1105M(true);
    }

    public void clearHeader() {
        this.f2787o = null;
        this.f2786n = null;
        this.f2788p = null;
        mo1105M(false);
    }

    @Override // android.view.Menu
    public void close() {
        m1125e(true);
    }

    /* JADX INFO: renamed from: d */
    public void m1123d() {
        Callback callback = this.f2777e;
        if (callback != null) {
            callback.mo700b(this);
        }
    }

    /* JADX INFO: renamed from: d0 */
    protected MenuBuilder m1124d0(View view) {
        m1086a0(0, null, 0, null, view);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m1125e(boolean z2) {
        if (this.f2793u) {
            return;
        }
        this.f2793u = true;
        for (WeakReference weakReference : this.f2795w) {
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f2795w.remove(weakReference);
            } else {
                menuPresenter.mo1021b(this, z2);
            }
        }
        this.f2793u = false;
    }

    /* JADX INFO: renamed from: e0 */
    public void m1126e0(boolean z2) {
        this.f2798z = z2;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo1127f(MenuItemImpl menuItemImpl) {
        boolean zMo1025g = false;
        if (!this.f2795w.isEmpty() && this.f2796x == menuItemImpl) {
            m1130h0();
            for (WeakReference weakReference : this.f2795w) {
                MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
                if (menuPresenter != null) {
                    zMo1025g = menuPresenter.mo1025g(this, menuItemImpl);
                    if (zMo1025g) {
                        break;
                    }
                } else {
                    this.f2795w.remove(weakReference);
                }
            }
            m1128g0();
            if (zMo1025g) {
                this.f2796x = null;
            }
        }
        return zMo1025g;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i3) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f2778f.get(i4);
            if (menuItemImpl.getItemId() == i3) {
                return menuItemImpl;
            }
            if (menuItemImpl.hasSubMenu() && (menuItemFindItem = menuItemImpl.getSubMenu().findItem(i3)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public void m1128g0() {
        this.f2789q = false;
        if (this.f2790r) {
            this.f2790r = false;
            mo1105M(this.f2791s);
        }
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i3) {
        return (MenuItem) this.f2778f.get(i3);
    }

    /* JADX INFO: renamed from: h */
    boolean mo1129h(MenuBuilder menuBuilder, MenuItem menuItem) {
        Callback callback = this.f2777e;
        return callback != null && callback.mo699a(menuBuilder, menuItem);
    }

    /* JADX INFO: renamed from: h0 */
    public void m1130h0() {
        if (this.f2789q) {
            return;
        }
        this.f2789q = true;
        this.f2790r = false;
        this.f2791s = false;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f2798z) {
            return true;
        }
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((MenuItemImpl) this.f2778f.get(i3)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return m1135r(i3, keyEvent) != null;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo1131m(MenuItemImpl menuItemImpl) {
        boolean zMo1022c = false;
        if (this.f2795w.isEmpty()) {
            return false;
        }
        m1130h0();
        for (WeakReference weakReference : this.f2795w) {
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter != null) {
                zMo1022c = menuPresenter.mo1022c(this, menuItemImpl);
                if (zMo1022c) {
                    break;
                }
            } else {
                this.f2795w.remove(weakReference);
            }
        }
        m1128g0();
        if (zMo1022c) {
            this.f2796x = menuItemImpl;
        }
        return zMo1022c;
    }

    /* JADX INFO: renamed from: n */
    public int m1132n(int i3) {
        return m1133o(i3, 0);
    }

    /* JADX INFO: renamed from: o */
    public int m1133o(int i3, int i4) {
        int size = size();
        if (i4 < 0) {
            i4 = 0;
        }
        while (i4 < size) {
            if (((MenuItemImpl) this.f2778f.get(i4)).getGroupId() == i3) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i3, int i4) {
        return m1106N(findItem(i3), i4);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i3, KeyEvent keyEvent, int i4) {
        MenuItemImpl menuItemImplM1135r = m1135r(i3, keyEvent);
        boolean zM1106N = menuItemImplM1135r != null ? m1106N(menuItemImplM1135r, i4) : false;
        if ((i4 & 2) != 0) {
            m1125e(true);
        }
        return zM1106N;
    }

    /* JADX INFO: renamed from: q */
    public int m1134q(int i3) {
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((MenuItemImpl) this.f2778f.get(i4)).getItemId() == i3) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    MenuItemImpl m1135r(int i3, KeyEvent keyEvent) {
        ArrayList arrayList = this.f2794v;
        arrayList.clear();
        m1136s(arrayList, i3, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (MenuItemImpl) arrayList.get(0);
        }
        boolean zMo1101I = mo1101I();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) arrayList.get(i4);
            char alphabeticShortcut = zMo1101I ? menuItemImpl.getAlphabeticShortcut() : menuItemImpl.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zMo1101I && alphabeticShortcut == '\b' && i3 == 67))) {
                return menuItemImpl;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i3) {
        int iM1132n = m1132n(i3);
        if (iM1132n >= 0) {
            int size = this.f2778f.size() - iM1132n;
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i4 >= size || ((MenuItemImpl) this.f2778f.get(iM1132n)).getGroupId() != i3) {
                    break;
                }
                m1085P(iM1132n, false);
                i4 = i5;
            }
            mo1105M(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i3) {
        m1085P(m1134q(i3), true);
    }

    /* JADX INFO: renamed from: s */
    void m1136s(List list, int i3, KeyEvent keyEvent) {
        boolean zMo1101I = mo1101I();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i3 == 67) {
            int size = this.f2778f.size();
            for (int i4 = 0; i4 < size; i4++) {
                MenuItemImpl menuItemImpl = (MenuItemImpl) this.f2778f.get(i4);
                if (menuItemImpl.hasSubMenu()) {
                    ((MenuBuilder) menuItemImpl.getSubMenu()).m1136s(list, i3, keyEvent);
                }
                char alphabeticShortcut = zMo1101I ? menuItemImpl.getAlphabeticShortcut() : menuItemImpl.getNumericShortcut();
                if ((modifiers & 69647) == ((zMo1101I ? menuItemImpl.getAlphabeticModifiers() : menuItemImpl.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zMo1101I && alphabeticShortcut == '\b' && i3 == 67)) && menuItemImpl.isEnabled()) {
                        list.add(menuItemImpl);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i3, boolean z2, boolean z3) {
        int size = this.f2778f.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f2778f.get(i4);
            if (menuItemImpl.getGroupId() == i3) {
                menuItemImpl.m1165t(z3);
                menuItemImpl.setCheckable(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z2) {
        this.f2797y = z2;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i3, boolean z2) {
        int size = this.f2778f.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f2778f.get(i4);
            if (menuItemImpl.getGroupId() == i3) {
                menuItemImpl.setEnabled(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i3, boolean z2) {
        int size = this.f2778f.size();
        boolean z3 = false;
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f2778f.get(i4);
            if (menuItemImpl.getGroupId() == i3 && menuItemImpl.m1170y(z2)) {
                z3 = true;
            }
        }
        if (z3) {
            mo1105M(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z2) {
        this.f2775c = z2;
        mo1105M(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f2778f.size();
    }

    /* JADX INFO: renamed from: t */
    public void m1137t() {
        ArrayList arrayListM1099G = m1099G();
        if (this.f2783k) {
            boolean zMo1024f = false;
            for (WeakReference weakReference : this.f2795w) {
                MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
                if (menuPresenter == null) {
                    this.f2795w.remove(weakReference);
                } else {
                    zMo1024f |= menuPresenter.mo1024f();
                }
            }
            if (zMo1024f) {
                this.f2781i.clear();
                this.f2782j.clear();
                int size = arrayListM1099G.size();
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemImpl menuItemImpl = (MenuItemImpl) arrayListM1099G.get(i3);
                    if (menuItemImpl.m1157l()) {
                        this.f2781i.add(menuItemImpl);
                    } else {
                        this.f2782j.add(menuItemImpl);
                    }
                }
            } else {
                this.f2781i.clear();
                this.f2782j.clear();
                this.f2782j.addAll(m1099G());
            }
            this.f2783k = false;
        }
    }

    /* JADX INFO: renamed from: u */
    public ArrayList m1138u() {
        m1137t();
        return this.f2781i;
    }

    /* JADX INFO: renamed from: v */
    protected String mo1139v() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: w */
    public Context m1140w() {
        return this.f2773a;
    }

    /* JADX INFO: renamed from: x */
    public MenuItemImpl m1141x() {
        return this.f2796x;
    }

    /* JADX INFO: renamed from: y */
    public Drawable m1142y() {
        return this.f2787o;
    }

    /* JADX INFO: renamed from: z */
    public CharSequence m1143z() {
        return this.f2786n;
    }
}
