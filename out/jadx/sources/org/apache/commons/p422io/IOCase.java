package org.apache.commons.p422io;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public enum IOCase {
    SENSITIVE("Sensitive", true),
    INSENSITIVE("Insensitive", false),
    SYSTEM("System", FileSystem.m162196d().m162201i());


    /* JADX INFO: renamed from: b */
    private final String f184629b;

    /* JADX INFO: renamed from: c */
    private final transient boolean f184630c;

    IOCase(String str, boolean z2) {
        this.f184629b = str;
        this.f184630c = z2;
    }

    /* JADX INFO: renamed from: j */
    public static IOCase m162233j(IOCase iOCase, IOCase iOCase2) {
        return iOCase != null ? iOCase : iOCase2;
    }

    /* JADX INFO: renamed from: b */
    public int m162234b(String str, String str2) {
        Objects.requireNonNull(str, "str1");
        Objects.requireNonNull(str2, "str2");
        return this.f184630c ? str.compareTo(str2) : str.compareToIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: c */
    public boolean m162235c(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        int length = str2.length();
        return str.regionMatches(!this.f184630c, str.length() - length, str2, 0, length);
    }

    /* JADX INFO: renamed from: d */
    public boolean m162236d(String str, String str2) {
        Objects.requireNonNull(str, "str1");
        Objects.requireNonNull(str2, "str2");
        return this.f184630c ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: e */
    public int m162237e(String str, int i3, String str2) {
        int length = str.length() - str2.length();
        if (length < i3) {
            return -1;
        }
        while (i3 <= length) {
            if (m162238g(str, i3, str2)) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public boolean m162238g(String str, int i3, String str2) {
        return str.regionMatches(!this.f184630c, i3, str2, 0, str2.length());
    }

    /* JADX INFO: renamed from: i */
    public boolean m162239i(String str, String str2) {
        return (str == null || str2 == null || !str.regionMatches(this.f184630c ^ true, 0, str2, 0, str2.length())) ? false : true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f184629b;
    }
}
