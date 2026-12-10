package com.mbridge.msdk.newreward.p288a.p290b;

import android.content.Context;
import android.graphics.Bitmap;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.h */
/* JADX INFO: loaded from: classes.dex */
public final class C16663h implements InterfaceC16656a {

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.h$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class a implements InterfaceC16405c {

        /* JADX INFO: renamed from: a */
        private final C16685a f124315a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC16657b f124316b;

        public a(C16685a c16685a, InterfaceC16657b interfaceC16657b) {
            this.f124315a = c16685a;
            this.f124316b = interfaceC16657b;
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onFailedLoad(String str, String str2) {
            if (this.f124316b != null && this.f124315a.m113848i().m113918y()) {
                this.f124316b.reqSuccessful(this.f124315a);
            }
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            if (this.f124316b != null && this.f124315a.m113848i().m113918y()) {
                this.f124316b.reqSuccessful(this.f124315a);
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16656a
    /* JADX INFO: renamed from: a */
    public final void mo113592a(Object obj, InterfaceC16657b interfaceC16657b) throws IOException {
        List<CampaignEx.C16376c.a> listM112250a;
        C16685a c16685a = (C16685a) obj;
        CampaignEx campaignExM113847h = c16685a.m113847h();
        String imageUrl = campaignExM113847h.getImageUrl();
        Context contextM111984c = C16315c.m112030m().m111984c();
        C16404b.m112516a(contextM111984c).m112518a(imageUrl, new a(c16685a, interfaceC16657b));
        C16404b.m112516a(contextM111984c).m112518a(campaignExM113847h.getIconUrl(), new a(c16685a, interfaceC16657b));
        CampaignEx.C16376c rewardTemplateMode = campaignExM113847h.getRewardTemplateMode();
        if (rewardTemplateMode == null || (listM112250a = rewardTemplateMode.m112250a()) == null) {
            return;
        }
        Iterator<CampaignEx.C16376c.a> it = listM112250a.iterator();
        while (it.hasNext()) {
            List<String> list = it.next().f122913a;
            if (list != null) {
                Iterator<String> it2 = list.iterator();
                while (it2.hasNext()) {
                    C16404b.m112516a(contextM111984c).m112518a(it2.next(), new a(c16685a, interfaceC16657b));
                }
            }
        }
    }
}
