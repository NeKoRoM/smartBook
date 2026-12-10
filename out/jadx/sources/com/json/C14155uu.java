package com.json;

import com.json.AbstractC13653k7;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.uu */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003B\u0015\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8F¢\u0006\u0006\u001a\u0004\b\b\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/uu;", "Lcom/ironsource/k7;", "Smash", "", "", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/vu;", "a", "Lcom/ironsource/vu;", "smashPicker", "", "()Ljava/util/List;", "smashesToLoad", "<init>", "(Lcom/ironsource/vu;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14155uu<Smash extends AbstractC13653k7<?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14192vu<Smash> smashPicker;

    public C14155uu(@NotNull AbstractC14192vu<Smash> smashPicker) {
        Intrinsics.m151744j(smashPicker, "smashPicker");
        this.smashPicker = smashPicker;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<Smash> m98594a() {
        return this.smashPicker.m98739c();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m98595b() {
        return this.smashPicker.m98739c().isEmpty() && this.smashPicker.m98738a().isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m98596c() {
        return this.smashPicker.m98740d() == 0;
    }
}
