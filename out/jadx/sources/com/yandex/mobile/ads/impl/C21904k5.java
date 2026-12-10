package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21904k5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22535u2 f154398a;

    @JvmOverloads
    public C21904k5(@NotNull r62 videoDurationHolder, @NotNull C22535u2 adBreakTimingProvider) {
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(adBreakTimingProvider, "adBreakTimingProvider");
        this.f154398a = adBreakTimingProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdPlaybackState m137927a(@NotNull C22458sq instreamAd, @Nullable Object obj) {
        Intrinsics.m151744j(instreamAd, "instreamAd");
        List<C22577uq> listM140811a = instreamAd.m140811a();
        if (listM140811a.isEmpty() || obj == null) {
            AdPlaybackState adPlaybackState = AdPlaybackState.f77312i;
            Intrinsics.m151741g(adPlaybackState);
            return adPlaybackState;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C22577uq> it = listM140811a.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            long jM141326a = this.f154398a.m141326a(it.next().m141649b());
            if (jM141326a == Long.MIN_VALUE) {
                z2 = true;
            } else if (jM141326a != -1) {
                arrayList.add(Long.valueOf(Util.m73960B0(jM141326a)));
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
