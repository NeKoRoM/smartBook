package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class b51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final os0 f150209a = new os0();

    /* JADX INFO: renamed from: a */
    public final boolean m134219a(@NotNull rz0 nativeAdBlock) {
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        List<fz0> listM140599e = nativeAdBlock.m140588c().m140599e();
        ArrayList arrayList = new ArrayList();
        for (fz0 fz0Var : listM140599e) {
            this.f150209a.getClass();
            CollectionsKt.m151060E(arrayList, os0.m139533a(fz0Var));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u32 u32VarM138963c = ((ms0) it.next()).m138963c();
            List<i42<v51>> listM141351b = u32VarM138963c != null ? u32VarM138963c.m141351b() : null;
            if (listM141351b == null) {
                listM141351b = CollectionsKt.m151042n();
            }
            CollectionsKt.m151060E(arrayList2, listM141351b);
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!((i42) it2.next()).m137225g().m141877d().isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }
}
