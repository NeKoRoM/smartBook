package com.mbridge.msdk.mbsignalcommon.base;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.base.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16593c implements InterfaceC16591a {
    @Override // com.mbridge.msdk.mbsignalcommon.base.InterfaceC16591a
    /* JADX INFO: renamed from: a */
    public final boolean mo113455a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String scheme = Uri.parse(str).getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.equals("intent")) {
            return false;
        }
        return C16191c.m111610e(C16315c.m112030m().m111984c(), str);
    }
}
