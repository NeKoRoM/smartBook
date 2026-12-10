package com.mbridge.msdk.click;

import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16493aj;

/* JADX INFO: renamed from: com.mbridge.msdk.click.o */
/* JADX INFO: loaded from: classes8.dex */
public final class C16205o {
    /* JADX INFO: renamed from: a */
    public static boolean m111696a(String str, CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult) {
        if (campaignEx != null) {
            campaignEx.getLinkType();
        }
        if (!C16493aj.a.m113014b(str)) {
            jumpLoaderResult.setCode(2);
            jumpLoaderResult.setUrl(str);
            return false;
        }
        jumpLoaderResult.setCode(1);
        jumpLoaderResult.setUrl(str);
        jumpLoaderResult.setjumpDone(true);
        return true;
    }
}
