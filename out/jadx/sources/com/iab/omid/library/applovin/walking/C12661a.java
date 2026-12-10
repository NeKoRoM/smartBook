package com.iab.omid.library.applovin.walking;

import android.view.View;
import com.iab.omid.library.applovin.adsession.C12625a;
import com.iab.omid.library.applovin.internal.C12635c;
import com.iab.omid.library.applovin.internal.C12637e;
import com.iab.omid.library.applovin.utils.C12656h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.a */
/* JADX INFO: loaded from: classes7.dex */
public class C12661a {

    /* JADX INFO: renamed from: a */
    private final HashMap<View, String> f94636a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<View, a> f94637b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final HashMap<String, View> f94638c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final HashSet<View> f94639d = new HashSet<>();

    /* JADX INFO: renamed from: e */
    private final HashSet<String> f94640e = new HashSet<>();

    /* JADX INFO: renamed from: f */
    private final HashSet<String> f94641f = new HashSet<>();

    /* JADX INFO: renamed from: g */
    private final HashMap<String, String> f94642g = new HashMap<>();

    /* JADX INFO: renamed from: h */
    private final Map<View, Boolean> f94643h = new WeakHashMap();

    /* JADX INFO: renamed from: i */
    private boolean f94644i;

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.a$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final C12637e f94645a;

        /* JADX INFO: renamed from: b */
        private final ArrayList<String> f94646b = new ArrayList<>();

        public a(C12637e c12637e, String str) {
            this.f94645a = c12637e;
            m89425a(str);
        }

        /* JADX INFO: renamed from: a */
        public C12637e m89424a() {
            return this.f94645a;
        }

        /* JADX INFO: renamed from: a */
        public void m89425a(String str) {
            this.f94646b.add(str);
        }

        /* JADX INFO: renamed from: b */
        public ArrayList<String> m89426b() {
            return this.f94646b;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m89409a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m89412b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strM89383a = C12656h.m89383a(view);
            if (strM89383a != null) {
                return strM89383a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f94639d.addAll(hashSet);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m89410a(C12625a c12625a) {
        Iterator<C12637e> it = c12625a.m89209d().iterator();
        while (it.hasNext()) {
            m89411a(it.next(), c12625a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89411a(C12637e c12637e, C12625a c12625a) {
        View view = c12637e.m89266c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f94637b.get(view);
        if (aVar != null) {
            aVar.m89425a(c12625a.getAdSessionId());
        } else {
            this.f94637b.put(view, new a(c12637e, c12625a.getAdSessionId()));
        }
    }

    /* JADX INFO: renamed from: b */
    private Boolean m89412b(View view) {
        if (view.hasWindowFocus()) {
            this.f94643h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f94643h.containsKey(view)) {
            return this.f94643h.get(view);
        }
        Map<View, Boolean> map = this.f94643h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* JADX INFO: renamed from: a */
    public View m89413a(String str) {
        return this.f94638c.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m89414a() {
        this.f94636a.clear();
        this.f94637b.clear();
        this.f94638c.clear();
        this.f94639d.clear();
        this.f94640e.clear();
        this.f94641f.clear();
        this.f94642g.clear();
        this.f94644i = false;
    }

    /* JADX INFO: renamed from: b */
    public String m89415b(String str) {
        return this.f94642g.get(str);
    }

    /* JADX INFO: renamed from: b */
    public HashSet<String> m89416b() {
        return this.f94641f;
    }

    /* JADX INFO: renamed from: c */
    public a m89417c(View view) {
        a aVar = this.f94637b.get(view);
        if (aVar != null) {
            this.f94637b.remove(view);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public HashSet<String> m89418c() {
        return this.f94640e;
    }

    /* JADX INFO: renamed from: d */
    public String m89419d(View view) {
        if (this.f94636a.size() == 0) {
            return null;
        }
        String str = this.f94636a.get(view);
        if (str != null) {
            this.f94636a.remove(view);
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public void m89420d() {
        this.f94644i = true;
    }

    /* JADX INFO: renamed from: e */
    public EnumC12669c m89421e(View view) {
        if (this.f94639d.contains(view)) {
            return EnumC12669c.PARENT_VIEW;
        }
        return this.f94644i ? EnumC12669c.OBSTRUCTION_VIEW : EnumC12669c.UNDERLYING_VIEW;
    }

    /* JADX INFO: renamed from: e */
    public void m89422e() {
        C12635c c12635cM89249c = C12635c.m89249c();
        if (c12635cM89249c != null) {
            for (C12625a c12625a : c12635cM89249c.m89250a()) {
                View viewM89208c = c12625a.m89208c();
                if (c12625a.m89211f()) {
                    String adSessionId = c12625a.getAdSessionId();
                    if (viewM89208c != null) {
                        String strM89409a = m89409a(viewM89208c);
                        if (strM89409a == null) {
                            this.f94640e.add(adSessionId);
                            this.f94636a.put(viewM89208c, adSessionId);
                            m89410a(c12625a);
                        } else if (strM89409a != "noWindowFocus") {
                            this.f94641f.add(adSessionId);
                            this.f94638c.put(adSessionId, viewM89208c);
                            this.f94642g.put(adSessionId, strM89409a);
                        }
                    } else {
                        this.f94641f.add(adSessionId);
                        this.f94642g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m89423f(View view) {
        if (!this.f94643h.containsKey(view)) {
            return true;
        }
        this.f94643h.put(view, Boolean.TRUE);
        return false;
    }
}
