package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16752e;
import com.mbridge.msdk.newreward.player.imodel.IECModel;
import com.mbridge.msdk.newreward.player.imodel.IPlayModel;
import com.mbridge.msdk.newreward.player.redirect.RedirectModel;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.shake.AbstractC17064b;
import com.mbridge.msdk.shake.C17063a;
import com.mbridge.msdk.shake.MBShakeView;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C16756c implements InterfaceC16752e {

    /* JADX INFO: renamed from: a */
    CampaignEx f124787a;

    /* JADX INFO: renamed from: b */
    IECModel f124788b;

    /* JADX INFO: renamed from: c */
    IPlayModel f124789c;

    /* JADX INFO: renamed from: d */
    RedirectModel f124790d;

    /* JADX INFO: renamed from: e */
    AbstractC17064b f124791e;

    /* JADX INFO: renamed from: f */
    EnumC16730f f124792f;

    /* JADX INFO: renamed from: g */
    MBridgeIds f124793g;

    /* JADX INFO: renamed from: h */
    int f124794h;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.c$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124798a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124798a = iArr;
            try {
                iArr[EnumC16730f.ADD_SHAKE_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124798a[EnumC16730f.ADD_BAIT_CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C16756c(EnumC16730f enumC16730f) {
        this.f124792f = enumC16730f;
    }

    /* JADX INFO: renamed from: a */
    private View m114099a() {
        int i3;
        int i4;
        CampaignEx campaignEx = this.f124787a;
        MBShakeView mBShakeView = null;
        if (campaignEx == null) {
            return null;
        }
        try {
            String endScreenUrl = campaignEx.getendcard_url();
            if (TextUtils.isEmpty(endScreenUrl)) {
                endScreenUrl = this.f124787a.getEndScreenUrl();
            }
            String strM113098a = C16500aq.m113098a(endScreenUrl, "shake_show");
            String strM113098a2 = C16500aq.m113098a(endScreenUrl, "shake_strength");
            String strM113098a3 = C16500aq.m113098a(endScreenUrl, "shake_time");
            if (TextUtils.isEmpty(strM113098a) || !strM113098a.equals("1")) {
                return null;
            }
            MBShakeView mBShakeView2 = new MBShakeView(C16315c.m112030m().m111984c());
            try {
                mBShakeView2.initView(this.f124787a.getAdCall(), true);
                mBShakeView2.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.c.2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CampaignEx campaignEx2 = C16756c.this.f124787a;
                        if (campaignEx2 != null) {
                            campaignEx2.setClickTempSource(C16453a.f123353h);
                            C16756c.this.f124787a.setTriggerClickSource(C16453a.f123360o);
                        }
                        C16756c.this.f124790d.setClickSenario(0);
                        C16756c c16756c = C16756c.this;
                        c16756c.f124788b.eventClickUrl(c16756c.f124790d);
                        C16756c c16756c2 = C16756c.this;
                        c16756c2.f124788b.eventTrackingForClick(c16756c2.f124790d);
                        C16756c c16756c3 = C16756c.this;
                        c16756c3.f124788b.onAdClick(c16756c3.f124793g);
                    }
                });
                int i5 = 10;
                if (!TextUtils.isEmpty(strM113098a2) && (i4 = Integer.parseInt(strM113098a2)) > 0) {
                    i5 = i4;
                }
                int i6 = 5000;
                if (!TextUtils.isEmpty(strM113098a3) && (i3 = Integer.parseInt(strM113098a3)) > 0) {
                    i6 = i3 * 1000;
                }
                this.f124791e = new AbstractC17064b(i5, i6) { // from class: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.c.3
                    @Override // com.mbridge.msdk.shake.AbstractC17064b
                    /* JADX INFO: renamed from: a */
                    public final void mo111803a() {
                        CampaignEx campaignEx2 = C16756c.this.f124787a;
                        if (campaignEx2 != null) {
                            campaignEx2.setClickTempSource(C16453a.f123353h);
                            C16756c.this.f124787a.setTriggerClickSource(C16453a.f123360o);
                        }
                        C16756c.this.f124790d.setxInScreen(0.0f);
                        C16756c.this.f124790d.setyInScreen(0.0f);
                        C16756c.this.f124790d.setClickSenario(4);
                        C16756c c16756c = C16756c.this;
                        c16756c.f124788b.eventClickUrl(c16756c.f124790d);
                        C16756c c16756c2 = C16756c.this;
                        c16756c2.f124788b.eventTrackingForClick(c16756c2.f124790d);
                        C16756c c16756c3 = C16756c.this;
                        c16756c3.f124788b.onAdClick(c16756c3.f124793g);
                    }
                };
                C17063a.m114540a().m114541a(this.f124791e);
                return mBShakeView2;
            } catch (Throwable th) {
                th = th;
                mBShakeView = mBShakeView2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (!MBridgeConstans.DEBUG) {
            return mBShakeView;
        }
        th.printStackTrace();
        return mBShakeView;
    }

    /* JADX INFO: renamed from: a */
    private View m114100a(Map map) {
        if (this.f124787a == null) {
            return null;
        }
        View view = (View) map.get("bait_click_view");
        try {
            String strM112255e = "";
            int i3 = this.f124794h;
            int i4 = 1;
            if (i3 != 1) {
                if (i3 == 2) {
                    strM112255e = this.f124787a.getendcard_url();
                    if (TextUtils.isEmpty(strM112255e)) {
                        strM112255e = this.f124787a.getEndScreenUrl();
                    }
                }
            } else if (this.f124787a.getRewardTemplateMode() != null) {
                strM112255e = this.f124787a.getRewardTemplateMode().m112255e();
            }
            String strM113098a = C16500aq.m113098a(strM112255e, "bait_click");
            if (TextUtils.isEmpty(strM113098a)) {
                return null;
            }
            try {
                i4 = Integer.parseInt(strM113098a);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
            if (!TextUtils.isEmpty(strM113098a) && i4 != 0 && view != null) {
                view.setVisibility(0);
                ((MBridgeBaitClickView) view).init(1342177280, i4);
                if (this.f124787a.getEcTemplateId() == 1302) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(1342177280);
                    gradientDrawable.setStroke(0, -65536);
                    gradientDrawable.setCornerRadius(25.0f);
                    view.setBackground(gradientDrawable);
                }
                ((MBridgeBaitClickView) view).startAnimation();
                view.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.c.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CampaignEx campaignEx = C16756c.this.f124787a;
                        if (campaignEx != null) {
                            campaignEx.setClickTempSource(C16453a.f123353h);
                            C16756c.this.f124787a.setTriggerClickSource(C16453a.f123359n);
                        }
                        C16756c c16756c = C16756c.this;
                        if (c16756c.f124794h == 2) {
                            c16756c.f124788b.eventClickUrl(c16756c.f124790d);
                            C16756c c16756c2 = C16756c.this;
                            c16756c2.f124788b.eventTrackingForClick(c16756c2.f124790d);
                            C16756c c16756c3 = C16756c.this;
                            c16756c3.f124788b.onAdClick(c16756c3.f124793g);
                            return;
                        }
                        c16756c.f124789c.eventClickUrl(c16756c.f124790d);
                        C16756c c16756c4 = C16756c.this;
                        c16756c4.f124789c.eventTrackingForClick(c16756c4.f124790d);
                        C16756c c16756c5 = C16756c.this;
                        c16756c5.f124789c.onAdClick(c16756c5.f124793g);
                    }
                });
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: a */
    public final Object m114101a(Object obj) {
        Map map = (Map) obj;
        try {
            this.f124787a = (CampaignEx) map.get("campaign");
            if (map.get("template_model") instanceof IECModel) {
                this.f124794h = 2;
                this.f124788b = (IECModel) map.get("template_model");
            } else if (map.get("template_model") instanceof IPlayModel) {
                this.f124794h = 1;
                this.f124789c = (IPlayModel) map.get("template_model");
            }
            this.f124790d = (RedirectModel) map.get("template_redirect_model");
            this.f124793g = (MBridgeIds) map.get("mbridge_ids");
            int i3 = AnonymousClass4.f124798a[this.f124792f.ordinal()];
            if (i3 == 1) {
                return m114099a();
            }
            if (i3 != 2) {
                return null;
            }
            return m114100a(map);
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e3.printStackTrace();
            return null;
        }
    }
}
