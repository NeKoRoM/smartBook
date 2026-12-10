package com.mbridge.msdk.video.module.p334a.p335a;

import android.os.Handler;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.p315bt.module.p318b.C17244f;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.m */
/* JADX INFO: loaded from: classes10.dex */
public final class C17379m extends C17381o {

    /* JADX INFO: renamed from: l */
    private MBridgeVideoView f126652l;

    /* JADX INFO: renamed from: m */
    private MBridgeContainerView f126653m;

    /* JADX INFO: renamed from: n */
    private int f126654n;

    /* JADX INFO: renamed from: o */
    private Timer f126655o;

    /* JADX INFO: renamed from: p */
    private Handler f126656p;

    /* JADX INFO: renamed from: q */
    private boolean f126657q;

    /* JADX INFO: renamed from: r */
    private boolean f126658r;

    /* JADX INFO: renamed from: s */
    private boolean f126659s;

    /* JADX INFO: renamed from: t */
    private int f126660t;

    /* JADX INFO: renamed from: u */
    private int f126661u;

    /* JADX INFO: renamed from: v */
    private MBridgeVideoView.InterfaceC17363a f126662v;

    public C17379m(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, C17513c c17513c, C17520a c17520a, String str, String str2, int i3, int i4, InterfaceC17366a interfaceC17366a, int i5, boolean z2, int i6) {
        super(campaignEx, c17513c, c17520a, str, str2, interfaceC17366a, i5, z2);
        this.f126656p = new Handler();
        this.f126657q = false;
        this.f126658r = false;
        this.f126659s = false;
        this.f126652l = mBridgeVideoView;
        this.f126653m = mBridgeContainerView;
        this.f126661u = i3;
        this.f126654n = i4;
        this.f126660t = i6;
        if (mBridgeVideoView != null) {
            this.f126657q = mBridgeVideoView.getVideoSkipTime() == 0;
        }
        if (mBridgeVideoView == null || mBridgeContainerView == null) {
            this.f126635a = false;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m115499i() {
        try {
            Timer timer = this.f126655o;
            if (timer != null) {
                timer.cancel();
                this.f126655o = null;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX INFO: renamed from: j */
    private void m115500j() {
        CampaignEx campaignEx;
        CampaignEx campaignEx2 = this.f126636b;
        if (campaignEx2 == null || campaignEx2.getDynamicTempCode() != 5) {
            return;
        }
        MBridgeVideoView mBridgeVideoView = this.f126652l;
        if (mBridgeVideoView == null || mBridgeVideoView.mCampOrderViewData == null) {
            campaignEx = null;
        } else {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f126652l.mCampOrderViewData.size(); i4++) {
                if (this.f126652l.mCampOrderViewData.get(i4) != null && this.f126652l.mCampOrderViewData.get(i4).getId() == this.f126636b.getId()) {
                    i3 = i4 - 1;
                    break;
                }
            }
            if (i3 < 0 || this.f126652l.mCampOrderViewData.get(i3) == null) {
                campaignEx = null;
            } else {
                campaignEx = this.f126652l.mCampOrderViewData.get(i3);
            }
        }
        if (campaignEx != null) {
            MBridgeVideoView mBridgeVideoView2 = this.f126652l;
            if (mBridgeVideoView2 != null) {
                mBridgeVideoView2.setCampaign(campaignEx);
            }
            MBridgeContainerView mBridgeContainerView = this.f126653m;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setCampaign(campaignEx);
            }
            m115484a(campaignEx);
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0256  */
    /* JADX WARN: Code duplicated, block: B:146:0x026e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0276  */
    /* JADX WARN: Code duplicated, block: B:149:0x027d  */
    /* JADX WARN: Code duplicated, block: B:177:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:189:0x0327  */
    /* JADX WARN: Code duplicated, block: B:192:0x0342  */
    /* JADX WARN: Code duplicated, block: B:194:0x0346  */
    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17381o, com.mbridge.msdk.video.module.p334a.p335a.C17377k, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    /* JADX INFO: renamed from: a */
    public final void mo115024a(int i3, Object obj) {
        CampaignEx campaignEx;
        CampaignEx campaignEx2;
        int i4;
        CampaignEx campaignEx3;
        if (this.f126635a) {
            if (i3 != 1) {
                if (i3 == 2) {
                    this.f126652l.dismissAllAlert();
                    this.f126652l.videoOperate(3);
                    campaignEx = this.f126636b;
                    if (campaignEx == null && campaignEx.isDynamicView() && this.f126636b.getDynamicTempCode() == 5) {
                        if (this.f126653m != null) {
                            MBridgeVideoView mBridgeVideoView = this.f126652l;
                            if (mBridgeVideoView.mCurrPlayNum == mBridgeVideoView.mCampaignSize) {
                                if (this.f126636b.getAdSpaceT() == 2) {
                                    i3 = 16;
                                } else {
                                    this.f126653m.setRewardStatus(true);
                                    this.f126653m.showOrderCampView();
                                }
                            }
                        }
                        C17244f.m115102a(this.f126636b, this.f126641g, this.f126652l.mCurrentPlayProgressTime);
                        if (this.f126661u == 2) {
                            i3 = 16;
                        } else {
                            i3 = 16;
                        }
                    } else if (this.f126661u == 2 || this.f126653m.endCardShowing() || this.f126636b.getAdSpaceT() == 2) {
                        i3 = 16;
                    } else {
                        this.f126653m.showEndcard(this.f126636b.getVideo_end_type());
                    }
                } else if (i3 != 5) {
                    if (i3 == 6) {
                        this.f126652l.dismissAllAlert();
                        this.f126652l.videoOperate(3);
                        campaignEx = this.f126636b;
                        if (campaignEx == null) {
                            if (this.f126661u == 2) {
                                i3 = 16;
                            } else {
                                i3 = 16;
                            }
                        } else if (this.f126661u == 2) {
                            i3 = 16;
                        } else {
                            i3 = 16;
                        }
                    } else if (i3 == 8) {
                        MBridgeContainerView mBridgeContainerView = this.f126653m;
                        if (mBridgeContainerView == null) {
                            MBridgeVideoView mBridgeVideoView2 = this.f126652l;
                            if (mBridgeVideoView2 != null) {
                                mBridgeVideoView2.showAlertView();
                            }
                        } else if (mBridgeContainerView.showAlertWebView()) {
                            MBridgeVideoView mBridgeVideoView3 = this.f126652l;
                            if (mBridgeVideoView3 != null) {
                                mBridgeVideoView3.alertWebViewShowed();
                            }
                        } else {
                            MBridgeVideoView mBridgeVideoView4 = this.f126652l;
                            if (mBridgeVideoView4 != null) {
                                mBridgeVideoView4.showAlertView();
                            }
                        }
                    } else if (i3 != 20) {
                        switch (i3) {
                            case 10:
                                this.f126658r = true;
                                this.f126652l.soundOperate(0, 2);
                                this.f126652l.progressOperate(0, 2);
                                break;
                            case 11:
                                this.f126652l.videoOperate(3);
                                this.f126652l.dismissAllAlert();
                                CampaignEx campaignEx4 = this.f126636b;
                                if (campaignEx4 == null || campaignEx4.getVideo_end_type() == 3 || this.f126636b.getRewardTemplateMode() == null || this.f126636b.getRewardTemplateMode().m112256f() == 5002010) {
                                    this.f126652l.setVisibility(0);
                                } else if (this.f126636b.getAdSpaceT() != 2) {
                                    this.f126652l.setVisibility(8);
                                }
                                CampaignEx campaignEx5 = this.f126636b;
                                if (campaignEx5 != null && campaignEx5.getDynamicTempCode() == 5) {
                                    MBridgeVideoView mBridgeVideoView5 = this.f126652l;
                                    if (mBridgeVideoView5.mCurrPlayNum != mBridgeVideoView5.mCampaignSize) {
                                        campaignEx2 = this.f126636b;
                                        if (campaignEx2 == null) {
                                            if (this.f126636b.getAdSpaceT() != 2) {
                                                this.f126653m.showEndcard(this.f126636b.getVideo_end_type());
                                            } else {
                                                this.f126653m.showVideoEndCover();
                                            }
                                        } else if (this.f126636b.getAdSpaceT() != 2) {
                                            this.f126653m.showEndcard(this.f126636b.getVideo_end_type());
                                        } else {
                                            this.f126653m.showVideoEndCover();
                                        }
                                    } else {
                                        MBridgeContainerView mBridgeContainerView2 = this.f126653m;
                                        if (mBridgeContainerView2 != null) {
                                            mBridgeContainerView2.setRewardStatus(true);
                                            this.f126653m.showOrderCampView();
                                        }
                                    }
                                } else {
                                    campaignEx2 = this.f126636b;
                                    if (campaignEx2 == null || campaignEx2.getRewardTemplateMode() == null || this.f126636b.getRewardTemplateMode().m112256f() != 5002010) {
                                        if (this.f126636b.getAdSpaceT() != 2) {
                                            this.f126653m.showEndcard(this.f126636b.getVideo_end_type());
                                        } else {
                                            this.f126653m.showVideoEndCover();
                                        }
                                    }
                                }
                                break;
                            case 12:
                                m115495h();
                                this.f126652l.videoOperate(3);
                                this.f126652l.dismissAllAlert();
                                if (this.f126636b.getVideo_end_type() != 3) {
                                    this.f126652l.setVisibility(8);
                                } else {
                                    this.f126652l.setVisibility(0);
                                }
                                if (this.f126658r || this.f126660t != 0) {
                                    if (this.f126636b.isDynamicView() && this.f126636b.getDynamicTempCode() == 5 && TextUtils.isEmpty(this.f126636b.getendcard_url())) {
                                        m115500j();
                                        this.f126660t = 0;
                                    }
                                    if (!this.f126658r && this.f126660t == 1) {
                                        m115494g();
                                        m115493f();
                                        m115492e();
                                        if (C16491ah.m112977a().m112988a("i_l_s_t_r_i", false) && !this.f126659s) {
                                            this.f126659s = true;
                                            MBridgeVideoView.InterfaceC17363a interfaceC17363a = this.f126662v;
                                            if (interfaceC17363a != null) {
                                                interfaceC17363a.mo115020a();
                                            }
                                        }
                                    }
                                    if (this.f126636b.getAdSpaceT() == 2) {
                                        this.f126653m.showVideoEndCover();
                                    } else {
                                        this.f126653m.showEndcard(this.f126636b.getVideo_end_type());
                                    }
                                }
                                break;
                            case 13:
                                this.f126652l.closeVideoOperate(0, 2);
                                break;
                            case 14:
                                if (!this.f126657q) {
                                    this.f126652l.closeVideoOperate(0, 1);
                                }
                                break;
                            case 15:
                                if (obj != null && (obj instanceof MBridgeVideoView.C17364b)) {
                                    MBridgeVideoView.C17364b c17364b = (MBridgeVideoView.C17364b) obj;
                                    int videoInteractiveType = this.f126653m.getVideoInteractiveType();
                                    if (this.f126636b.getAdSpaceT() == 2) {
                                        SoundImageView soundImageView = this.f126652l.mSoundImageView;
                                        if (soundImageView != null && (soundImageView.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f126652l.mSoundImageView.getLayoutParams();
                                            layoutParams.setMargins(C16494ak.m113019a(C16315c.m112030m().m111984c(), 5.0f), 0, 0, C16494ak.m113019a(C16315c.m112030m().m111984c(), 85.0f));
                                            this.f126652l.mSoundImageView.setLayoutParams(layoutParams);
                                        }
                                        TextView textView = this.f126652l.tvFlag;
                                        if (textView != null && (textView.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f126652l.tvFlag.getLayoutParams();
                                            layoutParams2.setMargins(C16494ak.m113019a(C16315c.m112030m().m111984c(), 5.0f), 0, 0, C16494ak.m113019a(C16315c.m112030m().m111984c(), 85.0f));
                                            this.f126652l.tvFlag.setVisibility(0);
                                            this.f126652l.tvFlag.setLayoutParams(layoutParams2);
                                        }
                                        this.f126653m.showVideoClickView(1);
                                    } else if (videoInteractiveType >= 0 && c17364b.f126603a >= videoInteractiveType) {
                                        this.f126653m.showVideoClickView(1);
                                        this.f126652l.soundOperate(0, 1);
                                    }
                                    this.f126657q = c17364b.f126605c;
                                    if (this.f126636b.getDynamicTempCode() != 5) {
                                        int i5 = this.f126654n;
                                        if (((i5 >= 0 && ((i4 = c17364b.f126603a) >= i5 || i4 == c17364b.f126604b)) || (this.f126636b.getVideoCompleteTime() > 0 && (c17364b.f126603a > this.f126636b.getVideoCompleteTime() || c17364b.f126603a == c17364b.f126604b))) && !this.f126657q) {
                                            this.f126652l.closeVideoOperate(0, 2);
                                            this.f126657q = true;
                                        }
                                    } else {
                                        int i6 = c17364b.f126603a;
                                        int i7 = c17364b.f126604b;
                                        if (!this.f126657q && this.f126652l != null && (campaignEx3 = this.f126636b) != null) {
                                            int i8 = this.f126654n;
                                            int i9 = (i8 < 0 || i6 < i8) ? 1 : 2;
                                            if (i9 != 2 && (campaignEx3.getVideoCompleteTime() != 0 ? i6 > this.f126636b.getVideoCompleteTime() : this.f126652l.mCurrPlayNum > 1)) {
                                                i9 = 2;
                                            }
                                            if (i9 != 2 && this.f126652l.mCurrPlayNum > 1 && i6 == i7) {
                                                i9 = 2;
                                            }
                                            if (i9 == 2) {
                                                this.f126652l.closeVideoOperate(0, i9);
                                                this.f126657q = true;
                                            }
                                        }
                                    }
                                }
                                break;
                        }
                    } else if (C16491ah.m112977a().m112988a("i_l_s_t_r_i", false) && (obj instanceof MBridgeVideoView.InterfaceC17363a)) {
                        this.f126662v = (MBridgeVideoView.InterfaceC17363a) obj;
                    }
                } else if (obj != null && (obj instanceof Integer)) {
                    this.f126652l.soundOperate((((Integer) obj).intValue() == 1 ? 2 : 1).intValue(), -1);
                }
            } else if (!this.f126653m.endCardShowing()) {
                int videoInteractiveType2 = this.f126653m.getVideoInteractiveType();
                if (videoInteractiveType2 != -2) {
                    if (videoInteractiveType2 == -1) {
                        if (this.f126653m.isLast()) {
                            this.f126653m.showVideoClickView(1);
                            this.f126652l.soundOperate(0, 1);
                            try {
                                m115499i();
                                this.f126655o = new Timer();
                                this.f126655o.schedule(new TimerTask() { // from class: com.mbridge.msdk.video.module.a.a.m.1
                                    @Override // java.util.TimerTask, java.lang.Runnable
                                    public final void run() {
                                        try {
                                            C17379m.this.f126656p.post(new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.m.1.1
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C17379m.this.f126653m.showVideoClickView(-1);
                                                    C17379m.this.f126652l.soundOperate(0, 2);
                                                }
                                            });
                                        } catch (Throwable th) {
                                            if (MBridgeConstans.DEBUG) {
                                                th.printStackTrace();
                                            }
                                        }
                                    }
                                }, 3000L);
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        } else {
                            this.f126653m.showVideoClickView(-1);
                            this.f126652l.soundOperate(0, 2);
                            m115499i();
                        }
                    }
                } else if (this.f126653m.miniCardLoaded()) {
                    this.f126653m.showVideoClickView(2);
                }
            }
        }
        super.mo115024a(i3, obj);
    }
}
