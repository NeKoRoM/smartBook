package com.mbridge.msdk.click;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.click.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16189b {
    /* JADX INFO: renamed from: a */
    public static void m111598a(Context context, CampaignEx campaignEx, String str, JumpLoaderResult jumpLoaderResult, Boolean bool, NativeListener.NativeTrackingListener nativeTrackingListener, List<String> list) {
        C16493aj.m113004a(context, jumpLoaderResult.getUrl(), nativeTrackingListener, campaignEx, list);
    }

    /* JADX INFO: renamed from: a */
    public static void m111599a(Context context, String str, CampaignEx campaignEx, String str2, int i3) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        C16185a.m111528a(context, campaignEx, str, str2, true, false, C16186a.f121945i);
    }
}
