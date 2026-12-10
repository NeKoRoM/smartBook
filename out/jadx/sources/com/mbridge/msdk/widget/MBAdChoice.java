package com.mbridge.msdk.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;

/* JADX INFO: loaded from: classes13.dex */
public class MBAdChoice extends MBImageView {

    /* JADX INFO: renamed from: a */
    private final Context f127256a;

    /* JADX INFO: renamed from: b */
    private String f127257b;

    /* JADX INFO: renamed from: c */
    private String f127258c;

    /* JADX INFO: renamed from: d */
    private String f127259d;

    /* JADX INFO: renamed from: e */
    private CampaignEx f127260e;

    /* JADX INFO: renamed from: f */
    private InterfaceC16318a f127261f;

    public MBAdChoice(Context context) {
        super(context);
        this.f127257b = "";
        this.f127258c = "";
        this.f127259d = "";
        this.f127256a = context;
        m116030a();
    }

    public MBAdChoice(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f127257b = "";
        this.f127258c = "";
        this.f127259d = "";
        this.f127256a = context;
        m116030a();
    }

    public MBAdChoice(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f127257b = "";
        this.f127258c = "";
        this.f127259d = "";
        this.f127256a = context;
        m116030a();
    }

    /* JADX INFO: renamed from: a */
    private void m116030a() {
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        setClickable(true);
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f127261f == null) {
            this.f127261f = new InterfaceC16318a() { // from class: com.mbridge.msdk.widget.MBAdChoice.1
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void close() {
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void showed() {
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void summit(String str) {
                }
            };
        }
        C16494ak.m113036a(this.f127260e, this.f127261f, 4, "");
        return true;
    }

    public void setCampaign(Campaign campaign) {
        if (!(campaign instanceof CampaignEx)) {
            this.f127260e = null;
            return;
        }
        CampaignEx campaignEx = (CampaignEx) campaign;
        this.f127260e = campaignEx;
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        this.f127260e = campaignEx;
        if (campaignEx != null) {
            String privacyUrl = campaignEx.getPrivacyUrl();
            this.f127258c = privacyUrl;
            if (TextUtils.isEmpty(privacyUrl)) {
                CampaignEx.C16374a adchoice = campaignEx.getAdchoice();
                if (adchoice != null) {
                    this.f127258c = adchoice.m112243c();
                }
                if (TextUtils.isEmpty(this.f127258c) && c16180gM111490b != null) {
                    this.f127258c = c16180gM111490b.m111359j();
                }
                if (TextUtils.isEmpty(this.f127258c)) {
                    this.f127258c = C16431d.m112589f().f123273f;
                }
            }
        } else if (c16180gM111490b != null) {
            this.f127258c = c16180gM111490b.m111359j();
        }
        this.f127260e = campaignEx;
        if (campaignEx != null) {
            CampaignEx.C16374a adchoice2 = campaignEx.getAdchoice();
            if (adchoice2 != null) {
                this.f127257b = adchoice2.m112241b();
            }
            if (TextUtils.isEmpty(this.f127257b) && c16180gM111490b != null) {
                this.f127257b = c16180gM111490b.m111357i();
            }
        } else if (c16180gM111490b != null) {
            this.f127257b = c16180gM111490b.m111357i();
        }
        this.f127260e = campaignEx;
        if (campaignEx != null) {
            CampaignEx.C16374a adchoice3 = campaignEx.getAdchoice();
            if (adchoice3 != null) {
                this.f127259d = adchoice3.m112244d();
            }
            if (TextUtils.isEmpty(this.f127259d) && c16180gM111490b != null) {
                this.f127259d = c16180gM111490b.m111361k();
            }
        } else if (c16180gM111490b != null) {
            this.f127259d = c16180gM111490b.m111361k();
        }
        boolean z2 = (TextUtils.isEmpty(this.f127257b) || TextUtils.isEmpty(this.f127258c) || TextUtils.isEmpty(this.f127259d)) ? false : true;
        setImageUrl(this.f127257b);
        if (!z2 || this.f127256a == null) {
            return;
        }
        C16404b.m112516a(C16315c.m112030m().m111984c()).m112518a(this.f127257b, new InterfaceC16405c() { // from class: com.mbridge.msdk.widget.MBAdChoice.2
            @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
            public final void onFailedLoad(String str, String str2) {
            }

            @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
            public final void onSuccessLoad(Bitmap bitmap, String str) {
                MBAdChoice.this.setImageBitmap(bitmap);
            }
        });
    }

    public void setFeedbackDialogEventListener(InterfaceC16318a interfaceC16318a) {
        this.f127261f = interfaceC16318a;
    }
}
