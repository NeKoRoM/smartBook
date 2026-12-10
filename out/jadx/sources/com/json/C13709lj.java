package com.json;

import com.json.mediationsdk.impressionData.ImpressionDataListener;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.lj */
/* JADX INFO: loaded from: classes2.dex */
public class C13709lj {

    /* JADX INFO: renamed from: c */
    private static C13709lj f101135c;

    /* JADX INFO: renamed from: a */
    private final HashSet<ImpressionDataListener> f101136a = new HashSet<>();

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<String, List<String>> f101137b = new ConcurrentHashMap<>();

    C13709lj() {
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C13709lj m95904b() {
        try {
            if (f101135c == null) {
                f101135c = new C13709lj();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f101135c;
    }

    /* JADX INFO: renamed from: a */
    public HashSet<ImpressionDataListener> m95905a() {
        return this.f101136a;
    }

    /* JADX INFO: renamed from: a */
    public void m95906a(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f101136a.add(impressionDataListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m95907a(String str, List<String> list) {
        this.f101137b.put(str, list);
    }

    /* JADX INFO: renamed from: b */
    public void m95908b(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f101136a.remove(impressionDataListener);
        }
    }

    /* JADX INFO: renamed from: c */
    public ConcurrentHashMap<String, List<String>> m95909c() {
        return this.f101137b;
    }

    /* JADX INFO: renamed from: d */
    public void m95910d() {
        synchronized (this) {
            this.f101136a.clear();
        }
    }
}
