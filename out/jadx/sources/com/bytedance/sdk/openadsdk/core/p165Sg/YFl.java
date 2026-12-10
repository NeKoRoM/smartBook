package com.bytedance.sdk.openadsdk.core.p165Sg;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.AlY;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6708mn;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.model.C6735vc;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.pDU;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.core.qsH.qsH;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class YFl extends C6639Sg {

    /* JADX INFO: renamed from: GS */
    private int f66294GS;
    private WeakReference<InterfaceC28300YFl> Sco;

    /* JADX INFO: renamed from: Sg */
    private boolean f66295Sg;
    private boolean YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f66296tN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Sg.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes11.dex */
    public interface InterfaceC28300YFl {
        long getVideoProgress();
    }

    public YFl(@NonNull Context context, @NonNull Wwa wwa, @NonNull String str, int i3) {
        super(context, wwa, str, i3);
        this.YFl = true;
        this.f66295Sg = false;
        this.f66296tN = false;
    }

    private boolean AlY(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof C6611vc) || view.getId() == C6956GA.wqc || view.getId() == C6956GA.f67466ZU || view.getId() == C6956GA.BPI || view.getId() == C6956GA.f67513zG || view.getId() == C6956GA.f67487ko || view.getId() == 520093726 || view.getId() == C6956GA.f67451Lx) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i3 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i3 >= viewGroup.getChildCount()) {
                return false;
            }
            if (AlY(viewGroup.getChildAt(i3))) {
                return true;
            }
            i3++;
        }
    }

    private boolean NjR() {
        return this instanceof qsH;
    }

    /* JADX INFO: renamed from: Sg */
    private String m58962Sg(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: nc */
    private boolean m58963nc() {
        if (((C6639Sg) this).f66292vc == null || NjR()) {
            return false;
        }
        if (((C6639Sg) this).f66292vc.ZLB() != 5 && ((C6639Sg) this).f66292vc.ZLB() != 15) {
            return false;
        }
        if (this.f66294GS == 0) {
            this.f66294GS = ((C6639Sg) this).f66292vc.mo59283Uv();
        }
        mo58867Sg();
        YFl();
        mo58868tN();
        if (this.f66294GS == 5 && qsH() && YFl() && !mo58867Sg() && !mo58868tN()) {
            return false;
        }
        int i3 = this.f66294GS;
        return i3 == 1 || i3 == 2 || i3 == 5;
    }

    private boolean qsH() {
        return Wwa.m59383wN(((C6639Sg) this).f66292vc) && ((C6639Sg) this).f66292vc.mo59295bZ() == 1;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58964Sg(boolean z2) {
        this.f66295Sg = z2;
    }

    /* JADX INFO: renamed from: Sg */
    public boolean mo58867Sg() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0255  */
    /* JADX WARN: Code duplicated, block: B:160:0x0334  */
    /* JADX WARN: Code duplicated, block: B:173:0x0378  */
    /* JADX WARN: Code duplicated, block: B:175:0x037c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0380  */
    /* JADX WARN: Code duplicated, block: B:179:0x038a  */
    /* JADX WARN: Code duplicated, block: B:180:0x038c  */
    /* JADX WARN: Code duplicated, block: B:185:0x039e A[Catch: Exception -> 0x03a3, TryCatch #0 {Exception -> 0x03a3, blocks: (B:183:0x0395, B:185:0x039e, B:191:0x03b4, B:189:0x03a5), top: B:208:0x0395 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03a5 A[Catch: Exception -> 0x03a3, TryCatch #0 {Exception -> 0x03a3, blocks: (B:183:0x0395, B:185:0x039e, B:191:0x03b4, B:189:0x03a5), top: B:208:0x0395 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x03b4 A[Catch: Exception -> 0x03a3, TRY_LEAVE, TryCatch #0 {Exception -> 0x03a3, blocks: (B:183:0x0395, B:185:0x039e, B:191:0x03b4, B:189:0x03a5), top: B:208:0x0395 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:195:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:196:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:199:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:201:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:208:0x0395 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
    public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i3;
        boolean z3;
        View view2;
        int i4;
        Activity activityYFl;
        Context context;
        boolean zYFl;
        int i5;
        String strCqy;
        String str;
        if (YFl(view, 2, f3, f4, f5, f6, sparseArray, z2)) {
            return;
        }
        ((C6639Sg) this).f66292vc.mo59364wN(true);
        ((C6639Sg) this).f66292vc.OPr();
        if (!((C6639Sg) this).f66292vc.mo59365wN()) {
            ((C6639Sg) this).f66292vc.YFl(true);
        }
        if (Wwa.m59383wN(((C6639Sg) this).f66292vc)) {
            Wwa wwa = ((C6639Sg) this).f66292vc;
            C6247tN.m57908Sg(wwa, ((C6639Sg) this).DSW, wwa.iyg());
        }
        if (this.pDU != null) {
            if (this.f66288lG == null) {
                this.f66288lG = new HashMap();
            }
            this.f66288lG.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.pDU.mo55672wN()));
        }
        int iRog = ((C6639Sg) this).f66292vc.rog();
        ((C6639Sg) this).f66292vc.mo59370zB(0);
        InterfaceC6291vc interfaceC6291vc = this.rkt;
        if (interfaceC6291vc != null) {
            interfaceC6291vc.YFl(iRog > 0 ? iRog : 0);
        }
        Map<String, Object> map = this.f66288lG;
        if (map != null) {
            map.remove("dsp_click_type");
            this.f66288lG.remove("click_probability_jump");
            this.f66288lG.remove("auto_click");
        }
        if (iRog > 0) {
            if (this.f66288lG == null) {
                this.f66288lG = new HashMap();
            }
            if (((C6639Sg) this).f66292vc.mo59368yn() && iRog < 11) {
                this.f66288lG.put("dsp_click_type", Integer.valueOf(iRog));
            }
            if (iRog >= 11 && ((C6639Sg) this).f66292vc.mo59257Ja() == 0) {
                this.f66288lG.put("click_probability_jump", Integer.valueOf(C6735vc.YFl(iRog)));
            }
        }
        if (((C6639Sg) this).f66292vc.mo59368yn()) {
            if (view != null) {
                Object tag = view.getTag(570425345);
                if (tag instanceof String) {
                    str = (String) tag;
                } else {
                    str = "VAST_ACTION_BUTTON";
                }
            } else {
                str = "VAST_ACTION_BUTTON";
            }
            ((C6639Sg) this).f66292vc.mo59235Af().m59020wN(str);
            if (!TextUtils.isEmpty(str)) {
                YFl(str);
            }
            WeakReference<InterfaceC28300YFl> weakReference = this.Sco;
            long videoProgress = (weakReference == null || weakReference.get() == null) ? 0L : this.Sco.get().getVideoProgress();
            if ("VAST_ICON".equals(str)) {
                if (((C6639Sg) this).f66292vc.mo59235Af().m59010Sg() != null) {
                    ((C6639Sg) this).f66292vc.mo59235Af().m59010Sg().YFl(videoProgress);
                }
            } else if (!"VAST_END_CARD".equals(str)) {
                ((C6639Sg) this).f66292vc.mo59235Af().YFl().DSW(videoProgress);
            } else if (((C6639Sg) this).f66292vc.mo59235Af().m59015tN() != null) {
                ((C6639Sg) this).f66292vc.mo59235Af().m59015tN().YFl(videoProgress);
            }
        }
        if (m58963nc() && AlY(view) && !this.f66296tN) {
            super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
            return;
        }
        if (this.AlY == null) {
            this.AlY = C6707lG.YFl();
        }
        if (this.AlY != null && YFl(view, z2)) {
            JSONObject jSONObjectYFl = C6766qO.YFl(view);
            pDU pdu = this.f66293wN;
            if (pdu != null) {
                int i6 = pdu.YoT;
                JSONObject jSONObject3 = pdu.f66754GA;
                JSONObject jSONObject4 = pdu.f66757lG;
                i3 = i6;
                z3 = pdu.Wwa;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                jSONObject = jSONObjectYFl;
                jSONObject2 = null;
                i3 = -1;
                z3 = false;
            }
            long j3 = this.UZM;
            long j4 = this.f66303YI;
            WeakReference<View> weakReference2 = this.NjR;
            View viewAlY = weakReference2 == null ? AlY() : weakReference2.get();
            WeakReference<View> weakReference3 = this.f66289nc;
            C6717nc c6717ncYFl = YFl(f3, f4, f5, f6, sparseArray, j3, j4, viewAlY, weakReference3 == null ? m58961wN() : weakReference3.get(), m58960vc(), C6957GS.m60096wN(this.AlY), C6957GS.DSW(this.AlY), C6957GS.m60094vc(this.AlY), i3, jSONObject, jSONObject2);
            this.f66287eT = c6717ncYFl;
            if (z3) {
                C6247tN.YFl("click", ((C6639Sg) this).f66292vc, c6717ncYFl, ((C6639Sg) this).DSW, true, this.f66288lG, z2 ? 1 : 2);
                return;
            }
            int iMo59320ko = ((C6639Sg) this).f66292vc.mo59320ko();
            if (iMo59320ko == 2 || iMo59320ko == 3) {
                view2 = view;
                if (iMo59320ko == 3) {
                    strCqy = ((C6639Sg) this).f66292vc.Cqy();
                    if (TextUtils.isEmpty(strCqy) && strCqy.contains("play.google.com/store")) {
                        if (!AlY.YFl(this.AlY, strCqy, strCqy.substring(strCqy.indexOf("?id=") + 4), ((C6639Sg) this).DSW, ((C6639Sg) this).f66292vc)) {
                            if (this.f66285GA == null) {
                                Wwa wwa2 = ((C6639Sg) this).f66292vc;
                                C6717nc c6717nc = this.f66287eT;
                                String str2 = ((C6639Sg) this).DSW;
                                Map<String, Object> map2 = this.f66288lG;
                                if (z2) {
                                    i4 = 1;
                                } else {
                                    i4 = 2;
                                }
                                C6247tN.YFl("click_button", wwa2, c6717nc, str2, true, map2, i4);
                            } else {
                                Wwa wwa3 = ((C6639Sg) this).f66292vc;
                                C6717nc c6717nc2 = this.f66287eT;
                                String str3 = ((C6639Sg) this).DSW;
                                Map<String, Object> map3 = this.f66288lG;
                                if (z2) {
                                    i4 = 1;
                                } else {
                                    i4 = 2;
                                }
                                C6247tN.YFl("click_button", wwa3, c6717nc2, str3, true, map3, i4);
                            }
                            if (view2 != null) {
                                if (view.getId() != 520093726) {
                                }
                                C6708mn.YFl(true);
                            } else if (((Boolean) view2.getTag(520093762)).booleanValue()) {
                                C6708mn.YFl(true);
                            }
                            if (view2 != null) {
                            }
                            if (activityYFl == null) {
                                context = this.AlY;
                            } else {
                                context = activityYFl;
                            }
                            zYFl = C6708mn.YFl(context, ((C6639Sg) this).f66292vc, this.qsH, this.f66285GA, this.Wwa, ((C6639Sg) this).DSW, this.rkt, true, iRog);
                            C6708mn.YFl(false);
                            if (this.YFl) {
                                Wwa wwa4 = ((C6639Sg) this).f66292vc;
                                C6717nc c6717nc3 = this.f66287eT;
                                String str4 = ((C6639Sg) this).DSW;
                                Map<String, Object> map4 = this.f66288lG;
                                if (z2) {
                                    i5 = 1;
                                } else {
                                    i5 = 2;
                                }
                                C6247tN.YFl("click", wwa4, c6717nc3, str4, zYFl, map4, i5);
                            }
                        } else if (this.YFl) {
                            C6247tN.YFl("click", ((C6639Sg) this).f66292vc, this.f66287eT, ((C6639Sg) this).DSW, true, this.f66288lG, z2 ? 1 : 2);
                        }
                    } else {
                        if (this.f66285GA == null || this.f66295Sg) {
                            Wwa wwa5 = ((C6639Sg) this).f66292vc;
                            C6717nc c6717nc4 = this.f66287eT;
                            String str5 = ((C6639Sg) this).DSW;
                            Map<String, Object> map5 = this.f66288lG;
                            if (z2) {
                                i4 = 1;
                            } else {
                                i4 = 2;
                            }
                            C6247tN.YFl("click_button", wwa5, c6717nc4, str5, true, map5, i4);
                        }
                        if (view2 != null) {
                            try {
                                if (view.getId() != 520093726 || (view2 instanceof C6611vc)) {
                                    C6708mn.YFl(true);
                                } else if (((Boolean) view2.getTag(520093762)).booleanValue()) {
                                    C6708mn.YFl(true);
                                }
                            } catch (Exception unused) {
                            }
                        } else if (((Boolean) view2.getTag(520093762)).booleanValue()) {
                            C6708mn.YFl(true);
                        }
                        activityYFl = view2 != null ? C6125Sg.YFl(view) : null;
                        if (activityYFl == null) {
                            context = this.AlY;
                        } else {
                            context = activityYFl;
                        }
                        zYFl = C6708mn.YFl(context, ((C6639Sg) this).f66292vc, this.qsH, this.f66285GA, this.Wwa, ((C6639Sg) this).DSW, this.rkt, true, iRog);
                        C6708mn.YFl(false);
                        if (this.YFl) {
                            Wwa wwa6 = ((C6639Sg) this).f66292vc;
                            C6717nc c6717nc5 = this.f66287eT;
                            String str6 = ((C6639Sg) this).DSW;
                            Map<String, Object> map6 = this.f66288lG;
                            if (z2) {
                                i5 = 1;
                            } else {
                                i5 = 2;
                            }
                            C6247tN.YFl("click", wwa6, c6717nc5, str6, zYFl, map6, i5);
                        }
                    }
                } else {
                    if (this.f66285GA == null) {
                        Wwa wwa7 = ((C6639Sg) this).f66292vc;
                        C6717nc c6717nc6 = this.f66287eT;
                        String str7 = ((C6639Sg) this).DSW;
                        Map<String, Object> map7 = this.f66288lG;
                        if (z2) {
                            i4 = 1;
                        } else {
                            i4 = 2;
                        }
                        C6247tN.YFl("click_button", wwa7, c6717nc6, str7, true, map7, i4);
                    } else {
                        Wwa wwa8 = ((C6639Sg) this).f66292vc;
                        C6717nc c6717nc7 = this.f66287eT;
                        String str8 = ((C6639Sg) this).DSW;
                        Map<String, Object> map8 = this.f66288lG;
                        if (z2) {
                            i4 = 1;
                        } else {
                            i4 = 2;
                        }
                        C6247tN.YFl("click_button", wwa8, c6717nc7, str8, true, map8, i4);
                    }
                    if (view2 != null) {
                        if (view.getId() != 520093726) {
                        }
                        C6708mn.YFl(true);
                    } else if (((Boolean) view2.getTag(520093762)).booleanValue()) {
                        C6708mn.YFl(true);
                    }
                    if (view2 != null) {
                    }
                    if (activityYFl == null) {
                        context = this.AlY;
                    } else {
                        context = activityYFl;
                    }
                    zYFl = C6708mn.YFl(context, ((C6639Sg) this).f66292vc, this.qsH, this.f66285GA, this.Wwa, ((C6639Sg) this).DSW, this.rkt, true, iRog);
                    C6708mn.YFl(false);
                    if (this.YFl) {
                        Wwa wwa9 = ((C6639Sg) this).f66292vc;
                        C6717nc c6717nc8 = this.f66287eT;
                        String str9 = ((C6639Sg) this).DSW;
                        Map<String, Object> map9 = this.f66288lG;
                        if (z2) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                        C6247tN.YFl("click", wwa9, c6717nc8, str9, zYFl, map9, i5);
                    }
                }
            } else if (iMo59320ko != 4) {
                if (iMo59320ko == 5) {
                    String strM58962Sg = m58962Sg(((C6639Sg) this).DSW);
                    if (!TextUtils.isEmpty(strM58962Sg)) {
                        C6247tN.YFl("click_call", ((C6639Sg) this).f66292vc, this.f66287eT, strM58962Sg, true, this.f66288lG, z2 ? 1 : 2);
                    }
                    C6247tN.YFl("click", ((C6639Sg) this).f66292vc, this.f66287eT, ((C6639Sg) this).DSW, Sco.m60125tN(view.getContext(), ((C6639Sg) this).f66292vc.mo59258Jc()), this.f66288lG, z2 ? 1 : 2);
                    view2 = view;
                } else if (iMo59320ko != 8) {
                    view2 = view;
                    iMo59320ko = -1;
                } else {
                    view2 = view;
                    if (iMo59320ko == 3) {
                        strCqy = ((C6639Sg) this).f66292vc.Cqy();
                        if (TextUtils.isEmpty(strCqy)) {
                            if (this.f66285GA == null) {
                                Wwa wwa10 = ((C6639Sg) this).f66292vc;
                                C6717nc c6717nc9 = this.f66287eT;
                                String str10 = ((C6639Sg) this).DSW;
                                Map<String, Object> map10 = this.f66288lG;
                                if (z2) {
                                    i4 = 1;
                                } else {
                                    i4 = 2;
                                }
                                C6247tN.YFl("click_button", wwa10, c6717nc9, str10, true, map10, i4);
                            } else {
                                Wwa wwa11 = ((C6639Sg) this).f66292vc;
                                C6717nc c6717nc10 = this.f66287eT;
                                String str11 = ((C6639Sg) this).DSW;
                                Map<String, Object> map11 = this.f66288lG;
                                if (z2) {
                                    i4 = 1;
                                } else {
                                    i4 = 2;
                                }
                                C6247tN.YFl("click_button", wwa11, c6717nc10, str11, true, map11, i4);
                            }
                            if (view2 != null) {
                                if (view.getId() != 520093726) {
                                }
                                C6708mn.YFl(true);
                            } else if (((Boolean) view2.getTag(520093762)).booleanValue()) {
                                C6708mn.YFl(true);
                            }
                            if (view2 != null) {
                            }
                            if (activityYFl == null) {
                                context = this.AlY;
                            } else {
                                context = activityYFl;
                            }
                            zYFl = C6708mn.YFl(context, ((C6639Sg) this).f66292vc, this.qsH, this.f66285GA, this.Wwa, ((C6639Sg) this).DSW, this.rkt, true, iRog);
                            C6708mn.YFl(false);
                            if (this.YFl) {
                                Wwa wwa12 = ((C6639Sg) this).f66292vc;
                                C6717nc c6717nc11 = this.f66287eT;
                                String str12 = ((C6639Sg) this).DSW;
                                Map<String, Object> map12 = this.f66288lG;
                                if (z2) {
                                    i5 = 1;
                                } else {
                                    i5 = 2;
                                }
                                C6247tN.YFl("click", wwa12, c6717nc11, str12, zYFl, map12, i5);
                            }
                        } else {
                            if (this.f66285GA == null) {
                                Wwa wwa13 = ((C6639Sg) this).f66292vc;
                                C6717nc c6717nc12 = this.f66287eT;
                                String str13 = ((C6639Sg) this).DSW;
                                Map<String, Object> map13 = this.f66288lG;
                                if (z2) {
                                    i4 = 1;
                                } else {
                                    i4 = 2;
                                }
                                C6247tN.YFl("click_button", wwa13, c6717nc12, str13, true, map13, i4);
                            } else {
                                Wwa wwa14 = ((C6639Sg) this).f66292vc;
                                C6717nc c6717nc13 = this.f66287eT;
                                String str14 = ((C6639Sg) this).DSW;
                                Map<String, Object> map14 = this.f66288lG;
                                if (z2) {
                                    i4 = 1;
                                } else {
                                    i4 = 2;
                                }
                                C6247tN.YFl("click_button", wwa14, c6717nc13, str14, true, map14, i4);
                            }
                            if (view2 != null) {
                                if (view.getId() != 520093726) {
                                }
                                C6708mn.YFl(true);
                            } else if (((Boolean) view2.getTag(520093762)).booleanValue()) {
                                C6708mn.YFl(true);
                            }
                            if (view2 != null) {
                            }
                            if (activityYFl == null) {
                                context = this.AlY;
                            } else {
                                context = activityYFl;
                            }
                            zYFl = C6708mn.YFl(context, ((C6639Sg) this).f66292vc, this.qsH, this.f66285GA, this.Wwa, ((C6639Sg) this).DSW, this.rkt, true, iRog);
                            C6708mn.YFl(false);
                            if (this.YFl) {
                                Wwa wwa15 = ((C6639Sg) this).f66292vc;
                                C6717nc c6717nc14 = this.f66287eT;
                                String str15 = ((C6639Sg) this).DSW;
                                Map<String, Object> map15 = this.f66288lG;
                                if (z2) {
                                    i5 = 1;
                                } else {
                                    i5 = 2;
                                }
                                C6247tN.YFl("click", wwa15, c6717nc14, str15, zYFl, map15, i5);
                            }
                        }
                    } else {
                        if (this.f66285GA == null) {
                            Wwa wwa16 = ((C6639Sg) this).f66292vc;
                            C6717nc c6717nc15 = this.f66287eT;
                            String str16 = ((C6639Sg) this).DSW;
                            Map<String, Object> map16 = this.f66288lG;
                            if (z2) {
                                i4 = 1;
                            } else {
                                i4 = 2;
                            }
                            C6247tN.YFl("click_button", wwa16, c6717nc15, str16, true, map16, i4);
                        } else {
                            Wwa wwa17 = ((C6639Sg) this).f66292vc;
                            C6717nc c6717nc16 = this.f66287eT;
                            String str17 = ((C6639Sg) this).DSW;
                            Map<String, Object> map17 = this.f66288lG;
                            if (z2) {
                                i4 = 1;
                            } else {
                                i4 = 2;
                            }
                            C6247tN.YFl("click_button", wwa17, c6717nc16, str17, true, map17, i4);
                        }
                        if (view2 != null) {
                            if (view.getId() != 520093726) {
                            }
                            C6708mn.YFl(true);
                        } else if (((Boolean) view2.getTag(520093762)).booleanValue()) {
                            C6708mn.YFl(true);
                        }
                        if (view2 != null) {
                        }
                        if (activityYFl == null) {
                            context = this.AlY;
                        } else {
                            context = activityYFl;
                        }
                        zYFl = C6708mn.YFl(context, ((C6639Sg) this).f66292vc, this.qsH, this.f66285GA, this.Wwa, ((C6639Sg) this).DSW, this.rkt, true, iRog);
                        C6708mn.YFl(false);
                        if (this.YFl) {
                            Wwa wwa18 = ((C6639Sg) this).f66292vc;
                            C6717nc c6717nc17 = this.f66287eT;
                            String str18 = ((C6639Sg) this).DSW;
                            Map<String, Object> map18 = this.f66288lG;
                            if (z2) {
                                i5 = 1;
                            } else {
                                i5 = 2;
                            }
                            C6247tN.YFl("click", wwa18, c6717nc17, str18, zYFl, map18, i5);
                        }
                    }
                }
            } else if (!C6711Ne.m59213Sg(((C6639Sg) this).f66292vc) || (this.f66285GA == null && this.Wwa == null)) {
                view2 = view;
                InterfaceC6291vc interfaceC6291vc2 = this.rkt;
                if (interfaceC6291vc2 != null) {
                    interfaceC6291vc2.AlY();
                    Map<String, Object> map19 = this.f66288lG;
                    if (((C6639Sg) this).f66292vc.mo59365wN() && !((C6639Sg) this).f66292vc.AlY()) {
                        map19.put("auto_click", Boolean.TRUE);
                        ((C6639Sg) this).f66292vc.mo59279Sg(false);
                    }
                    if (this.YFl) {
                        C6247tN.YFl("click", ((C6639Sg) this).f66292vc, this.f66287eT, ((C6639Sg) this).DSW, true, map19, z2 ? 1 : 2);
                    }
                }
            } else {
                view2 = view;
                activityYFl = view2 != null ? C6125Sg.YFl(view) : null;
                boolean zYFl2 = C6708mn.YFl(activityYFl == null ? this.AlY : activityYFl, ((C6639Sg) this).f66292vc, this.qsH, this.f66285GA, this.Wwa, ((C6639Sg) this).DSW, this.rkt, true, iRog);
                if (this.YFl) {
                    C6247tN.YFl("click", ((C6639Sg) this).f66292vc, this.f66287eT, ((C6639Sg) this).DSW, zYFl2, this.f66288lG, z2 ? 1 : 2);
                }
            }
            C6639Sg.YFl yFl = this.YoT;
            if (yFl != null) {
                yFl.YFl(view2, iMo59320ko);
            }
        }
    }

    public void YFl(InterfaceC28300YFl interfaceC28300YFl) {
        this.Sco = new WeakReference<>(interfaceC28300YFl);
    }

    public void YFl(boolean z2) {
        this.YFl = z2;
    }

    protected boolean YFl() {
        Wwa wwa = ((C6639Sg) this).f66292vc;
        if (wwa == null) {
            return true;
        }
        int iMo59637Sg = C6707lG.AlY().mo59637Sg(wwa.mo59319kU());
        int iM57470tN = C6122EH.m57470tN(C6707lG.YFl());
        if (iMo59637Sg == 1) {
            return Sco.AlY(iM57470tN);
        }
        if (iMo59637Sg == 2) {
            return Sco.m60134wN(iM57470tN) || Sco.AlY(iM57470tN) || Sco.m60129vc(iM57470tN);
        }
        if (iMo59637Sg != 3) {
            return iMo59637Sg != 5 || Sco.AlY(iM57470tN) || Sco.m60129vc(iM57470tN);
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    public void m58965tN(boolean z2) {
        this.f66296tN = z2;
    }

    /* JADX INFO: renamed from: tN */
    public boolean mo58868tN() {
        return false;
    }
}
