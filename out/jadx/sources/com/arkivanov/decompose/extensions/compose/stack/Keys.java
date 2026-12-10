package com.arkivanov.decompose.extensions.compose.stack;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R(\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/Keys;", "", "", "set", "<init>", "(Ljava/util/Set;)V", "a", "Ljava/util/Set;", "()Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class Keys {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Set set;

    public Keys(Set set) {
        Intrinsics.m151744j(set, "set");
        this.set = set;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Set getSet() {
        return this.set;
    }

    /* JADX INFO: renamed from: b */
    public final void m54690b(Set set) {
        Intrinsics.m151744j(set, "<set-?>");
        this.set = set;
    }
}
