package com.mbridge.msdk.videocommon.p341c;

import android.content.Context;
import android.os.Build;
import com.json.C12918ad;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.net.p266f.C16434c;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.net.p266f.C16437f;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.foundation.tools.C16513k;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p244e.C16299b;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.c.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C17515b extends C16434c {
    public C17515b(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.p266f.C16434c
    public final void addExtraParams(String str, C16436e c16436e) {
        try {
            super.addExtraParams(str, c16436e);
            c16436e.m112603a(C12918ad.f95385A, "1");
            c16436e.m112603a(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
            c16436e.m112603a("package_name", C16485ab.m112901f(this.mContext));
            c16436e.m112603a(CommonUrlParts.APP_VERSION, C16485ab.m112923q(this.mContext));
            c16436e.m112603a("app_version_code", C16485ab.m112925r(this.mContext) + "");
            c16436e.m112603a("orientation", C16485ab.m112927s(this.mContext) + "");
            c16436e.m112603a("model", C16485ab.m112905h());
            c16436e.m112603a("brand", C16485ab.m112936x());
            int iM112914m = C16485ab.m112914m(this.mContext);
            c16436e.m112603a("network_type", iM112914m + "");
            c16436e.m112603a("network_str", C16485ab.m112890a(this.mContext, iM112914m) + "");
            c16436e.m112603a("language", C16485ab.m112929t(this.mContext));
            c16436e.m112603a("timezone", C16485ab.m112938y());
            c16436e.m112603a("useragent", C16485ab.m112902g());
            c16436e.m112603a("sdk_version", MBConfiguration.SDK_VERSION);
            c16436e.m112603a("screen_size", C16485ab.m112908j(this.mContext) + "x" + C16485ab.m112904h(this.mContext));
            if (C16299b.m111872a()) {
                c16436e.m112603a(C12918ad.f95392D0, "");
                c16436e.m112603a("gp_version", C16513k.m113142d(this.mContext));
                c16436e.m112603a("is_clever", C16393a.f123055C);
            } else {
                c16436e.m112603a(C12918ad.f95392D0, C16508f.m113135c());
            }
            C16437f.m112611d(c16436e);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
