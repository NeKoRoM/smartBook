package com.mbridge.msdk.mbbid.common.p282b;

import android.content.Context;
import android.os.Build;
import com.json.C12918ad;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.net.p266f.C16437f;
import com.mbridge.msdk.foundation.same.net.p266f.C16439h;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbid.common.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C16581a extends C16439h {
    public C16581a(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.p266f.C16439h, com.mbridge.msdk.foundation.same.net.p266f.C16434c
    public final void addExtraParams(String str, C16436e c16436e) {
        super.addExtraParams(str, c16436e);
        if (C16181h.m111482a().m111490b(C16315c.m112030m().m111997k()) == null) {
            C16181h.m111482a();
            C16182i.m111503a();
        }
        c16436e.m112603a(C12918ad.f95385A, "1");
        c16436e.m112603a(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
        c16436e.m112603a("package_name", C16485ab.m112901f(this.mContext));
        c16436e.m112603a(CommonUrlParts.APP_VERSION, C16485ab.m112923q(this.mContext));
        c16436e.m112603a("app_version_code", C16485ab.m112925r(this.mContext) + "");
        c16436e.m112603a("model", C16485ab.m112905h());
        c16436e.m112603a("brand", C16485ab.m112936x());
        c16436e.m112603a(C12918ad.f95392D0, "");
        c16436e.m112603a("gaid2", C16508f.m113133b());
        int iM112914m = C16485ab.m112914m(this.mContext);
        c16436e.m112603a("network_type", iM112914m + "");
        c16436e.m112603a("network_str", C16485ab.m112890a(this.mContext, iM112914m) + "");
        c16436e.m112603a("language", C16485ab.m112929t(this.mContext));
        c16436e.m112603a("timezone", C16485ab.m112938y());
        c16436e.m112603a("useragent", C16485ab.m112902g());
        c16436e.m112603a("sdk_version", MBConfiguration.SDK_VERSION);
        c16436e.m112603a("screen_size", C16485ab.m112908j(this.mContext) + "x" + C16485ab.m112904h(this.mContext));
        C16437f.m112607a(c16436e, this.mContext);
        C16437f.m112606a(c16436e);
        C16437f.m112610c(c16436e);
        C16437f.m112612e(c16436e);
    }
}
