package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.cl */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0011\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/cl;", "Lcom/ironsource/xn;", "", "e", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "isPaused", "<init>", "(Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13365cl extends AbstractC14259xn {

    /* JADX INFO: renamed from: e */
    @NotNull
    private static final String f99585e = "ManualTrigger";

    public C13365cl() {
        this(false, 1, null);
    }

    public C13365cl(boolean z2) {
        super(z2);
    }

    public /* synthetic */ C13365cl(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2);
    }

    @Override // com.json.AbstractC14259xn
    @NotNull
    /* JADX INFO: renamed from: b */
    public String mo94040b() {
        return f99585e;
    }

    /* JADX INFO: renamed from: e */
    public final void m94041e() {
        m98965a(true);
    }

    /* JADX INFO: renamed from: f */
    public final void m94042f() {
        m98965a(false);
    }
}
