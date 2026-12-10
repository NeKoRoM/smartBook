package com.kursx.smartbook.server.security;

import android.content.Context;
import android.content.pm.Signature;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.kursx.smartbook.server.security.G */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/server/security/G;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)Ljava/lang/String;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class C15351G {

    /* JADX INFO: renamed from: a */
    public static final C15351G f115000a = new C15351G();

    private C15351G() {
    }

    /* JADX INFO: renamed from: a */
    public final String m106518a(Context context) {
        Intrinsics.m151744j(context, "context");
        Signature signatureM106513a = C15349D.f114997a.m106513a(context);
        if (signatureM106513a == null) {
            return "not found";
        }
        String string = C15350F.f114998a.m106515b(signatureM106513a).toString();
        Intrinsics.m151743i(string, "toString(...)");
        return StringExtensionsKt.m108766e(string);
    }
}
