package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xg */
/* JADX INFO: loaded from: classes12.dex */
public final class C22761xg {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static C22693wg m142769a(@NotNull JSONObject jsonValue) {
        Intrinsics.m151744j(jsonValue, "jsonValue");
        Object objOpt = jsonValue.opt("top");
        String str = objOpt instanceof String ? (String) objOpt : null;
        Object objOpt2 = jsonValue.opt(TtmlNode.RIGHT);
        String str2 = objOpt2 instanceof String ? (String) objOpt2 : null;
        Object objOpt3 = jsonValue.opt(TtmlNode.LEFT);
        String str3 = objOpt3 instanceof String ? (String) objOpt3 : null;
        Object objOpt4 = jsonValue.opt("bottom");
        return new C22693wg(str, str2, str3, objOpt4 instanceof String ? (String) objOpt4 : null);
    }
}
