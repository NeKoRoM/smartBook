package com.json;

import android.content.Context;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.tq */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB#\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, m150671d2 = {"Lcom/ironsource/tq;", "Lcom/ironsource/jg;", "Lcom/ironsource/jg$a;", "Landroid/content/Context;", "context", "Lcom/ironsource/uq;", "sdkSessionInfoStorage", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "", "", "c", "Lcom/ironsource/uq;", C14170v8.a.f103995j, "Lcom/ironsource/lq;", "Lcom/ironsource/lq;", "initResponseStorage", "Lcom/ironsource/k9;", "Lcom/ironsource/k9;", "currentTimeProvider", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", C14188vq.a.SESSION_NUMBER, "e", "J", "firstSessionTimestamp", "<init>", "(Lcom/ironsource/uq;Lcom/ironsource/lq;Lcom/ironsource/k9;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14114tq implements InterfaceC13625jg, InterfaceC13625jg.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14151uq storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13716lq initResponseStorage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13655k9 currentTimeProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int sessionNumber;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long firstSessionTimestamp;

    /* JADX INFO: renamed from: com.ironsource.tq$a */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/tq$a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "SESSION_NUMBER_NOT_INITIALIZED_VALUE", "c", "SESSION_NUMBER_INITIAL_VALUE", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "FIRST_SESSION_TIMESTAMP_NOT_INITIALIZED_VALUE", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f103725a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final int SESSION_NUMBER_NOT_INITIALIZED_VALUE = -1;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final int SESSION_NUMBER_INITIAL_VALUE = 0;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final long FIRST_SESSION_TIMESTAMP_NOT_INITIALIZED_VALUE = -1;

        private a() {
        }
    }

    public C14114tq(@NotNull InterfaceC14151uq storage, @NotNull InterfaceC13716lq initResponseStorage, @NotNull InterfaceC13655k9 currentTimeProvider) {
        Intrinsics.m151744j(storage, "storage");
        Intrinsics.m151744j(initResponseStorage, "initResponseStorage");
        Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
        this.storage = storage;
        this.initResponseStorage = initResponseStorage;
        this.currentTimeProvider = currentTimeProvider;
        this.sessionNumber = -1;
        this.firstSessionTimestamp = -1L;
    }

    public /* synthetic */ C14114tq(InterfaceC14151uq interfaceC14151uq, InterfaceC13716lq interfaceC13716lq, InterfaceC13655k9 interfaceC13655k9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC14151uq, (i3 & 2) != 0 ? new C13810mq() : interfaceC13716lq, (i3 & 4) != 0 ? new InterfaceC13655k9.a() : interfaceC13655k9);
    }

    /* JADX INFO: renamed from: a */
    private final long m98452a(Context context, InterfaceC14151uq sdkSessionInfoStorage) {
        long jMo94485a = sdkSessionInfoStorage.mo94485a(context, -1L);
        if (this.initResponseStorage.mo95961a(context) || jMo94485a != -1) {
            return jMo94485a;
        }
        long jMo95675a = this.currentTimeProvider.mo95675a();
        IronLog.INTERNAL.verbose("set first session timestamp = " + jMo95675a);
        sdkSessionInfoStorage.mo94486b(context, jMo95675a);
        return jMo95675a;
    }

    /* JADX INFO: renamed from: b */
    private final int m98453b(Context context, InterfaceC14151uq sdkSessionInfoStorage) {
        int iMo98731b = sdkSessionInfoStorage.mo98731b(context, 0) + 1;
        sdkSessionInfoStorage.mo98730a(context, iMo98731b);
        return iMo98731b;
    }

    @Override // com.json.InterfaceC13625jg
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getFirstSessionTimestamp() {
        return this.firstSessionTimestamp;
    }

    @Override // com.json.InterfaceC13625jg.a
    /* JADX INFO: renamed from: a */
    public void mo95503a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.sessionNumber = m98453b(context, this.storage);
        this.firstSessionTimestamp = m98452a(context, this.storage);
    }

    @Override // com.json.InterfaceC13625jg
    @NotNull
    /* JADX INFO: renamed from: b */
    public String mo95501b() {
        String sessionId = IronSourceUtils.getSessionId();
        Intrinsics.m151743i(sessionId, "getSessionId()");
        return sessionId;
    }

    @Override // com.json.InterfaceC13625jg
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getSessionNumber() {
        return this.sessionNumber;
    }
}
