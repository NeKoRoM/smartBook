package com.mbridge.msdk.video.module.p334a.p335a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.p340b.C17513c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.h */
/* JADX INFO: loaded from: classes13.dex */
public final class C17374h extends C17377k {
    public C17374h(CampaignEx campaignEx, C17520a c17520a, C17513c c17513c, String str, String str2, InterfaceC17366a interfaceC17366a, int i3, boolean z2) {
        super(campaignEx, c17520a, c17513c, str, str2, interfaceC17366a, i3, z2);
    }

    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17377k, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    /* JADX INFO: renamed from: a */
    public final void mo115024a(int i3, Object obj) {
        if (i3 == 100) {
            m115494g();
            m115493f();
            m115492e();
            m115482a(2);
        } else if (i3 == 109) {
            m115488b(2);
        } else if (i3 == 122) {
            m115481a();
        } else if (i3 != 129) {
            String str = "";
            if (i3 == 118) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                m115483a(3, str);
            } else if (i3 == 119) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                m115483a(4, str);
            }
        } else {
            CampaignEx campaignEx = this.f126636b;
            if (campaignEx != null && campaignEx.getPlayable_ads_without_video() == 2) {
                m115494g();
                m115493f();
                m115492e();
                m115482a(1);
            }
        }
        super.mo115024a(i3, obj);
    }
}
