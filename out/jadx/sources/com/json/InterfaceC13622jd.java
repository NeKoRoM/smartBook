package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.jd */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/jd;", "", "Lcom/ironsource/ld;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13622jd {

    /* JADX INFO: renamed from: com.ironsource.jd$a */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/jd$a;", "Lcom/ironsource/jd;", "Lcom/ironsource/ld;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "Lcom/ironsource/ld;", "c", "()Lcom/ironsource/ld;", "strategy", "<init>", "(Lcom/ironsource/ld;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13622jd {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final EnumC13696ld strategy;

        public a(@NotNull EnumC13696ld strategy) {
            Intrinsics.m151744j(strategy, "strategy");
            this.strategy = strategy;
        }

        @Override // com.json.InterfaceC13622jd
        @NotNull
        /* JADX INFO: renamed from: a */
        public String mo95493a() {
            return "WebView is unavailable";
        }

        @Override // com.json.InterfaceC13622jd
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public EnumC13696ld getStrategy() {
            return this.strategy;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final EnumC13696ld m95495c() {
            return this.strategy;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    String mo95493a();

    @NotNull
    /* JADX INFO: renamed from: b */
    EnumC13696ld getStrategy();
}
