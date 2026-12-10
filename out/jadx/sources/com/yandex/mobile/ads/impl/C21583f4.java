package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f4 */
/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class C21583f4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21518e4 f152277a;

    public C21583f4(@NotNull Context context, @NotNull C22577uq adBreak, @NotNull zh0 adPlayerController, @NotNull hf0 imageProvider, @NotNull si0 adViewsHolderManager, @NotNull u42<tj0> playbackEventsListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(adPlayerController, "adPlayerController");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(adViewsHolderManager, "adViewsHolderManager");
        Intrinsics.m151744j(playbackEventsListener, "playbackEventsListener");
        this.f152277a = new C21518e4(context, adBreak, C21836j2.m137675a(adBreak.m141647a().m137185c()), imageProvider, adPlayerController, adViewsHolderManager, playbackEventsListener);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m136082a(@NotNull List videoAdInfoList) {
        Intrinsics.m151744j(videoAdInfoList, "videoAdInfoList");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(videoAdInfoList, 10));
        Iterator it = videoAdInfoList.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f152277a.m135684a((i42) it.next()));
        }
        return arrayList;
    }
}
