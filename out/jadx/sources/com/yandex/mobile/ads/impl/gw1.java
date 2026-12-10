package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class gw1 {

    /* JADX INFO: renamed from: b */
    @Nullable
    private static volatile gw1 f153012b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f153013c = new Object();

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f153014d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f153015a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gw1$a */
    public static final class C21703a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static gw1 m136856a() {
            if (gw1.f153012b == null) {
                synchronized (gw1.f153013c) {
                    try {
                        if (gw1.f153012b == null) {
                            gw1.f153012b = new gw1(0);
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            gw1 gw1Var = gw1.f153012b;
            if (gw1Var != null) {
                return gw1Var;
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    private gw1() {
        this.f153015a = new LinkedHashMap();
    }

    public /* synthetic */ gw1(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final void m136854a(@NotNull hm0 referenceType, @NotNull Object keepingObject) {
        Intrinsics.m151744j(referenceType, "referenceType");
        Intrinsics.m151744j(keepingObject, "keepingObject");
        synchronized (f153013c) {
            Set set = (Set) this.f153015a.get(referenceType);
            if (set != null) {
                set.remove(keepingObject);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m136855b(@NotNull hm0 referenceType, @NotNull Object keepingObject) {
        Intrinsics.m151744j(referenceType, "referenceType");
        Intrinsics.m151744j(keepingObject, "keepingObject");
        synchronized (f153013c) {
            try {
                Set linkedHashSet = (Set) this.f153015a.get(referenceType);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f153015a.put(referenceType, linkedHashSet);
                }
                linkedHashSet.add(keepingObject);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
