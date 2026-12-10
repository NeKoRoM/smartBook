package com.iab.omid.library.corpmailru.adsession;

import com.iab.omid.library.corpmailru.p206d.C12741e;

/* JADX INFO: loaded from: classes3.dex */
public class Partner {
    private final String name;
    private final String version;

    private Partner(String str, String str2) {
        this.name = str;
        this.version = str2;
    }

    public static Partner createPartner(String str, String str2) {
        C12741e.m89798a(str, "Name is null or empty");
        C12741e.m89798a(str2, "Version is null or empty");
        return new Partner(str, str2);
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }
}
