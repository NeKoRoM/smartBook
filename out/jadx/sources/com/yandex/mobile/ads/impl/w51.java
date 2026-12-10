package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class w51 implements x42<v51> {
    @Override // com.yandex.mobile.ads.impl.x42
    /* JADX INFO: renamed from: a */
    public final v51 mo142297a(v32 videoAd, C21625fs creative, mr0 mediaFile, e52 adPodInfo, String str, JSONObject jSONObject) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(creative, "creative");
        Intrinsics.m151744j(mediaFile, "mediaFile");
        Intrinsics.m151744j(adPodInfo, "adPodInfo");
        return new v51(mediaFile.m138947f(), mediaFile.m138949h(), mediaFile.m138945d());
    }
}
