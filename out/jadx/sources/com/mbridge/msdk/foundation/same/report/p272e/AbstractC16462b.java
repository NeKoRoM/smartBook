package com.mbridge.msdk.foundation.same.report.p272e;

import com.mbridge.msdk.foundation.same.net.C16423c;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p265e.C16428a;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.e.b */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC16462b extends C16423c<String> {

    /* JADX INFO: renamed from: a */
    private static final String f123428a = "b";

    /* JADX INFO: renamed from: a */
    public abstract void mo112789a(String str);

    /* JADX INFO: renamed from: b */
    public abstract void mo112790b(String str);

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onError(C16420a c16420a) {
        C16489af.m112967b(f123428a, "errorCode = " + c16420a.f123200a);
        mo112790b(C16428a.m112577a(c16420a));
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onSuccess(C16425d<String> c16425d) {
        if (c16425d != null) {
            mo112789a(c16425d.f123207c);
        }
    }
}
