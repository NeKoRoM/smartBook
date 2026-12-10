package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.drive.DriveFile;
import com.json.C13467f5;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16709n;
import com.mbridge.msdk.newreward.function.p302d.C16768c;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.reward.player.MBRewardVideoActivity;
import com.mbridge.msdk.video.p315bt.module.p318b.C17240b;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.download.C17521b;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.h */
/* JADX INFO: loaded from: classes7.dex */
public final class C16747h implements InterfaceC16737b {

    /* JADX INFO: renamed from: a */
    C16673e f124767a;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.h$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static class a extends C17240b {

        /* JADX INFO: renamed from: a */
        private final C16686b f124768a;

        /* JADX INFO: renamed from: d */
        private final C16673e f124769d;

        public a(C16686b c16686b, C16673e c16673e) {
            this.f124768a = c16686b;
            this.f124769d = c16673e;
            this.f126014b = false;
            this.f126015c = false;
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114082a(int i3, String str, String str2) {
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114083a(C16456c c16456c) {
            RewardVideoListener rewardVideoListenerM113666K;
            int iM113863a;
            int iM113871b;
            try {
                this.f126014b = true;
                C16768c.m114128a().m114130b().m114115a(this.f124768a.m113877c(), this.f124768a.m113881d(), this.f124768a.m113885e(), this.f124768a.m113892g(), 6);
                C16673e c16673e = this.f124769d;
                if (c16673e != null) {
                    rewardVideoListenerM113666K = c16673e.m113666K();
                    C16458e c16458e = new C16458e();
                    int filterCallBackState = 0;
                    if (this.f124769d.m113659D() == null || this.f124769d.m113659D().m114137b() == null) {
                        iM113863a = 0;
                        iM113871b = 0;
                    } else {
                        C16686b c16686bM114137b = this.f124769d.m113659D().m114137b();
                        iM113863a = c16686bM114137b.m113863a();
                        iM113871b = c16686bM114137b.m113871b();
                        if (c16686bM114137b.m113856E() != null && !c16686bM114137b.m113856E().isEmpty()) {
                            filterCallBackState = c16686bM114137b.m113856E().get(0).getFilterCallBackState();
                        }
                    }
                    c16458e.m112758a(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState));
                    c16458e.m112758a(AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a));
                    c16458e.m112758a(AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b));
                    c16456c.m112686a("2000130", c16458e);
                } else {
                    rewardVideoListenerM113666K = null;
                }
                C16457d.m112733a().m112743a("2000130", c16456c);
                if (rewardVideoListenerM113666K != null) {
                    rewardVideoListenerM113666K.onAdShow(new MBridgeIds(this.f124769d.m113658C(), this.f124769d.m113663H()));
                }
            } catch (Exception e3) {
                C16489af.m112968b("DefaultShowRewardListener", "onAdShow", e3);
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114084a(C16456c c16456c, String str) {
            int iM113863a;
            int iM113871b;
            try {
                this.f126015c = true;
                C16768c.m114128a().m114130b().m114115a(this.f124768a.m113877c(), this.f124768a.m113881d(), this.f124768a.m113885e(), this.f124768a.m113892g(), 7);
                C16458e c16458e = new C16458e();
                c16458e.m112758a("reason", str);
                C16673e c16673e = this.f124769d;
                if (c16673e != null) {
                    int filterCallBackState = 0;
                    if (c16673e.m113659D() == null || this.f124769d.m113659D().m114137b() == null) {
                        iM113863a = 0;
                        iM113871b = 0;
                    } else {
                        C16686b c16686bM114137b = this.f124769d.m113659D().m114137b();
                        iM113863a = c16686bM114137b.m113863a();
                        iM113871b = c16686bM114137b.m113871b();
                        if (c16686bM114137b.m113856E() != null && !c16686bM114137b.m113856E().isEmpty()) {
                            filterCallBackState = c16686bM114137b.m113856E().get(0).getFilterCallBackState();
                        }
                    }
                    c16458e.m112758a(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState));
                    c16458e.m112758a(AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a));
                    c16458e.m112758a(AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b));
                }
                c16456c.m112686a("2000131", c16458e);
                C16457d.m112733a().m112743a("2000131", c16456c);
                C16673e c16673e2 = this.f124769d;
                RewardVideoListener rewardVideoListenerM113666K = c16673e2 != null ? c16673e2.m113666K() : null;
                if (rewardVideoListenerM113666K != null) {
                    rewardVideoListenerM113666K.onShowFail(new MBridgeIds(this.f124769d.m113658C(), this.f124769d.m113663H()), str);
                }
            } catch (Exception e3) {
                C16489af.m112968b("DefaultShowRewardListener", "onShowFail", e3);
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114085a(C16456c c16456c, boolean z2, C17513c c17513c) {
            try {
                C16457d.m112733a().m112743a("2000152", c16456c);
                C16673e c16673e = this.f124769d;
                RewardVideoListener rewardVideoListenerM113666K = c16673e != null ? c16673e.m113666K() : null;
                if (rewardVideoListenerM113666K != null) {
                    rewardVideoListenerM113666K.onAdClose(new MBridgeIds(this.f124769d.m113658C(), this.f124769d.m113663H()), new RewardInfo(z2, c17513c.m115751a(), String.valueOf(c17513c.m115754b())));
                }
            } catch (Exception e3) {
                C16489af.m112968b("DefaultShowRewardListener", "onAdClose", e3);
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114086a(String str, String str2) {
            try {
                C16673e c16673e = this.f124769d;
                RewardVideoListener rewardVideoListenerM113666K = c16673e != null ? c16673e.m113666K() : null;
                if (rewardVideoListenerM113666K != null) {
                    rewardVideoListenerM113666K.onVideoComplete(new MBridgeIds(this.f124769d.m113658C(), this.f124769d.m113663H()));
                }
            } catch (Exception e3) {
                C16489af.m112968b("DefaultShowRewardListener", "onVideoComplete", e3);
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114087a(boolean z2, int i3) {
            try {
                C16673e c16673e = this.f124769d;
                RewardVideoListener rewardVideoListenerM113666K = c16673e != null ? c16673e.m113666K() : null;
                if (rewardVideoListenerM113666K != null) {
                    rewardVideoListenerM113666K.onAdCloseWithIVReward(new MBridgeIds(this.f124769d.m113658C(), this.f124769d.m113663H()), z2, i3);
                }
            } catch (Exception e3) {
                C16489af.m112968b("DefaultShowRewardListener", "onAdCloseWithIVReward", e3);
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114088a(boolean z2, String str, String str2) {
            try {
                C16673e c16673e = this.f124769d;
                RewardVideoListener rewardVideoListenerM113666K = c16673e != null ? c16673e.m113666K() : null;
                if (rewardVideoListenerM113666K != null) {
                    rewardVideoListenerM113666K.onVideoAdClicked(new MBridgeIds(this.f124769d.m113658C(), this.f124769d.m113663H()));
                }
            } catch (Exception e3) {
                C16489af.m112968b("DefaultShowRewardListener", "onVideoAdClicked", e3);
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: b */
        public final void mo114089b(String str, String str2) {
            try {
                C16320b.m112084a().m112089a(str2 + "_2", 2);
                C16673e c16673e = this.f124769d;
                RewardVideoListener rewardVideoListenerM113666K = c16673e != null ? c16673e.m113666K() : null;
                if (rewardVideoListenerM113666K != null) {
                    rewardVideoListenerM113666K.onEndcardShow(new MBridgeIds(this.f124769d.m113658C(), this.f124769d.m113663H()));
                }
            } catch (Exception e3) {
                C16489af.m112968b("DefaultShowRewardListener", "onEndcardShow", e3);
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        C16673e c16673e = (C16673e) ((C16726b) obj).m113993b();
        this.f124767a = c16673e;
        if (c16673e != null) {
            try {
                C16686b c16686bM114137b = c16673e.m113659D().m114137b();
                a aVar = new a(c16686bM114137b, this.f124767a);
                try {
                    String str = MBRewardVideoActivity.INTENT_UNITID;
                    Intent intent = new Intent(C16315c.m112030m().m111984c(), (Class<?>) MBRewardVideoActivity.class);
                    intent.putExtra(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, this.f124767a.m113663H());
                    intent.putExtra(MBridgeConstans.PLACEMENT_ID, this.f124767a.m113658C());
                    intent.putExtra(CampaignEx.JSON_NATIVE_VIDEO_MUTE, this.f124767a.m113670O());
                    boolean z2 = this.f124767a.m113738h() == 287;
                    intent.putExtra("isIV", z2);
                    intent.putExtra("isBid", TextUtils.isEmpty(this.f124767a.m113665J()));
                    if (z2) {
                        intent.putExtra("ivRewardMode", this.f124767a.m113760t());
                        intent.putExtra("ivRewardValueType", this.f124767a.m113761u());
                        intent.putExtra("ivRewardValue", this.f124767a.m113762v());
                    }
                    intent.putExtra("isBigOffer", !TextUtils.isEmpty(c16686bM114137b.m113853B()));
                    intent.putExtra("is_refactor", true);
                    List<C16685a> listM113914u = c16686bM114137b.m113914u();
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    CopyOnWriteArrayList<C17520a> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                    for (C16685a c16685a : listM113914u) {
                        CampaignEx campaignExM113847h = c16685a.m113847h();
                        campaignExM113847h.setReady_rate(100);
                        copyOnWriteArrayList.add(campaignExM113847h);
                        C17520a c17520a = new C17520a(C16315c.m112030m().m111984c(), campaignExM113847h, this.f124767a.m113663H(), 1);
                        c17520a.m115923d(this.f124767a.m113738h());
                        c17520a.m115924d(campaignExM113847h.getVideoUrlEncode());
                        C16709n c16709nM113843d = c16685a.m113843d();
                        if (c16709nM113843d != null) {
                            c17520a.m115920c(c16709nM113843d.m113976g().getPath());
                        }
                        copyOnWriteArrayList2.add(c17520a);
                        try {
                            C16709n c16709nM113843d2 = c16685a.m113843d();
                            if (c16709nM113843d2 != null) {
                                c16709nM113843d2.mo113973l().mo113977a(1, null);
                            }
                        } catch (Exception e3) {
                            C16489af.m112968b("ShowReceiver", "downloadVideoForShow", e3);
                        }
                    }
                    C17521b.getInstance().m115949a(this.f124767a.m113663H(), copyOnWriteArrayList);
                    C17521b.getInstance().m115956b(this.f124767a.m113663H(), copyOnWriteArrayList2);
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                    MBridgeGlobalCommon.showRewardListenerMap.put(this.f124767a.m113663H(), aVar);
                    C16315c.m112030m().m111984c().startActivity(intent);
                } catch (Exception unused) {
                    aVar.mo114084a(new C16456c(), "activity not found");
                }
            } catch (Exception e4) {
                C16489af.m112968b("ShowReceiver", C13467f5.f100134u, e4);
            }
        }
    }
}
