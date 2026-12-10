package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.f8, reason: from toString */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u001f\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/f8;", "", "", "e", "toString", "", "a", "Lcom/ironsource/h8;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isCapped", "type", "", "hashCode", "other", "equals", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "Lcom/ironsource/h8;", "c", "()Lcom/ironsource/h8;", "<init>", "(ZLcom/ironsource/h8;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class CappingStatus {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isCapped;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final EnumC13544h8 type;

    /* JADX INFO: renamed from: com.ironsource.f8$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f100165a;

        static {
            int[] iArr = new int[EnumC13544h8.values().length];
            try {
                iArr[EnumC13544h8.Delivery.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13544h8.Pacing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13544h8.ShowCount.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f100165a = iArr;
        }
    }

    public CappingStatus(boolean z2, @Nullable EnumC13544h8 enumC13544h8) {
        this.isCapped = z2;
        this.type = enumC13544h8;
    }

    public /* synthetic */ CappingStatus(boolean z2, EnumC13544h8 enumC13544h8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i3 & 2) != 0 ? null : enumC13544h8);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ CappingStatus m94636a(CappingStatus cappingStatus, boolean z2, EnumC13544h8 enumC13544h8, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = cappingStatus.isCapped;
        }
        if ((i3 & 2) != 0) {
            enumC13544h8 = cappingStatus.type;
        }
        return cappingStatus.m94637a(z2, enumC13544h8);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final CappingStatus m94637a(boolean isCapped, @Nullable EnumC13544h8 type) {
        return new CappingStatus(isCapped, type);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsCapped() {
        return this.isCapped;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC13544h8 getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final EnumC13544h8 m94640c() {
        return this.type;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m94641d() {
        return this.isCapped;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m94642e() {
        EnumC13544h8 enumC13544h8 = this.type;
        int i3 = enumC13544h8 == null ? -1 : a.f100165a[enumC13544h8.ordinal()];
        if (i3 == 1) {
            return "Placement delivery is false";
        }
        if (i3 == 2) {
            return "In pacing mode";
        }
        if (i3 != 3) {
            return null;
        }
        return "Max ad cap reached";
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CappingStatus)) {
            return false;
        }
        CappingStatus cappingStatus = (CappingStatus) other;
        return this.isCapped == cappingStatus.isCapped && this.type == cappingStatus.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z2 = this.isCapped;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = r2 * 31;
        EnumC13544h8 enumC13544h8 = this.type;
        return i3 + (enumC13544h8 == null ? 0 : enumC13544h8.hashCode());
    }

    @NotNull
    public String toString() {
        return "CappingStatus(isCapped=" + this.isCapped + " reason=" + this.type + ')';
    }
}
