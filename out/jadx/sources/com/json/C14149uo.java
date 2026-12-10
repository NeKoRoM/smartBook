package com.json;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.OutcomeReceiver;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.network.model.HttpRequest;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.uo */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\fj\u0002`\r0\u000bH\u0003J\b\u0010\u000e\u001a\u00020\tH\u0002J\u0012\u0010\u0005\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006\u001f"}, m150671d2 = {"Lcom/ironsource/uo;", "", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/os/OutcomeReceiver;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "c", "reason", "Lcom/ironsource/ge;", "Lcom/ironsource/ge;", "eventManager", "Lkotlin/Function0;", "", "Lkotlin/jvm/functions/Function0;", "getTimeFunction", "Lcom/ironsource/me;", "Lcom/ironsource/me;", "serviceProvider", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Lcom/ironsource/ge;Lkotlin/jvm/functions/Function0;Lcom/ironsource/me;Ljava/util/concurrent/Executor;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14149uo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13513ge eventManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function0<Long> getTimeFunction;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13741me serviceProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Executor executor;

    /* JADX INFO: renamed from: com.ironsource.uo$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Long> {

        /* JADX INFO: renamed from: a */
        public static final a f103928a = new a();

        a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.uo$b */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0014\u0010\t\u001a\u00020\u00062\n\u0010\b\u001a\u00060\u0003j\u0002`\u0004H\u0016¨\u0006\n"}, m150671d2 = {"com/ironsource/uo$b", "Landroid/os/OutcomeReceiver;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "result", "", "onResult", "error", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements OutcomeReceiver<Object, Exception> {
        b() {
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(@NotNull Exception error) {
            Intrinsics.m151744j(error, "error");
            C14149uo.this.m98553a(error.getMessage());
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(@Nullable Object result) {
            C14149uo.this.m98556c();
        }
    }

    public C14149uo() {
        this(null, null, null, null, 15, null);
    }

    public C14149uo(@NotNull InterfaceC13513ge eventManager, @NotNull Function0<Long> getTimeFunction, @NotNull InterfaceC13741me serviceProvider, @NotNull Executor executor) {
        Intrinsics.m151744j(eventManager, "eventManager");
        Intrinsics.m151744j(getTimeFunction, "getTimeFunction");
        Intrinsics.m151744j(serviceProvider, "serviceProvider");
        Intrinsics.m151744j(executor, "executor");
        this.eventManager = eventManager;
        this.getTimeFunction = getTimeFunction;
        this.serviceProvider = serviceProvider;
        this.executor = executor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C14149uo(InterfaceC13513ge interfaceC13513ge, Function0 function0, InterfaceC13741me interfaceC13741me, Executor executor, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            interfaceC13513ge = C13994rp.m97779i();
            Intrinsics.m151743i(interfaceC13513ge, "getInstance()");
        }
        function0 = (i3 & 2) != 0 ? a.f103928a : function0;
        interfaceC13741me = (i3 & 4) != 0 ? C13439el.INSTANCE.m94448d() : interfaceC13741me;
        if ((i3 & 8) != 0) {
            executor = Executors.newSingleThreadExecutor();
            Intrinsics.m151743i(executor, "newSingleThreadExecutor()");
        }
        this(interfaceC13513ge, function0, interfaceC13741me, executor);
    }

    /* JADX INFO: renamed from: a */
    private final Uri m98549a(Context context) {
        InterfaceC13358ce interfaceC13358ceMo94422f = this.serviceProvider.mo94422f();
        String connectionType = IronSourceUtils.getConnectionType(context);
        Uri uriBuild = new Uri.Builder().scheme(HttpRequest.DEFAULT_SCHEME).authority("android-att.ironsrc.mobi").path("register_trigger").appendQueryParameter("osVersion", Build.VERSION.RELEASE).appendQueryParameter("apiLevel", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter(C14170v8.i.f104262l, Build.MODEL).appendQueryParameter("sdkVersion", IronSourceUtils.getSDKVersion()).appendQueryParameter("bundleID", context.getPackageName()).appendQueryParameter(C12918ad.f95392D0, interfaceC13358ceMo94422f.mo93947p(context)).appendQueryParameter(C12918ad.f95488u0, interfaceC13358ceMo94422f.mo93906D(context)).appendQueryParameter("auid", interfaceC13358ceMo94422f.mo93953s(context)).appendQueryParameter("isFirstSession", String.valueOf(m98555b(context))).appendQueryParameter("coppa", m98554b()).appendQueryParameter(C12918ad.f95433Y, String.valueOf(C13500g1.m94767a())).appendQueryParameter("origin", "1").appendQueryParameter("timestamp", String.valueOf(((Number) this.getTimeFunction.invoke()).longValue())).appendQueryParameter(C14170v8.i.f104281x, interfaceC13358ceMo94422f.mo93919b(context)).appendQueryParameter("deviceCarrier", interfaceC13358ceMo94422f.mo93935j(context)).appendQueryParameter(C14170v8.i.f104277t, connectionType).appendQueryParameter(C13977r8.f102826b, String.valueOf(StringsKt.m157954A(connectionType, C13977r8.f102826b, true))).build();
        Intrinsics.m151743i(uriBuild, "Builder()\n        .schem…arameter\n        .build()");
        return uriBuild;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    private final OutcomeReceiver<Object, Exception> m98550a() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m98553a(String reason) {
        this.eventManager.mo94818a(new C13657kb(56, new JSONObject().put("reason", reason)));
    }

    /* JADX INFO: renamed from: b */
    private final String m98554b() {
        ConcurrentHashMap<String, List<String>> concurrentHashMapM95909c = C13709lj.m95904b().m95909c();
        List<String> list = concurrentHashMapM95909c != null ? concurrentHashMapM95909c.get(C13781a.f101791b) : null;
        String str = list != null ? (String) CollectionsKt.m151148u0(list) : null;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m98555b(Context context) {
        return IronSourceUtils.getFirstSession(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m98556c() {
        this.eventManager.mo94818a(new C13657kb(55, null));
    }

    /* JADX INFO: renamed from: d */
    private final void m98557d() {
        this.eventManager.mo94818a(new C13657kb(54, null));
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: c */
    public final void m98558c(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        m98557d();
        try {
            MeasurementManager measurementManagerM94768a = C13500g1.m94768a(context);
            if (measurementManagerM94768a == null) {
                m98553a("could not obtain measurement manager");
            } else {
                measurementManagerM94768a.registerTrigger(m98549a(context), this.executor, m98550a());
            }
        } catch (Exception e3) {
            m98553a(e3.getMessage());
            C13582i9.m95343d().m95345a(e3);
        }
    }
}
