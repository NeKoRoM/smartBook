package com.google.firebase.platforminfo;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class GlobalLibraryVersionRegistrar {

    /* JADX INFO: renamed from: b */
    private static volatile GlobalLibraryVersionRegistrar f91834b;

    /* JADX INFO: renamed from: a */
    private final Set f91835a = new HashSet();

    GlobalLibraryVersionRegistrar() {
    }

    /* JADX INFO: renamed from: a */
    public static GlobalLibraryVersionRegistrar m86373a() {
        GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar = f91834b;
        if (globalLibraryVersionRegistrar == null) {
            synchronized (GlobalLibraryVersionRegistrar.class) {
                try {
                    globalLibraryVersionRegistrar = f91834b;
                    if (globalLibraryVersionRegistrar == null) {
                        globalLibraryVersionRegistrar = new GlobalLibraryVersionRegistrar();
                        f91834b = globalLibraryVersionRegistrar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return globalLibraryVersionRegistrar;
    }

    /* JADX INFO: renamed from: b */
    Set m86374b() {
        Set setUnmodifiableSet;
        synchronized (this.f91835a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f91835a);
        }
        return setUnmodifiableSet;
    }
}
