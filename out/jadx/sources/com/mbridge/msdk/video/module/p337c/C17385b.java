package com.mbridge.msdk.video.module.p337c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.p229c.C16181h;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.c.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C17385b extends C17384a {
    public C17385b(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.video.module.p337c.C17384a, com.mbridge.msdk.foundation.same.net.p266f.C16434c
    public final void addExtraParams(String str, C16436e c16436e) {
        super.addExtraParams(str, c16436e);
        if (C16181h.m111482a().m111490b(C16315c.m112030m().m111997k()) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (TextUtils.isEmpty(jSONObject.toString())) {
                    return;
                }
                String strM113185b = C16528z.m113185b(jSONObject.toString());
                if (TextUtils.isEmpty(strM113185b)) {
                    return;
                }
                c16436e.m112603a("dvi", strM113185b);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }
}
