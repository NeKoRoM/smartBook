package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.MenuItemCompat;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import okhttp3.internal.http2.Settings;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class SupportMenuInflater extends MenuInflater {

    /* JADX INFO: renamed from: e */
    static final Class[] f2601e;

    /* JADX INFO: renamed from: f */
    static final Class[] f2602f;

    /* JADX INFO: renamed from: a */
    final Object[] f2603a;

    /* JADX INFO: renamed from: b */
    final Object[] f2604b;

    /* JADX INFO: renamed from: c */
    Context f2605c;

    /* JADX INFO: renamed from: d */
    private Object f2606d;

    /* JADX INFO: loaded from: classes.dex */
    private static class InflatedOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c */
        private static final Class[] f2607c = {MenuItem.class};

        /* JADX INFO: renamed from: a */
        private Object f2608a;

        /* JADX INFO: renamed from: b */
        private Method f2609b;

        public InflatedOnMenuItemClickListener(Object obj, String str) {
            this.f2608a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f2609b = cls.getMethod(str, f2607c);
            } catch (Exception e3) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e3);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f2609b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f2609b.invoke(this.f2608a, menuItem)).booleanValue();
                }
                this.f2609b.invoke(this.f2608a, menuItem);
                return true;
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class MenuState {

        /* JADX INFO: renamed from: A */
        ActionProvider f2610A;

        /* JADX INFO: renamed from: B */
        private CharSequence f2611B;

        /* JADX INFO: renamed from: C */
        private CharSequence f2612C;

        /* JADX INFO: renamed from: D */
        private ColorStateList f2613D = null;

        /* JADX INFO: renamed from: E */
        private PorterDuff.Mode f2614E = null;

        /* JADX INFO: renamed from: a */
        private Menu f2616a;

        /* JADX INFO: renamed from: b */
        private int f2617b;

        /* JADX INFO: renamed from: c */
        private int f2618c;

        /* JADX INFO: renamed from: d */
        private int f2619d;

        /* JADX INFO: renamed from: e */
        private int f2620e;

        /* JADX INFO: renamed from: f */
        private boolean f2621f;

        /* JADX INFO: renamed from: g */
        private boolean f2622g;

        /* JADX INFO: renamed from: h */
        private boolean f2623h;

        /* JADX INFO: renamed from: i */
        private int f2624i;

        /* JADX INFO: renamed from: j */
        private int f2625j;

        /* JADX INFO: renamed from: k */
        private CharSequence f2626k;

        /* JADX INFO: renamed from: l */
        private CharSequence f2627l;

        /* JADX INFO: renamed from: m */
        private int f2628m;

        /* JADX INFO: renamed from: n */
        private char f2629n;

        /* JADX INFO: renamed from: o */
        private int f2630o;

        /* JADX INFO: renamed from: p */
        private char f2631p;

        /* JADX INFO: renamed from: q */
        private int f2632q;

        /* JADX INFO: renamed from: r */
        private int f2633r;

        /* JADX INFO: renamed from: s */
        private boolean f2634s;

        /* JADX INFO: renamed from: t */
        private boolean f2635t;

        /* JADX INFO: renamed from: u */
        private boolean f2636u;

        /* JADX INFO: renamed from: v */
        private int f2637v;

        /* JADX INFO: renamed from: w */
        private int f2638w;

        /* JADX INFO: renamed from: x */
        private String f2639x;

        /* JADX INFO: renamed from: y */
        private String f2640y;

        /* JADX INFO: renamed from: z */
        private String f2641z;

        public MenuState(Menu menu) {
            this.f2616a = menu;
            m990h();
        }

        /* JADX INFO: renamed from: c */
        private char m982c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* JADX INFO: renamed from: e */
        private Object m983e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, SupportMenuInflater.this.f2605c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e3) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e3);
                return null;
            }
        }

        /* JADX INFO: renamed from: i */
        private void m984i(MenuItem menuItem) {
            boolean z2 = false;
            menuItem.setChecked(this.f2634s).setVisible(this.f2635t).setEnabled(this.f2636u).setCheckable(this.f2633r >= 1).setTitleCondensed(this.f2627l).setIcon(this.f2628m);
            int i3 = this.f2637v;
            if (i3 >= 0) {
                menuItem.setShowAsAction(i3);
            }
            if (this.f2641z != null) {
                if (SupportMenuInflater.this.f2605c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new InflatedOnMenuItemClickListener(SupportMenuInflater.this.m981b(), this.f2641z));
            }
            if (this.f2633r >= 2) {
                if (menuItem instanceof MenuItemImpl) {
                    ((MenuItemImpl) menuItem).m1165t(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).m1172h(true);
                }
            }
            String str = this.f2639x;
            if (str != null) {
                menuItem.setActionView((View) m983e(str, SupportMenuInflater.f2601e, SupportMenuInflater.this.f2603a));
                z2 = true;
            }
            int i4 = this.f2638w;
            if (i4 > 0) {
                if (z2) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i4);
                }
            }
            ActionProvider actionProvider = this.f2610A;
            if (actionProvider != null) {
                MenuItemCompat.m27778a(menuItem, actionProvider);
            }
            MenuItemCompat.m27780c(menuItem, this.f2611B);
            MenuItemCompat.m27784g(menuItem, this.f2612C);
            MenuItemCompat.m27779b(menuItem, this.f2629n, this.f2630o);
            MenuItemCompat.m27783f(menuItem, this.f2631p, this.f2632q);
            PorterDuff.Mode mode = this.f2614E;
            if (mode != null) {
                MenuItemCompat.m27782e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f2613D;
            if (colorStateList != null) {
                MenuItemCompat.m27781d(menuItem, colorStateList);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m985a() {
            this.f2623h = true;
            m984i(this.f2616a.add(this.f2617b, this.f2624i, this.f2625j, this.f2626k));
        }

        /* JADX INFO: renamed from: b */
        public SubMenu m986b() {
            this.f2623h = true;
            SubMenu subMenuAddSubMenu = this.f2616a.addSubMenu(this.f2617b, this.f2624i, this.f2625j, this.f2626k);
            m984i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        /* JADX INFO: renamed from: d */
        public boolean m987d() {
            return this.f2623h;
        }

        /* JADX INFO: renamed from: f */
        public void m988f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = SupportMenuInflater.this.f2605c.obtainStyledAttributes(attributeSet, R.styleable.f2118y1);
            this.f2617b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f1864A1, 0);
            this.f2618c = typedArrayObtainStyledAttributes.getInt(R.styleable.f1874C1, 0);
            this.f2619d = typedArrayObtainStyledAttributes.getInt(R.styleable.f1879D1, 0);
            this.f2620e = typedArrayObtainStyledAttributes.getInt(R.styleable.f1884E1, 0);
            this.f2621f = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f1869B1, true);
            this.f2622g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f2123z1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: g */
        public void m989g(AttributeSet attributeSet) {
            TintTypedArray tintTypedArrayM1829u = TintTypedArray.m1829u(SupportMenuInflater.this.f2605c, attributeSet, R.styleable.f1889F1);
            this.f2624i = tintTypedArrayM1829u.m1844n(R.styleable.f1904I1, 0);
            this.f2625j = (tintTypedArrayM1829u.m1841k(R.styleable.f1919L1, this.f2618c) & (-65536)) | (tintTypedArrayM1829u.m1841k(R.styleable.f1924M1, this.f2619d) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            this.f2626k = tintTypedArrayM1829u.m1846p(R.styleable.f1929N1);
            this.f2627l = tintTypedArrayM1829u.m1846p(R.styleable.f1934O1);
            this.f2628m = tintTypedArrayM1829u.m1844n(R.styleable.f1894G1, 0);
            this.f2629n = m982c(tintTypedArrayM1829u.m1845o(R.styleable.f1939P1));
            this.f2630o = tintTypedArrayM1829u.m1841k(R.styleable.f1974W1, 4096);
            this.f2631p = m982c(tintTypedArrayM1829u.m1845o(R.styleable.f1944Q1));
            this.f2632q = tintTypedArrayM1829u.m1841k(R.styleable.f1995a2, 4096);
            if (tintTypedArrayM1829u.m1849s(R.styleable.f1949R1)) {
                this.f2633r = tintTypedArrayM1829u.m1831a(R.styleable.f1949R1, false) ? 1 : 0;
            } else {
                this.f2633r = this.f2620e;
            }
            this.f2634s = tintTypedArrayM1829u.m1831a(R.styleable.f1909J1, false);
            this.f2635t = tintTypedArrayM1829u.m1831a(R.styleable.f1914K1, this.f2621f);
            this.f2636u = tintTypedArrayM1829u.m1831a(R.styleable.f1899H1, this.f2622g);
            this.f2637v = tintTypedArrayM1829u.m1841k(R.styleable.f2001b2, -1);
            this.f2641z = tintTypedArrayM1829u.m1845o(R.styleable.f1954S1);
            this.f2638w = tintTypedArrayM1829u.m1844n(R.styleable.f1959T1, 0);
            this.f2639x = tintTypedArrayM1829u.m1845o(R.styleable.f1969V1);
            String strM1845o = tintTypedArrayM1829u.m1845o(R.styleable.f1964U1);
            this.f2640y = strM1845o;
            boolean z2 = strM1845o != null;
            if (z2 && this.f2638w == 0 && this.f2639x == null) {
                this.f2610A = (ActionProvider) m983e(strM1845o, SupportMenuInflater.f2602f, SupportMenuInflater.this.f2604b);
            } else {
                if (z2) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f2610A = null;
            }
            this.f2611B = tintTypedArrayM1829u.m1846p(R.styleable.f1979X1);
            this.f2612C = tintTypedArrayM1829u.m1846p(R.styleable.f2007c2);
            if (tintTypedArrayM1829u.m1849s(R.styleable.f1989Z1)) {
                this.f2614E = DrawableUtils.m1587e(tintTypedArrayM1829u.m1841k(R.styleable.f1989Z1, -1), this.f2614E);
            } else {
                this.f2614E = null;
            }
            if (tintTypedArrayM1829u.m1849s(R.styleable.f1984Y1)) {
                this.f2613D = tintTypedArrayM1829u.m1833c(R.styleable.f1984Y1);
            } else {
                this.f2613D = null;
            }
            tintTypedArrayM1829u.m1850w();
            this.f2623h = false;
        }

        /* JADX INFO: renamed from: h */
        public void m990h() {
            this.f2617b = 0;
            this.f2618c = 0;
            this.f2619d = 0;
            this.f2620e = 0;
            this.f2621f = true;
            this.f2622g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f2601e = clsArr;
        f2602f = clsArr;
    }

    public SupportMenuInflater(Context context) {
        super(context);
        this.f2605c = context;
        Object[] objArr = {context};
        this.f2603a = objArr;
        this.f2604b = objArr;
    }

    /* JADX INFO: renamed from: a */
    private Object m979a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m979a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: renamed from: c */
    private void m980c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        MenuState menuState = new MenuState(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        while (!z2) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z3 && name2.equals(str)) {
                        str = null;
                        z3 = false;
                    } else if (name2.equals("group")) {
                        menuState.m990h();
                    } else if (name2.equals("item")) {
                        if (!menuState.m987d()) {
                            ActionProvider actionProvider = menuState.f2610A;
                            if (actionProvider == null || !actionProvider.mo1173a()) {
                                menuState.m985a();
                            } else {
                                menuState.m986b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z2 = true;
                    }
                }
            } else if (!z3) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    menuState.m988f(attributeSet);
                } else if (name3.equals("item")) {
                    menuState.m989g(attributeSet);
                } else if (name3.equals("menu")) {
                    m980c(xmlPullParser, attributeSet, menuState.m986b());
                } else {
                    str = name3;
                    z3 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    /* JADX INFO: renamed from: b */
    Object m981b() {
        if (this.f2606d == null) {
            this.f2606d = m979a(this.f2605c);
        }
        return this.f2606d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i3, Menu menu) {
        if (!(menu instanceof SupportMenu)) {
            super.inflate(i3, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f2605c.getResources().getLayout(i3);
                    m980c(layout, Xml.asAttributeSet(layout), menu);
                    if (layout != null) {
                        layout.close();
                    }
                } catch (IOException e3) {
                    throw new InflateException("Error inflating menu XML", e3);
                }
            } catch (XmlPullParserException e4) {
                throw new InflateException("Error inflating menu XML", e4);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
