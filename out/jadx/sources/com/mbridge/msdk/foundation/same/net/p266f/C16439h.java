package com.mbridge.msdk.foundation.same.net.p266f;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.f.h */
/* JADX INFO: loaded from: classes9.dex */
public class C16439h extends C16434c {
    public C16439h(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.p266f.C16434c
    public void addExtraParams(String str, C16436e c16436e) {
        try {
            try {
                int iM113017a = C16494ak.m113017a();
                String strM113054c = C16494ak.m113054c();
                if (c16436e != null) {
                    c16436e.m112603a("misk_spt", String.valueOf(iM113017a));
                    if (!TextUtils.isEmpty(strM113054c)) {
                        c16436e.m112603a("misk_spt_det", strM113054c);
                    }
                }
            } catch (Exception e3) {
                C16489af.m112964a("CampaignRequest", e3.getMessage());
            }
        } finally {
            super.addExtraParams(str, c16436e);
        }
    }
}
