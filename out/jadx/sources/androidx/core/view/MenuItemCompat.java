package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.internal.view.SupportMenuItem;

/* JADX INFO: loaded from: classes8.dex */
public final class MenuItemCompat {

    /* JADX INFO: renamed from: androidx.core.view.MenuItemCompat$1 */
    /* JADX INFO: loaded from: classes4.dex */
    class MenuItemOnActionExpandListenerC20341 implements MenuItem.OnActionExpandListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ OnActionExpandListener f35949a;

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f35949a.onMenuItemActionCollapse(menuItem);
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f35949a.onMenuItemActionExpand(menuItem);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m27785a(MenuItem menuItem) {
            return menuItem.getAlphabeticModifiers();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static CharSequence m27786b(MenuItem menuItem) {
            return menuItem.getContentDescription();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static ColorStateList m27787c(MenuItem menuItem) {
            return menuItem.getIconTintList();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static PorterDuff.Mode m27788d(MenuItem menuItem) {
            return menuItem.getIconTintMode();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static int m27789e(MenuItem menuItem) {
            return menuItem.getNumericModifiers();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static CharSequence m27790f(MenuItem menuItem) {
            return menuItem.getTooltipText();
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static MenuItem m27791g(MenuItem menuItem, char c3, int i3) {
            return menuItem.setAlphabeticShortcut(c3, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static MenuItem m27792h(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static MenuItem m27793i(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        static MenuItem m27794j(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        @DoNotInline
        /* JADX INFO: renamed from: k */
        static MenuItem m27795k(MenuItem menuItem, char c3, int i3) {
            return menuItem.setNumericShortcut(c3, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: l */
        static MenuItem m27796l(MenuItem menuItem, char c3, char c4, int i3, int i4) {
            return menuItem.setShortcut(c3, c4, i3, i4);
        }

        @DoNotInline
        /* JADX INFO: renamed from: m */
        static MenuItem m27797m(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Deprecated
    public interface OnActionExpandListener {
        boolean onMenuItemActionCollapse(MenuItem menuItem);

        boolean onMenuItemActionExpand(MenuItem menuItem);
    }

    /* JADX INFO: renamed from: a */
    public static MenuItem m27778a(MenuItem menuItem, ActionProvider actionProvider) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).mo1007b(actionProvider);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* JADX INFO: renamed from: b */
    public static void m27779b(MenuItem menuItem, char c3, int i3) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setAlphabeticShortcut(c3, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.m27791g(menuItem, c3, i3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m27780c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.m27792h(menuItem, charSequence);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m27781d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.m27793i(menuItem, colorStateList);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m27782e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.m27794j(menuItem, mode);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m27783f(MenuItem menuItem, char c3, int i3) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setNumericShortcut(c3, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.m27795k(menuItem, c3, i3);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m27784g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.m27797m(menuItem, charSequence);
        }
    }
}
