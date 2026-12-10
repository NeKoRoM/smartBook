package com.json;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.xr */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0003B!\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0003\u0010\u0006J\u0018\u0010\u0003\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0003\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u001c"}, m150671d2 = {"Lcom/ironsource/xr;", "Lcom/ironsource/a8;", "", "a", "(Ljava/lang/Long;)Ljava/lang/Long;", "", "(Ljava/lang/Integer;)Ljava/lang/Integer;", "", "identifier", "showCounter", "", "c", "(Ljava/lang/String;)Ljava/lang/Integer;", "lastShowTime", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/Long;", "threshold", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Ljava/lang/String;", "baseName", "Lcom/ironsource/kg;", "Lcom/ironsource/kg;", "sdkSharedPref", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/ironsource/kg;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14263xr implements InterfaceC12913a8 {

    /* JADX INFO: renamed from: e */
    public static final int f104614e = -1;

    /* JADX INFO: renamed from: f */
    public static final long f104615f = -1;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String baseName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13662kg sdkSharedPref;

    public C14263xr(@NotNull Context context, @NotNull String baseName, @NotNull InterfaceC13662kg sdkSharedPref) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(baseName, "baseName");
        Intrinsics.m151744j(sdkSharedPref, "sdkSharedPref");
        this.context = context;
        this.baseName = baseName;
        this.sdkSharedPref = sdkSharedPref;
    }

    public /* synthetic */ C14263xr(Context context, String str, InterfaceC13662kg interfaceC13662kg, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i3 & 4) != 0 ? new C14262xq() : interfaceC13662kg);
    }

    /* JADX INFO: renamed from: a */
    private final Integer m98969a(Integer num) {
        if (num != null && num.intValue() == -1) {
            return null;
        }
        return num;
    }

    /* JADX INFO: renamed from: a */
    private final Long m98970a(Long l2) {
        if (l2 != null && l2.longValue() == -1) {
            return null;
        }
        return l2;
    }

    @Override // com.json.InterfaceC12913a8
    @Nullable
    /* JADX INFO: renamed from: a */
    public Long mo90694a(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        return m98970a(Long.valueOf(this.sdkSharedPref.mo95708b(this.context, new C14300yr(identifier, this.baseName + ".show_count_threshold").m99089a(), -1L)));
    }

    @Override // com.json.InterfaceC12913a8
    /* JADX INFO: renamed from: a */
    public void mo90695a(@NotNull String identifier, int showCounter) {
        Intrinsics.m151744j(identifier, "identifier");
        this.sdkSharedPref.mo95705a(this.context, new C14300yr(identifier, this.baseName + ".show_count_show_counter").m99089a(), showCounter);
    }

    @Override // com.json.InterfaceC12913a8
    /* JADX INFO: renamed from: a */
    public void mo90696a(@NotNull String identifier, long threshold) {
        Intrinsics.m151744j(identifier, "identifier");
        this.sdkSharedPref.mo95706a(this.context, new C14300yr(identifier, this.baseName + ".show_count_threshold").m99089a(), threshold);
    }

    @Override // com.json.InterfaceC12913a8
    @Nullable
    /* JADX INFO: renamed from: b */
    public Long mo90697b(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        return m98970a(Long.valueOf(this.sdkSharedPref.mo95708b(this.context, new C14300yr(identifier, this.baseName + ".pacing_last_show_time").m99089a(), -1L)));
    }

    @Override // com.json.InterfaceC12913a8
    /* JADX INFO: renamed from: b */
    public void mo90698b(@NotNull String identifier, long lastShowTime) {
        Intrinsics.m151744j(identifier, "identifier");
        this.sdkSharedPref.mo95706a(this.context, new C14300yr(identifier, this.baseName + ".pacing_last_show_time").m99089a(), lastShowTime);
    }

    @Override // com.json.InterfaceC12913a8
    @Nullable
    /* JADX INFO: renamed from: c */
    public Integer mo90699c(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        return m98969a(Integer.valueOf(this.sdkSharedPref.mo95707b(this.context, new C14300yr(identifier, this.baseName + ".show_count_show_counter").m99089a(), -1)));
    }
}
