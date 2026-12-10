package com.google.firebase.database.connection;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URI;

/* JADX INFO: loaded from: classes10.dex */
public class HostInfo {

    /* JADX INFO: renamed from: a */
    private final String f90147a;

    /* JADX INFO: renamed from: b */
    private final String f90148b;

    /* JADX INFO: renamed from: c */
    private final boolean f90149c;

    public HostInfo(String str, String str2, boolean z2) {
        this.f90147a = str;
        this.f90148b = str2;
        this.f90149c = z2;
    }

    /* JADX INFO: renamed from: a */
    public static URI m83932a(String str, boolean z2, String str2, String str3) {
        String str4 = (z2 ? "wss" : "ws") + "://" + str + "/.ws?ns=" + str2 + C14170v8.i.f104244c + "v" + C14170v8.i.f104242b + CampaignEx.CLICKMODE_ON;
        if (str3 != null) {
            str4 = str4 + "&ls=" + str3;
        }
        return URI.create(str4);
    }

    /* JADX INFO: renamed from: b */
    public String m83933b() {
        return this.f90147a;
    }

    /* JADX INFO: renamed from: c */
    public String m83934c() {
        return this.f90148b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m83935d() {
        return this.f90149c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("http");
        sb.append(this.f90149c ? "s" : "");
        sb.append("://");
        sb.append(this.f90147a);
        return sb.toString();
    }
}
