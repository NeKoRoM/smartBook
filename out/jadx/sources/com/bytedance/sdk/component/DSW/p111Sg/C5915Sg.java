package com.bytedance.sdk.component.DSW.p111Sg;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.C5955vc;
import com.bytedance.sdk.component.p114Sg.YFl.DSW;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN;
import com.bytedance.sdk.component.p114Sg.YFl.YFl;
import com.bytedance.sdk.component.p114Sg.YFl.rkt;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.Sg.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C5915Sg extends AbstractC5917tN {
    private Map<String, String> YoT;

    /* JADX INFO: renamed from: eT */
    private boolean f63859eT;

    /* JADX INFO: renamed from: nc */
    private YFl f63860nc;
    public static final YFl YFl = new YFl.C28275YFl().YFl().m56849Sg();

    /* JADX INFO: renamed from: Sg */
    public static final YFl f63858Sg = new YFl.C28275YFl().m56849Sg();

    public C5915Sg(AbstractC5951eT abstractC5951eT) {
        super(abstractC5951eT);
        this.f63860nc = YFl;
        this.f63859eT = false;
        this.YoT = new HashMap();
    }

    public C5913Sg YFl() {
        try {
            AbstractC5941GA.YFl yFl = new AbstractC5941GA.YFl();
            if (this.f63859eT) {
                yFl.m56829Sg(this.qsH);
            } else {
                DSW.YFl yFl2 = new DSW.YFl();
                Uri uri = Uri.parse(this.qsH);
                yFl2.YFl(uri.getScheme());
                yFl2.m56818Sg(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                        encodedPath = encodedPath.substring(1);
                    }
                    yFl2.m56820tN(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.YoT.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.YoT.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, C16907C.UTF8_NAME);
                        if (value == null) {
                            value = "";
                        }
                        yFl2.YFl(strEncode, URLEncoder.encode(value, C16907C.UTF8_NAME));
                    }
                }
                yFl.YFl(yFl2.m56819Sg());
            }
            YFl(yFl);
            yFl.YFl(this.f63860nc);
            yFl.YFl((Object) m56728Sg());
            AbstractC5940EH abstractC5940EHMo56832Sg = this.f63865tN.YFl(yFl.YFl().m56831Sg()).mo56832Sg();
            if (abstractC5940EHMo56832Sg == null) {
                return null;
            }
            HashMap map = new HashMap();
            C5955vc c5955vcDSW = abstractC5940EHMo56832Sg.DSW();
            if (c5955vcDSW != null) {
                for (int i3 = 0; i3 < c5955vcDSW.YFl(); i3++) {
                    map.put(c5955vcDSW.YFl(i3), c5955vcDSW.m56861Sg(i3));
                }
            }
            rkt rktVarMo56823vc = abstractC5940EHMo56832Sg.mo56823vc();
            return new C5913Sg(abstractC5940EHMo56832Sg.AlY(), abstractC5940EHMo56832Sg.mo56822tN(), abstractC5940EHMo56832Sg.mo56824wN(), map, rktVarMo56823vc != null ? rktVarMo56823vc.mo56855Sg() : "", abstractC5940EHMo56832Sg.mo56821Sg(), abstractC5940EHMo56832Sg.YFl());
        } catch (Throwable unused) {
            return null;
        }
    }

    public void YFl(final com.bytedance.sdk.component.DSW.YFl.YFl yFl) {
        try {
            AbstractC5941GA.YFl yFl2 = new AbstractC5941GA.YFl();
            if (this.f63859eT) {
                yFl2.m56829Sg(this.qsH);
            } else {
                DSW.YFl yFl3 = new DSW.YFl();
                Uri uri = Uri.parse(this.qsH);
                yFl3.YFl(uri.getScheme());
                yFl3.m56818Sg(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                        encodedPath = encodedPath.substring(1);
                    }
                    yFl3.m56820tN(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.YoT.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.YoT.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, C16907C.UTF8_NAME);
                        if (value == null) {
                            value = "";
                        }
                        yFl3.YFl(strEncode, URLEncoder.encode(value, C16907C.UTF8_NAME));
                    }
                }
                yFl2.YFl(yFl3.m56819Sg());
            }
            YFl(yFl2);
            yFl2.YFl(this.f63860nc);
            yFl2.YFl((Object) m56728Sg());
            if (!TextUtils.isEmpty(this.f63867wN)) {
                yFl2.YFl(this.f63867wN);
            }
            int i3 = this.f63866vc;
            if (i3 > 0) {
                yFl2.YFl(i3);
            }
            this.f63865tN.YFl(yFl2.YFl().m56831Sg()).YFl(new InterfaceC5954tN() { // from class: com.bytedance.sdk.component.DSW.Sg.Sg.1
                @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
                public void YFl(InterfaceC5942Sg interfaceC5942Sg, AbstractC5940EH abstractC5940EH) throws IOException {
                    if (yFl != null) {
                        HashMap map = new HashMap();
                        if (abstractC5940EH != null) {
                            C5955vc c5955vcDSW = abstractC5940EH.DSW();
                            if (c5955vcDSW != null) {
                                for (int i4 = 0; i4 < c5955vcDSW.YFl(); i4++) {
                                    map.put(c5955vcDSW.YFl(i4), c5955vcDSW.m56861Sg(i4));
                                }
                            }
                            rkt rktVarMo56823vc = abstractC5940EH.mo56823vc();
                            yFl.YFl(C5915Sg.this, new C5913Sg(abstractC5940EH.AlY(), abstractC5940EH.mo56822tN(), abstractC5940EH.mo56824wN(), map, rktVarMo56823vc == null ? "" : rktVarMo56823vc.mo56855Sg(), abstractC5940EH.mo56821Sg(), abstractC5940EH.YFl()));
                        }
                    }
                }

                @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
                public void YFl(InterfaceC5942Sg interfaceC5942Sg, IOException iOException) {
                    com.bytedance.sdk.component.DSW.YFl.YFl yFl4 = yFl;
                    if (yFl4 != null) {
                        yFl4.YFl(C5915Sg.this, iOException);
                    }
                }
            });
        } catch (Throwable th) {
            if (yFl != null) {
                yFl.YFl(this, new IOException(th.getMessage()));
            }
        }
    }

    public void YFl(String str, String str2) {
        if (str == null) {
            return;
        }
        this.YoT.put(str, str2);
    }

    public void YFl(boolean z2) {
        this.f63859eT = z2;
    }
}
