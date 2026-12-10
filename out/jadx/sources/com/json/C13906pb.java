package com.json;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.pb */
/* JADX INFO: loaded from: classes11.dex */
public final class C13906pb {

    /* JADX INFO: renamed from: a */
    private String f102488a;

    /* JADX INFO: renamed from: b */
    private boolean f102489b;

    /* JADX INFO: renamed from: c */
    private String f102490c;

    /* JADX INFO: renamed from: d */
    private InterfaceC13660ke f102491d;

    /* JADX INFO: renamed from: e */
    private boolean f102492e;

    /* JADX INFO: renamed from: f */
    private ArrayList<Pair<String, String>> f102493f;

    /* JADX INFO: renamed from: com.ironsource.pb$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f102494a;

        /* JADX INFO: renamed from: d */
        private InterfaceC13660ke f102497d;

        /* JADX INFO: renamed from: b */
        private boolean f102495b = false;

        /* JADX INFO: renamed from: c */
        private String f102496c = C13293am.f99295b;

        /* JADX INFO: renamed from: e */
        private boolean f102498e = false;

        /* JADX INFO: renamed from: f */
        private ArrayList<Pair<String, String>> f102499f = new ArrayList<>();

        public a(String str) {
            this.f102494a = "";
            if (str == null || str.isEmpty()) {
                return;
            }
            this.f102494a = str;
        }

        /* JADX INFO: renamed from: a */
        public a m97411a(Pair<String, String> pair) {
            this.f102499f.add(pair);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m97412a(InterfaceC13660ke interfaceC13660ke) {
            this.f102497d = interfaceC13660ke;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m97413a(List<Pair<String, String>> list) {
            this.f102499f.addAll(list);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m97414a(boolean z2) {
            this.f102498e = z2;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C13906pb m97415a() {
            return new C13906pb(this);
        }

        /* JADX INFO: renamed from: b */
        public a m97416b() {
            this.f102496c = C13293am.f99294a;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m97417b(boolean z2) {
            this.f102495b = z2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m97418c() {
            this.f102496c = C13293am.f99295b;
            return this;
        }
    }

    C13906pb(a aVar) {
        this.f102492e = false;
        this.f102488a = aVar.f102494a;
        this.f102489b = aVar.f102495b;
        this.f102490c = aVar.f102496c;
        this.f102491d = aVar.f102497d;
        this.f102492e = aVar.f102498e;
        if (aVar.f102499f != null) {
            this.f102493f = new ArrayList<>(aVar.f102499f);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m97399a() {
        return this.f102489b;
    }

    /* JADX INFO: renamed from: b */
    public String m97400b() {
        return this.f102488a;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC13660ke m97401c() {
        return this.f102491d;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<Pair<String, String>> m97402d() {
        return new ArrayList<>(this.f102493f);
    }

    /* JADX INFO: renamed from: e */
    public String m97403e() {
        return this.f102490c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m97404f() {
        return this.f102492e;
    }
}
