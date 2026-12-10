package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.bytedance.sdk.openadsdk.AlY.YFl.C6239tN;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT */
/* JADX INFO: loaded from: classes13.dex */
public class C6680eT {
    private static final AtomicInteger YFl = new AtomicInteger(0);

    /* JADX INFO: renamed from: Sg */
    private static final AtomicBoolean f66470Sg = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT$YFl */
    /* JADX INFO: loaded from: classes7.dex */
    private static class YFl implements C6124Ne.YFl {
        private static final AtomicBoolean YFl = new AtomicBoolean(false);

        /* JADX INFO: renamed from: Sg */
        private static volatile long f66472Sg = -1;

        private YFl() {
        }

        public static void YFl() {
            if (YFl.compareAndSet(false, true)) {
                f66472Sg = System.currentTimeMillis();
                C6124Ne.YFl(new YFl(), C6707lG.YFl());
            }
        }

        /* JADX INFO: renamed from: Sg */
        public void m59093Sg() {
            C6124Ne.YFl(this);
        }

        @Override // com.bytedance.sdk.component.utils.C6124Ne.YFl
        public void YFl(Context context, Intent intent, boolean z2, int i3) {
            if (System.currentTimeMillis() - f66472Sg >= 2000 && i3 != 0) {
                C6680eT.m59091tN();
                C6680eT.m59092tN(YoT.YFl(C6707lG.YFl()));
                m59093Sg();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void AlY() {
        if (YFl.getAndIncrement() <= 0) {
            C6979mn.YFl().schedule(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.eT.2
                @Override // java.lang.Runnable
                public void run() {
                    C6680eT.m59092tN(YoT.YFl(C6707lG.YFl()));
                }
            }, 10000L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static boolean m59090Sg(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    public static void YFl(String str) {
        AtomicBoolean atomicBoolean = f66470Sg;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!C6122EH.qsH(C6707lG.YFl())) {
                atomicBoolean.set(false);
            } else {
                YFl.YFl();
                m59092tN(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static void m59091tN() {
        YFl.set(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static void m59092tN(final String str) {
        C6979mn.m60181tN(new com.bytedance.sdk.component.qsH.qsH("ipv6") { // from class: com.bytedance.sdk.openadsdk.core.eT.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectYFl;
                final String strQjy = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().qjy();
                C6897tN.YFl(0, strQjy);
                if (TextUtils.isEmpty(strQjy)) {
                    C6897tN.YFl(-1, strQjy, -1, "url is null");
                    return;
                }
                com.bytedance.sdk.component.DSW.p111Sg.AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
                try {
                    alYM56733Sg.m56729Sg(strQjy);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("connect_type", C6124Ne.YFl(C6707lG.YFl(), 0L));
                    jSONObject.put("device_id", Long.parseLong(str));
                    jSONObject.put("header", C6239tN.YFl().m57874Sg());
                    if (com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(PangleEncryptConstant.CryptDataScene.APP_LOG)) {
                        jSONObjectYFl = PangleEncryptManager.encryptType4(jSONObject, new wXo(PangleEncryptConstant.CryptDataScene.DUAL_EVENT));
                        if (jSONObjectYFl == null || jSONObjectYFl.optInt("cypher") != 4) {
                            C6626Ne.m58902Sg(false);
                        } else {
                            C6626Ne.m58902Sg(true);
                            alYM56733Sg.m56730Sg("x-pgli18n", "4");
                            alYM56733Sg.m56730Sg("Content-Type", "application/json; charset=utf-8");
                        }
                    } else {
                        jSONObjectYFl = com.bytedance.sdk.component.utils.YFl.YFl(jSONObject);
                        if (C6680eT.m59090Sg(jSONObjectYFl)) {
                            alYM56733Sg.m56730Sg("Content-Encoding", "union_sdk_encode");
                        }
                    }
                    if (C6680eT.m59090Sg(jSONObjectYFl)) {
                        jSONObject = jSONObjectYFl;
                    }
                    alYM56733Sg.m56730Sg("Content-Type", "application/json; charset=utf-8");
                    alYM56733Sg.m56730Sg("User-Agent", Sco.m60122tN());
                    alYM56733Sg.YFl(jSONObject);
                    alYM56733Sg.YFl(6);
                    alYM56733Sg.YFl("send_i_p_v6");
                    alYM56733Sg.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.eT.1.1
                        @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                        public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                            if (c5913Sg.m56721vc()) {
                                C6897tN.YFl(1, strQjy);
                            } else {
                                C6897tN.YFl(-1, strQjy, c5913Sg.YFl(), c5913Sg.m56719Sg());
                                C6680eT.AlY();
                            }
                        }

                        @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                        public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                            if (iOException != null) {
                                C6897tN.YFl(-1, strQjy, 1, iOException.getMessage());
                            }
                            C6680eT.AlY();
                        }
                    });
                } catch (Exception e3) {
                    C6897tN.YFl(-1, strQjy, -2, e3.getMessage());
                    com.bytedance.sdk.component.utils.YoT.m57490Sg("build ipv6 request failed:" + e3.getMessage());
                }
            }
        });
    }
}
