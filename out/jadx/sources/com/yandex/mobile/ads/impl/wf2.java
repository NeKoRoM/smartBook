package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class wf2 {

    /* JADX INFO: renamed from: a */
    private final HashMap<View, String> f160513a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<View, C22692a> f160514b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final HashMap<String, View> f160515c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final HashSet<View> f160516d = new HashSet<>();

    /* JADX INFO: renamed from: e */
    private final HashSet<String> f160517e = new HashSet<>();

    /* JADX INFO: renamed from: f */
    private final HashSet<String> f160518f = new HashSet<>();

    /* JADX INFO: renamed from: g */
    private final HashMap<String, String> f160519g = new HashMap<>();

    /* JADX INFO: renamed from: h */
    private final WeakHashMap f160520h = new WeakHashMap();

    /* JADX INFO: renamed from: i */
    private boolean f160521i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wf2$a */
    public static class C22692a {

        /* JADX INFO: renamed from: a */
        private final ig2 f160522a;

        /* JADX INFO: renamed from: b */
        private final ArrayList<String> f160523b = new ArrayList<>();

        public C22692a(ig2 ig2Var, String str) {
            this.f160522a = ig2Var;
            m142425a(str);
        }

        /* JADX INFO: renamed from: a */
        public final ig2 m142424a() {
            return this.f160522a;
        }

        /* JADX INFO: renamed from: a */
        public final void m142425a(String str) {
            this.f160523b.add(str);
        }

        /* JADX INFO: renamed from: b */
        public final ArrayList<String> m142426b() {
            return this.f160523b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m142413a(View view) {
        if (this.f160513a.size() == 0) {
            return null;
        }
        String str = this.f160513a.get(view);
        if (str != null) {
            this.f160513a.remove(view);
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final String m142414a(String str) {
        return this.f160519g.get(str);
    }

    /* JADX INFO: renamed from: a */
    public final HashSet<String> m142415a() {
        return this.f160517e;
    }

    /* JADX INFO: renamed from: b */
    public final View m142416b(String str) {
        return this.f160515c.get(str);
    }

    /* JADX INFO: renamed from: b */
    public final C22692a m142417b(View view) {
        C22692a c22692a = this.f160514b.get(view);
        if (c22692a != null) {
            this.f160514b.remove(view);
        }
        return c22692a;
    }

    /* JADX INFO: renamed from: b */
    public final HashSet<String> m142418b() {
        return this.f160518f;
    }

    /* JADX INFO: renamed from: c */
    public final int m142419c(View view) {
        if (this.f160516d.contains(view)) {
            return 1;
        }
        return this.f160521i ? 2 : 3;
    }

    /* JADX INFO: renamed from: c */
    public final void m142420c() {
        Boolean bool;
        String str;
        rf2 rf2VarM140302a = rf2.m140302a();
        if (rf2VarM140302a != null) {
            for (qf2 qf2Var : rf2VarM140302a.m140306c()) {
                View viewM140054f = qf2Var.m140054f();
                if (qf2Var.m140055g()) {
                    String strM140057i = qf2Var.m140057i();
                    if (viewM140054f != null) {
                        if (viewM140054f.isAttachedToWindow()) {
                            if (viewM140054f.hasWindowFocus()) {
                                this.f160520h.remove(viewM140054f);
                                bool = Boolean.FALSE;
                            } else if (this.f160520h.containsKey(viewM140054f)) {
                                bool = (Boolean) this.f160520h.get(viewM140054f);
                            } else {
                                WeakHashMap weakHashMap = this.f160520h;
                                Boolean bool2 = Boolean.FALSE;
                                weakHashMap.put(viewM140054f, bool2);
                                bool = bool2;
                            }
                            if (!bool.booleanValue()) {
                                HashSet hashSet = new HashSet();
                                View view = viewM140054f;
                                while (true) {
                                    if (view == null) {
                                        this.f160516d.addAll(hashSet);
                                        str = null;
                                        break;
                                    }
                                    String strM142000c = vg2.m142000c(view);
                                    if (strM142000c != null) {
                                        str = strM142000c;
                                        break;
                                    } else {
                                        hashSet.add(view);
                                        Object parent = view.getParent();
                                        view = parent instanceof View ? (View) parent : null;
                                    }
                                }
                            } else {
                                str = "noWindowFocus";
                            }
                        } else {
                            str = "notAttached";
                        }
                        if (str == null) {
                            this.f160517e.add(strM140057i);
                            this.f160513a.put(viewM140054f, strM140057i);
                            for (ig2 ig2Var : qf2Var.m140052c()) {
                                View view2 = ig2Var.m137476a().get();
                                if (view2 != null) {
                                    C22692a c22692a = this.f160514b.get(view2);
                                    if (c22692a != null) {
                                        c22692a.m142425a(qf2Var.m140057i());
                                    } else {
                                        this.f160514b.put(view2, new C22692a(ig2Var, qf2Var.m140057i()));
                                    }
                                }
                            }
                        } else if (str != "noWindowFocus") {
                            this.f160518f.add(strM140057i);
                            this.f160515c.put(strM140057i, viewM140054f);
                            this.f160519g.put(strM140057i, str);
                        }
                    } else {
                        this.f160518f.add(strM140057i);
                        this.f160519g.put(strM140057i, "noAdView");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m142421d() {
        this.f160513a.clear();
        this.f160514b.clear();
        this.f160515c.clear();
        this.f160516d.clear();
        this.f160517e.clear();
        this.f160518f.clear();
        this.f160519g.clear();
        this.f160521i = false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m142422d(View view) {
        if (!this.f160520h.containsKey(view)) {
            return true;
        }
        this.f160520h.put(view, Boolean.TRUE);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m142423e() {
        this.f160521i = true;
    }
}
