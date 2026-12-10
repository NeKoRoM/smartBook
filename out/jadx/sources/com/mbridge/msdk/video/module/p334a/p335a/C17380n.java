package com.mbridge.msdk.video.module.p334a.p335a;

import com.google.android.gms.drive.MetadataChangeSet;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.signal.InterfaceC17507j;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.p340b.C17513c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.n */
/* JADX INFO: loaded from: classes11.dex */
public final class C17380n extends C17381o {

    /* JADX INFO: renamed from: l */
    private IJSFactory f126665l;

    /* JADX INFO: renamed from: m */
    private int f126666m;

    /* JADX INFO: renamed from: n */
    private boolean f126667n;

    /* JADX INFO: renamed from: o */
    private boolean f126668o;

    /* JADX INFO: renamed from: p */
    private int f126669p;

    /* JADX INFO: renamed from: q */
    private boolean f126670q;

    /* JADX INFO: renamed from: r */
    private MBridgeVideoView.InterfaceC17363a f126671r;

    public C17380n(IJSFactory iJSFactory, CampaignEx campaignEx, C17513c c17513c, C17520a c17520a, String str, String str2, int i3, int i4, InterfaceC17366a interfaceC17366a, int i5, boolean z2, int i6) {
        super(campaignEx, c17513c, c17520a, str, str2, interfaceC17366a, i5, z2);
        this.f126667n = false;
        this.f126668o = false;
        this.f126670q = false;
        this.f126665l = iJSFactory;
        this.f126666m = i3;
        this.f126667n = i4 == 0;
        this.f126669p = i6;
        if (iJSFactory == null) {
            this.f126635a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x028b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0293  */
    /* JADX WARN: Code duplicated, block: B:106:0x029d  */
    /* JADX WARN: Code duplicated, block: B:97:0x025f  */
    /* JADX WARN: Code duplicated, block: B:99:0x026a  */
    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17381o, com.mbridge.msdk.video.module.p334a.p335a.C17377k, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    /* JADX INFO: renamed from: a */
    public final void mo115024a(int i3, Object obj) {
        int i4;
        int i5;
        int i6 = i3;
        if (this.f126635a) {
            if (i6 != 1) {
                if (i6 == 2) {
                    this.f126665l.getJSVideoModule().dismissAllAlert();
                    if (i6 == 2) {
                        this.f126665l.getJSNotifyProxy().mo115561a(2, "");
                    }
                    this.f126665l.getJSVideoModule().videoOperate(3);
                    i4 = 16;
                    if (this.f126665l.getJSCommon().mo115537g() != 2) {
                        if (this.f126636b.getVideo_end_type() != 3) {
                            this.f126665l.getJSVideoModule().setVisible(8);
                        } else {
                            this.f126665l.getJSVideoModule().setVisible(0);
                        }
                        if (this.f126666m == 2 && !this.f126665l.getJSContainerModule().endCardShowing() && this.f126636b.getAdSpaceT() != 2) {
                            this.f126665l.getJSContainerModule().showEndcard(this.f126636b.getVideo_end_type());
                            i4 = i6;
                        }
                    }
                    this.f126665l.getJSNotifyProxy().mo115559a(1);
                    i6 = i4;
                } else if (i6 != 5) {
                    if (i6 == 6) {
                        this.f126665l.getJSVideoModule().dismissAllAlert();
                        if (i6 == 2) {
                            this.f126665l.getJSNotifyProxy().mo115561a(2, "");
                        }
                        this.f126665l.getJSVideoModule().videoOperate(3);
                        i4 = 16;
                        if (this.f126665l.getJSCommon().mo115537g() != 2) {
                            if (this.f126636b.getVideo_end_type() != 3) {
                                this.f126665l.getJSVideoModule().setVisible(8);
                            } else {
                                this.f126665l.getJSVideoModule().setVisible(0);
                            }
                            if (this.f126666m == 2) {
                                this.f126665l.getJSContainerModule().showEndcard(this.f126636b.getVideo_end_type());
                                i4 = i6;
                            }
                        }
                        this.f126665l.getJSNotifyProxy().mo115559a(1);
                        i6 = i4;
                    } else if (i6 != 8) {
                        if (i6 != 20) {
                            if (i6 != 114) {
                                if (i6 != 116) {
                                    switch (i6) {
                                        case 10:
                                            this.f126670q = true;
                                            this.f126665l.getJSNotifyProxy().mo115559a(0);
                                            break;
                                        case 11:
                                        case 12:
                                            this.f126665l.getJSVideoModule().videoOperate(3);
                                            if (this.f126636b.getVideo_end_type() == 3) {
                                                this.f126665l.getJSVideoModule().setVisible(0);
                                            } else if (this.f126636b.getAdSpaceT() != 2) {
                                                this.f126665l.getJSVideoModule().setVisible(8);
                                            }
                                            if (i6 == 12) {
                                                m115495h();
                                                i5 = 2;
                                            } else {
                                                i5 = 1;
                                            }
                                            this.f126665l.getJSNotifyProxy().mo115559a(i5);
                                            if (this.f126665l.getJSCommon().mo115537g() == 2) {
                                                this.f126665l.getJSVideoModule().setVisible(0);
                                                InterfaceC17507j jSVideoModule = this.f126665l.getJSVideoModule();
                                                this.f126665l.getJSContainerModule().showMiniCard(jSVideoModule.getBorderViewTop(), jSVideoModule.getBorderViewLeft(), jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                                            } else if (i6 == 12) {
                                                if (this.f126669p == 1) {
                                                    if (this.f126636b.getAdSpaceT() != 2) {
                                                        this.f126665l.getJSContainerModule().showEndcard(this.f126636b.getVideo_end_type());
                                                    } else {
                                                        this.f126665l.getJSContainerModule().showVideoEndCover();
                                                    }
                                                }
                                            } else if (this.f126636b.getAdSpaceT() != 2) {
                                                this.f126665l.getJSContainerModule().showEndcard(this.f126636b.getVideo_end_type());
                                            } else {
                                                this.f126665l.getJSContainerModule().showVideoEndCover();
                                            }
                                            this.f126665l.getJSVideoModule().dismissAllAlert();
                                            if (i6 == 12 && !this.f126670q && this.f126669p == 1) {
                                                m115495h();
                                                m115494g();
                                                m115493f();
                                                m115492e();
                                                if (C16491ah.m112977a().m112988a("i_l_s_t_r_i", false) && !this.f126668o) {
                                                    this.f126668o = true;
                                                    MBridgeVideoView.InterfaceC17363a interfaceC17363a = this.f126671r;
                                                    if (interfaceC17363a != null) {
                                                        interfaceC17363a.mo115020a();
                                                    }
                                                }
                                            }
                                            break;
                                        case 13:
                                            if (!this.f126665l.getJSVideoModule().isH5Canvas()) {
                                                this.f126665l.getJSVideoModule().closeVideoOperate(0, 2);
                                            }
                                            this.f126665l.getJSNotifyProxy().mo115559a(-1);
                                            break;
                                        case 14:
                                            if (!this.f126667n) {
                                                this.f126665l.getJSVideoModule().closeVideoOperate(0, 1);
                                            }
                                            break;
                                        case 15:
                                            if (obj != null && (obj instanceof MBridgeVideoView.C17364b)) {
                                                this.f126667n = true;
                                                this.f126665l.getJSNotifyProxy().mo115562a((MBridgeVideoView.C17364b) obj);
                                            }
                                            break;
                                        default:
                                            switch (i6) {
                                                case 123:
                                                case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                                                    this.f126665l.getJSNotifyProxy().mo115561a(i6 == 123 ? 7 : 6, "");
                                                    break;
                                                case 125:
                                                    this.f126665l.getJSContainerModule().hideAlertWebview();
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    InterfaceC17507j jSVideoModule2 = this.f126665l.getJSVideoModule();
                                    this.f126665l.getJSContainerModule().configurationChanged(jSVideoModule2.getBorderViewWidth(), jSVideoModule2.getBorderViewHeight(), jSVideoModule2.getBorderViewRadius());
                                }
                            } else if (this.f126665l.getJSCommon().mo115537g() == 2) {
                                InterfaceC17507j jSVideoModule3 = this.f126665l.getJSVideoModule();
                                this.f126665l.getJSContainerModule().showMiniCard(jSVideoModule3.getBorderViewTop(), jSVideoModule3.getBorderViewLeft(), jSVideoModule3.getBorderViewWidth(), jSVideoModule3.getBorderViewHeight(), jSVideoModule3.getBorderViewRadius());
                            }
                        } else if (C16491ah.m112977a().m112988a("i_l_s_t_r_i", false) && (obj instanceof MBridgeVideoView.InterfaceC17363a)) {
                            this.f126671r = (MBridgeVideoView.InterfaceC17363a) obj;
                        }
                    } else if (this.f126665l.getJSContainerModule().showAlertWebView()) {
                        this.f126665l.getJSVideoModule().alertWebViewShowed();
                    } else {
                        this.f126665l.getJSVideoModule().showAlertView();
                    }
                } else if (obj != null && (obj instanceof Integer)) {
                    Integer num = ((Integer) obj).intValue() == 1 ? 2 : 1;
                    this.f126665l.getJSVideoModule().soundOperate(num.intValue(), -1);
                    this.f126665l.getJSNotifyProxy().mo115561a(5, num + "");
                }
            } else if (!this.f126665l.getJSContainerModule().endCardShowing()) {
                this.f126665l.getJSNotifyProxy().mo115561a(1, obj != null ? obj.toString() : "");
            }
        }
        super.mo115024a(i6, obj);
    }
}
