package com.json;

import android.content.Context;
import android.text.TextUtils;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.sq */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b)\u0010*J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fJ\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\b\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000fJ\u000e\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u0005\u001a\u00020\u0017J\u0006\u0010\u000e\u001a\u00020\u0004R\u0017\u0010!\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b\r\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u0017\u0010(\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b\b\u0010'¨\u0006+"}, m150671d2 = {"Lcom/ironsource/sq;", "", "Ljava/lang/Runnable;", "runnable", "", "c", "", "delay", "a", "callback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/yp;", "safeRunnable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "", C14170v8.h.f104159W, "value", "elapsedTime", "Lcom/ironsource/cr$a;", "responseOrigin", "Landroid/content/Context;", "context", "", "appKey", "Lcom/ironsource/cr;", "Lcom/ironsource/w3;", "reporterSettings", "Lcom/ironsource/qq;", "initStatus", "Lcom/ironsource/vi;", "Lcom/ironsource/vi;", "()Lcom/ironsource/vi;", "globalDataWriter", "Lcom/ironsource/hh;", "Lcom/ironsource/hh;", "thread", "Lcom/ironsource/ce;", "Lcom/ironsource/ce;", "()Lcom/ironsource/ce;", "deviceInfoService", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14077sq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C14180vi globalDataWriter = new C14180vi();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13553hh thread = new C13553hh(IronSourceThreadManager.INSTANCE.getInitHandler());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13358ce deviceInfoService = C13439el.INSTANCE.m94448d().mo94422f();

    /* JADX INFO: renamed from: com.ironsource.sq$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/sq$a", "Lcom/ironsource/yp;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f103588a;

        a(Runnable runnable) {
            this.f103588a = runnable;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            this.f103588a.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m98271a(C14077sq c14077sq, AbstractRunnableC14298yp abstractRunnableC14298yp, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        c14077sq.m98280a(abstractRunnableC14298yp, j3);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m98272a(C14077sq c14077sq, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        c14077sq.m98282a(runnable, j3);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final InterfaceC13358ce getDeviceInfoService() {
        return this.deviceInfoService;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C13371cr m98274a(@NotNull Context context, @NotNull String appKey) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(appKey, "appKey");
        return C13784p.m96581m().m96601a(context, appKey);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m98275a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        String strMo96631b = C13784p.m96581m().mo96631b(context);
        Intrinsics.m151743i(strMo96631b, "getInstance().getAdvertiserId(context)");
        return strMo96631b;
    }

    /* JADX INFO: renamed from: a */
    public final void m98276a(long elapsedTime, @NotNull C13371cr.a responseOrigin) {
        Intrinsics.m151744j(responseOrigin, "responseOrigin");
        C13784p.m96581m().m96608a(elapsedTime, responseOrigin);
    }

    /* JADX INFO: renamed from: a */
    public final void m98277a(@NotNull EnumC13958qq initStatus) {
        Intrinsics.m151744j(initStatus, "initStatus");
        C13995rq.f102897a.m97781a(initStatus);
    }

    /* JADX INFO: renamed from: a */
    public final void m98278a(@NotNull C14202w3 reporterSettings) {
        Intrinsics.m151744j(reporterSettings, "reporterSettings");
        C13582i9.m95343d().m95346a(reporterSettings.m98746b(), reporterSettings.getCom.ironsource.y3.c java.lang.String(), reporterSettings.getReporterKeyword(), reporterSettings.getIsANRIncluded(), IronSourceUtils.getSessionId(), reporterSettings.getDefaultAnrTimeout(), reporterSettings.getIsIgnoreDebugger());
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m98279a(@NotNull AbstractRunnableC14298yp safeRunnable) {
        Intrinsics.m151744j(safeRunnable, "safeRunnable");
        m98271a(this, safeRunnable, 0L, 2, (Object) null);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m98280a(@NotNull AbstractRunnableC14298yp safeRunnable, long delay) {
        Intrinsics.m151744j(safeRunnable, "safeRunnable");
        this.thread.m95176a(safeRunnable, delay);
    }

    /* JADX INFO: renamed from: a */
    public final void m98281a(@NotNull Runnable callback) {
        Intrinsics.m151744j(callback, "callback");
        this.thread.m95177a(callback);
    }

    /* JADX INFO: renamed from: a */
    public final void m98282a(@NotNull Runnable runnable, long delay) {
        Intrinsics.m151744j(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(runnable, delay);
    }

    /* JADX INFO: renamed from: a */
    public final void m98283a(@NotNull String key, @NotNull String value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        if (TextUtils.isEmpty(value)) {
            return;
        }
        C14248xc.m98933a().m98935a(key, value);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C14180vi getGlobalDataWriter() {
        return this.globalDataWriter;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m98285b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        String strMo93912J = this.deviceInfoService.mo93912J(context);
        Intrinsics.m151743i(strMo93912J, "deviceInfoService.getOrG…UniqueIdentifier(context)");
        return strMo93912J;
    }

    /* JADX INFO: renamed from: b */
    public final void m98286b(@NotNull AbstractRunnableC14298yp safeRunnable) {
        Intrinsics.m151744j(safeRunnable, "safeRunnable");
        this.thread.m95175a(safeRunnable);
    }

    /* JADX INFO: renamed from: b */
    public final void m98287b(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m98288c(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        this.thread.m95178b(runnable);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m98289c() {
        return IronSourceUtils.isEncryptedResponse();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m98290c(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return IronSourceUtils.isNetworkConnected(context);
    }

    /* JADX INFO: renamed from: d */
    public final void m98291d() {
        C13784p.m96581m().m96600U();
    }

    /* JADX INFO: renamed from: d */
    public final void m98292d(@NotNull Runnable callback) {
        Intrinsics.m151744j(callback, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, callback, 0L, 2, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m98293e() {
        C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, IronSourceUtils.getMediationAdditionalData(false)));
    }

    /* JADX INFO: renamed from: e */
    public final void m98294e(@NotNull Runnable callback) {
        Intrinsics.m151744j(callback, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new a(callback), 0L, 2, null);
    }
}
