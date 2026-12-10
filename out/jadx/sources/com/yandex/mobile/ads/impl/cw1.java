package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes6.dex */
public final class cw1 implements uk1<String> {
    @Override // com.yandex.mobile.ads.impl.uk1
    /* JADX INFO: renamed from: a */
    public final String mo135094a(jk1 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        byte[] bArrM139188a = networkResponse.m137793a().m139188a();
        if (bArrM139188a == null) {
            return null;
        }
        try {
            return new String(bArrM139188a, kb0.m138113a(networkResponse.m137794b()));
        } catch (Exception unused) {
            return new String(bArrM139188a, Charsets.UTF_8);
        }
    }
}
