package com.mbridge.msdk.newreward.function.command.receiver.tagreceiver;

import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.mbridge.apt_anotation.ReceiverAction;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.iview.IBaseWebView;
import com.mbridge.msdk.newreward.player.view.BaseTemplate;
import com.mbridge.msdk.newreward.player.view.ectemplate.BaseECTemplate;
import com.mbridge.msdk.p226a.C16160b;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@ReceiverAction(m111215id = "OMSDKReceiver", type = InterfaceC16737b.class)
public class OMSDKReceiver implements InterfaceC16737b {

    /* JADX INFO: renamed from: a */
    C16673e f124818a;

    /* JADX INFO: renamed from: b */
    Object f124819b;

    /* JADX INFO: renamed from: c */
    Object[] f124820c;

    /* JADX INFO: renamed from: d */
    AdSession f124821d;

    /* JADX INFO: renamed from: e */
    AdEvents f124822e;

    /* JADX INFO: renamed from: f */
    MediaEvents f124823f;

    /* JADX INFO: renamed from: g */
    float f124824g = 0.0f;

    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        try {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                Method method = (Method) map.get("methodName");
                this.f124819b = map.get("target");
                if (map.get("args") != null && (map.get("args") instanceof Object[])) {
                    this.f124820c = (Object[]) map.get("args");
                }
                C16673e c16673e = (C16673e) map.get("adapter_model");
                this.f124818a = c16673e;
                this.f124821d = c16673e.m113702ad();
                this.f124822e = this.f124818a.m113703ae();
                this.f124823f = this.f124818a.m113704af();
                switch (method.getName()) {
                    case "initViews":
                        C16673e c16673e2 = this.f124818a;
                        if (c16673e2 != null && this.f124821d != null && !c16673e2.m113705ag()) {
                            try {
                                C16489af.m112967b("OMSDK_TAG", "onOMSdkStart");
                                this.f124821d.start();
                                this.f124818a.m113753o(true);
                                if (this.f124822e != null) {
                                    this.f124822e.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
                                    this.f124822e.impressionOccurred();
                                }
                                Object obj2 = this.f124819b;
                                if (obj2 instanceof BaseTemplate) {
                                    BaseTemplate baseTemplate = (BaseTemplate) obj2;
                                    if (baseTemplate.getmPlayerView() != null) {
                                        this.f124824g = baseTemplate.getmPlayerView().getVolume();
                                        this.f124821d.registerAdView(baseTemplate.getmPlayerView());
                                    }
                                    if (baseTemplate.getmSoundImageView() != null) {
                                        this.f124821d.addFriendlyObstruction(baseTemplate.getmSoundImageView(), FriendlyObstructionPurpose.OTHER, null);
                                    }
                                    if (baseTemplate.getmTvCountDown() != null) {
                                        this.f124821d.addFriendlyObstruction(baseTemplate.getmTvCountDown(), FriendlyObstructionPurpose.OTHER, null);
                                    }
                                    if (baseTemplate.getmViewPlayingClose() != null) {
                                        this.f124821d.addFriendlyObstruction(baseTemplate.getmViewPlayingClose(), FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
                                    }
                                } else if (obj2 instanceof BaseECTemplate) {
                                    BaseECTemplate baseECTemplate = (BaseECTemplate) obj2;
                                    this.f124821d.registerAdView(baseECTemplate);
                                    if (baseECTemplate.getCloseView() != null) {
                                        this.f124821d.addFriendlyObstruction(baseECTemplate.getCloseView(), FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
                                    }
                                    if (baseECTemplate.getNoticeIV() != null) {
                                        this.f124821d.addFriendlyObstruction(baseECTemplate.getNoticeIV(), FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
                                    }
                                } else if (obj2 instanceof IBaseWebView) {
                                    this.f124821d.registerAdView(((IBaseWebView) obj2).getWebView());
                                }
                            } catch (Exception e3) {
                                if (MBridgeConstans.DEBUG) {
                                    e3.printStackTrace();
                                    return;
                                }
                                return;
                            }
                            break;
                        }
                        break;
                    case "resume":
                        if (this.f124823f != null) {
                            try {
                                C16489af.m112967b("OMSDK_TAG", "onOMSDKResume");
                                this.f124823f.resume();
                            } catch (Exception e4) {
                                if (MBridgeConstans.DEBUG) {
                                    e4.printStackTrace();
                                    return;
                                }
                                return;
                            }
                            break;
                        }
                        break;
                    case "pause":
                        if (this.f124823f != null) {
                            try {
                                C16489af.m112967b("OMSDK_TAG", "onOMSdkPause");
                                this.f124823f.pause();
                            } catch (Exception e5) {
                                if (MBridgeConstans.DEBUG) {
                                    e5.printStackTrace();
                                    return;
                                }
                                return;
                            }
                            break;
                        }
                        break;
                    case "setMuteState":
                        if (this.f124823f != null) {
                            try {
                                Object[] objArr = this.f124820c;
                                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                                    C16489af.m112967b("OMSDK_TAG", "onOMSdkChangeVolume");
                                    if (((Boolean) this.f124820c[0]).booleanValue()) {
                                        this.f124823f.volumeChange(0.0f);
                                    } else {
                                        this.f124823f.volumeChange(1.0f);
                                    }
                                }
                            } catch (Exception e6) {
                                if (MBridgeConstans.DEBUG) {
                                    e6.printStackTrace();
                                    return;
                                }
                                return;
                            }
                            break;
                        }
                        break;
                    case "onBufferingStart":
                        if (this.f124823f != null) {
                            try {
                                C16489af.m112967b("OMSDK_TAG", "onOMSdkBuffStart");
                                this.f124823f.bufferStart();
                            } catch (Exception e7) {
                                if (MBridgeConstans.DEBUG) {
                                    e7.printStackTrace();
                                    return;
                                }
                                return;
                            }
                            break;
                        }
                        break;
                    case "onBufferingEnd":
                        if (this.f124823f != null) {
                            try {
                                C16489af.m112967b("OMSDK_TAG", "onOMSdkBuffEnd");
                                this.f124823f.bufferFinish();
                            } catch (Exception e8) {
                                if (MBridgeConstans.DEBUG) {
                                    e8.printStackTrace();
                                    return;
                                }
                                return;
                            }
                            break;
                        }
                        break;
                    case "onAdClick":
                        if (this.f124823f != null) {
                            try {
                                C16489af.m112967b("OMSDK_TAG", "onOMSdkClick");
                                this.f124823f.adUserInteraction(InteractionType.CLICK);
                            } catch (Exception e9) {
                                if (MBridgeConstans.DEBUG) {
                                    e9.printStackTrace();
                                    return;
                                }
                                return;
                            }
                            break;
                        }
                        break;
                    case "skipped":
                        if (this.f124823f != null) {
                            try {
                                C16489af.m112967b("OMSDK_TAG", "onOMSdkSkipped");
                                this.f124823f.skipped();
                            } catch (Exception e10) {
                                if (MBridgeConstans.DEBUG) {
                                    e10.printStackTrace();
                                }
                            }
                            break;
                        }
                    case "checkOMSdkProgress":
                        if (this.f124823f != null) {
                            try {
                                Object[] objArr2 = this.f124820c;
                                if (objArr2 != null && objArr2.length == 2) {
                                    Object obj3 = objArr2[0];
                                    if ((obj3 instanceof Integer) && (objArr2[1] instanceof Integer)) {
                                        int iIntValue = ((Integer) obj3).intValue();
                                        int iIntValue2 = ((Integer) this.f124820c[1]).intValue();
                                        if (iIntValue == 0) {
                                            C16489af.m112967b("OMSDK_TAG", "onOMSdkProgress 0");
                                            this.f124823f.start(iIntValue2, this.f124824g);
                                        } else if (iIntValue == 25) {
                                            C16489af.m112967b("OMSDK_TAG", "onOMSdkProgress 25");
                                            this.f124823f.firstQuartile();
                                        } else if (iIntValue == 50) {
                                            C16489af.m112967b("OMSDK_TAG", "onOMSdkProgress 50");
                                            this.f124823f.midpoint();
                                        } else if (iIntValue == 75) {
                                            C16489af.m112967b("OMSDK_TAG", "onOMSdkProgress 75");
                                            this.f124823f.thirdQuartile();
                                        } else if (iIntValue == 100) {
                                            C16489af.m112967b("OMSDK_TAG", "onOMSdkProgress 100");
                                            this.f124823f.complete();
                                        }
                                    }
                                }
                            } catch (Exception e11) {
                                if (MBridgeConstans.DEBUG) {
                                    e11.printStackTrace();
                                    return;
                                }
                                return;
                            }
                            break;
                        }
                        break;
                    case "activityReport":
                        try {
                            Object[] objArr3 = this.f124820c;
                            if (objArr3 != null && objArr3.length > 0) {
                                Object obj4 = objArr3[0];
                                if (obj4 instanceof String) {
                                    String str = (String) obj4;
                                    if (str.equals("onCreate")) {
                                        try {
                                            C16489af.m112967b("OMSDK_TAG", "onOMSdkCreate");
                                            C16673e c16673e3 = this.f124818a;
                                            if (c16673e3 != null && c16673e3.m113659D() != null && this.f124818a.m113659D().m114133a() != null) {
                                                List<CampaignEx> listM114133a = this.f124818a.m113659D().m114133a();
                                                if (!listM114133a.isEmpty() && listM114133a.get(0) != null) {
                                                    CampaignEx campaignEx = listM114133a.get(0);
                                                    if (campaignEx.isActiveOm()) {
                                                        AdSession adSessionM111217a = C16160b.m111217a(C16315c.m112030m().m111984c(), false, campaignEx.getOmid(), campaignEx.getRequestId(), campaignEx.getId(), this.f124818a.m113663H(), campaignEx.getVideoUrlEncode(), campaignEx.getRequestIdNotice());
                                                        this.f124821d = adSessionM111217a;
                                                        if (adSessionM111217a != null) {
                                                            this.f124822e = AdEvents.createAdEvents(adSessionM111217a);
                                                            this.f124823f = MediaEvents.createMediaEvents(this.f124821d);
                                                        }
                                                        this.f124818a.m113688a(this.f124821d);
                                                        this.f124818a.m113687a(this.f124822e);
                                                        this.f124818a.m113689a(this.f124823f);
                                                        break;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            if (MBridgeConstans.DEBUG) {
                                                th.printStackTrace();
                                            }
                                        }
                                    }
                                    if (str.equals("onDestroy") && this.f124821d != null) {
                                        try {
                                            C16489af.m112967b("OMSDK_TAG", "onOMSdkDestory");
                                            this.f124821d.removeAllFriendlyObstructions();
                                            this.f124821d.finish();
                                            this.f124821d = null;
                                        } catch (Exception e12) {
                                            if (MBridgeConstans.DEBUG) {
                                                e12.printStackTrace();
                                                return;
                                            }
                                            return;
                                        }
                                        break;
                                    }
                                }
                            }
                        } catch (Exception e13) {
                            if (MBridgeConstans.DEBUG) {
                                e13.printStackTrace();
                                return;
                            }
                            return;
                        }
                        break;
                }
            }
        } catch (Exception e14) {
            if (MBridgeConstans.DEBUG) {
                e14.printStackTrace();
            }
        }
    }
}
