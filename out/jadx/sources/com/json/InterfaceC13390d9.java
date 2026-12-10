package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.d9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0003\u0004J\b\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/d9;", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13390d9 {

    /* JADX INFO: renamed from: com.ironsource.d9$a */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\t"}, m150671d2 = {"Lcom/ironsource/d9$a;", "Lcom/ironsource/d9;", "", "a", "", "Z", "versionedFlow", "<init>", "(Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13390d9 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean versionedFlow;

        public a(boolean z2) {
            this.versionedFlow = z2;
        }

        @Override // com.json.InterfaceC13390d9
        /* JADX INFO: renamed from: a */
        public void mo94206a() {
            C14251xf.m98941a(C14187vp.f104367x, new C14066sf().m98233a(C13832nb.f102304y, Boolean.valueOf(this.versionedFlow)).m98234a());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.d9$b */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/d9$b;", "Lcom/ironsource/d9;", "", "a", "", "Z", "versionedFlow", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "controllerLoadStartTime", "Lcom/ironsource/k9;", "c", "Lcom/ironsource/k9;", "()Lcom/ironsource/k9;", "currentTimeProvider", "<init>", "(ZJLcom/ironsource/k9;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13390d9 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean versionedFlow;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long controllerLoadStartTime;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC13655k9 currentTimeProvider;

        public b(boolean z2, long j3, @NotNull InterfaceC13655k9 currentTimeProvider) {
            Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
            this.versionedFlow = z2;
            this.controllerLoadStartTime = j3;
            this.currentTimeProvider = currentTimeProvider;
        }

        @Override // com.json.InterfaceC13390d9
        /* JADX INFO: renamed from: a */
        public void mo94206a() {
            C14066sf c14066sfM98233a = new C14066sf().m98233a(C13832nb.f102304y, Boolean.valueOf(this.versionedFlow));
            if (this.controllerLoadStartTime > 0) {
                c14066sfM98233a.m98233a(C13832nb.f102260B, Long.valueOf(this.currentTimeProvider.mo95675a() - this.controllerLoadStartTime));
            }
            C14251xf.m98941a(C14187vp.f104366w, c14066sfM98233a.m98234a());
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final InterfaceC13655k9 getCurrentTimeProvider() {
            return this.currentTimeProvider;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo94206a();
}
