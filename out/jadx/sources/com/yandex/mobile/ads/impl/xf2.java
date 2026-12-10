package com.yandex.mobile.ads.impl;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public abstract class xf2 extends gg2 {

    /* JADX INFO: renamed from: c */
    protected final HashSet<String> f160943c;

    /* JADX INFO: renamed from: d */
    protected final JSONObject f160944d;

    /* JADX INFO: renamed from: e */
    protected final long f160945e;

    public xf2(gg2.InterfaceC21673b interfaceC21673b, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(interfaceC21673b);
        this.f160943c = new HashSet<>(hashSet);
        this.f160944d = jSONObject;
        this.f160945e = j3;
    }
}
