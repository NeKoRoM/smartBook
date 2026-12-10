package com.dynatrace.android.agent.conf;

/* JADX INFO: loaded from: classes6.dex */
public enum InstrumentationFlavor {
    PLAIN("pl"),
    XAMARIN("xm"),
    CORDOVA("cd"),
    FLUTTER("fl"),
    REACT_NATIVE("rn");


    /* JADX INFO: renamed from: b */
    private String f68649b;

    InstrumentationFlavor(String str) {
        this.f68649b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m61124a() {
        return this.f68649b;
    }
}
