package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.utils.C12702g;

/* JADX INFO: loaded from: classes6.dex */
public class Partner {
    private final String name;
    private final String version;

    private Partner(String str, String str2) {
        this.name = str;
        this.version = str2;
    }

    public static Partner createPartner(String str, String str2) {
        C12702g.m89612a(str, "Name is null or empty");
        C12702g.m89612a(str2, "Version is null or empty");
        return new Partner(str, str2);
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }
}
