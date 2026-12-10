package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.v4 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\u0006\u0010\bR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0005\u001a\u0004\b\n\u0010\u0007\"\u0004\b\n\u0010\bR*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0005\u001a\u0004\b\u0004\u0010\u0007\"\u0004\b\u0004\u0010\b¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/v4;", "", "", "", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "(Ljava/util/List;)V", "nUrls", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "lUrls", "bUrls", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14166v4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private List<String> nUrls = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private List<String> lUrls = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private List<String> bUrls = new ArrayList();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final List<String> m98627a() {
        return this.bUrls;
    }

    /* JADX INFO: renamed from: a */
    public final void m98628a(@Nullable List<String> list) {
        this.bUrls = list;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final List<String> m98629b() {
        return this.lUrls;
    }

    /* JADX INFO: renamed from: b */
    public final void m98630b(@Nullable List<String> list) {
        this.lUrls = list;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final List<String> m98631c() {
        return this.nUrls;
    }

    /* JADX INFO: renamed from: c */
    public final void m98632c(@Nullable List<String> list) {
        this.nUrls = list;
    }
}
