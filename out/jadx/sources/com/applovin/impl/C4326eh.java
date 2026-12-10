package com.applovin.impl;

import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.eh */
/* JADX INFO: loaded from: classes4.dex */
public class C4326eh {

    /* JADX INFO: renamed from: a */
    private final String f54250a;

    /* JADX INFO: renamed from: b */
    private Map f54251b;

    private C4326eh(String str, Map map) {
        this.f54250a = str;
        this.f54251b = map;
    }

    /* JADX INFO: renamed from: a */
    public static C4326eh m47630a(String str) {
        return m47631a(str, null);
    }

    /* JADX INFO: renamed from: a */
    public static C4326eh m47631a(String str, Map map) {
        return new C4326eh(str, map);
    }

    /* JADX INFO: renamed from: a */
    public Map m47632a() {
        return this.f54251b;
    }

    /* JADX INFO: renamed from: b */
    public String m47633b() {
        return this.f54250a;
    }

    public String toString() {
        return "PendingReward{result='" + this.f54250a + "'params='" + this.f54251b + "'}";
    }
}
