package com.iab.omid.library.unity3d.walking;

import android.view.View;
import com.iab.omid.library.unity3d.adsession.C12858a;
import com.iab.omid.library.unity3d.internal.C12868c;
import com.iab.omid.library.unity3d.internal.C12870e;
import com.iab.omid.library.unity3d.utils.C12888h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.a */
/* JADX INFO: loaded from: classes14.dex */
public class C12892a {

    /* JADX INFO: renamed from: a */
    private final HashMap<View, String> f95263a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<View, a> f95264b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final HashMap<String, View> f95265c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final HashSet<View> f95266d = new HashSet<>();

    /* JADX INFO: renamed from: e */
    private final HashSet<String> f95267e = new HashSet<>();

    /* JADX INFO: renamed from: f */
    private final HashSet<String> f95268f = new HashSet<>();

    /* JADX INFO: renamed from: g */
    private final HashMap<String, String> f95269g = new HashMap<>();

    /* JADX INFO: renamed from: h */
    private final Map<View, Boolean> f95270h = new WeakHashMap();

    /* JADX INFO: renamed from: i */
    private boolean f95271i;

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.a$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final C12870e f95272a;

        /* JADX INFO: renamed from: b */
        private final ArrayList<String> f95273b = new ArrayList<>();

        public a(C12870e c12870e, String str) {
            this.f95272a = c12870e;
            m90591a(str);
        }

        /* JADX INFO: renamed from: a */
        public C12870e m90590a() {
            return this.f95272a;
        }

        /* JADX INFO: renamed from: a */
        public void m90591a(String str) {
            this.f95273b.add(str);
        }

        /* JADX INFO: renamed from: b */
        public ArrayList<String> m90592b() {
            return this.f95273b;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m90575a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m90578b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strM90551a = C12888h.m90551a(view);
            if (strM90551a != null) {
                return strM90551a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f95266d.addAll(hashSet);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m90576a(C12858a c12858a) {
        Iterator<C12870e> it = c12858a.m90385d().iterator();
        while (it.hasNext()) {
            m90577a(it.next(), c12858a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m90577a(C12870e c12870e, C12858a c12858a) {
        View view = c12870e.m90442c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f95264b.get(view);
        if (aVar != null) {
            aVar.m90591a(c12858a.getAdSessionId());
        } else {
            this.f95264b.put(view, new a(c12870e, c12858a.getAdSessionId()));
        }
    }

    /* JADX INFO: renamed from: b */
    private Boolean m90578b(View view) {
        if (view.hasWindowFocus()) {
            this.f95270h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f95270h.containsKey(view)) {
            return this.f95270h.get(view);
        }
        Map<View, Boolean> map = this.f95270h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* JADX INFO: renamed from: a */
    public View m90579a(String str) {
        return this.f95265c.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m90580a() {
        this.f95263a.clear();
        this.f95264b.clear();
        this.f95265c.clear();
        this.f95266d.clear();
        this.f95267e.clear();
        this.f95268f.clear();
        this.f95269g.clear();
        this.f95271i = false;
    }

    /* JADX INFO: renamed from: b */
    public String m90581b(String str) {
        return this.f95269g.get(str);
    }

    /* JADX INFO: renamed from: b */
    public HashSet<String> m90582b() {
        return this.f95268f;
    }

    /* JADX INFO: renamed from: c */
    public a m90583c(View view) {
        a aVar = this.f95264b.get(view);
        if (aVar != null) {
            this.f95264b.remove(view);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public HashSet<String> m90584c() {
        return this.f95267e;
    }

    /* JADX INFO: renamed from: d */
    public String m90585d(View view) {
        if (this.f95263a.size() == 0) {
            return null;
        }
        String str = this.f95263a.get(view);
        if (str != null) {
            this.f95263a.remove(view);
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public void m90586d() {
        this.f95271i = true;
    }

    /* JADX INFO: renamed from: e */
    public EnumC12900c m90587e(View view) {
        if (this.f95266d.contains(view)) {
            return EnumC12900c.PARENT_VIEW;
        }
        return this.f95271i ? EnumC12900c.OBSTRUCTION_VIEW : EnumC12900c.UNDERLYING_VIEW;
    }

    /* JADX INFO: renamed from: e */
    public void m90588e() {
        C12868c c12868cM90425c = C12868c.m90425c();
        if (c12868cM90425c != null) {
            for (C12858a c12858a : c12868cM90425c.m90426a()) {
                View viewM90384c = c12858a.m90384c();
                if (c12858a.m90387f()) {
                    String adSessionId = c12858a.getAdSessionId();
                    if (viewM90384c != null) {
                        String strM90575a = m90575a(viewM90384c);
                        if (strM90575a == null) {
                            this.f95267e.add(adSessionId);
                            this.f95263a.put(viewM90384c, adSessionId);
                            m90576a(c12858a);
                        } else if (strM90575a != "noWindowFocus") {
                            this.f95268f.add(adSessionId);
                            this.f95265c.put(adSessionId, viewM90384c);
                            this.f95269g.put(adSessionId, strM90575a);
                        }
                    } else {
                        this.f95268f.add(adSessionId);
                        this.f95269g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m90589f(View view) {
        if (!this.f95270h.containsKey(view)) {
            return true;
        }
        this.f95270h.put(view, Boolean.TRUE);
        return false;
    }
}
