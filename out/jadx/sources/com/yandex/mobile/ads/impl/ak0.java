package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class ak0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21686gs f149973a;

    public ak0(@NotNull C21686gs creativeAssetsProvider) {
        Intrinsics.m151744j(creativeAssetsProvider, "creativeAssetsProvider");
        this.f149973a = creativeAssetsProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final j62 m134008a(@NotNull C21625fs creative, @Nullable String str) {
        Object next;
        List listN;
        Intrinsics.m151744j(creative, "creative");
        this.f149973a.getClass();
        Iterator it = C21686gs.m136795a(creative).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((C22061me) next).m138845b(), str));
        C22061me c22061me = (C22061me) next;
        fn0 fn0VarM138844a = c22061me != null ? c22061me.m138844a() : null;
        if (fn0VarM138844a != null) {
            return new j62(fn0VarM138844a.m136250e(), CollectionsKt.m151046r(fn0VarM138844a.m136249d()));
        }
        String strM136442b = creative.m136442b();
        List list = (List) ((LinkedHashMap) creative.mo136078a()).get("clickTracking");
        if (list == null || (listN = CollectionsKt.m151142r0(list)) == null) {
            listN = CollectionsKt.m151042n();
        }
        return new j62(strM136442b, listN);
    }
}
