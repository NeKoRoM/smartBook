package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public final class MenuItemImpl implements SupportMenuItem {

    /* JADX INFO: renamed from: A */
    private View f2803A;

    /* JADX INFO: renamed from: B */
    private ActionProvider f2804B;

    /* JADX INFO: renamed from: C */
    private MenuItem.OnActionExpandListener f2805C;

    /* JADX INFO: renamed from: E */
    private ContextMenu.ContextMenuInfo f2807E;

    /* JADX INFO: renamed from: a */
    private final int f2808a;

    /* JADX INFO: renamed from: b */
    private final int f2809b;

    /* JADX INFO: renamed from: c */
    private final int f2810c;

    /* JADX INFO: renamed from: d */
    private final int f2811d;

    /* JADX INFO: renamed from: e */
    private CharSequence f2812e;

    /* JADX INFO: renamed from: f */
    private CharSequence f2813f;

    /* JADX INFO: renamed from: g */
    private Intent f2814g;

    /* JADX INFO: renamed from: h */
    private char f2815h;

    /* JADX INFO: renamed from: j */
    private char f2817j;

    /* JADX INFO: renamed from: l */
    private Drawable f2819l;

    /* JADX INFO: renamed from: n */
    MenuBuilder f2821n;

    /* JADX INFO: renamed from: o */
    private SubMenuBuilder f2822o;

    /* JADX INFO: renamed from: p */
    private Runnable f2823p;

    /* JADX INFO: renamed from: q */
    private MenuItem.OnMenuItemClickListener f2824q;

    /* JADX INFO: renamed from: r */
    private CharSequence f2825r;

    /* JADX INFO: renamed from: s */
    private CharSequence f2826s;

    /* JADX INFO: renamed from: z */
    private int f2833z;

    /* JADX INFO: renamed from: i */
    private int f2816i = 4096;

    /* JADX INFO: renamed from: k */
    private int f2818k = 4096;

    /* JADX INFO: renamed from: m */
    private int f2820m = 0;

    /* JADX INFO: renamed from: t */
    private ColorStateList f2827t = null;

    /* JADX INFO: renamed from: u */
    private PorterDuff.Mode f2828u = null;

    /* JADX INFO: renamed from: v */
    private boolean f2829v = false;

    /* JADX INFO: renamed from: w */
    private boolean f2830w = false;

    /* JADX INFO: renamed from: x */
    private boolean f2831x = false;

    /* JADX INFO: renamed from: y */
    private int f2832y = 16;

    /* JADX INFO: renamed from: D */
    private boolean f2806D = false;

    MenuItemImpl(MenuBuilder menuBuilder, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7) {
        this.f2821n = menuBuilder;
        this.f2808a = i4;
        this.f2809b = i3;
        this.f2810c = i5;
        this.f2811d = i6;
        this.f2812e = charSequence;
        this.f2833z = i7;
    }

    /* JADX INFO: renamed from: d */
    private static void m1146d(StringBuilder sb, int i3, int i4, String str) {
        if ((i3 & i4) == i4) {
            sb.append(str);
        }
    }

    /* JADX INFO: renamed from: e */
    private Drawable m1147e(Drawable drawable) {
        if (drawable != null && this.f2831x && (this.f2829v || this.f2830w)) {
            drawable = DrawableCompat.m27199r(drawable).mutate();
            if (this.f2829v) {
                DrawableCompat.m27196o(drawable, this.f2827t);
            }
            if (this.f2830w) {
                DrawableCompat.m27197p(drawable, this.f2828u);
            }
            this.f2831x = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: A */
    boolean m1148A() {
        return this.f2821n.mo1102J() && m1152g() != 0;
    }

    /* JADX INFO: renamed from: B */
    public boolean m1149B() {
        return (this.f2833z & 4) == 4;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    /* JADX INFO: renamed from: a */
    public ActionProvider mo1006a() {
        return this.f2804B;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    /* JADX INFO: renamed from: b */
    public SupportMenuItem mo1007b(ActionProvider actionProvider) {
        ActionProvider actionProvider2 = this.f2804B;
        if (actionProvider2 != null) {
            actionProvider2.m27697h();
        }
        this.f2803A = null;
        this.f2804B = actionProvider;
        this.f2821n.mo1105M(true);
        ActionProvider actionProvider3 = this.f2804B;
        if (actionProvider3 != null) {
            actionProvider3.mo1180j(new ActionProvider.VisibilityListener() { // from class: androidx.appcompat.view.menu.MenuItemImpl.1
                @Override // androidx.core.view.ActionProvider.VisibilityListener
                public void onActionProviderVisibilityChanged(boolean z2) {
                    MenuItemImpl menuItemImpl = MenuItemImpl.this;
                    menuItemImpl.f2821n.m1104L(menuItemImpl);
                }
            });
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m1150c() {
        this.f2821n.m1103K(this);
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f2833z & 8) == 0) {
            return false;
        }
        if (this.f2803A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f2805C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f2821n.mo1127f(this);
        }
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        if (!m1155j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f2805C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f2821n.mo1131m(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m1151f() {
        return this.f2811d;
    }

    /* JADX INFO: renamed from: g */
    char m1152g() {
        return this.f2821n.mo1101I() ? this.f2817j : this.f2815h;
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        View view = this.f2803A;
        if (view != null) {
            return view;
        }
        ActionProvider actionProvider = this.f2804B;
        if (actionProvider == null) {
            return null;
        }
        View viewMo1178d = actionProvider.mo1178d(this);
        this.f2803A = viewMo1178d;
        return viewMo1178d;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f2818k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f2817j;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f2825r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f2809b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f2819l;
        if (drawable != null) {
            return m1147e(drawable);
        }
        if (this.f2820m == 0) {
            return null;
        }
        Drawable drawableM875b = AppCompatResources.m875b(this.f2821n.m1140w(), this.f2820m);
        this.f2820m = 0;
        this.f2819l = drawableM875b;
        return m1147e(drawableM875b);
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f2827t;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f2828u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f2814g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f2808a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f2807E;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f2816i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f2815h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f2810c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f2822o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f2812e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2813f;
        return charSequence != null ? charSequence : this.f2812e;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f2826s;
    }

    /* JADX INFO: renamed from: h */
    String m1153h() {
        char cM1152g = m1152g();
        if (cM1152g == 0) {
            return "";
        }
        Resources resources = this.f2821n.m1140w().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f2821n.m1140w()).hasPermanentMenuKey()) {
            sb.append(resources.getString(R.string.f1853o));
        }
        int i3 = this.f2821n.mo1101I() ? this.f2818k : this.f2816i;
        m1146d(sb, i3, 65536, resources.getString(R.string.f1849k));
        m1146d(sb, i3, 4096, resources.getString(R.string.f1845g));
        m1146d(sb, i3, 2, resources.getString(R.string.f1844f));
        m1146d(sb, i3, 1, resources.getString(R.string.f1850l));
        m1146d(sb, i3, 4, resources.getString(R.string.f1852n));
        m1146d(sb, i3, 8, resources.getString(R.string.f1848j));
        if (cM1152g == '\b') {
            sb.append(resources.getString(R.string.f1846h));
        } else if (cM1152g == '\n') {
            sb.append(resources.getString(R.string.f1847i));
        } else if (cM1152g != ' ') {
            sb.append(cM1152g);
        } else {
            sb.append(resources.getString(R.string.f1851m));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f2822o != null;
    }

    /* JADX INFO: renamed from: i */
    CharSequence m1154i(MenuView.ItemView itemView) {
        return (itemView == null || !itemView.mo1015g()) ? getTitle() : getTitleCondensed();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f2806D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f2832y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f2832y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f2832y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ActionProvider actionProvider = this.f2804B;
        if (actionProvider == null || !actionProvider.mo1179g()) {
            return (this.f2832y & 8) == 0;
        }
        return (this.f2832y & 8) == 0 && this.f2804B.mo1177b();
    }

    /* JADX INFO: renamed from: j */
    public boolean m1155j() {
        ActionProvider actionProvider;
        if ((this.f2833z & 8) == 0) {
            return false;
        }
        if (this.f2803A == null && (actionProvider = this.f2804B) != null) {
            this.f2803A = actionProvider.mo1178d(this);
        }
        return this.f2803A != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m1156k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f2824q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        MenuBuilder menuBuilder = this.f2821n;
        if (menuBuilder.mo1129h(menuBuilder, this)) {
            return true;
        }
        Runnable runnable = this.f2823p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f2814g != null) {
            try {
                this.f2821n.m1140w().startActivity(this.f2814g);
                return true;
            } catch (ActivityNotFoundException e3) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e3);
            }
        }
        ActionProvider actionProvider = this.f2804B;
        return actionProvider != null && actionProvider.mo1175e();
    }

    /* JADX INFO: renamed from: l */
    public boolean m1157l() {
        return (this.f2832y & 32) == 32;
    }

    /* JADX INFO: renamed from: m */
    public boolean m1158m() {
        return (this.f2832y & 4) != 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m1159n() {
        return (this.f2833z & 1) == 1;
    }

    /* JADX INFO: renamed from: o */
    public boolean m1160o() {
        return (this.f2833z & 2) == 2;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(int i3) {
        Context contextM1140w = this.f2821n.m1140w();
        setActionView(LayoutInflater.from(contextM1140w).inflate(i3, (ViewGroup) new LinearLayout(contextM1140w), false));
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(View view) {
        int i3;
        this.f2803A = view;
        this.f2804B = null;
        if (view != null && view.getId() == -1 && (i3 = this.f2808a) > 0) {
            view.setId(i3);
        }
        this.f2821n.m1103K(this);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public void m1163r(boolean z2) {
        this.f2806D = z2;
        this.f2821n.mo1105M(false);
    }

    /* JADX INFO: renamed from: s */
    void m1164s(boolean z2) {
        int i3 = this.f2832y;
        int i4 = (z2 ? 2 : 0) | (i3 & (-3));
        this.f2832y = i4;
        if (i3 != i4) {
            this.f2821n.mo1105M(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c3) {
        if (this.f2817j == c3) {
            return this;
        }
        this.f2817j = Character.toLowerCase(c3);
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c3, int i3) {
        if (this.f2817j == c3 && this.f2818k == i3) {
            return this;
        }
        this.f2817j = Character.toLowerCase(c3);
        this.f2818k = KeyEvent.normalizeMetaState(i3);
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z2) {
        int i3 = this.f2832y;
        int i4 = (z2 ? 1 : 0) | (i3 & (-2));
        this.f2832y = i4;
        if (i3 != i4) {
            this.f2821n.mo1105M(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z2) {
        if ((this.f2832y & 4) != 0) {
            this.f2821n.m1115X(this);
        } else {
            m1164s(z2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f2825r = charSequence;
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z2) {
        if (z2) {
            this.f2832y |= 16;
        } else {
            this.f2832y &= -17;
        }
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i3) {
        this.f2819l = null;
        this.f2820m = i3;
        this.f2831x = true;
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f2820m = 0;
        this.f2819l = drawable;
        this.f2831x = true;
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2827t = colorStateList;
        this.f2829v = true;
        this.f2831x = true;
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2828u = mode;
        this.f2830w = true;
        this.f2831x = true;
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f2814g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c3) {
        if (this.f2815h == c3) {
            return this;
        }
        this.f2815h = c3;
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c3, int i3) {
        if (this.f2815h == c3 && this.f2816i == i3) {
            return this;
        }
        this.f2815h = c3;
        this.f2816i = KeyEvent.normalizeMetaState(i3);
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f2805C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2824q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c3, char c4) {
        this.f2815h = c3;
        this.f2817j = Character.toLowerCase(c4);
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c3, char c4, int i3, int i4) {
        this.f2815h = c3;
        this.f2816i = KeyEvent.normalizeMetaState(i3);
        this.f2817j = Character.toLowerCase(c4);
        this.f2818k = KeyEvent.normalizeMetaState(i4);
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i3) {
        int i4 = i3 & 3;
        if (i4 != 0 && i4 != 1 && i4 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f2833z = i3;
        this.f2821n.m1103K(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i3) {
        return setTitle(this.f2821n.m1140w().getString(i3));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f2812e = charSequence;
        this.f2821n.mo1105M(false);
        SubMenuBuilder subMenuBuilder = this.f2822o;
        if (subMenuBuilder != null) {
            subMenuBuilder.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2813f = charSequence;
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f2826s = charSequence;
        this.f2821n.mo1105M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z2) {
        if (m1170y(z2)) {
            this.f2821n.m1104L(this);
        }
        return this;
    }

    /* JADX INFO: renamed from: t */
    public void m1165t(boolean z2) {
        this.f2832y = (z2 ? 4 : 0) | (this.f2832y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f2812e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public void m1166u(boolean z2) {
        if (z2) {
            this.f2832y |= 32;
        } else {
            this.f2832y &= -33;
        }
    }

    /* JADX INFO: renamed from: v */
    void m1167v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f2807E = contextMenuInfo;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setShowAsActionFlags(int i3) {
        setShowAsAction(i3);
        return this;
    }

    /* JADX INFO: renamed from: x */
    public void m1169x(SubMenuBuilder subMenuBuilder) {
        this.f2822o = subMenuBuilder;
        subMenuBuilder.setHeaderTitle(getTitle());
    }

    /* JADX INFO: renamed from: y */
    boolean m1170y(boolean z2) {
        int i3 = this.f2832y;
        int i4 = (z2 ? 0 : 8) | (i3 & (-9));
        this.f2832y = i4;
        return i3 != i4;
    }

    /* JADX INFO: renamed from: z */
    public boolean m1171z() {
        return this.f2821n.m1096C();
    }
}
