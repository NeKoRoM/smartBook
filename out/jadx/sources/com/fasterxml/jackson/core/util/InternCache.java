package com.fasterxml.jackson.core.util;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class InternCache extends ConcurrentHashMap<String, String> {

    /* JADX INFO: renamed from: c */
    public static final InternCache f69942c = new InternCache();

    /* JADX INFO: renamed from: b */
    private final Object f69943b;

    private InternCache() {
        super(180, 0.8f, 4);
        this.f69943b = new Object();
    }

    /* JADX INFO: renamed from: a */
    public String m62805a(String str) {
        String str2 = get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f69943b) {
                try {
                    if (size() >= 180) {
                        clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String strIntern = str.intern();
        put(strIntern, strIntern);
        return strIntern;
    }
}
