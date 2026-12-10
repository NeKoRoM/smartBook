package com.unity3d.scar.adapter.common.signals;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class SignalsStorage<T> {

    /* JADX INFO: renamed from: a */
    private final Map f131358a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public Object m119782a(String str) {
        return this.f131358a.get(str);
    }

    /* JADX INFO: renamed from: b */
    public void m119783b(String str, Object obj) {
        this.f131358a.put(str, obj);
    }
}
