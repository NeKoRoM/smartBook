package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.f1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0003\u0006R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/f1;", "", "", "a", "()Z", "isReady", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/f1$a;", "Lcom/ironsource/f1$b;", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13463f1 {

    /* JADX INFO: renamed from: com.ironsource.f1$a, reason: from toString */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u0000 \u00052\u00020\u0001:\u0001\bB\u001d\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001f\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\b\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/f1$a;", "Lcom/ironsource/f1;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "isReady", "reason", "a", "toString", "", "hashCode", "", "other", "equals", "Z", "()Z", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "<init>", "(ZLjava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class NotReady implements InterfaceC13463f1 {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean isReady;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        private final String reason;

        /* JADX INFO: renamed from: com.ironsource.f1$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/f1$a$a;", "", "Lcom/ironsource/f1$a;", "a", "", "reason", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final NotReady m94518a() {
                return new NotReady(false, "ad is invalid due to loading time", 1, null);
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final NotReady m94519a(@Nullable String reason) {
                return new NotReady(false, reason, 1, null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public NotReady() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public NotReady(boolean z2, @Nullable String str) {
            this.isReady = z2;
            this.reason = str;
        }

        public /* synthetic */ NotReady(boolean z2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? false : z2, (i3 & 2) != 0 ? null : str);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ NotReady m94513a(NotReady notReady, boolean z2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z2 = notReady.getIsReady();
            }
            if ((i3 & 2) != 0) {
                str = notReady.reason;
            }
            return notReady.m94514a(z2, str);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final NotReady m94514a(boolean isReady, @Nullable String reason) {
            return new NotReady(isReady, reason);
        }

        @Override // com.json.InterfaceC13463f1
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getIsReady() {
            return this.isReady;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m94515b() {
            return getIsReady();
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public final String m94517d() {
            return this.reason;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotReady)) {
                return false;
            }
            NotReady notReady = (NotReady) other;
            return getIsReady() == notReady.getIsReady() && Intrinsics.m151739e(this.reason, notReady.reason);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean isReady = getIsReady();
            ?? r2 = isReady;
            if (isReady) {
                r2 = 1;
            }
            int i3 = r2 * 31;
            String str = this.reason;
            return i3 + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NotReady(isReady=" + getIsReady() + ", reason=" + this.reason + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f1$b, reason: from toString */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0005\u0010\u000e¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/f1$b;", "Lcom/ironsource/f1;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isReady", "a", "", "toString", "", "hashCode", "", "other", "equals", "Z", "()Z", "<init>", "(Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Ready implements InterfaceC13463f1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean isReady;

        public Ready() {
            this(false, 1, null);
        }

        public Ready(boolean z2) {
            this.isReady = z2;
        }

        public /* synthetic */ Ready(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? true : z2);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Ready m94520a(Ready ready, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z2 = ready.getIsReady();
            }
            return ready.m94521a(z2);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Ready m94521a(boolean isReady) {
            return new Ready(isReady);
        }

        @Override // com.json.InterfaceC13463f1
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getIsReady() {
            return this.isReady;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m94522b() {
            return getIsReady();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ready) && getIsReady() == ((Ready) other).getIsReady();
        }

        public int hashCode() {
            boolean isReady = getIsReady();
            if (isReady) {
                return 1;
            }
            return isReady ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "Ready(isReady=" + getIsReady() + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    boolean getIsReady();
}
