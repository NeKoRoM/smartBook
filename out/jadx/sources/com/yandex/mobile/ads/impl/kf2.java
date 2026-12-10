package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.playback.model.AdPodInfo;
import com.yandex.mobile.ads.video.playback.model.MediaFile;
import com.yandex.mobile.ads.video.playback.model.SkipInfo;
import com.yandex.mobile.ads.video.playback.model.VideoAd;
import com.yandex.mobile.ads.video.playback.model.VideoAdInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class kf2 implements VideoAd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tj0 f154648a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final j42 f154649b;

    public kf2(@NotNull tj0 videoAd, @NotNull j42 videoAdInfoConverter) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(videoAdInfoConverter, "videoAdInfoConverter");
        this.f154648a = videoAd;
        this.f154649b = videoAdInfoConverter;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kf2)) {
            return false;
        }
        kf2 kf2Var = (kf2) obj;
        return Intrinsics.m151739e(this.f154648a, kf2Var.f154648a) && Intrinsics.m151739e(this.f154649b, kf2Var.f154649b);
    }

    @Override // com.yandex.mobile.ads.video.playback.model.VideoAd
    @NotNull
    public final VideoAdInfo getAdInfo() {
        j42 j42Var = this.f154649b;
        sh0 instreamAdInfo = this.f154648a.m141109a();
        j42Var.getClass();
        Intrinsics.m151744j(instreamAdInfo, "instreamAdInfo");
        return new VideoAdInfo(instreamAdInfo.m140727a(), instreamAdInfo.m140729c(), instreamAdInfo.m140728b(), instreamAdInfo.m140730d());
    }

    @Override // com.yandex.mobile.ads.video.playback.model.VideoAd
    @NotNull
    public final AdPodInfo getAdPodInfo() {
        return new gd2(this.f154648a.m141110b());
    }

    @Override // com.yandex.mobile.ads.video.playback.model.VideoAd
    public final long getDuration() {
        return this.f154648a.m141111c();
    }

    @Override // com.yandex.mobile.ads.video.playback.model.VideoAd
    @Nullable
    public final String getInfo() {
        return this.f154648a.m141109a().m140730d();
    }

    @Override // com.yandex.mobile.ads.video.playback.model.VideoAd
    @NotNull
    public final MediaFile getMediaFile() {
        return new ke2(this.f154648a.m141114f());
    }

    @Override // com.yandex.mobile.ads.video.playback.model.VideoAd
    @NotNull
    public final List<MediaFile> getMediaFiles() {
        List<lj0> listM141113e = this.f154648a.m141113e();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM141113e, 10));
        Iterator<T> it = listM141113e.iterator();
        while (it.hasNext()) {
            arrayList.add(new ke2((lj0) it.next()));
        }
        return arrayList;
    }

    @Override // com.yandex.mobile.ads.video.playback.model.VideoAd
    @Nullable
    public final SkipInfo getSkipInfo() {
        t52 t52VarM141115g = this.f154648a.m141115g();
        if (t52VarM141115g != null) {
            return new bf2(t52VarM141115g);
        }
        return null;
    }

    public final int hashCode() {
        return this.f154649b.hashCode() + (this.f154648a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "YandexVideoAd(videoAd=" + this.f154648a + ", videoAdInfoConverter=" + this.f154649b + ")";
    }
}
