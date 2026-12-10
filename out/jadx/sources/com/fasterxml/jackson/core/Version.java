package com.fasterxml.jackson.core;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Version implements Comparable<Version>, Serializable {

    /* JADX INFO: renamed from: i */
    private static final Version f69525i = new Version(0, 0, 0, null, null, null);

    /* JADX INFO: renamed from: b */
    protected final int f69526b;

    /* JADX INFO: renamed from: c */
    protected final int f69527c;

    /* JADX INFO: renamed from: d */
    protected final int f69528d;

    /* JADX INFO: renamed from: f */
    protected final String f69529f;

    /* JADX INFO: renamed from: g */
    protected final String f69530g;

    /* JADX INFO: renamed from: h */
    protected final String f69531h;

    public Version(int i3, int i4, int i5, String str, String str2, String str3) {
        this.f69526b = i3;
        this.f69527c = i4;
        this.f69528d = i5;
        this.f69531h = str;
        this.f69529f = str2 == null ? "" : str2;
        this.f69530g = str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: c */
    public static Version m62098c() {
        return f69525i;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Version version) {
        if (version == this) {
            return 0;
        }
        int iCompareTo = this.f69529f.compareTo(version.f69529f);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = this.f69530g.compareTo(version.f69530g);
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        int i3 = this.f69526b - version.f69526b;
        if (i3 != 0) {
            return i3;
        }
        int i4 = this.f69527c - version.f69527c;
        return i4 == 0 ? this.f69528d - version.f69528d : i4;
    }

    /* JADX INFO: renamed from: b */
    public boolean m62100b() {
        String str = this.f69531h;
        return str != null && str.length() > 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        Version version = (Version) obj;
        return version.f69526b == this.f69526b && version.f69527c == this.f69527c && version.f69528d == this.f69528d && version.f69530g.equals(this.f69530g) && version.f69529f.equals(this.f69529f);
    }

    public int hashCode() {
        return this.f69530g.hashCode() ^ (((this.f69529f.hashCode() + this.f69526b) - this.f69527c) + this.f69528d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f69526b);
        sb.append('.');
        sb.append(this.f69527c);
        sb.append('.');
        sb.append(this.f69528d);
        if (m62100b()) {
            sb.append('-');
            sb.append(this.f69531h);
        }
        return sb.toString();
    }
}
