package com.bytedance.sdk.openadsdk.core.p165Sg;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.AlY.C6228Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6708mn;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.pDU;
import com.bytedance.sdk.openadsdk.core.qsH.InterfaceC6747Sg;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Sg.Sg */
/* JADX INFO: loaded from: classes.dex */
public class C6639Sg extends AbstractViewOnClickListenerC6640tN {
    private static int Sco = Integer.MIN_VALUE;
    protected Context AlY;
    protected final String DSW;

    /* JADX INFO: renamed from: EH */
    protected boolean f66284EH;

    /* JADX INFO: renamed from: GA */
    protected PAGNativeAd f66285GA;
    protected WeakReference<View> NjR;

    /* JADX INFO: renamed from: Sg */
    private WeakReference<Activity> f66286Sg;
    protected PangleAd Wwa;
    private String YFl;
    protected YFl YoT;
    protected int aIu;

    /* JADX INFO: renamed from: eT */
    protected C6717nc f66287eT;

    /* JADX INFO: renamed from: lG */
    protected Map<String, Object> f66288lG;

    /* JADX INFO: renamed from: nc */
    protected WeakReference<View> f66289nc;
    protected InterfaceC5494tN pDU;

    /* JADX INFO: renamed from: qO */
    protected InterfaceC6747Sg f66290qO;
    protected final int qsH;
    protected InterfaceC6291vc rkt;

    /* JADX INFO: renamed from: tN */
    private boolean f66291tN;

    /* JADX INFO: renamed from: vc */
    protected final Wwa f66292vc;

    /* JADX INFO: renamed from: wN */
    public pDU f66293wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Sg.Sg$YFl */
    public interface YFl {
        void YFl(View view, int i3);
    }

    public C6639Sg(@NonNull Context context, @NonNull Wwa wwa, @NonNull String str, int i3) {
        this.f66284EH = false;
        this.aIu = 0;
        this.f66291tN = false;
        this.AlY = context;
        this.f66292vc = wwa;
        this.DSW = str;
        this.qsH = i3;
    }

    public C6639Sg(@NonNull Context context, @NonNull Wwa wwa, @NonNull String str, int i3, boolean z2) {
        this(context, wwa, str, i3);
        this.f66291tN = z2;
    }

    private static int YFl(Context context) {
        if (Sco == Integer.MIN_VALUE) {
            Sco = C6133qO.m57508wN(context, "btn_native_creative");
        }
        return Sco;
    }

    public static boolean YFl(View view, Wwa wwa, boolean z2) {
        if (view != null && wwa != null) {
            try {
                int i3 = com.bytedance.sdk.component.adexpress.dynamic.YFl.aIu;
                String strValueOf = String.valueOf(view.getTag(i3));
                if (view.getTag(i3) != null && !TextUtils.isEmpty(strValueOf)) {
                    if ("click".equals(strValueOf)) {
                        return z2;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (m58956tN(view)) {
                return wwa.mo59344qO() != 1 || z2;
            }
            if (wwa.Wwa() == 1 && !z2) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m58956tN(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || YFl(view.getContext()) == view.getId() || C6956GA.Gmi == view.getId() || C6956GA.f67470cC == view.getId();
    }

    public View AlY() {
        WeakReference<Activity> weakReference = this.f66286Sg;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f66286Sg.get().findViewById(R.id.content);
    }

    public void AlY(int i3) {
        this.aIu = i3;
    }

    public void AlY(boolean z2) {
        this.f66284EH = z2;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58957Sg(int i3) {
        this.dXO = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58958Sg(View view) {
        if (view == null) {
            return;
        }
        this.f66289nc = new WeakReference<>(view);
    }

    protected C6717nc YFl(float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, long j3, long j4, View view, View view2, String str, float f7, int i3, float f8, int i4, JSONObject jSONObject, JSONObject jSONObject2) {
        return new C6717nc.YFl().m59446vc(f3).m59448wN(f4).AlY(f5).m59443tN(f6).m59440Sg(j3).YFl(j4).m59442Sg(C6957GS.YFl(view)).YFl(C6957GS.YFl(view2)).m59445tN(C6957GS.m60093tN(view)).AlY(C6957GS.m60093tN(view2)).AlY(this.f66301Ga).m59449wN(this.dXO).m59447vc(this.Cfr).YFl(sparseArray).m59439Sg(NjR.m58904Sg().YFl() ? 1 : 2).YFl(str).YFl(f7).m59444tN(i3).m59438Sg(f8).YFl(i4).YFl(jSONObject).m59441Sg(jSONObject2).YFl();
    }

    public void YFl(int i3) {
        this.Cfr = i3;
    }

    public void YFl(Activity activity) {
        if (activity == null) {
            return;
        }
        this.f66286Sg = new WeakReference<>(activity);
    }

    public void YFl(View view) {
        if (view == null) {
            return;
        }
        this.NjR = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
    public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i3;
        boolean z3;
        Wwa wwa;
        if (this.AlY == null) {
            this.AlY = C6707lG.YFl();
        }
        if ((this.f66291tN || !YFl(view, 1, f3, f4, f5, f6, sparseArray, z2)) && this.AlY != null) {
            pDU pdu = this.f66293wN;
            if (pdu != null) {
                int i4 = pdu.YoT;
                JSONObject jSONObject3 = pdu.f66754GA;
                JSONObject jSONObject4 = pdu.f66757lG;
                z3 = pdu.Wwa;
                i3 = i4;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                jSONObject = null;
                jSONObject2 = null;
                i3 = -1;
                z3 = false;
            }
            long j3 = this.UZM;
            long j4 = this.f66303YI;
            WeakReference<View> weakReference = this.NjR;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.f66289nc;
            C6717nc c6717ncYFl = YFl(f3, f4, f5, f6, sparseArray, j3, j4, view2, weakReference2 == null ? null : weakReference2.get(), m58960vc(), C6957GS.m60096wN(this.AlY), C6957GS.DSW(this.AlY), C6957GS.m60094vc(this.AlY), i3, jSONObject, jSONObject2);
            this.f66287eT = c6717ncYFl;
            if (YFl(c6717ncYFl, this.f66288lG)) {
                return;
            }
            if (this.pDU != null) {
                if (this.f66288lG == null) {
                    this.f66288lG = new HashMap();
                }
                this.f66288lG.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.pDU.mo55672wN()));
            }
            if (this.f66291tN || z3) {
                C6247tN.YFl("click", this.f66292vc, this.f66287eT, this.DSW, true, this.f66288lG, z2 ? 1 : 2);
                return;
            }
            YFl yFl = this.YoT;
            if (yFl != null) {
                yFl.YFl(view, -1);
            }
            if (YFl(view, z2)) {
                boolean zM59213Sg = C6711Ne.m59213Sg(this.f66292vc);
                String strYFl = zM59213Sg ? this.DSW : Sco.YFl(this.qsH);
                if (view != null) {
                    try {
                        if (((Boolean) view.getTag(520093762)).booleanValue()) {
                            C6708mn.YFl(true);
                        }
                    } catch (Exception unused) {
                    }
                }
                Activity activityYFl = view != null ? C6125Sg.YFl(view) : null;
                boolean zYFl = C6708mn.YFl(activityYFl == null ? this.AlY : activityYFl, this.f66292vc, this.qsH, this.f66285GA, this.Wwa, strYFl, this.rkt, zM59213Sg, 0);
                C6708mn.YFl(false);
                if (zYFl || (wwa = this.f66292vc) == null || wwa.mo59237Bn() == null || this.f66292vc.mo59237Bn().m59422tN() != 2) {
                    Wwa wwa2 = this.f66292vc;
                    if (wwa2 != null && !zYFl && TextUtils.isEmpty(wwa2.Cqy()) && C6228Sg.YFl(this.DSW)) {
                        DSW.YFl(this.AlY, this.f66292vc, this.DSW).AlY();
                    }
                    C6247tN.YFl("click", this.f66292vc, this.f66287eT, this.DSW, zYFl, this.f66288lG, z2 ? 1 : 2);
                }
            }
        }
    }

    public void YFl(InterfaceC5494tN interfaceC5494tN) {
        this.pDU = interfaceC5494tN;
    }

    public void YFl(InterfaceC6291vc interfaceC6291vc) {
        this.rkt = interfaceC6291vc;
    }

    public void YFl(PangleAd pangleAd) {
        this.Wwa = pangleAd;
    }

    public void YFl(PAGNativeAd pAGNativeAd) {
        this.f66285GA = pAGNativeAd;
    }

    public void YFl(YFl yFl) {
        this.YoT = yFl;
    }

    public void YFl(InterfaceC6747Sg interfaceC6747Sg) {
        this.f66290qO = interfaceC6747Sg;
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    public void YFl(Map<String, Object> map) {
        Map<String, Object> map2 = this.f66288lG;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.f66288lG);
        }
        this.f66288lG = map;
    }

    protected boolean YFl(View view, int i3, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
        if (this.f66290qO == null) {
            return false;
        }
        int[] iArrYFl = new int[2];
        int[] iArrM60093tN = new int[2];
        WeakReference<View> weakReference = this.f66289nc;
        if (weakReference != null) {
            iArrYFl = C6957GS.YFl(weakReference.get());
            iArrM60093tN = C6957GS.m60093tN(this.f66289nc.get());
        }
        this.f66290qO.YFl(view, i3, new pDU.YFl().AlY(f3).m59464tN(f4).m59459Sg(f5).YFl(f6).m59461Sg(this.UZM).YFl(this.f66303YI).m59465tN(iArrYFl[0]).AlY(iArrYFl[1]).m59467wN(iArrM60093tN[0]).m59466vc(iArrM60093tN[1]).YFl(sparseArray).YFl(z2).YFl());
        return true;
    }

    public boolean YFl(View view, boolean z2) {
        return YFl(view, this.f66292vc, z2);
    }

    public boolean YFl(C6717nc c6717nc, Map<String, Object> map) {
        return false;
    }

    /* JADX INFO: renamed from: tN */
    public void m58959tN(int i3) {
        this.f66301Ga = i3;
    }

    /* JADX INFO: renamed from: vc */
    public String m58960vc() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: wN */
    public View m58961wN() {
        WeakReference<Activity> weakReference = this.f66286Sg;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        View viewFindViewById = this.f66286Sg.get().findViewById(520093713);
        return viewFindViewById == null ? this.f66286Sg.get().findViewById(520093713) : viewFindViewById;
    }
}
