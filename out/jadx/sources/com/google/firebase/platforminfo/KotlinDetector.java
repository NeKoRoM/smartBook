package com.google.firebase.platforminfo;

import kotlin.KotlinVersion;

/* JADX INFO: loaded from: classes5.dex */
public final class KotlinDetector {
    /* JADX INFO: renamed from: a */
    public static String m86375a() {
        try {
            return KotlinVersion.CURRENT.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
