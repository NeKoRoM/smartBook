package com.json;

import com.unity3d.services.UnityAdsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.vn */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/vn;", "", "", "a", "Ljava/lang/String;", "baseControllerUrl", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14185vn {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String baseControllerUrl;

    public C14185vn(@NotNull String baseControllerUrl) {
        Intrinsics.m151744j(baseControllerUrl, "baseControllerUrl");
        this.baseControllerUrl = baseControllerUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m98727a() {
        String str = this.baseControllerUrl;
        String strSubstring = str.substring(0, StringsKt.m158051s0(str, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, 0, false, 6, null));
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
