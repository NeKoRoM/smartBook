package com.mbridge.msdk.reward.p309b;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16337o;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.report.C16471n;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.videocommon.download.C17521b;
import com.mbridge.msdk.videocommon.listener.InterfaceC17530a;
import com.mbridge.msdk.videocommon.p339a.C17510a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.b.c */
/* JADX INFO: loaded from: classes12.dex */
public final class RunnableC17051c implements Runnable {

    /* JADX INFO: renamed from: a */
    private final Context f125389a;

    /* JADX INFO: renamed from: b */
    private final String f125390b;

    public RunnableC17051c(Context context, String str) {
        this.f125389a = context;
        this.f125390b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM115725a;
        if (this.f125389a == null || TextUtils.isEmpty(this.f125390b)) {
            return;
        }
        try {
            Context context = this.f125389a;
            String str = this.f125390b;
            if (context != null) {
                try {
                    C16337o c16337oM112232a = C16337o.m112232a(C16329g.m112189a(context));
                    if (!TextUtils.isEmpty(str) && c16337oM112232a != null && c16337oM112232a.m112233a() > 0) {
                        List<C16390n> listM112235a = c16337oM112232a.m112235a("m_download_end");
                        List<C16390n> listM112235a2 = c16337oM112232a.m112235a("2000021");
                        List<C16390n> listM112235a3 = c16337oM112232a.m112235a("2000039");
                        List<C16390n> listM112235a4 = c16337oM112232a.m112235a("m_download_end");
                        List<C16390n> listM112235a5 = c16337oM112232a.m112235a("m_download_end");
                        List<C16390n> listM112235a6 = c16337oM112232a.m112235a("2000044");
                        C16471n.m112853e(listM112235a2);
                        C16471n.m112848a(listM112235a);
                        C16471n.m112851c(listM112235a3);
                        C16471n.m112850b(listM112235a4);
                        C16471n.m112854f(listM112235a5);
                        C16471n.m112852d(listM112235a6);
                    }
                } catch (Exception e3) {
                    C16489af.m112967b("RewardReport", e3.getMessage());
                }
            }
            C16487ad.m112946a();
            C16487ad.m112948a(C16401e.m112503a(EnumC16399c.MBRIDGE_700_RES));
            C16487ad.m112948a(C16401e.m112503a(EnumC16399c.MBRIDGE_700_HTML));
            C17518b.m115780a().m115796c(this.f125390b);
            if (C16491ah.m112977a().m112988a("c_d_v_w_i", false) || TextUtils.isEmpty(this.f125390b) || (copyOnWriteArrayListM115725a = C17510a.m115721a().m115725a(this.f125390b, 1)) == null || copyOnWriteArrayListM115725a.size() <= 0) {
                return;
            }
            C17521b.getInstance().createUnitCache(this.f125389a, this.f125390b, copyOnWriteArrayListM115725a, 94, (InterfaceC17530a) null);
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("RewardVideoControllerInitTask", "initRewardVideoController task ", e4);
            }
        }
    }
}
