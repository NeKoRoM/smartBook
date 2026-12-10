package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z7 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24622z7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23464Fa f166057a;

    /* JADX INFO: renamed from: b */
    public String f166058b = "";

    public C24622z7(InterfaceC23464Fa interfaceC23464Fa) {
        this.f166057a = interfaceC23464Fa;
    }

    /* JADX INFO: renamed from: a */
    public final void m145987a(String str, boolean z2) {
        if (str != null) {
            if ((str.length() > 0 ? str : null) == null || Intrinsics.m151739e(this.f166058b, str)) {
                return;
            }
            this.f166058b = str;
            this.f166057a.mo144157a(str, z2);
        }
    }
}
