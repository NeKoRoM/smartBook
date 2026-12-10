package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class w52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160419a;

    public w52(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f160419a = applicationContext;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map m142298a(@NotNull LinkedHashMap rawEvents, @Nullable z92 z92Var) {
        Map mapF;
        List<String> listM143529a;
        List list;
        Map map;
        Intrinsics.m151744j(rawEvents, "rawEvents");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(this.f160419a);
        if (un1VarM142488a != null) {
            map = rawEvents;
            if (!un1VarM142488a.m141519X()) {
                mapF = MapsKt.m151205F(rawEvents);
                if (z92Var != null) {
                    listM143529a = z92Var.m143529a();
                } else {
                    listM143529a = null;
                }
                list = (List) mapF.get("impression");
                if (listM143529a != null) {
                    mapF.put("impression", listM143529a);
                } else {
                    mapF.remove("impression");
                }
                if (list != null) {
                    mapF.put("render_impression", list);
                    map = mapF;
                } else {
                    mapF.remove("render_impression");
                    map = mapF;
                }
            }
        } else {
            mapF = MapsKt.m151205F(rawEvents);
            if (z92Var != null) {
                listM143529a = z92Var.m143529a();
            } else {
                listM143529a = null;
            }
            list = (List) mapF.get("impression");
            if (listM143529a != null) {
                mapF.put("impression", listM143529a);
            } else {
                mapF.remove("impression");
            }
            if (list != null) {
                mapF.put("render_impression", list);
                map = mapF;
            } else {
                mapF.remove("render_impression");
                map = mapF;
            }
        }
        return map;
    }
}
