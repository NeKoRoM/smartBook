package com.bytedance.sdk.openadsdk.NjR;

import android.content.Context;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.C5955vc;
import com.bytedance.sdk.component.p138wN.InterfaceC6189EH;
import com.bytedance.sdk.component.p138wN.InterfaceC6199nc;
import com.bytedance.sdk.component.p138wN.InterfaceC6220wN;
import com.bytedance.sdk.component.p138wN.p139Sg.C6194wN;
import com.bytedance.sdk.component.p138wN.p140tN.C6202Sg;
import com.bytedance.sdk.component.p138wN.p140tN.C6218wN;
import com.bytedance.sdk.component.p138wN.p140tN.p143tN.C6215Sg;
import com.bytedance.sdk.component.p138wN.wXo;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6982pq;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public class AlY {

    /* JADX INFO: loaded from: classes4.dex */
    private static final class YFl {
        private static final InterfaceC6189EH YFl = YFl(C6707lG.YFl());

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Sg */
        public static InterfaceC6199nc m57980Sg(C6709EH c6709eh) {
            return YFl(YFl.YFl(c6709eh.YFl()).YFl(c6709eh.m59200Sg()).mo57736Sg(c6709eh.m59203tN()).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())).YFl(c6709eh.DSW()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Sg */
        public static InterfaceC6199nc m57981Sg(String str) {
            return YFl(YFl.YFl(str).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Sg */
        public static InputStream m57982Sg(String str, String str2) {
            return YFl.YFl(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Sg */
        public static boolean m57983Sg(String str, String str2, String str3) {
            return YFl.YFl(str, str2, str3);
        }

        private static InterfaceC6189EH YFl(Context context) {
            return C6202Sg.YFl(context, new C6218wN.YFl().YFl(new com.bytedance.sdk.component.p138wN.p140tN.YFl.YFl(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 83886080), 10485760), 41943040L, new File(CacheDirFactory.getImageCacheDir()))).YFl(new wXo() { // from class: com.bytedance.sdk.openadsdk.NjR.AlY.YFl.2
                @Override // com.bytedance.sdk.component.p138wN.wXo
                public ExecutorService YFl() {
                    return C6979mn.m60173Sg();
                }
            }).YFl(new com.bytedance.sdk.component.p138wN.AlY() { // from class: com.bytedance.sdk.openadsdk.NjR.AlY.YFl.1
                private com.bytedance.sdk.component.p138wN.p139Sg.AlY YFl(C6194wN c6194wN, Throwable th) {
                    th.getMessage();
                    if (c6194wN != null) {
                        c6194wN.m57728tN(System.currentTimeMillis());
                    }
                    com.bytedance.sdk.component.p138wN.p139Sg.AlY alY = new com.bytedance.sdk.component.p138wN.p139Sg.AlY(98765, th, "net failed");
                    alY.YFl(c6194wN);
                    return alY;
                }

                private Map<String, String> YFl(InterfaceC6220wN interfaceC6220wN, AbstractC5940EH abstractC5940EH) {
                    if (!interfaceC6220wN.mo57725Sg()) {
                        return null;
                    }
                    C5955vc c5955vcDSW = abstractC5940EH.DSW();
                    HashMap map = new HashMap();
                    int iYFl = c5955vcDSW.YFl();
                    for (int i3 = 0; i3 < iYFl; i3++) {
                        String strYFl = c5955vcDSW.YFl(i3);
                        String strM56861Sg = c5955vcDSW.m56861Sg(i3);
                        if (strYFl != null) {
                            map.put(strYFl, strM56861Sg);
                        }
                    }
                    return map;
                }

                @Override // com.bytedance.sdk.component.p138wN.AlY
                /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
                public com.bytedance.sdk.component.p138wN.p139Sg.AlY YFl(InterfaceC6220wN interfaceC6220wN) {
                    AbstractC5951eT abstractC5951eTM56735wN = C6859tN.YFl().m59796Sg().m56735wN();
                    AbstractC5941GA abstractC5941GAM56831Sg = new AbstractC5941GA.YFl().m56829Sg(interfaceC6220wN.YFl()).YFl().m56831Sg();
                    AbstractC5940EH abstractC5940EHMo56832Sg = null;
                    C6194wN c6194wN = interfaceC6220wN.mo57726tN() ? new C6194wN() : null;
                    if (c6194wN != null) {
                        c6194wN.YFl(System.currentTimeMillis());
                    }
                    try {
                        abstractC5940EHMo56832Sg = abstractC5951eTM56735wN.YFl(abstractC5941GAM56831Sg).mo56832Sg();
                        if (c6194wN != null) {
                            c6194wN.m57727Sg(System.currentTimeMillis());
                        }
                        Map<String, String> mapYFl = YFl(interfaceC6220wN, abstractC5940EHMo56832Sg);
                        byte[] bArrAlY = abstractC5940EHMo56832Sg.mo56823vc().AlY();
                        if (c6194wN != null) {
                            c6194wN.m57728tN(System.currentTimeMillis());
                        }
                        com.bytedance.sdk.component.p138wN.p139Sg.AlY alY = new com.bytedance.sdk.component.p138wN.p139Sg.AlY(abstractC5940EHMo56832Sg.mo56822tN(), bArrAlY, "", mapYFl);
                        alY.YFl(c6194wN);
                        C6215Sg.YFl(abstractC5940EHMo56832Sg);
                        return alY;
                    } catch (Throwable th) {
                        try {
                            return YFl(c6194wN, th);
                        } finally {
                            C6215Sg.YFl(abstractC5940EHMo56832Sg);
                        }
                    }
                }
            }).YFl());
        }

        private static InterfaceC6199nc YFl(InterfaceC6199nc interfaceC6199nc) {
            return C6982pq.YFl() ? interfaceC6199nc.YFl(new C6279wN()) : interfaceC6199nc;
        }
    }

    public static InterfaceC6189EH YFl() {
        return YFl.YFl;
    }

    public static InterfaceC6199nc YFl(C6709EH c6709eh) {
        return YFl.m57980Sg(c6709eh);
    }

    public static InterfaceC6199nc YFl(String str) {
        return YFl.m57981Sg(str);
    }

    public static InputStream YFl(String str, String str2) {
        return YFl.m57982Sg(str, str2);
    }

    public static boolean YFl(String str, String str2, String str3) {
        return YFl.m57983Sg(str, str2, str3);
    }
}
