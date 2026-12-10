package com.mbridge.msdk.video.module.p334a.p335a;

import android.net.Uri;
import android.text.TextUtils;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.module.p336b.C17383b;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.p340b.C17513c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.d */
/* JADX INFO: loaded from: classes13.dex */
public class C17370d extends C17377k {
    public C17370d(CampaignEx campaignEx, C17520a c17520a, C17513c c17513c, String str, String str2, InterfaceC17366a interfaceC17366a, int i3, boolean z2) {
        super(campaignEx, c17520a, c17513c, str, str2, interfaceC17366a, i3, z2);
    }

    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17377k, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    /* JADX INFO: renamed from: a */
    public void mo115024a(int i3, Object obj) {
        super.mo115024a(i3, obj);
        if (this.f126635a) {
            try {
                CampaignEx campaignEx = this.f126636b;
                if (campaignEx != null && campaignEx.getDynamicTempCode() == 5) {
                    m115489b(obj.toString());
                }
            } catch (Exception unused) {
            }
            if (i3 != 105 && i3 != 106 && i3 != 113) {
                if (i3 == 122) {
                    m115481a();
                    return;
                }
                switch (i3) {
                    case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                        m115488b(2);
                        m115482a(2);
                        break;
                    case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
                        m115488b(1);
                        m115482a(1);
                        break;
                    case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
                        m115482a(1);
                        break;
                }
            }
            C17383b.m115511d(C16315c.m112030m().m111984c(), this.f126636b);
            if (i3 != 105) {
                String noticeUrl = this.f126636b.getNoticeUrl();
                if (!TextUtils.isEmpty(noticeUrl)) {
                    if (noticeUrl.contains(C16393a.f123089m)) {
                        noticeUrl = noticeUrl.replace(C16393a.f123089m + C14170v8.i.f104242b + Uri.parse(noticeUrl).getQueryParameter(C16393a.f123089m), C16393a.f123089m + "=2");
                    } else {
                        noticeUrl = noticeUrl + C14170v8.i.f104244c + C16393a.f123089m + "=2";
                    }
                }
                C16185a.m111528a(C16315c.m112030m().m111984c(), this.f126636b, this.f126641g, noticeUrl, true, false, C16186a.f121945i);
            }
        }
    }
}
