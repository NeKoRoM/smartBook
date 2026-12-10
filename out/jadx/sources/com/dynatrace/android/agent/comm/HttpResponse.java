package com.dynatrace.android.agent.comm;

import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class HttpResponse {

    /* JADX INFO: renamed from: a */
    public final int f68557a;

    /* JADX INFO: renamed from: b */
    public final String f68558b;

    /* JADX INFO: renamed from: c */
    public final String f68559c;

    /* JADX INFO: renamed from: d */
    public final Map f68560d;

    public HttpResponse(int i3, String str, String str2, Map map) {
        this.f68557a = i3;
        this.f68558b = str;
        this.f68559c = str2;
        this.f68560d = map;
    }

    /* JADX INFO: renamed from: a */
    public boolean m61072a() {
        int i3 = this.f68557a;
        return i3 >= 200 && i3 <= 299;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) obj;
        if (this.f68557a != httpResponse.f68557a) {
            return false;
        }
        String str = this.f68558b;
        if (str == null ? httpResponse.f68558b != null : !str.equals(httpResponse.f68558b)) {
            return false;
        }
        String str2 = this.f68559c;
        String str3 = httpResponse.f68559c;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }
}
