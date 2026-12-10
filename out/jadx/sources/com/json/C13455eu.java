package com.json;

import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.eu */
/* JADX INFO: loaded from: classes7.dex */
public class C13455eu {

    /* JADX INFO: renamed from: b */
    private int f100075b = 4;

    /* JADX INFO: renamed from: c */
    private int f100076c = 4;

    /* JADX INFO: renamed from: a */
    private HashMap<String, Boolean> f100074a = new a();

    /* JADX INFO: renamed from: com.ironsource.eu$a */
    class a extends HashMap<String, Boolean> {
        a() {
            put(C13588if.f100689k, Boolean.valueOf(C13455eu.this.f100075b == 0));
            put(C13588if.f100690l, Boolean.valueOf(C13455eu.this.f100076c == 0));
            Boolean bool = Boolean.FALSE;
            put(C13588if.f100691m, bool);
            put(C13588if.f100692n, bool);
        }
    }

    C13455eu() {
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m94501a() {
        return new JSONObject(this.f100074a);
    }

    /* JADX INFO: renamed from: a */
    void m94502a(String str, int i3, boolean z2) {
        boolean z3 = false;
        if (this.f100074a.containsKey(str)) {
            this.f100074a.put(str, Boolean.valueOf(i3 == 0));
        }
        this.f100074a.put(C13588if.f100691m, Boolean.valueOf(z2));
        if ((this.f100074a.get(C13588if.f100690l).booleanValue() || this.f100074a.get(C13588if.f100689k).booleanValue()) && this.f100074a.get(C13588if.f100691m).booleanValue()) {
            z3 = true;
        }
        this.f100074a.put(C13588if.f100692n, Boolean.valueOf(z3));
    }
}
