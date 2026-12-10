package com.mbridge.msdk.video.module.p334a.p335a;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16337o;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.e */
/* JADX INFO: loaded from: classes10.dex */
public class C17371e implements InterfaceC16405c {

    /* JADX INFO: renamed from: a */
    private CampaignEx f126627a;

    /* JADX INFO: renamed from: b */
    protected ImageView f126628b;

    /* JADX INFO: renamed from: c */
    private String f126629c;

    public C17371e(ImageView imageView) {
        this.f126628b = imageView;
    }

    public C17371e(ImageView imageView, CampaignEx campaignEx, String str) {
        this.f126628b = imageView;
        this.f126627a = campaignEx;
        this.f126629c = str;
    }

    @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
    public void onFailedLoad(final String str, String str2) {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.e.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C16337o c16337oM112232a = C16337o.m112232a(C16329g.m112189a(C16315c.m112030m().m111984c()));
                    if (C17371e.this.f126627a == null) {
                        C16489af.m112964a("ImageLoaderListener", "campaign is null");
                        return;
                    }
                    C16390n c16390n = new C16390n();
                    c16390n.m112418a("2000044");
                    c16390n.m112417a(C16485ab.m112914m(C16315c.m112030m().m111984c()));
                    c16390n.m112432e(C17371e.this.f126627a.getId());
                    c16390n.m112454p(C17371e.this.f126627a.getImageUrl());
                    c16390n.m112434f(C17371e.this.f126627a.getRequestId());
                    c16390n.m112436g(C17371e.this.f126627a.getRequestIdNotice());
                    c16390n.m112426c(C17371e.this.f126629c);
                    c16390n.m112438h(str);
                    c16337oM112232a.m112234a(c16390n);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        };
        C16316d.m112031a();
        C16416a.m112553b().execute(runnable);
        C16489af.m112967b("ImageLoaderListener", "desc:" + str);
    }

    @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
    public void onSuccessLoad(Bitmap bitmap, String str) {
        try {
            if (bitmap == null) {
                C16489af.m112967b("ImageLoaderListener", "bitmap=null");
            } else {
                if (this.f126628b == null || bitmap.isRecycled()) {
                    return;
                }
                this.f126628b.setImageBitmap(bitmap);
                this.f126628b.setVisibility(0);
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
