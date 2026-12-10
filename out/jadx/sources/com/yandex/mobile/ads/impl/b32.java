package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.C13467f5;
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
public final class b32 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final pr0 f150191a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final nu1 f150192b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22291q4 f150193c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22545u8 f150194d;

    public /* synthetic */ b32(Context context) {
        this(context, new pr0(context), new nu1(), new C22291q4(), new C22545u8());
    }

    public b32(@NotNull Context context, @NotNull pr0 mediaFileProvider, @NotNull nu1 socialAdInfoProvider, @NotNull C22291q4 adInfoProvider, @NotNull C22545u8 adTuneInfoProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediaFileProvider, "mediaFileProvider");
        Intrinsics.m151744j(socialAdInfoProvider, "socialAdInfoProvider");
        Intrinsics.m151744j(adInfoProvider, "adInfoProvider");
        Intrinsics.m151744j(adTuneInfoProvider, "adTuneInfoProvider");
        this.f150191a = mediaFileProvider;
        this.f150192b = socialAdInfoProvider;
        this.f150193c = adInfoProvider;
        this.f150194d = adTuneInfoProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m134179a(@NotNull List videoAds) {
        mr0 mr0VarM139857a;
        Object next;
        Object next2;
        Intrinsics.m151744j(videoAds, "videoAds");
        ArrayList arrayList = new ArrayList();
        Iterator it = videoAds.iterator();
        while (it.hasNext()) {
            v32 v32Var = (v32) it.next();
            C21625fs c21625fs = (C21625fs) CollectionsKt.m151152w0(v32Var.m141878e());
            Object a32Var = null;
            if (c21625fs != null && (mr0VarM139857a = this.f150191a.m139857a(c21625fs)) != null) {
                d42 videoAdExtensions = v32Var.m141885l();
                this.f150192b.getClass();
                Intrinsics.m151744j(videoAdExtensions, "videoAdExtensions");
                Iterator<T> it2 = videoAdExtensions.m135226a().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    b40 b40Var = (b40) next;
                    if (Intrinsics.m151739e(b40Var.m134195a(), "social_ad_info") && b40Var.m134196b().length() > 0) {
                        break;
                    }
                }
                b40 b40Var2 = (b40) next;
                String strM134196b = b40Var2 != null ? b40Var2.m134196b() : null;
                mu1 mu1Var = strM134196b != null ? new mu1(strM134196b) : null;
                this.f150193c.getClass();
                String strM139949a = C22291q4.m139949a(videoAdExtensions);
                this.f150193c.getClass();
                Intrinsics.m151744j(videoAdExtensions, "videoAdExtensions");
                String strM139949a2 = C22291q4.m139949a(videoAdExtensions);
                JSONObject jSONObjectM136761a = strM139949a2 != null ? gm0.m136761a(strM139949a2) : null;
                this.f150194d.getClass();
                Intrinsics.m151744j(videoAdExtensions, "videoAdExtensions");
                Iterator<T> it3 = videoAdExtensions.m135226a().iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!Intrinsics.m151739e(((b40) next2).m134195a(), "AdTune"));
                b40 b40Var3 = (b40) next2;
                String strM134196b2 = b40Var3 != null ? b40Var3.m134196b() : null;
                JSONObject jSONObjectM136761a2 = strM134196b2 != null ? gm0.m136761a(strM134196b2) : null;
                if (jSONObjectM136761a2 != null) {
                    boolean z2 = jSONObjectM136761a2.optInt(C13467f5.f100134u, 0) == 1;
                    String strOptString = jSONObjectM136761a2.optString("token");
                    Intrinsics.m151743i(strOptString, "optString(...)");
                    String strOptString2 = jSONObjectM136761a2.optString("advertiserInfo");
                    Intrinsics.m151743i(strOptString2, "optString(...)");
                    a32Var = new C22488t8(strOptString, strOptString2, z2);
                }
                a32Var = new a32(v32Var, c21625fs, mr0VarM139857a, mu1Var, strM139949a, jSONObjectM136761a, a32Var);
            }
            if (a32Var != null) {
                arrayList.add(a32Var);
            }
        }
        return arrayList;
    }
}
