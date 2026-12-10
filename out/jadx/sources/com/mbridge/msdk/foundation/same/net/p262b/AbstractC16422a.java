package com.mbridge.msdk.foundation.same.net.p262b;

import com.mbridge.msdk.foundation.same.net.C16423c;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p265e.C16428a;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.b.a */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC16422a extends C16423c<String> {

    /* JADX INFO: renamed from: a */
    private static final String f123203a = "a";

    /* JADX INFO: renamed from: a */
    public abstract void mo111227a(String str);

    /* JADX INFO: renamed from: b */
    public abstract void mo111228b(String str);

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onError(C16420a c16420a) {
        C16489af.m112967b(f123203a, "errorCode = " + c16420a.f123200a);
        mo111227a(C16428a.m112577a(c16420a));
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onSuccess(C16425d<String> c16425d) {
        if (c16425d != null) {
            mo111228b(c16425d.f123207c);
        }
    }
}
