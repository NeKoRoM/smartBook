package com.bytedance.adsdk.p085Sg.p092wN;

import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5751nc;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5752tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5753vc;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.qsH;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlY {
    static DSW AlY(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw) throws IOException {
        return new DSW(YFl(jsonReader, dsw, Sco.YFl));
    }

    static YFl DSW(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw) throws IOException {
        return new YFl(YFl(jsonReader, dsw, DSW.YFl));
    }

    /* JADX INFO: renamed from: Sg */
    static com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY m56426Sg(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw) throws IOException {
        return new com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY(YFl(jsonReader, dsw, Wwa.YFl));
    }

    public static C5749Sg YFl(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw) throws IOException {
        return YFl(jsonReader, dsw, true);
    }

    public static C5749Sg YFl(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw, boolean z2) throws IOException {
        return new C5749Sg(YFl(jsonReader, z2 ? C5770vc.YFl() : 1.0f, dsw, YoT.YFl));
    }

    static C5752tN YFl(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw, int i3) throws IOException {
        return new C5752tN(YFl(jsonReader, dsw, new C5773EH(i3)));
    }

    private static <T> List<com.bytedance.adsdk.p085Sg.DSW.YFl<T>> YFl(JsonReader jsonReader, float f3, com.bytedance.adsdk.p085Sg.DSW dsw, InterfaceC5795zG<T> interfaceC5795zG) throws IOException {
        return wXo.YFl(jsonReader, dsw, f3, interfaceC5795zG, false);
    }

    private static <T> List<com.bytedance.adsdk.p085Sg.DSW.YFl<T>> YFl(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw, InterfaceC5795zG<T> interfaceC5795zG) throws IOException {
        return wXo.YFl(jsonReader, dsw, 1.0f, interfaceC5795zG, false);
    }

    /* JADX INFO: renamed from: tN */
    static C5753vc m56427tN(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw) throws IOException {
        return new C5753vc(wXo.YFl(jsonReader, dsw, C5770vc.YFl(), Cfr.YFl, true));
    }

    /* JADX INFO: renamed from: vc */
    static C5751nc m56428vc(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw) throws IOException {
        return new C5751nc(YFl(jsonReader, C5770vc.YFl(), dsw, NjR.YFl));
    }

    /* JADX INFO: renamed from: wN */
    static qsH m56429wN(JsonReader jsonReader, com.bytedance.adsdk.p085Sg.DSW dsw) throws IOException {
        return new qsH(YFl(jsonReader, C5770vc.YFl(), dsw, C5775GS.YFl));
    }
}
