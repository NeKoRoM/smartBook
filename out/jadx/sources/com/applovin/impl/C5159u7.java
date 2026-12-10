package com.applovin.impl;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.u7 */
/* JADX INFO: loaded from: classes11.dex */
public class C5159u7 {

    /* JADX INFO: renamed from: b */
    private final String f59423b;

    /* JADX INFO: renamed from: c */
    private final Map f59424c;

    /* JADX INFO: renamed from: a */
    private final String f59422a = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: d */
    private final long f59425d = System.currentTimeMillis();

    public C5159u7(String str, Map map) {
        this.f59423b = str;
        this.f59424c = map;
    }

    /* JADX INFO: renamed from: a */
    public long m52846a() {
        return this.f59425d;
    }

    /* JADX INFO: renamed from: b */
    public String m52847b() {
        return this.f59422a;
    }

    /* JADX INFO: renamed from: c */
    public String m52848c() {
        return this.f59423b;
    }

    /* JADX INFO: renamed from: d */
    public Map m52849d() {
        return this.f59424c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C5159u7 c5159u7 = (C5159u7) obj;
        if (this.f59425d == c5159u7.f59425d && Objects.equals(this.f59423b, c5159u7.f59423b) && Objects.equals(this.f59424c, c5159u7.f59424c)) {
            return Objects.equals(this.f59422a, c5159u7.f59422a);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f59423b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.f59424c;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        long j3 = this.f59425d;
        int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str2 = this.f59422a;
        return i3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Event{name='" + this.f59423b + "', id='" + this.f59422a + "', creationTimestampMillis=" + this.f59425d + ", parameters=" + this.f59424c + '}';
    }
}
