package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.es */
/* JADX INFO: loaded from: classes4.dex */
public class C4337es {

    /* JADX INFO: renamed from: f */
    public static final C4337es f54302f = new C4337es();

    /* JADX INFO: renamed from: a */
    private final C4337es f54303a;

    /* JADX INFO: renamed from: b */
    private final String f54304b;

    /* JADX INFO: renamed from: c */
    private final Map f54305c;

    /* JADX INFO: renamed from: d */
    protected String f54306d;

    /* JADX INFO: renamed from: e */
    protected final List f54307e;

    private C4337es() {
        this.f54303a = null;
        this.f54304b = "";
        this.f54305c = Collections.emptyMap();
        this.f54306d = "";
        this.f54307e = Collections.emptyList();
    }

    public C4337es(String str, Map map, C4337es c4337es) {
        this.f54303a = c4337es;
        this.f54304b = str;
        this.f54305c = Collections.unmodifiableMap(map);
        this.f54307e = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public List m47703a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        ArrayList arrayList = new ArrayList(this.f54307e.size());
        for (C4337es c4337es : this.f54307e) {
            if (str.equalsIgnoreCase(c4337es.m47708c())) {
                arrayList.add(c4337es);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public Map m47704a() {
        return this.f54305c;
    }

    /* JADX INFO: renamed from: b */
    public C4337es m47705b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        if (this.f54307e.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        while (!arrayList.isEmpty()) {
            C4337es c4337es = (C4337es) arrayList.get(0);
            arrayList.remove(0);
            if (str.equalsIgnoreCase(c4337es.m47708c())) {
                return c4337es;
            }
            arrayList.addAll(c4337es.m47706b());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public List m47706b() {
        return Collections.unmodifiableList(this.f54307e);
    }

    /* JADX INFO: renamed from: c */
    public C4337es m47707c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        for (C4337es c4337es : this.f54307e) {
            if (str.equalsIgnoreCase(c4337es.m47708c())) {
                return c4337es;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public String m47708c() {
        return this.f54304b;
    }

    /* JADX INFO: renamed from: d */
    public String m47709d() {
        return this.f54306d;
    }

    public String toString() {
        return "XmlNode{elementName='" + this.f54304b + "', text='" + this.f54306d + "', attributes=" + this.f54305c + '}';
    }
}
