package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.component.utils.C6131nc;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.InterfaceC6309vc;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl.C6306tN;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6978lu;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class rkt {
    private final PAGNativeAd AlY;
    private InterfaceC6309vc DSW;

    /* JADX INFO: renamed from: GA */
    private C6639Sg f66940GA;

    /* JADX INFO: renamed from: Sg */
    private InterfaceC6291vc f66941Sg;
    private final com.bytedance.sdk.openadsdk.core.model.Wwa YFl;

    /* JADX INFO: renamed from: eT */
    private InterfaceC5494tN f66942eT;

    /* JADX INFO: renamed from: nc */
    private final com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl f66943nc;
    private com.bytedance.sdk.openadsdk.core.p165Sg.YFl pDU;
    private long qsH;

    /* JADX INFO: renamed from: tN */
    private final Context f66944tN;

    /* JADX INFO: renamed from: vc */
    private final String f66945vc;

    /* JADX INFO: renamed from: wN */
    private List<View> f66946wN = new ArrayList();
    private final com.bytedance.sdk.openadsdk.AlY.DSW NjR = new com.bytedance.sdk.openadsdk.AlY.DSW();
    private final AtomicBoolean YoT = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes5.dex */
    private static class YFl implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: Sg */
        private final ViewGroup f66949Sg;
        private final com.bytedance.sdk.openadsdk.AlY.DSW YFl;

        public YFl(com.bytedance.sdk.openadsdk.AlY.DSW dsw, ViewGroup viewGroup) {
            this.YFl = dsw;
            this.f66949Sg = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.YFl.YFl(System.currentTimeMillis(), C6740pq.YFl(this.f66949Sg));
        }
    }

    public rkt(Context context, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str, com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl) {
        this.AlY = pAGNativeAd;
        this.YFl = wwa;
        this.f66944tN = context;
        this.f66945vc = str;
        this.f66943nc = yFl;
        if (wwa.mo59320ko() == 4) {
            this.f66941Sg = com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW.YFl(context, wwa, str);
        }
    }

    private DSW AlY(ViewGroup viewGroup) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof DSW) {
                return (DSW) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    private DSW m59602Sg(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, InterfaceC6309vc interfaceC6309vc) {
        this.DSW = interfaceC6309vc;
        viewGroup.addOnLayoutChangeListener(new YFl(this.NjR, viewGroup));
        this.f66946wN = list;
        DSW dswAlY = AlY(viewGroup);
        if (dswAlY == null) {
            dswAlY = new DSW(this.f66944tN, viewGroup);
            viewGroup.addView(dswAlY);
        }
        dswAlY.YFl();
        dswAlY.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.f66946wN) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        dswAlY.setRefCreativeViews(list3);
        return dswAlY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59604Sg() {
        if (this.qsH > 0) {
            C6247tN.YFl(String.valueOf(SystemClock.elapsedRealtime() - this.qsH), this.YFl, this.f66945vc, this.NjR);
            this.qsH = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59605Sg(ViewGroup viewGroup) {
        this.NjR.YFl(System.currentTimeMillis(), C6740pq.YFl(viewGroup));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59606Sg(ViewGroup viewGroup, View view) {
        if (this.YoT.get()) {
            return;
        }
        this.YoT.set(true);
        if (this.AlY instanceof C6306tN) {
            C6766qO c6766qOM58023Sg = this.f66943nc.m58023Sg();
            if (c6766qOM58023Sg != null) {
                c6766qOM58023Sg.qsH();
            }
            ((C6306tN) this.AlY).YFl(true);
        }
        this.NjR.YFl(System.currentTimeMillis(), C6740pq.YFl(viewGroup));
        this.qsH = SystemClock.elapsedRealtime();
        m59609tN(viewGroup);
        InterfaceC6309vc interfaceC6309vc = this.DSW;
        if (interfaceC6309vc != null) {
            interfaceC6309vc.YFl(this.AlY);
        }
        if (this.YFl.mo59348rE()) {
            Sco.YFl(this.YFl, view);
        }
        if (this.YFl.mo59235Af() != null) {
            this.YFl.mo59235Af().YFl().YFl(0L);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m59607Sg(C6639Sg c6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl) {
        com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl2 = this.f66943nc;
        if (yFl2 != null && yFl2.m58023Sg() != null) {
            C6766qO c6766qOM58023Sg = this.f66943nc.m58023Sg();
            if ((c6639Sg instanceof com.bytedance.sdk.openadsdk.core.qsH.NjR) && (yFl instanceof com.bytedance.sdk.openadsdk.core.qsH.qsH)) {
                c6766qOM58023Sg.setClickListener((com.bytedance.sdk.openadsdk.core.qsH.NjR) c6639Sg);
                c6766qOM58023Sg.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.qsH.qsH) yFl);
            }
            c6766qOM58023Sg.setJsbLandingPageOpenListener(new InterfaceC6844vc() { // from class: com.bytedance.sdk.openadsdk.core.rkt.3
                @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc
                public void YFl() {
                    if (rkt.this.DSW != null) {
                        rkt.this.DSW.onAdClicked();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl3 = this.f66943nc;
        if (yFl3 != null && yFl3.YFl() != null) {
            this.f66943nc.YFl().setOnClickListener(yFl);
            this.f66943nc.YFl().setOnTouchListener(yFl);
        }
        com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl4 = this.f66943nc;
        if (yFl4 != null) {
            yFl4.YFl(yFl);
            this.f66943nc.YFl(c6639Sg);
        }
    }

    private void YFl(final ViewGroup viewGroup) {
        C6978lu.YFl(viewGroup, true, 5, new C6978lu.Sg() { // from class: com.bytedance.sdk.openadsdk.core.rkt.6
            @Override // com.bytedance.sdk.openadsdk.utils.C6978lu.Sg
            /* JADX INFO: renamed from: Sg */
            public void mo59610Sg() {
                rkt.this.m59604Sg();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C6978lu.Sg
            public void YFl() {
                rkt.this.m59605Sg(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C6978lu.Sg
            public void YFl(View view, boolean z2) {
                if (z2) {
                    rkt.this.m59606Sg(viewGroup, view);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.utils.C6978lu.Sg
            public void YFl(boolean z2) {
                rkt.this.YFl(z2, viewGroup);
            }
        }, null);
    }

    private void YFl(@NonNull ViewGroup viewGroup, @Nullable View view) {
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        Context contextYFl = viewGroup != null ? C6125Sg.YFl(viewGroup) : null;
        if (contextYFl == null) {
            contextYFl = this.f66944tN;
        }
        if (this.YFl.mo59266Ne() == 2) {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl;
            String str = this.f66945vc;
            this.f66940GA = new com.bytedance.sdk.openadsdk.core.qsH.NjR(contextYFl, wwa, str, Sco.YFl(str));
        } else {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 = this.YFl;
            String str2 = this.f66945vc;
            this.f66940GA = new C6639Sg(contextYFl, wwa2, str2, Sco.YFl(str2));
        }
        this.f66940GA.YFl(viewGroup);
        this.f66940GA.YFl(this.f66942eT);
        this.f66940GA.m58958Sg(view);
        this.f66940GA.YFl(this.f66941Sg);
        this.f66940GA.YFl(this.AlY);
        this.f66940GA.YFl(map);
        this.f66940GA.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.core.rkt.1
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view2, int i3) {
                if (rkt.this.DSW != null) {
                    rkt.this.DSW.onAdClicked();
                }
            }
        });
        if (this.YFl.mo59266Ne() == 2) {
            Context context = this.f66944tN;
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa3 = this.YFl;
            String str3 = this.f66945vc;
            this.pDU = new com.bytedance.sdk.openadsdk.core.qsH.qsH(context, wwa3, str3, Sco.YFl(str3));
        } else {
            Context context2 = this.f66944tN;
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa4 = this.YFl;
            String str4 = this.f66945vc;
            this.pDU = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(context2, wwa4, str4, Sco.YFl(str4));
        }
        this.pDU.YFl(viewGroup);
        this.pDU.YFl(this.f66942eT);
        this.pDU.m58958Sg(view);
        this.pDU.YFl(this.f66941Sg);
        this.pDU.YFl(this.AlY);
        this.pDU.YFl(map);
        this.pDU.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.core.rkt.2
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view2, int i3) {
                if (rkt.this.DSW != null) {
                    rkt.this.DSW.onAdClicked();
                }
                C6287wN.YFl(rkt.this.YFl, 9);
                rkt.this.f66943nc.m58022GA();
            }
        });
    }

    private void YFl(@NonNull ViewGroup viewGroup, DSW dsw, List<View> list, @Nullable List<View> list2) {
        C6639Sg c6639Sg = this.f66940GA;
        if (c6639Sg == null || this.pDU == null) {
            return;
        }
        dsw.YFl(list, c6639Sg);
        dsw.YFl(list2, this.pDU);
        YFl(this.f66940GA, this.pDU);
        YFl(dsw, viewGroup);
    }

    private void YFl(@NonNull ViewGroup viewGroup, List<View> list, @Nullable List<View> list2) {
        C6639Sg c6639Sg = this.f66940GA;
        if (c6639Sg == null || this.pDU == null) {
            return;
        }
        YFl(list, c6639Sg);
        YFl(list2, this.pDU);
        YFl(this.f66940GA, this.pDU);
        YFl(viewGroup);
    }

    private void YFl(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, InterfaceC6309vc interfaceC6309vc) {
        this.DSW = interfaceC6309vc;
        viewGroup.addOnLayoutChangeListener(new YFl(this.NjR, viewGroup));
        this.f66946wN = list;
        YFl(list2, (AbstractViewOnClickListenerC6640tN) null);
        if (list != null) {
            for (View view : this.f66946wN) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        YFl(list3, (AbstractViewOnClickListenerC6640tN) null);
    }

    private void YFl(DSW dsw, final ViewGroup viewGroup) {
        dsw.setCallback(new DSW.YFl() { // from class: com.bytedance.sdk.openadsdk.core.rkt.5
            @Override // com.bytedance.sdk.openadsdk.core.DSW.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo58660Sg() {
                rkt.this.m59604Sg();
            }

            @Override // com.bytedance.sdk.openadsdk.core.DSW.YFl
            public void YFl() {
                rkt.this.m59605Sg(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.DSW.YFl
            @JProtect
            public void YFl(View view) {
                rkt.this.m59606Sg(viewGroup, view);
            }

            @Override // com.bytedance.sdk.openadsdk.core.DSW.YFl
            public void YFl(boolean z2) {
                rkt.this.YFl(z2, viewGroup);
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void YFl(C6639Sg c6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl) {
        if (this.YFl.mo59266Ne() == 2) {
            m59607Sg(c6639Sg, yFl);
        } else {
            YFl(yFl);
        }
    }

    private void YFl(com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl) {
        if (com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().AlY(String.valueOf(this.YFl.mo59319kU()))) {
            com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl2 = this.f66943nc;
            if (yFl2 != null && yFl2.YFl() != null) {
                this.f66943nc.YFl().setOnClickListener(yFl);
                this.f66943nc.YFl().setOnTouchListener(yFl);
            }
            com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl3 = this.f66943nc;
            if (yFl3 != null) {
                yFl3.YFl(yFl);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl4 = this.f66943nc;
        if (yFl4 != null && yFl4.YFl() != null) {
            PAGMediaView pAGMediaViewYFl = this.f66943nc.YFl();
            AbstractViewOnClickListenerC6640tN abstractViewOnClickListenerC6640tN = new AbstractViewOnClickListenerC6640tN() { // from class: com.bytedance.sdk.openadsdk.core.rkt.4
                @Override // com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
                protected void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            pAGMediaViewYFl.setOnClickListener(abstractViewOnClickListenerC6640tN);
            pAGMediaViewYFl.setOnTouchListener(abstractViewOnClickListenerC6640tN);
        }
        com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl5 = this.f66943nc;
        if (yFl5 != null) {
            yFl5.YFl((com.bytedance.sdk.openadsdk.core.p165Sg.YFl) null);
        }
    }

    private void YFl(List<View> list, AbstractViewOnClickListenerC6640tN abstractViewOnClickListenerC6640tN) {
        if (C6131nc.m57497Sg(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(abstractViewOnClickListenerC6640tN);
                    view.setOnTouchListener(abstractViewOnClickListenerC6640tN);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(boolean z2, ViewGroup viewGroup) {
        if (z2 && this.YFl.xSx() && !this.YFl.VRF()) {
            this.YFl.DSW(true);
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl;
            C6247tN.YFl(wwa, this.f66945vc, wwa.mo59243EQ());
        }
        if (z2 || this.qsH <= 0) {
            this.NjR.YFl(System.currentTimeMillis(), C6740pq.YFl(viewGroup));
            this.qsH = SystemClock.elapsedRealtime();
        } else {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.qsH);
            this.NjR.YFl(System.currentTimeMillis(), C6740pq.YFl(viewGroup));
            C6247tN.YFl(strValueOf, this.YFl, this.f66945vc, this.NjR);
            this.qsH = 0L;
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m59609tN(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f66946wN != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.f66946wN) {
                    if (view != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("width", view.getWidth());
                            jSONObject2.put("height", view.getHeight());
                            jSONObject2.put("alpha", view.getAlpha());
                        } catch (Throwable unused) {
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("image_view", jSONArray.toString());
            }
            if (viewGroup != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("width", viewGroup.getWidth());
                    jSONObject3.put("height", viewGroup.getHeight());
                    jSONObject3.put("alpha", viewGroup.getAlpha());
                } catch (Throwable unused2) {
                }
                jSONObject.put("root_view", jSONObject3.toString());
            }
            PAGMediaView pAGMediaViewQsH = this.f66943nc.qsH();
            if (pAGMediaViewQsH != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("width", C6957GS.AlY(this.f66944tN, pAGMediaViewQsH.getWidth()) * 1.0f);
                    jSONObject4.put("height", C6957GS.AlY(this.f66944tN, pAGMediaViewQsH.getHeight()) * 1.0f);
                } catch (Throwable unused3) {
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            C6766qO c6766qOM58023Sg = this.f66943nc.m58023Sg();
            if (c6766qOM58023Sg != null && (wwa = this.YFl) != null) {
                jSONObject.put("dynamic_show_type", wwa.UZM());
                c6766qOM58023Sg.YFl(jSONObject, this.YFl);
            }
            C6247tN.YFl(this.YFl, this.f66945vc, jSONObject);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("InteractionManager", "onShowFun json error", e3);
        }
    }

    public com.bytedance.sdk.openadsdk.AlY.DSW YFl() {
        return this.NjR;
    }

    public void YFl(View view, int i3) {
        InterfaceC6309vc interfaceC6309vc = this.DSW;
        if (interfaceC6309vc != null) {
            interfaceC6309vc.onAdClicked();
        }
    }

    public void YFl(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, @Nullable View view, InterfaceC6309vc interfaceC6309vc) {
        YFl(viewGroup, list, list2, list3, interfaceC6309vc);
        YFl(viewGroup, view);
        YFl(viewGroup, list2, list3);
    }

    public void YFl(InterfaceC5494tN interfaceC5494tN) {
        this.f66942eT = interfaceC5494tN;
        C6639Sg c6639Sg = this.f66940GA;
        if (c6639Sg != null) {
            c6639Sg.YFl(interfaceC5494tN);
        }
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = this.pDU;
        if (yFl != null) {
            yFl.YFl(interfaceC5494tN);
        }
    }
}
