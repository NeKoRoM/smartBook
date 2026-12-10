package com.mbridge.msdk.mbbid.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbbid.common.C16580b;
import com.mbridge.msdk.mbbid.common.p281a.C16579b;
import com.mbridge.msdk.p244e.C16299b;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BidManager {

    /* JADX INFO: renamed from: a */
    private C16579b f124011a;

    /* JADX INFO: renamed from: b */
    private BidListennning f124012b;

    /* JADX INFO: renamed from: c */
    private boolean f124013c;

    public <T extends CommonBidRequestParams> BidManager(T t2) {
        this(t2 == null ? "" : t2.getmPlacementId(), t2 == null ? "" : t2.getmUnitId(), t2 != null ? t2.getmFloorPrice() : "");
        if (!(t2 instanceof BannerBidRequestParams)) {
            if (t2 instanceof AdvancedNativeBidRequestParams) {
                AdvancedNativeBidRequestParams advancedNativeBidRequestParams = (AdvancedNativeBidRequestParams) t2;
                this.f124011a.m113420a(advancedNativeBidRequestParams.getHeight());
                this.f124011a.m113424b(advancedNativeBidRequestParams.getWidth());
                this.f124011a.m113423b(298);
                return;
            }
            return;
        }
        BannerBidRequestParams bannerBidRequestParams = (BannerBidRequestParams) t2;
        this.f124011a.m113420a(bannerBidRequestParams.getHeight());
        this.f124011a.m113424b(bannerBidRequestParams.getWidth());
        this.f124011a.m113423b(296);
        if (t2 instanceof SplashBidRequestParams) {
            SplashBidRequestParams splashBidRequestParams = (SplashBidRequestParams) t2;
            this.f124011a.m113422a(splashBidRequestParams.m113437a());
            this.f124011a.m113419a(splashBidRequestParams.getOrientation());
            this.f124011a.m113423b(297);
        }
    }

    public BidManager(String str, String str2) {
        this(str, str2, "0");
    }

    public BidManager(String str, String str2, String str3) {
        this.f124013c = false;
        this.f124011a = new C16579b(str, str2, str3);
    }

    public static String getBuyerUid(Context context) {
        if (C16299b.m111872a()) {
            try {
                C16313c.m112024c(true);
            } catch (Throwable th) {
                C16489af.m112967b("BidManager", th.getMessage());
            }
        }
        return C16580b.m113428a(context, "");
    }

    public static String getBuyerUid(Context context, String str) {
        if (C16299b.m111872a()) {
            try {
                C16313c.m112024c(true);
            } catch (Throwable th) {
                C16489af.m112967b("BidManager", th.getMessage());
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return C16580b.m113428a(context, str);
    }

    public static String getBuyerUid(Context context, Map<String, String> map) {
        if (C16299b.m111872a()) {
            try {
                C16313c.m112024c(true);
            } catch (Throwable th) {
                C16489af.m112967b("BidManager", th.getMessage());
            }
        }
        return C16580b.m113430a(context, map);
    }

    public void bid() {
        C16579b c16579b = this.f124011a;
        if (c16579b != null) {
            c16579b.m113425b(this.f124013c);
            return;
        }
        BidListennning bidListennning = this.f124012b;
        if (bidListennning != null) {
            bidListennning.onFailed("you need init the class :BidManager");
        }
    }

    public void setBidListener(BidListennning bidListennning) {
        this.f124012b = bidListennning;
        C16579b c16579b = this.f124011a;
        if (c16579b != null) {
            c16579b.m113421a(bidListennning);
        }
    }

    public void setRewardPlus(boolean z2) {
        this.f124013c = z2;
    }
}
