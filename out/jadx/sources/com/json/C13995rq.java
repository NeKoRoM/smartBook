package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.rq */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\bR*\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0007\u0010\f\"\u0004\b\u0007\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/rq;", "", "Lcom/ironsource/qq;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "isOldInit", "", "a", "Ljava/lang/Boolean;", "<set-?>", "c", "Lcom/ironsource/qq;", "()Lcom/ironsource/qq;", "(Lcom/ironsource/qq;)V", "initStatus", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13995rq {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private static Boolean isOldInit;

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13995rq f102897a = new C13995rq();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static EnumC13958qq initStatus = EnumC13958qq.NOT_INIT;

    private C13995rq() {
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final synchronized EnumC13958qq m97780a() {
        return initStatus;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m97781a(@NotNull EnumC13958qq enumC13958qq) {
        Intrinsics.m151744j(enumC13958qq, "<set-?>");
        initStatus = enumC13958qq;
    }

    /* JADX INFO: renamed from: a */
    public final void m97782a(boolean isOldInit2) {
        isOldInit = Boolean.valueOf(isOldInit2);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final EnumC13958qq m97783b() {
        Boolean bool = isOldInit;
        if (bool == null ? true : Intrinsics.m151739e(bool, Boolean.FALSE)) {
            return EnumC13958qq.NOT_INIT;
        }
        if (Intrinsics.m151739e(bool, Boolean.TRUE)) {
            return initStatus;
        }
        throw new NoWhenBranchMatchedException();
    }
}
