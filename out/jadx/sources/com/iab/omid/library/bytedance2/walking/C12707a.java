package com.iab.omid.library.bytedance2.walking;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.internal.C12683c;
import com.iab.omid.library.bytedance2.internal.C12685e;
import com.iab.omid.library.bytedance2.utils.C12703h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.a */
/* JADX INFO: loaded from: classes7.dex */
public class C12707a {

    /* JADX INFO: renamed from: a */
    private final HashMap<View, String> f94762a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<View, a> f94763b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final HashMap<String, View> f94764c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final HashSet<View> f94765d = new HashSet<>();

    /* JADX INFO: renamed from: e */
    private final HashSet<String> f94766e = new HashSet<>();

    /* JADX INFO: renamed from: f */
    private final HashSet<String> f94767f = new HashSet<>();

    /* JADX INFO: renamed from: g */
    private final HashMap<String, String> f94768g = new HashMap<>();

    /* JADX INFO: renamed from: h */
    private final Map<View, Boolean> f94769h = new WeakHashMap();

    /* JADX INFO: renamed from: i */
    private boolean f94770i;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.a$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final C12685e f94771a;

        /* JADX INFO: renamed from: b */
        private final ArrayList<String> f94772b = new ArrayList<>();

        public a(C12685e c12685e, String str) {
            this.f94771a = c12685e;
            m89660a(str);
        }

        /* JADX INFO: renamed from: a */
        public C12685e m89659a() {
            return this.f94771a;
        }

        /* JADX INFO: renamed from: a */
        public void m89660a(String str) {
            this.f94772b.add(str);
        }

        /* JADX INFO: renamed from: b */
        public ArrayList<String> m89661b() {
            return this.f94772b;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m89644a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m89647b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strM89620a = C12703h.m89620a(view);
            if (strM89620a != null) {
                return strM89620a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f94765d.addAll(hashSet);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m89645a(C12673a c12673a) {
        Iterator<C12685e> it = c12673a.m89453d().iterator();
        while (it.hasNext()) {
            m89646a(it.next(), c12673a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89646a(C12685e c12685e, C12673a c12673a) {
        View view = c12685e.m89510c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f94763b.get(view);
        if (aVar != null) {
            aVar.m89660a(c12673a.getAdSessionId());
        } else {
            this.f94763b.put(view, new a(c12685e, c12673a.getAdSessionId()));
        }
    }

    /* JADX INFO: renamed from: b */
    private Boolean m89647b(View view) {
        if (view.hasWindowFocus()) {
            this.f94769h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f94769h.containsKey(view)) {
            return this.f94769h.get(view);
        }
        Map<View, Boolean> map = this.f94769h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* JADX INFO: renamed from: a */
    public View m89648a(String str) {
        return this.f94764c.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m89649a() {
        this.f94762a.clear();
        this.f94763b.clear();
        this.f94764c.clear();
        this.f94765d.clear();
        this.f94766e.clear();
        this.f94767f.clear();
        this.f94768g.clear();
        this.f94770i = false;
    }

    /* JADX INFO: renamed from: b */
    public String m89650b(String str) {
        return this.f94768g.get(str);
    }

    /* JADX INFO: renamed from: b */
    public HashSet<String> m89651b() {
        return this.f94767f;
    }

    /* JADX INFO: renamed from: c */
    public a m89652c(View view) {
        a aVar = this.f94763b.get(view);
        if (aVar != null) {
            this.f94763b.remove(view);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public HashSet<String> m89653c() {
        return this.f94766e;
    }

    /* JADX INFO: renamed from: d */
    public String m89654d(View view) {
        if (this.f94762a.size() == 0) {
            return null;
        }
        String str = this.f94762a.get(view);
        if (str != null) {
            this.f94762a.remove(view);
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public void m89655d() {
        this.f94770i = true;
    }

    /* JADX INFO: renamed from: e */
    public EnumC12715c m89656e(View view) {
        if (this.f94765d.contains(view)) {
            return EnumC12715c.PARENT_VIEW;
        }
        return this.f94770i ? EnumC12715c.OBSTRUCTION_VIEW : EnumC12715c.UNDERLYING_VIEW;
    }

    /* JADX INFO: renamed from: e */
    public void m89657e() {
        C12683c c12683cM89493c = C12683c.m89493c();
        if (c12683cM89493c != null) {
            for (C12673a c12673a : c12683cM89493c.m89494a()) {
                View viewM89452c = c12673a.m89452c();
                if (c12673a.m89455f()) {
                    String adSessionId = c12673a.getAdSessionId();
                    if (viewM89452c != null) {
                        String strM89644a = m89644a(viewM89452c);
                        if (strM89644a == null) {
                            this.f94766e.add(adSessionId);
                            this.f94762a.put(viewM89452c, adSessionId);
                            m89645a(c12673a);
                        } else if (strM89644a != "noWindowFocus") {
                            this.f94767f.add(adSessionId);
                            this.f94764c.put(adSessionId, viewM89452c);
                            this.f94768g.put(adSessionId, strM89644a);
                        }
                    } else {
                        this.f94767f.add(adSessionId);
                        this.f94768g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m89658f(View view) {
        if (!this.f94769h.containsKey(view)) {
            return true;
        }
        this.f94769h.put(view, Boolean.TRUE);
        return false;
    }
}
