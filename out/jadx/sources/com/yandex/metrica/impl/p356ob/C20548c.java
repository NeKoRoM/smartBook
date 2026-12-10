package com.yandex.metrica.impl.p356ob;

import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C20548c {

    /* JADX INFO: renamed from: a */
    public static final Object f147122a = new Object();

    /* JADX INFO: renamed from: a */
    public static byte[] m131876a(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e3) {
            throw new IllegalStateException("Java VM does not support a standard character set.", e3);
        }
    }
}
