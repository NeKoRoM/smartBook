package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9338bY implements InterfaceC719522 {
    public static byte[] A0A;
    public static final String A0B;
    public long A02;
    public RewardedVideoAd A03;
    public AbstractC71451E A04;
    public C7997Fe A05;
    public final C9237Zs A07;
    public final S2SRewardedVideoAdExtendedListener A08;
    public final C9328bO A09;
    public int A00 = 0;
    public boolean A06 = false;
    public long A01 = -1;

    public static String A09(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 14);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0A = new byte[]{116, -95, 83, -108, -105, 83, -97, -94, -108, -105, 83, -100, -90, 83, -108, -97, -91, -104, -108, -105, -84, 83, -100, -95, 83, -93, -91, -94, -102, -91, -104, -90, -90, 97, 83, -116, -94, -88, 83, -90, -101, -94, -88, -97, -105, 83, -86, -108, -100, -89, 83, -103, -94, -91, 83, -108, -105, Ascii.DEL, -94, -108, -105, -104, -105, 91, 92, 83, -89, -94, 83, -107, -104, 83, -106, -108, -97, -97, -104, -105, -60, -15, -15, -18, -15, -97, -21, -18, -32, -29, -24, -19, -26, -97, -15, -28, -10, -32, -15, -29, -28, -29, -97, -11, -24, -29, -28, -18, -97, -32, -29, -19, -4, -11};
    }

    static {
        A0A();
        A0B = C9338bY.class.getSimpleName();
    }

    public C9338bY(C9328bO c9328bO, InterfaceC72112I interfaceC72112I, String str) {
        this.A09 = c9328bO;
        this.A07 = c9328bO.A0B;
        this.A08 = new C9325bL(str, interfaceC72112I, this, c9328bO);
    }

    private void A0C(String str, AdExperienceType adExperienceType, boolean z2) {
        String extraHints;
        if (!this.A06 && this.A05 != null) {
            Log.w(A0B, A09(0, 78, 37));
        }
        A0D(false);
        this.A06 = false;
        C71861t c71861t = new C71861t(this.A09.A0D, EnumC8246Jl.A07, AdPlacementType.REWARDED_VIDEO, EnumC8244Jj.A08, 1, this.A09.A0C);
        c71861t.A08(z2);
        if (C8187Im.A2T(this.A07) && (extraHints = C8326L6.A02(this.A07, this.A09.A06)) != null) {
            this.A09.A06 = extraHints;
        }
        c71861t.A06(this.A09.A06);
        c71861t.A07(this.A09.A07);
        this.A05 = new C7997Fe(this.A09.A0B, c71861t);
        this.A05.A0R(new C9340ba(this));
        this.A05.A0W(str, adExperienceType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(boolean z2) {
        if (this.A05 != null) {
            this.A05.A0R(new C9339bZ(this));
            this.A05.A0X(z2);
            this.A05.A0J();
            this.A05 = null;
        }
    }

    public final long A0F() {
        if (this.A05 != null) {
            return this.A05.A0F();
        }
        return -1L;
    }

    public final C9328bO A0G() {
        return this.A09;
    }

    public final C9237Zs A0H() {
        return this.A07;
    }

    public final void A0I(RewardData rewardData) {
        this.A09.A03 = rewardData;
        if (this.A06 && this.A05 != null) {
            this.A05.A0Z(rewardData);
        }
    }

    public final void A0J(String str, AdExperienceType adExperienceType, boolean z2) {
        this.A01 = System.currentTimeMillis();
        try {
            A0C(str, adExperienceType, z2);
        } catch (Exception e3) {
            Log.e(A0B, A09(78, 31, 113), e3);
            this.A09.A0B.A07().AA0(A09(InterfaceC13347c3.d.b.f99516g, 3, WebSocketProtocol.PAYLOAD_SHORT), AbstractC75628E.A0b, new C75638F(e3));
            AdError adErrorInternalError = AdError.internalError(2004);
            this.A09.A0B.A0E().A38(C8376Lu.A01(this.A01), adErrorInternalError.getErrorCode(), adErrorInternalError.getErrorMessage());
            this.A08.onError(this.A09.A6E(), adErrorInternalError);
        }
    }

    public final boolean A0K() {
        return this.A05 == null || this.A05.A0Y();
    }

    public final boolean A0L() {
        return this.A06;
    }

    public final boolean A0M(int i3, long j3) {
        if (!this.A06) {
            this.A08.onError(this.A09.A6E(), AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            return false;
        }
        if (this.A05 != null) {
            this.A02 = System.currentTimeMillis();
            this.A05.A08.A02(i3);
            this.A05.A08.A03(j3);
            this.A05.A0L();
            this.A06 = false;
            return true;
        }
        this.A06 = false;
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC719522
    public final void destroy() {
        A0D(true);
    }
}
