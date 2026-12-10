package com.mbridge.msdk.newreward.p292b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.C16402c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.common.MBridgeDailyPlayModel;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p303e.C16769a;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import com.mbridge.msdk.newreward.function.p306h.C16788d;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.C16674f;
import com.mbridge.msdk.newreward.p288a.C16675g;
import com.mbridge.msdk.newreward.p288a.InterfaceC16670c;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import java.util.Iterator;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.b.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C16679d extends AbstractC16676a implements RewardVideoListener, InterfaceC16678c {

    /* JADX INFO: renamed from: d */
    RewardVideoListener f124442d;

    /* JADX INFO: renamed from: e */
    private int f124443e;

    /* JADX INFO: renamed from: f */
    private boolean f124444f;

    /* JADX INFO: renamed from: g */
    private int f124445g;

    /* JADX INFO: renamed from: h */
    private int f124446h;

    /* JADX INFO: renamed from: i */
    private int f124447i;

    public C16679d(int i3, String str, String str2, boolean z2) {
        super(i3, str, str2, z2);
        this.f124443e = 2;
        this.f124444f = false;
        if (i3 == 287) {
            this.f124443e = C16393a.f123076X;
        } else {
            this.f124443e = C16393a.f123075W;
        }
    }

    @Override // com.mbridge.msdk.newreward.p292b.AbstractC16676a
    /* JADX INFO: renamed from: a */
    final void mo113771a() {
        this.f124433b.mo113627a(this.f124432a, this.f124434c);
    }

    /* JADX INFO: renamed from: a */
    public final void m113786a(int i3) {
        this.f124443e = i3;
        InterfaceC16670c interfaceC16670c = this.f124433b;
        if (interfaceC16670c != null) {
            Iterator<C16673e> it = interfaceC16670c.mo113623a().iterator();
            while (it.hasNext()) {
                it.next().m113726e(i3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113787a(int i3, int i4, int i5) {
        this.f124445g = i3;
        this.f124446h = i4;
        if (i4 == C16393a.f123063K) {
            this.f124447i = i5 < 0 ? 5 : i5;
        }
        if (i4 == C16393a.f123062J) {
            this.f124447i = i5 < 0 ? 80 : i5;
        }
        C16787c.m114220a(this.f124434c.m113777c(), i3, i4, i5);
    }

    @Override // com.mbridge.msdk.newreward.p292b.InterfaceC16678c
    /* JADX INFO: renamed from: a */
    public final void mo113782a(RewardVideoListener rewardVideoListener) {
        this.f124442d = rewardVideoListener;
        this.f124433b.mo113626a(this);
    }

    @Override // com.mbridge.msdk.newreward.p292b.InterfaceC16678c
    /* JADX INFO: renamed from: a */
    public final void mo113783a(String str, String str2, String str3) {
        C16674f c16674f = new C16674f();
        c16674f.m113768a(str2);
        c16674f.m113770b(str3);
        this.f124433b.mo113625a(c16674f);
    }

    @Override // com.mbridge.msdk.newreward.p292b.InterfaceC16678c
    /* JADX INFO: renamed from: a */
    public final void mo113784a(boolean z2, String str) {
        C16675g c16675g = new C16675g(this.f124432a);
        C16673e c16673e = new C16673e(z2, this.f124434c.m113779e(), str, this.f124434c.m113777c(), this.f124434c.m113780f());
        c16673e.m113727e(this.f124434c.m113778d());
        c16673e.m113726e(this.f124443e);
        c16673e.m113723d(C16315c.m112030m().m111997k());
        c16673e.m113722d(this.f124434c.m113780f() ? 2 : 1);
        c16673e.m113731f(C16788d.m114224a(str));
        c16673e.m113728e(this.f124444f);
        c16673e.m113684a(this.f124445g, this.f124446h, this.f124447i);
        this.f124433b.mo113624a(c16673e, c16675g);
    }

    @Override // com.mbridge.msdk.newreward.p292b.InterfaceC16678c
    /* JADX INFO: renamed from: a */
    public final boolean mo113785a(boolean z2) {
        return this.f124433b.mo113628a(z2);
    }

    /* JADX INFO: renamed from: b */
    public final String m113788b() {
        C16673e c16673eMo113629b;
        C16769a c16769aM113659D;
        C16686b c16686bM114137b;
        InterfaceC16670c interfaceC16670c = this.f124433b;
        if (interfaceC16670c == null || (c16673eMo113629b = interfaceC16670c.mo113629b()) == null || (c16769aM113659D = c16673eMo113629b.m113659D()) == null || (c16686bM114137b = c16769aM113659D.m114137b()) == null) {
            return "";
        }
        String strM113889f = c16686bM114137b.m113889f();
        return TextUtils.isEmpty(strM113889f) ? "" : strM113889f;
    }

    /* JADX INFO: renamed from: b */
    public final void m113789b(boolean z2) {
        this.f124444f = z2;
    }

    /* JADX INFO: renamed from: c */
    public final String m113790c() {
        C16673e c16673eMo113629b;
        C16769a c16769aM113659D;
        C16686b c16686bM114137b;
        InterfaceC16670c interfaceC16670c = this.f124433b;
        return (interfaceC16670c == null || (c16673eMo113629b = interfaceC16670c.mo113629b()) == null || (c16769aM113659D = c16673eMo113629b.m113659D()) == null || (c16686bM114137b = c16769aM113659D.m114137b()) == null) ? "" : C16402c.m112509a(c16686bM114137b.m113856E());
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onAdClose(mBridgeIds, rewardInfo);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onAdCloseWithIVReward(MBridgeIds mBridgeIds, boolean z2, int i3) {
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onAdCloseWithIVReward(mBridgeIds, z2, i3);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onAdShow(MBridgeIds mBridgeIds) {
        try {
            ((MBridgeDailyPlayModel) this.f124432a.m113994a((Object) null, EnumC16730f.CREATE_DAILY)).insertDailyCap();
        } catch (Exception e3) {
            C16489af.m112967b("RewardVideoController", "updateDailyShowCap error:" + e3.getMessage());
        }
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onAdShow(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onEndcardShow(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onEndcardShow(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onLoadSuccess(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onLoadSuccess(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onShowFail(MBridgeIds mBridgeIds, String str) {
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onShowFail(mBridgeIds, str);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onVideoAdClicked(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onVideoAdClicked(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onVideoComplete(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onVideoComplete(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onVideoLoadFail(mBridgeIds, str);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.f124442d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onVideoLoadSuccess(mBridgeIds);
        }
    }
}
