package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class zj0 implements x42<tj0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22645vq f161930a;

    /* JADX INFO: renamed from: b */
    private final long f161931b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final xs1 f161932c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final h42 f161933d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final uh0 f161934e;

    public zj0(@NotNull C22645vq adBreakPosition, long j3, @NotNull xs1 skipInfoParser, @NotNull h42 videoAdIdProvider, @NotNull uh0 instreamAdInfoProvider) {
        Intrinsics.m151744j(adBreakPosition, "adBreakPosition");
        Intrinsics.m151744j(skipInfoParser, "skipInfoParser");
        Intrinsics.m151744j(videoAdIdProvider, "videoAdIdProvider");
        Intrinsics.m151744j(instreamAdInfoProvider, "instreamAdInfoProvider");
        this.f161930a = adBreakPosition;
        this.f161931b = j3;
        this.f161932c = skipInfoParser;
        this.f161933d = videoAdIdProvider;
        this.f161934e = instreamAdInfoProvider;
    }

    @Override // com.yandex.mobile.ads.impl.x42
    /* JADX INFO: renamed from: a */
    public final tj0 mo142297a(v32 videoAd, C21625fs creative, mr0 vastMediaFile, e52 adPodInfo, String str, JSONObject jSONObject) {
        Object next;
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(creative, "creative");
        Intrinsics.m151744j(vastMediaFile, "vastMediaFile");
        Intrinsics.m151744j(adPodInfo, "adPodInfo");
        t52 t52VarM142821a = this.f161932c.m142821a(creative);
        lj0 lj0Var = new lj0(this.f161930a, vastMediaFile.m138947f(), vastMediaFile.m138949h(), vastMediaFile.m138945d(), vastMediaFile.m138946e(), Integer.valueOf(vastMediaFile.m138943b()), vastMediaFile.m138942a());
        List<mr0> listM136447g = creative.m136447g();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM136447g, 10));
        for (mr0 mr0Var : listM136447g) {
            arrayList.add(new lj0(this.f161930a, mr0Var.m138947f(), mr0Var.m138949h(), mr0Var.m138945d(), mr0Var.m138946e(), Integer.valueOf(mr0Var.m138943b()), mr0Var.m138942a()));
        }
        long jM136444d = creative.m136444d();
        h42 h42Var = this.f161933d;
        long j3 = this.f161931b;
        h42Var.getClass();
        String strM136898a = h42.m136898a(j3, adPodInfo, videoAd);
        this.f161934e.getClass();
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(creative, "creative");
        Iterator<T> it = videoAd.m141885l().m135226a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((b40) next).m134195a(), "bannerId"));
        b40 b40Var = (b40) next;
        return new tj0(strM136898a, lj0Var, arrayList, adPodInfo, t52VarM142821a, new sh0(videoAd.m141880g(), creative.m136446f(), b40Var != null ? b40Var.m134196b() : null, str), jSONObject, jM136444d);
    }
}
