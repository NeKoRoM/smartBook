package com.google.firebase.database.core;

import com.google.firebase.emulators.EmulatedServiceSettings;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class RepoInfo {

    /* JADX INFO: renamed from: a */
    public String f90441a;

    /* JADX INFO: renamed from: b */
    public boolean f90442b;

    /* JADX INFO: renamed from: c */
    public String f90443c;

    /* JADX INFO: renamed from: d */
    public String f90444d;

    /* JADX INFO: renamed from: a */
    public void m84292a(EmulatedServiceSettings emulatedServiceSettings) {
        if (emulatedServiceSettings == null) {
            return;
        }
        String str = emulatedServiceSettings.m84950a() + StringUtils.PROCESS_POSTFIX_DELIMITER + emulatedServiceSettings.m84951b();
        this.f90441a = str;
        this.f90444d = str;
        this.f90442b = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RepoInfo.class != obj.getClass()) {
            return false;
        }
        RepoInfo repoInfo = (RepoInfo) obj;
        if (this.f90442b == repoInfo.f90442b && this.f90441a.equals(repoInfo.f90441a)) {
            return this.f90443c.equals(repoInfo.f90443c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f90441a.hashCode() * 31) + (this.f90442b ? 1 : 0)) * 31) + this.f90443c.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("http");
        sb.append(this.f90442b ? "s" : "");
        sb.append("://");
        sb.append(this.f90441a);
        return sb.toString();
    }
}
