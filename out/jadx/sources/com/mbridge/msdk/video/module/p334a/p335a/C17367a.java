package com.mbridge.msdk.video.module.p334a.p335a;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.a */
/* JADX INFO: loaded from: classes4.dex */
public class C17367a extends C17372f {

    /* JADX INFO: renamed from: a */
    private Activity f126622a;

    /* JADX INFO: renamed from: b */
    private CampaignEx f126623b;

    public C17367a(Activity activity, CampaignEx campaignEx) {
        this.f126622a = activity;
        this.f126623b = campaignEx;
    }

    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    /* JADX INFO: renamed from: a */
    public void mo115024a(int i3, Object obj) {
        super.mo115024a(i3, obj);
        if (i3 != 106 || this.f126622a == null || this.f126623b == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            String strM111601a = C16191c.m111601a(this.f126623b.getClickURL(), "-999", "-999");
            if (!TextUtils.isEmpty(strM111601a)) {
                intent.setData(Uri.parse(strM111601a));
                this.f126622a.startActivity(intent);
            }
        } catch (Throwable th) {
            C16489af.m112968b("NotifyListener", th.getMessage(), th);
        }
        this.f126622a.finish();
    }
}
