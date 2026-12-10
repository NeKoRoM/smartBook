package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class wi0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<tj0> f160541a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21686gs f160542b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final yu1 f160543c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22587uw f160544d;

    public wi0(@NotNull Context context, @NotNull i42<tj0> videoAdInfo, @NotNull C21686gs creativeAssetsProvider, @NotNull yu1 sponsoredAssetProviderCreator, @NotNull C22587uw callToActionAssetProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(creativeAssetsProvider, "creativeAssetsProvider");
        Intrinsics.m151744j(sponsoredAssetProviderCreator, "sponsoredAssetProviderCreator");
        Intrinsics.m151744j(callToActionAssetProvider, "callToActionAssetProvider");
        this.f160541a = videoAdInfo;
        this.f160542b = creativeAssetsProvider;
        this.f160543c = sponsoredAssetProviderCreator;
        this.f160544d = callToActionAssetProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C22061me<?>> m142439a() {
        Object next;
        C21625fs c21625fsM137220b = this.f160541a.m137220b();
        this.f160542b.getClass();
        List<C22061me<?>> listR1 = CollectionsKt.m151143r1(C21686gs.m136795a(c21625fsM137220b));
        for (Pair pair : CollectionsKt.m151045q(new Pair("sponsored", this.f160543c.m143347a()), new Pair("call_to_action", this.f160544d))) {
            String str = (String) pair.getFirst();
            InterfaceC22342qw interfaceC22342qw = (InterfaceC22342qw) pair.getSecond();
            Iterator<T> it = listR1.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((C22061me) next).m138845b(), str));
            if (((C22061me) next) == null) {
                listR1.add(interfaceC22342qw.mo134639a());
            }
        }
        return listR1;
    }
}
