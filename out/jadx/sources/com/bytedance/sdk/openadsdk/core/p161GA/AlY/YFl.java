package com.bytedance.sdk.openadsdk.core.p161GA.AlY;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.InterfaceC5502Sg;
import com.bytedance.sdk.component.adexpress.AlY.C5975Sg;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.YoT.C6661vc;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN;
import com.bytedance.sdk.openadsdk.core.p168eT.C6700tN;
import com.bytedance.sdk.openadsdk.p149GA.pDU;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class YFl extends com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl {
    private InterfaceC28297YFl BPI;

    /* JADX INFO: renamed from: GS */
    private long f66088GS;
    private final DSW Sco;

    /* JADX INFO: renamed from: UI */
    private final int f66089UI;

    /* JADX INFO: renamed from: ZU */
    private final Runnable f66090ZU;

    /* JADX INFO: renamed from: lu */
    private long f66091lu;

    /* JADX INFO: renamed from: mB */
    private boolean f66092mB;

    /* JADX INFO: renamed from: mn */
    protected boolean f66093mn;

    /* JADX INFO: renamed from: pq */
    protected long f66094pq;

    /* JADX INFO: renamed from: zB */
    final C6601tN.Sg f66095zB;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl$1 */
    class C65971 implements C6601tN.Sg {

        /* JADX INFO: renamed from: Sg */
        private boolean f66096Sg = true;

        C65971() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        public void AlY(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
            com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH.mo59235Af();
            if (yFlMo59235Af != null && yFlMo59235Af.YFl() != null) {
                yFlMo59235Af.YFl().m58985Sg(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).NjR);
            }
            C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH, 3);
            if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO != null) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO.YFl(0);
            }
            if (YFl.this.BPI != null) {
                YFl.this.BPI.YFl(2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        /* JADX INFO: renamed from: Sg */
        public void mo55690Sg(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
            String unused = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl;
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.removeCallbacks(YFl.this.f66090ZU);
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW != null) {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW.mo55656Sg();
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        /* JADX INFO: renamed from: Sg */
        public void mo55691Sg(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, int i3) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg
        public void YFl(int i3, int i4) {
            YFl yFl = YFl.this;
            yFl.m58875Sg(yFl.Sco);
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).VOe.AlY = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66218vc.aIu();
            YFl.this.Cfr();
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).aIu.set(false);
            YFl yFl2 = YFl.this;
            yFl2.YFl(yFl2.Sco);
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
            String unused = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl;
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO != null) {
                        try {
                            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO.YFl(9);
                        } catch (Exception unused2) {
                        }
                    }
                    YFl.this.m58701ZU();
                }
            });
            com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH.mo59235Af();
            if (yFlMo59235Af != null && yFlMo59235Af.YFl() != null) {
                long jMo55672wN = YFl.this.mo55672wN();
                yFlMo59235Af.YFl().AlY(jMo55672wN);
                yFlMo59235Af.YFl().m58993wN(jMo55672wN);
            }
            C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH, 5);
            if (YFl.this.BPI != null) {
                YFl.this.BPI.YFl(3);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, int i3) {
            String unused = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl;
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66209bZ = false;
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.removeCallbacks(YFl.this.f66090ZU);
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW != null) {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW.mo55656Sg();
                    }
                }
            });
            C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH, 0);
            if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO != null) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO.YFl(5);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, int i3, int i4) {
            String unused = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl;
            com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66218vc == null) {
                        return;
                    }
                    try {
                        final float fAlY = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66218vc.AlY();
                        final float fMo55362wN = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66218vc.mo55362wN();
                        if (fAlY == 0.0f || fMo55362wN == 0.0f) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.1.6.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!YFl.this.BPI()) {
                                    YFl.this.YFl(fAlY, fMo55362wN);
                                    return;
                                }
                                if (rkt.m59483Sg(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH) || ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).VOe.f66201wN == 4) {
                                    YFl.this.YFl(true, fAlY, fMo55362wN);
                                    return;
                                }
                                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH.dXO() == 3) {
                                    YFl.this.YFl(true, fAlY, fMo55362wN);
                                } else if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH.dXO() == 0) {
                                    YFl.this.m58729tN(fAlY, fMo55362wN);
                                } else {
                                    YFl.this.m58687Sg(fAlY, fMo55362wN);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        YoT.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, int i3, int i4, int i5) {
            String unused = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl;
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66209bZ = true;
            YFl.this.m58694UI();
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW != null) {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW.m58862lG();
                    }
                }
            });
            C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH, 3);
            if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO != null) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO.YFl(4);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, long j3) {
            String unused = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl;
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66209bZ = false;
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.removeCallbacks(YFl.this.f66090ZU);
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.1.2
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW != null) {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW.mo55656Sg();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).aIu.get()) {
                YFl yFl2 = YFl.this;
                yFl2.f66094pq = j3;
                yFl2.YFl(yFl2.Sco);
                YFl.this.m58879pq();
            }
            if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO != null) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO.m59051tN();
            }
            C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH, 0);
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, long j3, long j4) {
            if (Math.abs(j3 - ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).NjR) < 50) {
                return;
            }
            YFl yFl2 = YFl.this;
            yFl2.YFl(yFl2.Sco);
            YFl.this.YFl(j3, j4);
            YFl.this.m58688Sg(j3, j4);
            com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH.mo59235Af();
            if (yFlMo59235Af != null && yFlMo59235Af.YFl() != null) {
                yFlMo59235Af.YFl().YFl(j3, j4, ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO);
            }
            if (!this.f66096Sg || j4 - j3 >= 500) {
                return;
            }
            this.f66096Sg = false;
            YFl(yFl);
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl yFl2) {
            YoT.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl, "onError: " + yFl2.m55747b() + StringUtils.COMMA + yFl2.m55746a() + StringUtils.COMMA + yFl2.m55749d());
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.removeCallbacks(YFl.this.f66090ZU);
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW != null) {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW.mo55656Sg();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66205Ga != null) {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66205Ga.mo55674Sg(YFl.this.f66091lu, com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.YFl.m55653a(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).NjR, ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).Cfr));
                    }
                }
            });
            YFl.this.YFl(yFl2);
            C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH, 6);
            if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO != null) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO.YFl(14);
            }
            if (YFl.this.BPI != null) {
                YFl.this.BPI.YFl(4);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, boolean z2) {
            String unused = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl;
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.removeCallbacks(YFl.this.f66090ZU);
            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW != null) {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW.mo55656Sg();
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        /* JADX INFO: renamed from: tN */
        public void mo55692tN(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
            String unused = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl;
        }

        @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN.Sg, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
        /* JADX INFO: renamed from: wN */
        public void mo55693wN(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
            C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).qsH, 0);
            if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO != null) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).dXO.YFl(1);
            }
            if (YFl.this.BPI != null) {
                YFl.this.BPI.YFl(1);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC28297YFl {
        void YFl(int i3);
    }

    public YFl(Context context, ViewGroup viewGroup, Wwa wwa, DSW dsw) {
        super(context, wwa, viewGroup);
        this.f66088GS = 0L;
        this.f66091lu = 0L;
        this.f66092mB = false;
        this.f66094pq = 0L;
        this.f66093mn = false;
        this.f66095zB = new C65971();
        this.f66090ZU = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66205Ga != null) {
                    YFl.this.Wwa();
                    ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66205Ga.YFl();
                }
            }
        };
        this.Sco = dsw;
        this.f66089UI = wwa.mo59319kU();
        if (wwa.mo59368yn() && wwa.mo59235Af() != null && this.UZM != null) {
            if (this.dXO == null) {
                this.dXO = C6661vc.YFl();
            }
            this.dXO.YFl(this.UZM, wwa.mo59235Af().pDU());
        }
        C6612wN c6612wN = new C6612wN(context.getApplicationContext(), new pDU(context), true, 17, this.qsH, this);
        this.DSW = c6612wN;
        c6612wN.YFl(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean BPI() {
        return this.qsH.qjy() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58687Sg(float f3, float f4) {
        try {
            Objects.toString(this.qsH.mo59342pq());
            if (m58740zG()) {
                return;
            }
            int[] iArrM60085Sg = C6957GS.m60085Sg(C6707lG.YFl());
            boolean z2 = false;
            boolean z3 = this.qsH.SVa() == 1;
            float f5 = iArrM60085Sg[0];
            float f6 = iArrM60085Sg[1];
            if (z3) {
                if (f3 > f4) {
                    YFl(f5, f6, f3, f4, true);
                    return;
                }
            } else if (f3 < f4) {
                YFl(f5, f6, f3, f4, false);
                return;
            }
            float f7 = f3 / f4;
            float f8 = f5 / f6;
            if (z3) {
                if (f8 < 0.5625f && f7 == 0.5625f) {
                    f3 = (9.0f * f6) / 16.0f;
                    f4 = f6;
                    z2 = true;
                }
            } else if (f8 > 1.7777778f && f7 == 1.7777778f) {
                f4 = (9.0f * f5) / 16.0f;
                f3 = f5;
                z2 = true;
            }
            if (z2) {
                f5 = f3;
                f6 = f4;
            }
            int i3 = (int) f5;
            int i4 = (int) f6;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i4);
            layoutParams.addRule(13);
            if (Sco() != null) {
                if (Sco() instanceof TextureView) {
                    ((TextureView) Sco()).setLayoutParams(layoutParams);
                } else if (Sco() instanceof SurfaceView) {
                    ((SurfaceView) Sco()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.UZM.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i4;
                    layoutParams2.width = i3;
                    this.UZM.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            YoT.YFl(this.YFl, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58688Sg(final long j3, final long j4) {
        this.qsH.mo59351tN(j3);
        this.NjR = j3;
        this.Cfr = j4;
        final int iM55653a = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.YFl.m55653a(j3, j4);
        this.f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.4
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW.YFl(j3, j4);
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW.YFl(iM55653a);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66205Ga != null) {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66205Ga.YFl(j3, j4);
                    }
                } catch (Throwable th) {
                    YoT.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).YFl, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: UI */
    public void m58694UI() {
        int iMo59648ZU;
        int i3 = this.VOe.f66201wN;
        if (i3 == 2 || i3 == 1) {
            iMo59648ZU = C6707lG.AlY().mo59648ZU() * 1000;
        } else {
            iMo59648ZU = i3 == 4 ? C6707lG.AlY().NjR(String.valueOf(this.f66089UI)) : 5000;
        }
        this.f66217tN.removeCallbacks(this.f66090ZU);
        this.f66217tN.postDelayed(this.f66090ZU, iMo59648ZU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(float f3, float f4) {
        ViewGroup viewGroup;
        try {
            if (Sco() != null && this.f66218vc != null && (viewGroup = this.UZM) != null) {
                float width = viewGroup.getWidth();
                float f5 = f3 / (width * 1.0f);
                float height = this.UZM.getHeight();
                if (f5 <= f4 / (1.0f * height)) {
                    width = f3 * (height / f4);
                } else {
                    height = f4 * (width / f3);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (Sco() instanceof TextureView) {
                    ((TextureView) Sco()).setLayoutParams(layoutParams);
                } else if (Sco() instanceof SurfaceView) {
                    ((SurfaceView) Sco()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            YoT.YFl(this.YFl, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void YFl(float f3, float f4, float f5, float f6, boolean z2) {
        RelativeLayout.LayoutParams layoutParams;
        if (f5 <= 0.0f || f6 <= 0.0f) {
            try {
                f5 = this.qsH.BPI().m55710E();
                f6 = this.qsH.BPI().m55730k();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f6 > 0.0f && f5 > 0.0f) {
            if (z2) {
                if (f5 < f6) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f3, (int) ((f6 * f3) / f5));
            } else if (f5 > f6) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f5 * f4) / f6), (int) f4);
            }
            layoutParams.addRule(13);
            if (Sco() != null) {
                if (Sco() instanceof TextureView) {
                    ((TextureView) Sco()).setLayoutParams(layoutParams);
                } else if (Sco() instanceof SurfaceView) {
                    ((SurfaceView) Sco()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.UZM.getLayoutParams();
                if (!C5975Sg.YFl(C6707lG.YFl()) || this.UZM.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.UZM.setLayoutParams(layoutParams2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ZU */
    public void m58701ZU() {
        if (this.DSW == null) {
            return;
        }
        this.f66217tN.removeCallbacks(this.f66090ZU);
        this.DSW.mo55656Sg();
        this.f66091lu = System.currentTimeMillis() - this.f66088GS;
        if (!this.f66092mB) {
            this.f66092mB = true;
            long j3 = this.Cfr;
            m58688Sg(j3, j3);
            long j4 = this.Cfr;
            this.NjR = j4;
            this.f66214nc = j4;
            m58875Sg(this.Sco);
        }
        InterfaceC5494tN.YFl yFl = this.f66205Ga;
        if (yFl != null) {
            yFl.YFl(this.f66091lu, com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.YFl.m55653a(this.NjR, this.Cfr));
        }
        this.pDU = true;
    }

    /* JADX INFO: renamed from: mB */
    private void m58719mB() {
        this.f66218vc.m58750tN(m58878hQ());
        this.f66218vc.YFl(this.VOe);
        this.f66088GS = System.currentTimeMillis();
        this.DSW.m58864tN(8);
        this.DSW.m58864tN(0);
        YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.AlY.YFl.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66218vc == null) {
                    return;
                }
                YFl.this.f66088GS = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).DSW.AlY(0);
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).f66218vc.YFl(true, ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).NjR, ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) YFl.this).rkt);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m58729tN(float f3, float f4) {
        try {
            if (Sco() != null && this.f66218vc != null) {
                boolean z2 = this.qsH.SVa() == 1;
                int[] iArrM60085Sg = C6957GS.m60085Sg(C6707lG.YFl());
                YFl(iArrM60085Sg[0], iArrM60085Sg[1], f3, f4, z2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: zG */
    private boolean m58740zG() {
        return Sco() == null || this.f66218vc == null || (!C6700tN.YFl(this.qsH.UZM()) ? this.qsH.mo59327lu() != null : this.qsH.mo59280UI() != null) || this.qsH.Cfr() == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void AlY() {
        mo55668tN();
    }

    /* JADX INFO: renamed from: GS */
    public void m58743GS() {
        C6661vc c6661vc = this.dXO;
        if (c6661vc != null) {
            c6661vc.YFl(2);
        }
    }

    public InterfaceC5502Sg Sco() {
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            return c6612wN.m58857GA();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public void mo55661Sg() {
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.YFl();
            this.DSW.m58856EH();
            this.DSW.Wwa();
        }
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN != null) {
            if (!c6601tN.DSW()) {
                this.f66218vc.YFl(false, this.NjR, this.rkt);
            } else if (!this.f66203GA) {
                m58876Sg(this.f66211hQ);
            } else if (NjR.m58903Ne()) {
                this.f66218vc.m55350Sg(3);
                C6601tN c6601tN2 = this.f66218vc;
                c6601tN2.YFl(false, c6601tN2.mo55356lG(), this.rkt);
            } else {
                wXo();
            }
        }
        if (this.f66092mB || !this.aIu.get()) {
            return;
        }
        m58871Ga();
        com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = this.qsH.mo59235Af();
        if (yFlMo59235Af == null || yFlMo59235Af.YFl() == null) {
            return;
        }
        yFlMo59235Af.YFl().m58989tN(mo55672wN());
    }

    protected void Wwa() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    public void YFl(InterfaceC5493Sg interfaceC5493Sg, View view) {
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN == null) {
            return;
        }
        if (c6601tN.mo55361vc()) {
            YFl();
            this.DSW.m58860Sg(true, false);
            this.DSW.mo58759vc();
            return;
        }
        if (this.f66218vc.DSW()) {
            mo55661Sg();
            C6612wN c6612wN = this.DSW;
            if (c6612wN != null) {
                c6612wN.m58860Sg(false, false);
                return;
            }
            return;
        }
        C6612wN c6612wN2 = this.DSW;
        if (c6612wN2 != null) {
            c6612wN2.m58866tN(this.UZM);
        }
        AlY(this.NjR);
        C6612wN c6612wN3 = this.DSW;
        if (c6612wN3 != null) {
            c6612wN3.m58860Sg(false, false);
        }
    }

    public void YFl(InterfaceC28297YFl interfaceC28297YFl) {
        this.BPI = interfaceC28297YFl;
    }

    protected void YFl(boolean z2, float f3, float f4) {
        try {
            Objects.toString(this.qsH.mo59342pq());
            if (!m58740zG() || z2) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f3, (int) f4);
                layoutParams.addRule(13);
                if (Sco() != null) {
                    if (Sco() instanceof TextureView) {
                        ((TextureView) Sco()).setLayoutParams(layoutParams);
                    } else if (Sco() instanceof SurfaceView) {
                        ((SurfaceView) Sco()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.UZM.getLayoutParams();
                    if (this.UZM.getHeight() > 0) {
                        float fMin = Math.min(this.UZM.getWidth() / f3, this.UZM.getHeight() / f4);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f3 * fMin);
                            layoutParams.height = (int) (f4 * fMin);
                            if (Sco() instanceof TextureView) {
                                ((TextureView) Sco()).setLayoutParams(layoutParams);
                            } else if (Sco() instanceof SurfaceView) {
                                ((SurfaceView) Sco()).setLayoutParams(layoutParams);
                            }
                            if (this.VOe.f66201wN == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.UZM.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            YoT.YFl(this.YFl, "changeSize error", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(boolean z2, int i3) {
        mo55668tN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public boolean YFl(@NonNull C5501tN c5501tN) {
        View view;
        if (this.f66218vc != null) {
            YoT.YFl(this.YFl, "playVideoUrl: already invoked");
            return false;
        }
        c5501tN.m55751GA();
        if (TextUtils.isEmpty(c5501tN.m55751GA())) {
            YoT.YFl(this.YFl, "No video info");
            return false;
        }
        mo55663Sg(c5501tN);
        c5501tN.m55760tN(1);
        this.f66093mn = !c5501tN.m55751GA().startsWith("http");
        if (this.dXO != null) {
            int iMo59668nc = this.VOe.f66201wN == 1 ? C6707lG.AlY().mo59668nc(String.valueOf(this.f66089UI)) : C6707lG.AlY().mo59674qO(String.valueOf(this.f66089UI));
            ViewGroup viewGroup = this.UZM;
            if (viewGroup != null && (view = (View) viewGroup.getParent()) != null) {
                try {
                    View viewFindViewById = view.findViewById(C6956GA.YoT);
                    View viewFindViewById2 = view.findViewById(C6956GA.f67439CR);
                    C6661vc c6661vc = this.dXO;
                    FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                    c6661vc.YFl(viewFindViewById2, friendlyObstructionPurpose);
                    this.dXO.YFl(viewFindViewById, friendlyObstructionPurpose);
                } catch (Throwable unused) {
                }
            }
            this.dXO.YFl(iMo59668nc > 0, iMo59668nc / 1000.0f);
        }
        Cfr();
        if (c5501tN.DSW() > 0) {
            long jDSW = c5501tN.DSW();
            this.NjR = jDSW;
            this.f66214nc = Math.max(this.f66214nc, jDSW);
        }
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.YFl();
            this.DSW.DSW();
            this.DSW.m58865tN(c5501tN.m55764wN(), c5501tN.m55762vc());
            this.DSW.m58866tN(this.UZM);
        }
        C6601tN c6601tN = new C6601tN();
        this.f66218vc = c6601tN;
        c6601tN.YFl(this.f66095zB);
        m58880qO();
        this.f66091lu = 0L;
        m58719mB();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl
    /* JADX INFO: renamed from: bZ */
    public boolean mo58744bZ() {
        return true;
    }

    /* JADX INFO: renamed from: lu */
    public void m58745lu() {
        C6661vc c6661vc = this.dXO;
        if (c6661vc != null) {
            c6661vc.YFl(13);
        }
    }

    /* JADX INFO: renamed from: mn */
    public void m58746mn() {
        this.f66095zB.YFl((com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl) null, 0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: tN */
    public void mo55668tN() {
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN == null) {
            return;
        }
        c6601tN.YoT();
        this.f66218vc = null;
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.NjR();
        }
        this.f66217tN.removeCallbacks(this.f66090ZU);
        this.f66217tN.removeCallbacksAndMessages(null);
        C6661vc c6661vc = this.dXO;
        if (c6661vc != null) {
            c6661vc.AlY();
        }
    }

    /* JADX INFO: renamed from: zB */
    public void m58747zB() {
        if (this.f66092mB || !this.aIu.get()) {
            return;
        }
        m58871Ga();
        com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = this.qsH.mo59235Af();
        if (yFlMo59235Af == null || yFlMo59235Af.YFl() == null) {
            return;
        }
        yFlMo59235Af.YFl().m58989tN(mo55672wN());
    }
}
