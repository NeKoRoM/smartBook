package com.bytedance.sdk.openadsdk.YFl.p153Sg;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.YoT.C6661vc;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.rkt;
import com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.YFl.Sg.Sg */
/* JADX INFO: loaded from: classes6.dex */
public class C6299Sg extends qsH implements InterfaceC5494tN.AlY, InterfaceC5494tN.tN, YFl.InterfaceC28313YFl {

    /* JADX INFO: renamed from: GA */
    private long f65280GA;
    private final YFl NjR;
    private AdSlot YoT;

    /* JADX INFO: renamed from: eT */
    private boolean f65281eT;

    /* JADX INFO: renamed from: nc */
    private boolean f65282nc;
    private InterfaceC6308tN qsH;

    public C6299Sg(@NonNull Context context, @NonNull Wwa wwa, int i3, AdSlot adSlot) {
        super(context, wwa, i3, true);
        this.f65282nc = false;
        this.f65281eT = true;
        this.f65300wN = i3;
        this.YoT = adSlot;
        this.NjR = new YFl();
        YFl(this.f65299vc);
        YFl("embeded_ad");
        this.AlY.YFl(this);
    }

    public C6299Sg(@NonNull Context context, @NonNull Wwa wwa, int i3, AdSlot adSlot, YFl yFl, rkt rktVar) {
        super(context, wwa, i3, false);
        this.f65282nc = false;
        this.f65281eT = true;
        this.AlY = yFl;
        this.YFl = rktVar;
        this.f65300wN = i3;
        this.YoT = adSlot;
        this.NjR = new YFl();
        YFl(this.f65299vc);
        YFl("embeded_ad");
        yFl.YFl(this);
    }

    private void YFl(int i3) {
        int iMo59637Sg = C6707lG.AlY().mo59637Sg(i3);
        int iM57470tN = C6122EH.m57470tN(C6707lG.YFl());
        if (3 == iMo59637Sg) {
            this.f65282nc = false;
            this.f65281eT = false;
        } else {
            if (1 == iMo59637Sg && Sco.AlY(iM57470tN)) {
                this.f65282nc = false;
            } else if (2 == iMo59637Sg) {
                if (Sco.m60134wN(iM57470tN) || Sco.AlY(iM57470tN) || Sco.m60129vc(iM57470tN)) {
                    this.f65282nc = false;
                }
            } else if (4 == iMo59637Sg) {
                this.f65282nc = true;
            } else if (5 == iMo59637Sg && (Sco.AlY(iM57470tN) || Sco.m60129vc(iM57470tN))) {
            }
            this.f65281eT = true;
        }
        YFl yFl = this.AlY;
        if (yFl != null) {
            yFl.YFl(this.f65282nc);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.AlY
    public void YFl(int i3, int i4) {
        InterfaceC6308tN interfaceC6308tN = this.qsH;
        if (interfaceC6308tN != null) {
            interfaceC6308tN.YFl(i3, i4);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    public void YFl(long j3, long j4) {
        this.f65280GA = j3;
    }

    public void YFl(InterfaceC6308tN interfaceC6308tN) {
        this.qsH = interfaceC6308tN;
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.qsH
    protected void YFl(String str) {
        super.YFl(str);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: d_ */
    public void mo55675d_() {
        InterfaceC6308tN interfaceC6308tN = this.qsH;
        if (interfaceC6308tN != null) {
            interfaceC6308tN.YFl(this);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: g_ */
    public void mo55676g_() {
        InterfaceC6308tN interfaceC6308tN = this.qsH;
        if (interfaceC6308tN != null) {
            interfaceC6308tN.mo58029Sg(this);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: h_ */
    public void mo55677h_() {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: i_ */
    public void mo55678i_() {
        InterfaceC6308tN interfaceC6308tN = this.qsH;
        if (interfaceC6308tN != null) {
            interfaceC6308tN.mo58030tN(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.qsH, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        YFl yFl = this.AlY;
        if (yFl != null) {
            yFl.YoT();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl.InterfaceC28313YFl
    /* JADX INFO: renamed from: vc */
    public YFl mo58018vc() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: wN */
    public View m58019wN() {
        C6611vc c6611vc;
        Wwa wwa = this.f65297Sg;
        if (wwa != null && this.f65298tN != null) {
            if (Wwa.m59383wN(wwa)) {
                try {
                    c6611vc = new C6611vc(this.f65298tN, this.f65297Sg, this.YFl.YFl());
                    Wwa wwa2 = this.f65297Sg;
                    if (wwa2 != null && wwa2.mo59368yn()) {
                        C6661vc c6661vcYFl = c6611vc.YFl((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        YFl yFl = this.AlY;
                        if (yFl != null) {
                            yFl.YFl(c6661vcYFl);
                        }
                    }
                    this.YFl.YFl(c6611vc.getNativeVideoController());
                    YFl yFl2 = this.AlY;
                    if (yFl2 != null) {
                        yFl2.YFl(c6611vc);
                    }
                    c6611vc.setVideoAdClickListenerTTNativeAd(this);
                    c6611vc.setAdCreativeClickListener(new C6611vc.YFl() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.Sg.1
                        @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc.YFl
                        public void YFl(View view, int i3) {
                            rkt rktVar = C6299Sg.this.YFl;
                            if (rktVar != null) {
                                rktVar.YFl(view, i3);
                            }
                        }
                    });
                    c6611vc.setControllerStatusCallBack(new C6611vc.Sg() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.Sg.2
                        @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc.Sg
                        public void YFl(boolean z2, long j3, long j4, long j5, boolean z3) {
                            C6299Sg.this.NjR.YFl = z2;
                            C6299Sg.this.NjR.f67179wN = j3;
                            C6299Sg.this.NjR.f67178vc = j4;
                            C6299Sg.this.NjR.DSW = j5;
                            C6299Sg.this.NjR.AlY = z3;
                        }
                    });
                    c6611vc.setVideoAdLoadListener(this);
                    c6611vc.setVideoAdInteractionListener(this);
                    if (5 == this.f65300wN) {
                        c6611vc.setIsAutoPlay(this.f65282nc ? this.YoT.isAutoPlay() : this.f65281eT);
                    } else {
                        c6611vc.setIsAutoPlay(this.f65281eT);
                    }
                    c6611vc.setIsQuiet(C6707lG.AlY().mo59678tN(String.valueOf(this.f65299vc)));
                } catch (Exception e3) {
                    ApmHelper.reportCustomError("", "getAdView null", e3);
                    c6611vc = null;
                }
            } else {
                c6611vc = null;
            }
            if (Wwa.m59383wN(this.f65297Sg) && c6611vc != null && c6611vc.YFl(0L, true, false)) {
                return c6611vc;
            }
            ApmHelper.reportCustomError(this.f65297Sg.ZLB() + StringUtils.COMMA + c6611vc, "getAdView null", new RuntimeException());
        }
        return null;
    }
}
