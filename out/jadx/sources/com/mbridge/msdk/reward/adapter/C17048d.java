package com.mbridge.msdk.reward.adapter;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.net.p265e.C16429b;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C17048d {

    /* JADX INFO: renamed from: a */
    private final String f125268a;

    /* JADX INFO: renamed from: b */
    private final String f125269b;

    /* JADX INFO: renamed from: c */
    private final boolean f125270c;

    /* JADX INFO: renamed from: d */
    private final C17519c f125271d;

    /* JADX INFO: renamed from: e */
    private final String f125272e;

    public C17048d(String str, String str2, boolean z2, C17519c c17519c, String str3) {
        this.f125268a = str;
        this.f125269b = str2;
        this.f125270c = z2;
        this.f125271d = c17519c;
        this.f125272e = str3;
    }

    /* JADX INFO: renamed from: a */
    public final C16436e m114379a(boolean z2, String str, int i3, String str2, String str3, String str4, String str5, boolean z3, int i4) {
        int iM115860t;
        int iM115862u;
        String strM111997k = C16315c.m112030m().m111997k();
        String md5 = SameMD5.getMD5(C16315c.m112030m().m111997k() + C16315c.m112030m().m111980b());
        int i5 = z2 ? 2 : 3;
        C17519c c17519c = this.f125271d;
        if (c17519c != null) {
            iM115860t = c17519c.m115860t();
            iM115862u = this.f125271d.m115862u();
        } else {
            iM115860t = 0;
            iM115862u = 0;
        }
        String strM112475a = C16395b.m112475a(this.f125269b, "reward");
        int i6 = this.f125270c ? 287 : 94;
        C16436e c16436e = new C16436e();
        C16429b.m112578a(c16436e, "app_id", strM111997k);
        C16429b.m112578a(c16436e, MBridgeConstans.PROPERTIES_UNIT_ID, this.f125269b);
        if (!TextUtils.isEmpty(this.f125268a)) {
            C16429b.m112578a(c16436e, MBridgeConstans.PLACEMENT_ID, this.f125268a);
        }
        if (C16299b.m111872a()) {
            C16429b.m112578a(c16436e, "ttc_ids", str4 == null ? "" : str4);
            C16429b.m112578a(c16436e, "install_ids", str3 == null ? "" : str3);
        }
        C16429b.m112578a(c16436e, "sign", md5);
        C16429b.m112578a(c16436e, "req_type", String.valueOf(i5));
        C16429b.m112578a(c16436e, "ad_num", String.valueOf(iM115860t));
        if (this.f125270c) {
            iM115862u = 1;
        }
        C16429b.m112578a(c16436e, "tnum", String.valueOf(iM115862u));
        C16429b.m112578a(c16436e, "only_impression", "1");
        C16429b.m112578a(c16436e, "ping_mode", "1");
        C16429b.m112578a(c16436e, C16436e.f123299d, strM112475a);
        C16429b.m112578a(c16436e, C16436e.f123300e, str == null ? "" : str);
        C16429b.m112578a(c16436e, CampaignEx.JSON_KEY_AD_SOURCE_ID, String.valueOf(1));
        C16429b.m112578a(c16436e, C16436e.f123301f, str2 == null ? "" : str2);
        C16429b.m112578a(c16436e, "ad_type", String.valueOf(i6));
        C16429b.m112578a(c16436e, "offset", String.valueOf(i3));
        if (!TextUtils.isEmpty(str5)) {
            C16429b.m112578a(c16436e, "token", str5);
        }
        if (this.f125270c) {
            if (i4 == C16393a.f123061I || i4 == C16393a.f123060H) {
                C16429b.m112578a(c16436e, "ivrwd", "1");
            } else {
                C16429b.m112578a(c16436e, "ivrwd", "0");
            }
        }
        C17519c c17519c2 = this.f125271d;
        if (c17519c2 != null && !TextUtils.isEmpty(c17519c2.m115842k())) {
            C16429b.m112578a(c16436e, "u_stid", this.f125271d.m115842k());
        }
        C17517a c17517aM115791b = C17518b.m115780a().m115791b();
        if (c17517aM115791b != null && !TextUtils.isEmpty(c17517aM115791b.m115765b())) {
            C16429b.m112578a(c16436e, "r_stid", c17517aM115791b.m115765b());
        }
        C16429b.m112578a(c16436e, "rw_plus", z3 ? "1" : "0");
        String strM113062d = C16494ak.m113062d(this.f125269b);
        if (!TextUtils.isEmpty(strM113062d)) {
            C16429b.m112578a(c16436e, "j", strM113062d);
        }
        String str6 = this.f125272e;
        C16429b.m112578a(c16436e, CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, str6 != null ? str6 : "");
        return c16436e;
    }
}
