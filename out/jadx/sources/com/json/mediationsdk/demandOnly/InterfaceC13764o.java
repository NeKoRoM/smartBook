package com.json.mediationsdk.demandOnly;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13402dl;
import com.json.InterfaceC14320za;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.o */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006J)\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/o;", "Lcom/ironsource/za;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/ironsource/dl;", "mapper", "a", "(Lcom/ironsource/dl;)Ljava/lang/Object;", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13764o extends InterfaceC14320za<String> {

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.o$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/o$a;", "Lcom/ironsource/mediationsdk/demandOnly/o;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/ironsource/dl;", "", "mapper", "a", "(Lcom/ironsource/dl;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "rowAdm", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13764o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String rowAdm;

        public a(@NotNull String rowAdm) {
            Intrinsics.m151744j(rowAdm, "rowAdm");
            this.rowAdm = rowAdm;
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13764o
        /* JADX INFO: renamed from: a */
        public <T> T mo96376a(@NotNull InterfaceC13402dl<String, T> mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return mapper.mo94304a(this.rowAdm);
        }

        @Override // com.json.InterfaceC14320za
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter and merged with bridge method [inline-methods] */
        public String mo96377a() {
            return this.rowAdm;
        }
    }

    /* JADX INFO: renamed from: a */
    <T> T mo96376a(@NotNull InterfaceC13402dl<String, T> mapper);
}
