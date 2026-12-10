package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21839j5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22477t2 f154069a;

    @JvmOverloads
    public C21839j5(@NotNull q62 videoDurationHolder, @NotNull C22477t2 adBreakTimingProvider) {
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(adBreakTimingProvider, "adBreakTimingProvider");
        this.f154069a = adBreakTimingProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdPlaybackState m137682a(@NotNull C22458sq instreamAd, @Nullable Object obj) {
        Intrinsics.m151744j(instreamAd, "instreamAd");
        List<C22577uq> listM140811a = instreamAd.m140811a();
        if (listM140811a.isEmpty() || obj == null) {
            AdPlaybackState adPlaybackState = AdPlaybackState.f38783i;
            Intrinsics.m151741g(adPlaybackState);
            return adPlaybackState;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C22577uq> it = listM140811a.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            long jM140931a = this.f154069a.m140931a(it.next().m141649b());
            if (jM140931a == Long.MIN_VALUE) {
                z2 = true;
            } else if (jM140931a != -1) {
                arrayList.add(Long.valueOf(Util.m32936G0(jM140931a)));
            }
        }
        int size = z2 ? arrayList.size() + 1 : arrayList.size();
        long[] jArr = new long[size];
        if (z2) {
            jArr[size - 1] = Long.MIN_VALUE;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            jArr[i3] = ((Number) arrayList.get(i3)).longValue();
        }
        Arrays.sort(jArr, 0, arrayList.size());
        return new AdPlaybackState(obj, Arrays.copyOf(jArr, size));
    }
}
