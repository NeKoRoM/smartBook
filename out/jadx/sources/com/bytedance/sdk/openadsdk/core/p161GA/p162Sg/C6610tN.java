package com.bytedance.sdk.openadsdk.core.p161GA.p162Sg;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.WorkerThread;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.InterfaceC5502Sg;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.YoT.C6661vc;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN;
import com.bytedance.sdk.openadsdk.core.qsH.VOe;
import com.bytedance.sdk.openadsdk.p149GA.C6268GA;
import com.bytedance.sdk.openadsdk.p149GA.pDU;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.Sg.tN */
/* JADX INFO: loaded from: classes5.dex */
public class C6610tN extends com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl {
    private int BPI;

    /* JADX INFO: renamed from: Bh */
    private int f66130Bh;
    private int Cqy;

    /* JADX INFO: renamed from: GS */
    private final boolean f66131GS;

    /* JADX INFO: renamed from: Ld */
    private final C6124Ne.YFl f66132Ld;
    private final String Sco;

    /* JADX INFO: renamed from: UI */
    private WeakReference<InterfaceC5494tN.AlY> f66133UI;

    /* JADX INFO: renamed from: VB */
    private boolean f66134VB;

    /* JADX INFO: renamed from: ZU */
    private WeakReference<YFl> f66135ZU;
    private final Runnable dGX;
    private InterfaceC6609Sg fIu;

    /* JADX INFO: renamed from: iY */
    private final com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl f66136iY;

    /* JADX INFO: renamed from: ko */
    private DSW f66137ko;

    /* JADX INFO: renamed from: lu */
    private final boolean f66138lu;

    /* JADX INFO: renamed from: mB */
    private boolean f66139mB;

    /* JADX INFO: renamed from: mn */
    private long f66140mn;

    /* JADX INFO: renamed from: pq */
    private long f66141pq;

    /* JADX INFO: renamed from: zB */
    private final boolean f66142zB;

    /* JADX INFO: renamed from: zG */
    private int f66143zG;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.Sg.tN$YFl */
    /* JADX INFO: loaded from: classes7.dex */
    public interface YFl {
        void YFl(int i3);

        /* JADX INFO: renamed from: vc */
        void mo58833vc();
    }

    public C6610tN(Context context, ViewGroup viewGroup, Wwa wwa, String str, boolean z2, boolean z3, boolean z4, DSW dsw) {
        super(context, wwa, viewGroup);
        this.f66141pq = 0L;
        this.f66140mn = 0L;
        this.f66139mB = true;
        this.BPI = 0;
        this.f66143zG = 0;
        this.f66136iY = new com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1
            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            public void AlY(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
                com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH.mo59235Af();
                if (yFlMo59235Af != null && yFlMo59235Af.YFl() != null) {
                    yFlMo59235Af.YFl().m58985Sg(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).NjR);
                }
                C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH, 3);
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO != null) {
                    ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO.YFl(0);
                }
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            /* JADX INFO: renamed from: Sg */
            public void mo55690Sg(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.removeCallbacks(C6610tN.this.dGX);
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C6610tN.this.f66133UI != null && C6610tN.this.f66133UI.get() != null) {
                            C6610tN.this.f66133UI.get();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW != null) {
                            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.mo55656Sg();
                        }
                    }
                });
                if (C6610tN.this.f66142zB) {
                    return;
                }
                C6610tN c6610tN = C6610tN.this;
                c6610tN.YFl(c6610tN.f66137ko);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            /* JADX INFO: renamed from: Sg */
            public void mo55691Sg(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, int i3) {
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH, 5);
                            if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO != null) {
                                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO.YFl(9);
                            }
                        } catch (Exception unused) {
                        }
                        C6610tN.this.Sco();
                    }
                });
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH.mo59235Af() == null || ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH.mo59235Af().YFl() == null) {
                    return;
                }
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH.mo59235Af().YFl().AlY(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).NjR);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, int i3) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66209bZ = false;
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.removeCallbacks(C6610tN.this.dGX);
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.mo55656Sg();
                    }
                });
                C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH, 0);
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO != null) {
                    ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO.YFl(5);
                }
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, int i3, int i4) {
                com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        C6610tN.this.m58806lu();
                    }
                });
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, int i3, int i4, int i5) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66209bZ = true;
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW != null) {
                            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.m58862lG();
                            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.postDelayed(C6610tN.this.dGX, 8000L);
                        }
                    }
                });
                C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH, 2);
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO != null) {
                    ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO.YFl(4);
                }
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, long j3) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66209bZ = false;
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.removeCallbacks(C6610tN.this.dGX);
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW != null) {
                            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.mo55656Sg();
                        }
                        if (!((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66202EH || C6610tN.this.f66135ZU == null || C6610tN.this.f66135ZU.get() == null) {
                            return;
                        }
                        ((YFl) C6610tN.this.f66135ZU.get()).mo58833vc();
                    }
                });
                C6610tN.this.m58879pq();
                C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH, 0);
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO != null) {
                    ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO.m59051tN();
                }
                C6610tN c6610tN = C6610tN.this;
                c6610tN.YFl(c6610tN.f66137ko);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, final long j3, final long j4) {
                if (Math.abs(j3 - ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).NjR) < 50) {
                    return;
                }
                C6610tN c6610tN = C6610tN.this;
                c6610tN.YFl(c6610tN.f66137ko);
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        C6610tN.this.YFl(j3, j4);
                        C6610tN.this.m58780Sg(j3, j4);
                    }
                });
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, final com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl yFl2) {
                YoT.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).YFl, "onError: " + yFl2.m55747b() + ", " + yFl2.m55746a() + ", " + yFl2.m55749d());
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        int iM55747b = yFl2.m55747b();
                        int iM55746a = yFl2.m55746a();
                        if (!C6610tN.this.m58877YI() || iM55746a == -1004) {
                            if (C6610tN.this.m58819tN(iM55747b, iM55746a)) {
                                YoT.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).YFl, "Play video error，show result page、、、、、、、");
                                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH, (WeakReference<Context>) null, false);
                                C6610tN.this.mo55670tN(true);
                                C6610tN.this.AlY();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW != null) {
                                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.mo55656Sg();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66205Ga != null) {
                                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66205Ga.mo55674Sg(C6610tN.this.f66140mn, com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.YFl.m55653a(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).NjR, ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).Cfr));
                            }
                            if (C6610tN.this.f66133UI == null || C6610tN.this.f66133UI.get() == null || C6610tN.this.m58877YI()) {
                                return;
                            }
                            ((InterfaceC5494tN.AlY) C6610tN.this.f66133UI.get()).YFl(iM55747b, iM55746a);
                        }
                    }
                });
                C6610tN.this.YFl(yFl2);
                com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH.mo59235Af();
                if (yFlMo59235Af != null && yFlMo59235Af.YFl() != null) {
                    yFlMo59235Af.YFl().YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.GENERAL_LINEAR_AD_ERROR);
                }
                C6287wN.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH, 6);
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO != null) {
                    ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO.YFl(14);
                }
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl, boolean z5) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW != null) {
                            ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.mo55656Sg();
                        }
                    }
                });
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            /* JADX INFO: renamed from: tN */
            public void mo55692tN(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl
            /* JADX INFO: renamed from: wN */
            public void mo55693wN(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
                com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH.mo59235Af();
                if (yFlMo59235Af != null && yFlMo59235Af.YFl() != null) {
                    yFlMo59235Af.YFl().m58989tN(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).NjR);
                }
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO != null) {
                    ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).dXO.YFl(1);
                }
            }
        };
        this.f66130Bh = 0;
        this.dGX = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW != null) {
                    ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).qsH, (WeakReference<Context>) null, false);
                    ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.mo55656Sg();
                    C6610tN.this.mo55670tN(true);
                    YoT.YFl(((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).YFl, "Show result page after error.......showAdCard");
                }
            }
        };
        this.f66132Ld = new C6124Ne.YFl() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.6
            @Override // com.bytedance.sdk.component.utils.C6124Ne.YFl
            @WorkerThread
            public void YFl(Context context2, Intent intent, boolean z5, final int i3) {
                C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C6610tN.this.m58824wN(i3);
                    }
                });
            }
        };
        this.f66134VB = false;
        this.Cqy = C6122EH.m57470tN(context);
        YFl(z2);
        this.Sco = str;
        try {
            this.BPI = viewGroup.getWidth();
            this.f66143zG = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        YFl(context);
        this.f66142zB = true;
        this.f66131GS = z3;
        this.f66138lu = z4;
        if (dsw != null) {
            this.f66137ko = dsw;
        }
    }

    private void AlY(int i3) {
        if (this.Cqy == i3) {
            return;
        }
        this.Cqy = i3;
        if (i3 != 4 && i3 != 0) {
            this.Wwa = false;
        }
        if (!this.Wwa && !mo55659EH() && this.f66131GS) {
            m58783Sg(2, i3);
        }
        WeakReference<YFl> weakReference = this.f66135ZU;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f66135ZU.get().YFl(this.Cqy);
    }

    /* JADX INFO: renamed from: GS */
    private void m58772GS() {
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN != null) {
            if (!c6601tN.DSW()) {
                this.f66218vc.YFl(false, this.NjR, this.rkt);
            } else if (this.f66203GA) {
                wXo();
            } else {
                m58876Sg(this.f66211hQ);
            }
        }
        if (this.aIu.get()) {
            m58871Ga();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sco() {
        this.f66130Bh++;
        C6612wN c6612wN = this.DSW;
        if (c6612wN == null) {
            return;
        }
        c6612wN.mo55656Sg();
        InterfaceC5494tN.YFl yFl = this.f66205Ga;
        if (yFl != null) {
            yFl.YFl(this.f66140mn, com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.YFl.m55653a(this.NjR, this.Cfr));
        }
        this.f66140mn = System.currentTimeMillis() - this.f66141pq;
        if (this.f66139mB) {
            this.DSW.YFl(this.qsH, (WeakReference<Context>) null, true);
        }
        if (!this.wXo) {
            this.wXo = true;
            long j3 = this.Cfr;
            m58780Sg(j3, j3);
            long j4 = this.Cfr;
            this.NjR = j4;
            this.f66214nc = j4;
            m58875Sg(this.f66137ko);
        }
        if (!this.f66202EH && this.f66216qO) {
            mo55658wN(this.DSW, null);
        }
        this.pDU = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58780Sg(long j3, long j4) {
        this.qsH.mo59351tN(j3);
        this.NjR = j3;
        this.Cfr = j4;
        this.DSW.YFl(j3, j4);
        this.DSW.YFl(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.YFl.m55653a(j3, j4));
        try {
            InterfaceC5494tN.YFl yFl = this.f66205Ga;
            if (yFl != null) {
                yFl.YFl(j3, j4);
            }
        } catch (Throwable th) {
            YoT.YFl(this.YFl, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = this.qsH.mo59235Af();
        if (yFlMo59235Af == null || yFlMo59235Af.YFl() == null) {
            return;
        }
        yFlMo59235Af.YFl().YFl(j3, j4, this.dXO);
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m58783Sg(int i3, int i4) {
        if (i4 == 0) {
            YFl();
            this.f66212lG = true;
            C6612wN c6612wN = this.DSW;
            if (c6612wN != null) {
                c6612wN.YFl(this.qsH, (WeakReference<Context>) null, false);
            }
        }
        if (i4 != 4 && i4 != 0) {
            C6612wN c6612wN2 = this.DSW;
            if (c6612wN2 != null) {
                c6612wN2.YFl();
            }
            YFl();
            this.f66212lG = true;
            this.Wwa = false;
            C6612wN c6612wN3 = this.DSW;
            if (c6612wN3 != null) {
                return c6612wN3.YFl(i3, this.qsH.BPI(), this.f66138lu);
            }
        } else if (i4 == 4) {
            this.f66212lG = false;
            C6612wN c6612wN4 = this.DSW;
            if (c6612wN4 != null) {
                c6612wN4.m58856EH();
            }
        }
        return true;
    }

    private void YFl(Context context) {
        ViewGroup pdu = this.f66202EH ? new pDU(context) : new C6268GA(context);
        if (this.f66202EH) {
            this.DSW = new C6612wN(context, pdu, true, 17, this.qsH, this, VOe());
        } else {
            this.DSW = new AlY(context, pdu, true, 17, this.qsH, this, false);
        }
        this.DSW.YFl(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lu */
    public void m58806lu() {
        C6601tN c6601tN;
        int i3;
        int i4;
        try {
            if (m58808mB() != null && (c6601tN = this.f66218vc) != null && this.UZM != null) {
                int iAlY = c6601tN.AlY();
                int iMo55362wN = this.f66218vc.mo55362wN();
                final int width = this.UZM.getWidth();
                final int height = this.UZM.getHeight();
                if (width > 0 && height > 0 && iMo55362wN > 0 && iAlY > 0) {
                    if (iAlY == iMo55362wN) {
                        i4 = width > height ? height : width;
                        i3 = i4;
                    } else if (iAlY > iMo55362wN) {
                        i4 = (int) ((((double) width) * 1.0d) / ((double) ((iAlY * 1.0f) / iMo55362wN)));
                        i3 = width;
                    } else {
                        i3 = (int) ((((double) height) * 1.0d) / ((double) ((iMo55362wN * 1.0f) / iAlY)));
                        i4 = height;
                    }
                    if (i4 <= height && i4 > 0) {
                        height = i4;
                    }
                    if (i3 <= width && i3 > 0) {
                        width = i3;
                    }
                    this.f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                                layoutParams.addRule(13);
                                if (C6610tN.this.m58808mB() instanceof TextureView) {
                                    ((TextureView) C6610tN.this.m58808mB()).setLayoutParams(layoutParams);
                                    String unused = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).YFl;
                                } else if (C6610tN.this.m58808mB() instanceof SurfaceView) {
                                    ((SurfaceView) C6610tN.this.m58808mB()).setLayoutParams(layoutParams);
                                    String unused2 = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).YFl;
                                }
                            } catch (Throwable unused3) {
                                String unused4 = ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).YFl;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            Objects.toString(this.f66210eT);
            Objects.toString(m58808mB());
        } catch (Throwable th) {
            th.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mB */
    public InterfaceC5502Sg m58808mB() {
        C6612wN c6612wN;
        if (this.f66210eT.getResources().getConfiguration().orientation != 1 || (c6612wN = this.DSW) == null) {
            return null;
        }
        return c6612wN.m58857GA();
    }

    /* JADX INFO: renamed from: tN */
    private void m58817tN(C5501tN c5501tN) {
        c5501tN.m55760tN(0);
        this.f66218vc.YFl(c5501tN);
        this.f66141pq = System.currentTimeMillis();
        this.DSW.m58864tN(8);
        this.DSW.m58864tN(0);
        YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66218vc == null) {
                    return;
                }
                C6610tN.this.f66141pq = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).DSW.AlY(0);
                ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).f66218vc.YFl(true, ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).NjR, ((com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl) C6610tN.this).rkt);
            }
        });
        if (this.f66202EH) {
            Wwa();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public boolean m58819tN(int i3, int i4) {
        boolean z2 = i3 == -1010 || i3 == -1007 || i3 == -1004 || i3 == -110 || i3 == 100 || i3 == 200;
        if (i4 == 1 || i4 == 700 || i4 == 800) {
            return true;
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wN */
    public void m58824wN(int i3) {
        AlY(i3);
        if (i3 == 4) {
            this.f66212lG = false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void AlY() {
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN != null) {
            c6601tN.YoT();
            this.f66218vc = null;
        }
        if (this.f66139mB) {
            if ("embeded_ad".equals(this.Sco)) {
                this.DSW.aIu();
            } else {
                this.DSW.YFl(this.qsH, (WeakReference<Context>) null, true);
            }
            this.f66217tN.removeCallbacksAndMessages(null);
            this.YoT.clear();
            if (this.f66202EH) {
                m58830mn();
            }
        }
    }

    public void DSW(boolean z2) {
        this.f66139mB = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public void mo55661Sg() {
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.YFl();
        }
        C6612wN c6612wN2 = this.DSW;
        if (c6612wN2 != null) {
            c6612wN2.Wwa();
        }
        m58772GS();
    }

    public void Wwa() {
        if (this.f66134VB || !this.f66206Ne) {
            return;
        }
        Context applicationContext = C6707lG.YFl().getApplicationContext();
        this.f66134VB = true;
        C6124Ne.YFl(this.f66132Ld, applicationContext);
    }

    public C6661vc YFl(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.qsH.mo59368yn()) {
            return null;
        }
        if (this.dXO == null) {
            this.dXO = C6661vc.YFl();
        }
        this.dXO.YFl(view, this.qsH.mo59235Af().pDU());
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    Object obj = pair.second;
                    this.dXO.YFl((View) pair.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                }
            }
        }
        return this.dXO;
    }

    public void YFl(int i3, int i4) {
        if (i3 == 0 || i4 == 0) {
            return;
        }
        this.BPI = i3;
        this.f66143zG = i4;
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
            qsH(false);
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

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl
    public void YFl(InterfaceC5493Sg interfaceC5493Sg, View view, boolean z2) {
        m58881vc(!this.f66216qO);
        if (this.f66210eT instanceof Activity) {
            C6612wN c6612wN = this.DSW;
            if (c6612wN != null) {
                c6612wN.mo58753Sg(this.UZM);
                this.DSW.mo58758tN(false);
            }
            YFl(1);
            WeakReference<InterfaceC5494tN.Sg> weakReference = this.f66208YI;
            InterfaceC5494tN.Sg sg = weakReference != null ? weakReference.get() : null;
            if (sg != null) {
                sg.YFl(this.f66216qO);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(InterfaceC5494tN.AlY alY) {
        this.f66133UI = new WeakReference<>(alY);
    }

    public void YFl(PAGNativeAd pAGNativeAd) {
        C6612wN c6612wN;
        if (!this.f66202EH || (c6612wN = this.DSW) == null) {
            return;
        }
        c6612wN.YFl(pAGNativeAd);
    }

    public void YFl(InterfaceC6609Sg interfaceC6609Sg) {
        this.fIu = interfaceC6609Sg;
    }

    public void YFl(YFl yFl) {
        this.f66135ZU = new WeakReference<>(yFl);
    }

    public void YFl(final C6611vc.YFl yFl) {
        C6612wN c6612wN;
        if (!this.f66202EH || (c6612wN = this.DSW) == null) {
            return;
        }
        c6612wN.YFl(new C6611vc.YFl() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.tN.2
            @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc.YFl
            public void YFl(View view, int i3) {
                C6611vc.YFl yFl2 = yFl;
                if (yFl2 != null) {
                    yFl2.YFl(view, i3);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(boolean z2, int i3) {
        if (!this.wXo && this.aIu.get()) {
            if (z2) {
                C6250EH.YFl yFl = new C6250EH.YFl();
                yFl.YFl(mo55672wN());
                yFl.m57933tN(qsH());
                yFl.m57928Sg(mo55671vc());
                yFl.m57932tN(i3);
                yFl.AlY(DSW());
                com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(this.DSW, yFl, this.f66137ko);
                this.wXo = false;
            } else {
                dXO();
            }
        }
        AlY();
        C6661vc c6661vc = this.dXO;
        if (c6661vc != null) {
            c6661vc.AlY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public boolean YFl(C5501tN c5501tN) {
        if (this.f66218vc != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty(c5501tN.m55751GA())) {
            YoT.YFl(this.YFl, "[video] play video stop , because no video info");
            return false;
        }
        mo55670tN(false);
        c5501tN.m55751GA();
        mo55663Sg(c5501tN);
        Cfr();
        C6661vc c6661vc = this.dXO;
        if (c6661vc != null) {
            c6661vc.YFl(false, 0.0f);
        }
        if (!VOe.m59549Sg(this.Sco) || this.NjR <= 0) {
            this.NjR = c5501tN.DSW();
        }
        if (c5501tN.DSW() <= 0) {
            this.wXo = false;
            this.aIu.set(false);
        } else {
            long jDSW = c5501tN.DSW();
            this.NjR = jDSW;
            this.f66214nc = Math.max(this.f66214nc, jDSW);
        }
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.YFl();
            if (this.f66130Bh == 0) {
                this.DSW.DSW();
            }
            this.DSW.m58865tN(c5501tN.m55764wN(), c5501tN.m55762vc());
            this.DSW.m58866tN(this.UZM);
            this.DSW.YFl(c5501tN.m55764wN(), c5501tN.m55762vc());
        }
        if (this.f66218vc == null) {
            C6601tN c6601tN = new C6601tN();
            this.f66218vc = c6601tN;
            c6601tN.YFl(this.f66136iY);
        }
        m58880qO();
        this.f66140mn = 0L;
        try {
            m58817tN(c5501tN);
            return true;
        } catch (Exception e3) {
            YoT.YFl(this.YFl, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e3)));
            return false;
        }
    }

    /* JADX INFO: renamed from: mn */
    public void m58830mn() {
        if (this.f66134VB && this.f66206Ne) {
            this.f66134VB = false;
            C6124Ne.YFl(this.f66132Ld);
        }
    }

    public void qsH(boolean z2) {
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.YFl();
        }
        C6612wN c6612wN2 = this.DSW;
        if (c6612wN2 != null && z2) {
            c6612wN2.Wwa();
        }
        m58772GS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.YFl.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: tN */
    public void mo55668tN() {
        YFl(true, 3);
    }

    /* JADX INFO: renamed from: tN */
    public void m58831tN(int i3) {
        AlY(i3);
        if (i3 == 4) {
            this.f66212lG = false;
            mo55661Sg();
        }
    }

    /* JADX INFO: renamed from: zB */
    public void m58832zB() {
        C6661vc c6661vc = this.dXO;
        if (c6661vc != null) {
            c6661vc.YFl(13);
        }
    }
}
