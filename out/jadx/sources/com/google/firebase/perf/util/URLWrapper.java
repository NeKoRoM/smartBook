package com.google.firebase.perf.util;

import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class URLWrapper {

    /* JADX INFO: renamed from: a */
    private final URL f91722a;

    public URLWrapper(URL url) {
        this.f91722a = url;
    }

    /* JADX INFO: renamed from: a */
    public URLConnection m86094a() {
        return this.f91722a.openConnection();
    }

    public String toString() {
        return this.f91722a.toString();
    }
}
