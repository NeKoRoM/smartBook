package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class m42<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a62 f155383a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final b32 f155384b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final k42<T> f155385c;

    public /* synthetic */ m42(Context context, x42 x42Var) {
        this(context, x42Var, new a62(), new b32(context), new k42(x42Var));
    }

    @JvmOverloads
    public m42(@NotNull Context context, @NotNull x42<T> playbackInfoCreator, @NotNull a62 videoAdsOrderFilter, @NotNull b32 vastVideoAdsDataProvider, @NotNull k42<T> videoAdInfoCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(playbackInfoCreator, "playbackInfoCreator");
        Intrinsics.m151744j(videoAdsOrderFilter, "videoAdsOrderFilter");
        Intrinsics.m151744j(vastVideoAdsDataProvider, "vastVideoAdsDataProvider");
        Intrinsics.m151744j(videoAdInfoCreator, "videoAdInfoCreator");
        this.f155383a = videoAdsOrderFilter;
        this.f155384b = vastVideoAdsDataProvider;
        this.f155385c = videoAdInfoCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m138804a(@NotNull List videoAds) {
        List listD1;
        Intrinsics.m151744j(videoAds, "videoAds");
        this.f155383a.getClass();
        Intrinsics.m151744j(videoAds, "videoAds");
        if (!(videoAds instanceof Collection) || !videoAds.isEmpty()) {
            Iterator<T> it = videoAds.iterator();
            while (true) {
                if (!it.hasNext()) {
                    listD1 = CollectionsKt.m151137o1(videoAds);
                    break;
                }
                if (((v32) it.next()).m141882i() != null) {
                    ArrayList arrayList = new ArrayList();
                    for (T t2 : videoAds) {
                        if (((v32) t2).m141882i() != null) {
                            arrayList.add(t2);
                        }
                    }
                    listD1 = CollectionsKt.m151116d1(arrayList, new z52());
                    break;
                }
            }
        } else {
            listD1 = CollectionsKt.m151137o1(videoAds);
            break;
        }
        ArrayList arrayListM134179a = this.f155384b.m134179a(listD1);
        int size = arrayListM134179a.size();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayListM134179a, 10));
        int i3 = 0;
        for (Object obj : arrayListM134179a) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            arrayList2.add(this.f155385c.m137926a((a32) obj, size, i3));
            i3 = i4;
        }
        return arrayList2;
    }
}
