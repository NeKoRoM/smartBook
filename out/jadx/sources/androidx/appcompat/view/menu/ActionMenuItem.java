package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class ActionMenuItem implements SupportMenuItem {

    /* JADX INFO: renamed from: a */
    private final int f2652a;

    /* JADX INFO: renamed from: b */
    private final int f2653b;

    /* JADX INFO: renamed from: c */
    private final int f2654c;

    /* JADX INFO: renamed from: d */
    private CharSequence f2655d;

    /* JADX INFO: renamed from: e */
    private CharSequence f2656e;

    /* JADX INFO: renamed from: f */
    private Intent f2657f;

    /* JADX INFO: renamed from: g */
    private char f2658g;

    /* JADX INFO: renamed from: i */
    private char f2660i;

    /* JADX INFO: renamed from: k */
    private Drawable f2662k;

    /* JADX INFO: renamed from: l */
    private Context f2663l;

    /* JADX INFO: renamed from: m */
    private MenuItem.OnMenuItemClickListener f2664m;

    /* JADX INFO: renamed from: n */
    private CharSequence f2665n;

    /* JADX INFO: renamed from: o */
    private CharSequence f2666o;

    /* JADX INFO: renamed from: h */
    private int f2659h = 4096;

    /* JADX INFO: renamed from: j */
    private int f2661j = 4096;

    /* JADX INFO: renamed from: p */
    private ColorStateList f2667p = null;

    /* JADX INFO: renamed from: q */
    private PorterDuff.Mode f2668q = null;

    /* JADX INFO: renamed from: r */
    private boolean f2669r = false;

    /* JADX INFO: renamed from: s */
    private boolean f2670s = false;

    /* JADX INFO: renamed from: t */
    private int f2671t = 16;

    public ActionMenuItem(Context context, int i3, int i4, int i5, int i6, CharSequence charSequence) {
        this.f2663l = context;
        this.f2652a = i4;
        this.f2653b = i3;
        this.f2654c = i6;
        this.f2655d = charSequence;
    }

    /* JADX INFO: renamed from: c */
    private void m1005c() {
        Drawable drawable = this.f2662k;
        if (drawable != null) {
            if (this.f2669r || this.f2670s) {
                Drawable drawableM27199r = DrawableCompat.m27199r(drawable);
                this.f2662k = drawableM27199r;
                Drawable drawableMutate = drawableM27199r.mutate();
                this.f2662k = drawableMutate;
                if (this.f2669r) {
                    DrawableCompat.m27196o(drawableMutate, this.f2667p);
                }
                if (this.f2670s) {
                    DrawableCompat.m27197p(this.f2662k, this.f2668q);
                }
            }
        }
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    /* JADX INFO: renamed from: a */
    public ActionProvider mo1006a() {
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    /* JADX INFO: renamed from: b */
    public SupportMenuItem mo1007b(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setShowAsActionFlags(int i3) {
        setShowAsAction(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f2661j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f2660i;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f2665n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f2653b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f2662k;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f2667p;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f2668q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f2657f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f2652a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f2659h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f2658g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f2654c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f2655d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2656e;
        return charSequence != null ? charSequence : this.f2655d;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f2666o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f2671t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f2671t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f2671t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f2671t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c3) {
        this.f2660i = Character.toLowerCase(c3);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c3, int i3) {
        this.f2660i = Character.toLowerCase(c3);
        this.f2661j = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z2) {
        this.f2671t = (z2 ? 1 : 0) | (this.f2671t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z2) {
        this.f2671t = (z2 ? 2 : 0) | (this.f2671t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f2665n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z2) {
        this.f2671t = (z2 ? 16 : 0) | (this.f2671t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i3) {
        this.f2662k = ContextCompat.getDrawable(this.f2663l, i3);
        m1005c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f2662k = drawable;
        m1005c();
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2667p = colorStateList;
        this.f2669r = true;
        m1005c();
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2668q = mode;
        this.f2670s = true;
        m1005c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f2657f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c3) {
        this.f2658g = c3;
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c3, int i3) {
        this.f2658g = c3;
        this.f2659h = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2664m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c3, char c4) {
        this.f2658g = c3;
        this.f2660i = Character.toLowerCase(c4);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c3, char c4, int i3, int i4) {
        this.f2658g = c3;
        this.f2659h = KeyEvent.normalizeMetaState(i3);
        this.f2660i = Character.toLowerCase(c4);
        this.f2661j = KeyEvent.normalizeMetaState(i4);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i3) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i3) {
        this.f2655d = this.f2663l.getResources().getString(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f2655d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2656e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f2666o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z2) {
        this.f2671t = (this.f2671t & 8) | (z2 ? 0 : 8);
        return this;
    }
}
