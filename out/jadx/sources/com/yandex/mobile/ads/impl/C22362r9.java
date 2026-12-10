package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r9 */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C22362r9 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m140277a(@Nullable List list) {
        Object next;
        Object obj;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C22730x4) next).m142659a() != EnumC22809y4.f161256c);
        C22730x4 c22730x4 = (C22730x4) next;
        if (c22730x4 == null || (obj = c22730x4.m142660b().get(EnumC22809y4.f161256c.m143076a())) == null) {
            return null;
        }
        return obj.toString();
    }
}
