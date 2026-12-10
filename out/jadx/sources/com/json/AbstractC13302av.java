package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.ironsource.av */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC13302av {
    /* JADX INFO: renamed from: a */
    public static void m93605a(InterfaceC13301au interfaceC13301au, boolean z2, Function0 lazyError) {
        Intrinsics.m151744j(lazyError, "lazyError");
        if (!z2) {
            throw new C13488fq((IronSourceError) lazyError.invoke());
        }
    }
}
