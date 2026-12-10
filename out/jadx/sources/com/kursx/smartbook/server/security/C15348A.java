package com.kursx.smartbook.server.security;

import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.kursx.smartbook.server.security.A */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/server/security/A;", "", "<init>", "()V", "", "", "v", "", "a", "([Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "h", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class C15348A {

    /* JADX INFO: renamed from: a */
    public static final C15348A f114995a = new C15348A();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static String h = StringExtensionsKt.m108766e("com.kursx.smartbook");

    private C15348A() {
    }

    /* JADX INFO: renamed from: a */
    public final void m106510a(String... v2) {
        Intrinsics.m151744j(v2, "v");
        if (v2.length == 0) {
            return;
        }
        C15350F.f114998a.m106514a().add(h);
        h = StringExtensionsKt.m108766e(h + v2[0]);
    }
}
