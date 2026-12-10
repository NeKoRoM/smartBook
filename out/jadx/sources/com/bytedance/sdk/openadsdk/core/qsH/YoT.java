package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.component.NjR.YFl.InterfaceC5933Sg;
import com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5995Sg;
import com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN;
import com.bytedance.sdk.component.adexpress.p125wN.C6105wN;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6832Sg;
import com.bytedance.sdk.openadsdk.multipro.aidl.C6884tN;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6963Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class YoT {

    /* JADX INFO: renamed from: Sg */
    private static String f66863Sg;
    private static String YFl;

    @NonNull
    /* JADX INFO: renamed from: Sg */
    public static String m59566Sg() {
        String strM57073tN;
        if (YFl == null) {
            YFl = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("tt_sp", "js_render_ver", "");
        }
        com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl yFlM57028Sg = com.bytedance.sdk.component.adexpress.YFl.p117Sg.qsH.m57028Sg();
        if (yFlM57028Sg != null && (strM57073tN = yFlM57028Sg.m57073tN()) != null && !strM57073tN.equals(YFl)) {
            YFl = strM57073tN;
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sp", "js_render_ver", strM57073tN);
        }
        return YFl;
    }

    public static void YFl() {
        com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().YFl(new InterfaceC5995Sg() { // from class: com.bytedance.sdk.openadsdk.core.qsH.YoT.1
            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5995Sg
            public int YFl(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.YFl.YFl.YFl(C6707lG.YFl(), str, contentValues, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5995Sg
            public int YFl(String str, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.YFl.YFl.YFl(C6707lG.YFl(), str, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5995Sg
            public Cursor YFl(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new C6884tN(com.bytedance.sdk.openadsdk.multipro.YFl.YFl.YFl(C6707lG.YFl(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5995Sg
            public void YFl(String str, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.multipro.YFl.YFl.YFl(C6707lG.YFl(), str, contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().YFl(new InterfaceC5996tN() { // from class: com.bytedance.sdk.openadsdk.core.qsH.YoT.2
            /* JADX INFO: Access modifiers changed from: private */
            public void YFl(MessageQueue messageQueue) {
                if (messageQueue != null) {
                    messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.qsH.YoT.2.2
                        @Override // android.os.MessageQueue.IdleHandler
                        public boolean queueIdle() {
                            if (C6707lG.AlY().mo59636RX() > 0) {
                                C6832Sg c6832Sg = new C6832Sg();
                                c6832Sg.YFl(false);
                                c6832Sg.m59759Sg();
                            }
                            if (C6707lG.AlY().mo59679tQ() > 0) {
                                C6832Sg c6832Sg2 = new C6832Sg();
                                c6832Sg2.YFl(true);
                                c6832Sg2.m59759Sg();
                            }
                            return false;
                        }
                    });
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            public void AlY() {
                if ((C6707lG.AlY().mo59643VB() == 0 || C6707lG.AlY().mo59636RX() == 0) && (C6707lG.AlY().mo59631Jc() == 0 || C6707lG.AlY().mo59679tQ() == 0)) {
                    return;
                }
                C6105wN.YFl().YFl(C6707lG.AlY().mo59643VB());
                C6105wN.YFl().m57407Sg(C6707lG.AlY().mo59679tQ());
                final MessageQueue[] messageQueueArr = new MessageQueue[1];
                if (Build.VERSION.SDK_INT >= 23) {
                    MessageQueue queue = com.bytedance.sdk.openadsdk.core.pDU.m59523tN().getLooper().getQueue();
                    messageQueueArr[0] = queue;
                    YFl(queue);
                } else {
                    if (Looper.getMainLooper() != Looper.myLooper()) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.YoT.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                messageQueueArr[0] = Looper.myQueue();
                                YFl(messageQueueArr[0]);
                            }
                        });
                        return;
                    }
                    MessageQueue messageQueueMyQueue = Looper.myQueue();
                    messageQueueArr[0] = messageQueueMyQueue;
                    YFl(messageQueueMyQueue);
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            public C5915Sg DSW() {
                C5915Sg c5915SgM56734tN = C6859tN.YFl().m59796Sg().m56734tN();
                c5915SgM56734tN.YFl(8);
                c5915SgM56734tN.YFl("express_get");
                return c5915SgM56734tN;
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            /* JADX INFO: renamed from: EH */
            public int mo57051EH() {
                return C6957GS.m60089tN(C6707lG.YFl());
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            /* JADX INFO: renamed from: GA */
            public ExecutorService mo57052GA() {
                if (C6979mn.m60177eT()) {
                    return C6979mn.AlY();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            public int NjR() {
                return 1;
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            /* JADX INFO: renamed from: Sg */
            public Context mo57053Sg() {
                return C6707lG.YFl();
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            public int YFl() {
                if (C6707lG.AlY() == null) {
                    return 0;
                }
                return C6707lG.AlY().AlY();
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            public int YoT() {
                return 0;
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            /* JADX INFO: renamed from: eT */
            public int mo57054eT() {
                return C6707lG.AlY().mo59631Jc();
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            /* JADX INFO: renamed from: nc */
            public int mo57055nc() {
                return C6707lG.AlY().mo59643VB();
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            public ExecutorService pDU() {
                if (C6979mn.m60177eT()) {
                    return C6979mn.qsH();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            public String qsH() {
                return com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().AlY();
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            /* JADX INFO: renamed from: tN */
            public Handler mo57056tN() {
                return com.bytedance.sdk.openadsdk.core.pDU.m59523tN();
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            /* JADX INFO: renamed from: vc */
            public com.bytedance.sdk.component.DSW.p111Sg.YFl mo57057vc() {
                com.bytedance.sdk.component.DSW.p111Sg.YFl yFlAlY = C6859tN.YFl().m59796Sg().AlY();
                yFlAlY.YFl(8);
                yFlAlY.YFl("express_down");
                return yFlAlY;
            }

            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN
            /* JADX INFO: renamed from: wN */
            public com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl mo57058wN() {
                return C6707lG.m59192tN().YFl();
            }
        });
        com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().YFl(new com.bytedance.sdk.component.adexpress.YFl.YFl.AlY() { // from class: com.bytedance.sdk.openadsdk.core.qsH.YoT.3
            @Override // com.bytedance.sdk.component.adexpress.YFl.YFl.AlY
            public void YFl(int i3) {
                C6897tN.YFl().YFl(com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().m59841Sg(i3).m59847vc(com.bytedance.sdk.openadsdk.core.qsH.YFl(i3)));
            }
        });
        com.bytedance.sdk.component.NjR.YFl.YFl.YFl().YFl(new InterfaceC5933Sg() { // from class: com.bytedance.sdk.openadsdk.core.qsH.YoT.4
            @Override // com.bytedance.sdk.component.NjR.YFl.InterfaceC5933Sg
            public void YFl(com.bytedance.sdk.component.NjR.p113Sg.YFl yFl, String str, String str2, JSONObject jSONObject, long j3) {
                com.bytedance.sdk.openadsdk.core.model.Wwa wwaM59378tN = com.bytedance.sdk.openadsdk.core.model.Wwa.m59378tN();
                wwaM59378tN.mo59323lG(yFl.YFl());
                wwaM59378tN.aIu(yFl.m56780Sg());
                wwaM59378tN.Wwa(yFl.m56782tN());
                C6247tN.m57910Sg(wwaM59378tN, str, str2, jSONObject, j3);
            }

            @Override // com.bytedance.sdk.component.NjR.YFl.InterfaceC5933Sg
            public void YFl(String str, String str2, JSONObject jSONObject) {
                C6247tN.m57915tN(C6963Sg.YFl(), str, str2, jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public static String m59567tN() {
        Map<String, com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl> mapYFl;
        com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl yFl;
        String strM57073tN;
        if (f66863Sg == null) {
            f66863Sg = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("tt_sp", "js_render_v3_ver", "");
        }
        com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl yFlM57028Sg = com.bytedance.sdk.component.adexpress.YFl.p117Sg.qsH.m57028Sg();
        if (yFlM57028Sg != null && (mapYFl = yFlM57028Sg.YFl()) != null && (yFl = mapYFl.get("v3")) != null && (strM57073tN = yFl.m57073tN()) != null && !strM57073tN.equals(f66863Sg)) {
            f66863Sg = strM57073tN;
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sp", "js_render_v3_ver", strM57073tN);
        }
        return f66863Sg;
    }
}
