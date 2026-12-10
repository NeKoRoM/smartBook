package com.applovin.impl;

import com.json.C14170v8;

/* JADX INFO: renamed from: com.applovin.impl.kj */
/* JADX INFO: loaded from: classes4.dex */
public final class C4549kj {

    /* JADX INFO: renamed from: c */
    public static final C4549kj f55885c = new C4549kj(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f55886a;

    /* JADX INFO: renamed from: b */
    public final long f55887b;

    public C4549kj(long j3, long j4) {
        this.f55886a = j3;
        this.f55887b = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4549kj.class != obj.getClass()) {
            return false;
        }
        C4549kj c4549kj = (C4549kj) obj;
        return this.f55886a == c4549kj.f55886a && this.f55887b == c4549kj.f55887b;
    }

    public int hashCode() {
        return (((int) this.f55886a) * 31) + ((int) this.f55887b);
    }

    public String toString() {
        return "[timeUs=" + this.f55886a + ", position=" + this.f55887b + C14170v8.i.f104248e;
    }
}
