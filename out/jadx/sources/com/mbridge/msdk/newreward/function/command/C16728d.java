package com.mbridge.msdk.newreward.function.command;

import com.mbridge.msdk.newreward.p288a.C16673e;
import java.util.HashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.d */
/* JADX INFO: loaded from: classes7.dex */
public class C16728d {

    /* JADX INFO: renamed from: a */
    private static volatile C16728d f124631a;

    /* JADX INFO: renamed from: b */
    private HashMap<String, C16673e> f124632b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private C16727c f124633c;

    private C16728d() {
    }

    /* JADX INFO: renamed from: a */
    public static C16728d m114020a() {
        if (f124631a == null) {
            synchronized (C16728d.class) {
                try {
                    if (f124631a == null) {
                        f124631a = new C16728d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f124631a;
    }

    /* JADX INFO: renamed from: a */
    public final C16673e m114021a(String str) {
        return this.f124632b.get(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m114022a(C16673e c16673e) {
        if (this.f124632b.get(c16673e.m113662G()) == null) {
            this.f124632b.put(c16673e.m113662G(), c16673e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114023a(C16727c c16727c) {
        this.f124633c = c16727c;
    }

    /* JADX INFO: renamed from: b */
    public final C16727c m114024b() {
        return this.f124633c;
    }

    /* JADX INFO: renamed from: b */
    public final void m114025b(String str) {
        this.f124632b.remove(str);
    }
}
