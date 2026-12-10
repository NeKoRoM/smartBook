package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.ic */
/* JADX INFO: loaded from: classes12.dex */
public class C4469ic implements Comparable {

    /* JADX INFO: renamed from: a */
    private final String f55203a;

    /* JADX INFO: renamed from: b */
    private final String f55204b;

    /* JADX INFO: renamed from: c */
    private final boolean f55205c;

    /* JADX INFO: renamed from: d */
    private final C4507je f55206d;

    C4469ic(String str, String str2, boolean z2, C4507je c4507je) {
        this.f55203a = str;
        this.f55204b = str2;
        this.f55205c = z2;
        this.f55206d = c4507je;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C4469ic c4469ic) {
        return this.f55204b.compareToIgnoreCase(c4469ic.f55204b);
    }

    /* JADX INFO: renamed from: a */
    public String m48798a() {
        return this.f55204b;
    }

    /* JADX INFO: renamed from: b */
    public List m48799b() {
        List listM49036l = this.f55206d.m49036l();
        return (listM49036l == null || listM49036l.isEmpty()) ? Collections.singletonList(this.f55203a) : listM49036l;
    }

    /* JADX INFO: renamed from: c */
    public String m48800c() {
        return this.f55203a;
    }

    /* JADX INFO: renamed from: d */
    public C4507je m48801d() {
        return this.f55206d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4469ic c4469ic = (C4469ic) obj;
        String str = this.f55203a;
        if (str == null ? c4469ic.f55203a != null : !str.equals(c4469ic.f55203a)) {
            return false;
        }
        String str2 = this.f55204b;
        if (str2 == null ? c4469ic.f55204b == null : str2.equals(c4469ic.f55204b)) {
            return this.f55205c == c4469ic.f55205c;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f55203a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f55204b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f55205c ? 1 : 0);
    }
}
