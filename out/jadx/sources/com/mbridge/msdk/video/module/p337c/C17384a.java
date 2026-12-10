package com.mbridge.msdk.video.module.p337c;

import android.content.Context;
import android.os.Build;
import com.json.C12918ad;
import com.mbridge.msdk.foundation.same.net.p266f.C16434c;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.out.MBConfiguration;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.c.a */
/* JADX INFO: loaded from: classes5.dex */
public class C17384a extends C16434c {
    public C17384a(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.p266f.C16434c
    public void addExtraParams(String str, C16436e c16436e) {
        super.addExtraParams(str, c16436e);
        c16436e.m112603a(C12918ad.f95385A, "1");
        c16436e.m112603a(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
        c16436e.m112603a("package_name", C16485ab.m112901f(this.mContext));
        c16436e.m112603a(CommonUrlParts.APP_VERSION, C16485ab.m112923q(this.mContext));
        c16436e.m112603a("app_version_code", C16485ab.m112925r(this.mContext) + "");
        c16436e.m112603a("orientation", C16485ab.m112927s(this.mContext) + "");
        c16436e.m112603a("model", C16485ab.m112905h());
        c16436e.m112603a("brand", C16485ab.m112936x());
        c16436e.m112603a("mnc", C16485ab.m112913l(this.mContext));
        c16436e.m112603a("mcc", C16485ab.m112911k(this.mContext));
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
    }
}
