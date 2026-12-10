package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.YooMoneyAuth;

/* JADX INFO: renamed from: com.ironsource.md */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/md;", "", "Lcom/ironsource/nd;", "handler", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13740md {

    /* JADX INFO: renamed from: com.ironsource.md$a, reason: from toString */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0006HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/md$a;", "Lcom/ironsource/md;", "Lcom/ironsource/nd;", "handler", "", "a", "Lcom/ironsource/jd;", YooMoneyAuth.KEY_FAILURE, "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/ironsource/jd;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/ironsource/jd;", "<init>", "(Lcom/ironsource/jd;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Failure implements InterfaceC13740md {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final InterfaceC13622jd failure;

        public Failure(@NotNull InterfaceC13622jd failure) {
            Intrinsics.m151744j(failure, "failure");
            this.failure = failure;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Failure m96168a(Failure failure, InterfaceC13622jd interfaceC13622jd, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                interfaceC13622jd = failure.failure;
            }
            return failure.m96170a(interfaceC13622jd);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final InterfaceC13622jd getFailure() {
            return this.failure;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Failure m96170a(@NotNull InterfaceC13622jd failure) {
            Intrinsics.m151744j(failure, "failure");
            return new Failure(failure);
        }

        @Override // com.json.InterfaceC13740md
        /* JADX INFO: renamed from: a */
        public void mo96167a(@NotNull InterfaceC13834nd handler) {
            Intrinsics.m151744j(handler, "handler");
            handler.mo97098a(this.failure);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final InterfaceC13622jd m96171b() {
            return this.failure;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.m151739e(this.failure, ((Failure) other).failure);
        }

        public int hashCode() {
            return this.failure.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(failure=" + this.failure + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    void mo96167a(@NotNull InterfaceC13834nd handler);
}
