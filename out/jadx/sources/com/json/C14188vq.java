package com.json;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.vq */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0011\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\nH\u0016J\u0018\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/vq;", "Lcom/ironsource/uq;", "Landroid/content/Context;", "context", "", "defaultValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "newValue", "", "a", "", "timestamp", "Lcom/ironsource/kg;", "Lcom/ironsource/kg;", "sdkSharedPref", "<init>", "(Lcom/ironsource/kg;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14188vq implements InterfaceC14151uq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13662kg sdkSharedPref;

    /* JADX INFO: renamed from: com.ironsource.vq$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/vq$a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "SESSION_NUMBER", "c", "FIRST_SESSION_TIMESTAMP", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f104373a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String SESSION_NUMBER = "sessionNumber";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final String FIRST_SESSION_TIMESTAMP = "firstSessionTimestamp";

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C14188vq() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C14188vq(@NotNull InterfaceC13662kg sdkSharedPref) {
        Intrinsics.m151744j(sdkSharedPref, "sdkSharedPref");
        this.sdkSharedPref = sdkSharedPref;
    }

    public /* synthetic */ C14188vq(InterfaceC13662kg interfaceC13662kg, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new C14262xq() : interfaceC13662kg);
    }

    @Override // com.json.InterfaceC13451eq
    /* JADX INFO: renamed from: a */
    public long mo94485a(@NotNull Context context, long defaultValue) {
        Intrinsics.m151744j(context, "context");
        return this.sdkSharedPref.mo95708b(context, "firstSessionTimestamp", defaultValue);
    }

    @Override // com.json.InterfaceC14225wq
    /* JADX INFO: renamed from: a */
    public void mo98730a(@NotNull Context context, int newValue) {
        Intrinsics.m151744j(context, "context");
        this.sdkSharedPref.mo95705a(context, a.SESSION_NUMBER, newValue);
    }

    @Override // com.json.InterfaceC14225wq
    /* JADX INFO: renamed from: b */
    public int mo98731b(@NotNull Context context, int defaultValue) {
        Intrinsics.m151744j(context, "context");
        return this.sdkSharedPref.mo95707b(context, a.SESSION_NUMBER, defaultValue);
    }

    @Override // com.json.InterfaceC13451eq
    /* JADX INFO: renamed from: b */
    public void mo94486b(@NotNull Context context, long timestamp) {
        Intrinsics.m151744j(context, "context");
        this.sdkSharedPref.mo95706a(context, "firstSessionTimestamp", timestamp);
    }
}
