package com.iab.omid.library.corpmailru.walking;

import android.view.View;
import com.iab.omid.library.corpmailru.adsession.C12724a;
import com.iab.omid.library.corpmailru.p204b.C12726a;
import com.iab.omid.library.corpmailru.p204b.C12728c;
import com.iab.omid.library.corpmailru.p206d.C12742f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a */
/* JADX INFO: loaded from: classes14.dex */
public class C12751a {

    /* JADX INFO: renamed from: a */
    private final HashMap<View, String> f94876a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<View, a> f94877b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final HashMap<String, View> f94878c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final HashSet<View> f94879d = new HashSet<>();

    /* JADX INFO: renamed from: e */
    private final HashSet<String> f94880e = new HashSet<>();

    /* JADX INFO: renamed from: f */
    private final HashSet<String> f94881f = new HashSet<>();

    /* JADX INFO: renamed from: g */
    private final HashMap<String, String> f94882g = new HashMap<>();

    /* JADX INFO: renamed from: h */
    private boolean f94883h;

    /* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final C12728c f94884a;

        /* JADX INFO: renamed from: b */
        private final ArrayList<String> f94885b = new ArrayList<>();

        public a(C12728c c12728c, String str) {
            this.f94884a = c12728c;
            m89869a(str);
        }

        /* JADX INFO: renamed from: a */
        public C12728c m89868a() {
            return this.f94884a;
        }

        /* JADX INFO: renamed from: a */
        public void m89869a(String str) {
            this.f94885b.add(str);
        }

        /* JADX INFO: renamed from: b */
        public ArrayList<String> m89870b() {
            return this.f94885b;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89855a(C12724a c12724a) {
        Iterator<C12728c> it = c12724a.m89694a().iterator();
        while (it.hasNext()) {
            m89856a(it.next(), c12724a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89856a(C12728c c12728c, C12724a c12724a) {
        View view = c12728c.m89726a().get();
        if (view == null) {
            return;
        }
        a aVar = this.f94877b.get(view);
        if (aVar != null) {
            aVar.m89869a(c12724a.getAdSessionId());
        } else {
            this.f94877b.put(view, new a(c12728c, c12724a.getAdSessionId()));
        }
    }

    /* JADX INFO: renamed from: d */
    private String m89857d(View view) {
        if (!view.hasWindowFocus()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strM89810e = C12742f.m89810e(view);
            if (strM89810e != null) {
                return strM89810e;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f94879d.addAll(hashSet);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m89858a(View view) {
        if (this.f94876a.size() == 0) {
            return null;
        }
        String str = this.f94876a.get(view);
        if (str != null) {
            this.f94876a.remove(view);
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public String m89859a(String str) {
        return this.f94882g.get(str);
    }

    /* JADX INFO: renamed from: a */
    public HashSet<String> m89860a() {
        return this.f94880e;
    }

    /* JADX INFO: renamed from: b */
    public View m89861b(String str) {
        return this.f94878c.get(str);
    }

    /* JADX INFO: renamed from: b */
    public a m89862b(View view) {
        a aVar = this.f94877b.get(view);
        if (aVar != null) {
            this.f94877b.remove(view);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public HashSet<String> m89863b() {
        return this.f94881f;
    }

    /* JADX INFO: renamed from: c */
    public EnumC12759c m89864c(View view) {
        if (this.f94879d.contains(view)) {
            return EnumC12759c.PARENT_VIEW;
        }
        return this.f94883h ? EnumC12759c.OBSTRUCTION_VIEW : EnumC12759c.UNDERLYING_VIEW;
    }

    /* JADX INFO: renamed from: c */
    public void m89865c() {
        C12726a c12726aM89710a = C12726a.m89710a();
        if (c12726aM89710a != null) {
            for (C12724a c12724a : c12726aM89710a.m89714c()) {
                View viewM89698d = c12724a.m89698d();
                if (c12724a.m89699e()) {
                    String adSessionId = c12724a.getAdSessionId();
                    if (viewM89698d != null) {
                        String strM89857d = m89857d(viewM89698d);
                        if (strM89857d == null) {
                            this.f94880e.add(adSessionId);
                            this.f94876a.put(viewM89698d, adSessionId);
                            m89855a(c12724a);
                        } else {
                            this.f94881f.add(adSessionId);
                            this.f94878c.put(adSessionId, viewM89698d);
                            this.f94882g.put(adSessionId, strM89857d);
                        }
                    } else {
                        this.f94881f.add(adSessionId);
                        this.f94882g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m89866d() {
        this.f94876a.clear();
        this.f94877b.clear();
        this.f94878c.clear();
        this.f94879d.clear();
        this.f94880e.clear();
        this.f94881f.clear();
        this.f94882g.clear();
        this.f94883h = false;
    }

    /* JADX INFO: renamed from: e */
    public void m89867e() {
        this.f94883h = true;
    }
}
