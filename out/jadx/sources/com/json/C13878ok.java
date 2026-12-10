package com.json;

import android.content.Context;
import android.os.Handler;
import android.view.Choreographer;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.integration.IntegrationHelper;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ok */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b*\u0010+J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002J\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\n\u001a\u00020\u000fJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010J'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u0013¢\u0006\u0004\b\n\u0010\u0016J\u000e\u0010\n\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0013J\u001e\u0010\n\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aJ\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eJ\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\bJ(\u0010\n\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u001aJ \u0010\n\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u001aR\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010(¨\u0006,"}, m150671d2 = {"Lcom/ironsource/ok;", "", "Ljava/lang/Runnable;", "runnable", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "", "delay", "a", "callback", "e", "Lcom/ironsource/yp;", "safeRunnable", "Landroid/os/Handler;", "Landroid/content/Context;", "context", "", "Lcom/unity3d/mediation/LevelPlay$AdFormat;", "adFormats", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "([Lcom/unity3d/mediation/LevelPlay$AdFormat;)[Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;", "networkAdapter", "", "providerName", "", IronSourceConstants.EVENTS_DURATION, "Lcom/ironsource/cr$a;", "responseOrigin", "Lcom/ironsource/dq;", "error", C13633jo.f100855d, "", "errorCode", "errorMessage", "adUnitId", "Lcom/ironsource/hh;", "Lcom/ironsource/hh;", "thread", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public class C13878ok {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13553hh thread = new C13553hh(null, 1, null);

    /* JADX INFO: renamed from: com.ironsource.ok$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f102430a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f102430a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ok$b */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/ok$b", "Lcom/ironsource/yp;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f102431a;

        b(Runnable runnable) {
            this.f102431a = runnable;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            this.f102431a.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m97264a(C13878ok c13878ok, AbstractRunnableC14298yp abstractRunnableC14298yp, long j3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTask");
        }
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        c13878ok.m97278a(abstractRunnableC14298yp, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97265a(C13878ok this$0, Runnable runnable) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(runnable, "$runnable");
        this$0.thread.m95178b(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97266a(C13878ok this$0, Runnable runnable, long j3) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(runnable, "$runnable");
        this$0.m97286b(runnable);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m97267a(C13878ok c13878ok, Runnable runnable, long j3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postOnUIThread");
        }
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        c13878ok.m97280a(runnable, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97268b(final C13878ok this$0, final Runnable runnable) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(runnable, "$runnable");
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.ironsource.az
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j3) {
                C13878ok.m97266a(this.f99320b, runnable, j3);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Handler m97272a() {
        return this.thread.getHandler();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSource.AD_UNIT m97273a(@NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.m151744j(adFormat, "adFormat");
        int i3 = a.f102430a[adFormat.ordinal()];
        if (i3 == 1) {
            return IronSource.AD_UNIT.BANNER;
        }
        if (i3 == 2) {
            return IronSource.AD_UNIT.INTERSTITIAL;
        }
        if (i3 == 3) {
            return IronSource.AD_UNIT.REWARDED_VIDEO;
        }
        if (i3 == 4) {
            return IronSource.AD_UNIT.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: a */
    public final void m97274a(long duration, @NotNull C13371cr.a responseOrigin) {
        Intrinsics.m151744j(responseOrigin, "responseOrigin");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isMultipleAdUnits", 1);
        jSONObject.put(IronSourceConstants.EVENTS_DURATION, duration);
        jSONObject.put(IronSourceConstants.EVENTS_EXT1, responseOrigin.m94113a());
        C13674ks.m95745a(IronSourceConstants.SDK_INIT_SUCCESS, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final void m97275a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        IntegrationHelper.validateIntegration(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public final void m97276a(@NotNull SdkError error, long duration) {
        Intrinsics.m151744j(error, "error");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", error.m94323c());
        jSONObject.put("reason", error.m94324d());
        jSONObject.put("isMultipleAdUnits", 1);
        jSONObject.put(IronSourceConstants.EVENTS_DURATION, duration);
        C13674ks.m95745a(IronSourceConstants.SDK_INIT_FAILED, jSONObject);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m97277a(@NotNull AbstractRunnableC14298yp safeRunnable) {
        Intrinsics.m151744j(safeRunnable, "safeRunnable");
        m97264a(this, safeRunnable, 0L, 2, (Object) null);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m97278a(@NotNull AbstractRunnableC14298yp safeRunnable, long delay) {
        Intrinsics.m151744j(safeRunnable, "safeRunnable");
        this.thread.m95176a(safeRunnable, delay);
    }

    /* JADX INFO: renamed from: a */
    public final void m97279a(@NotNull Runnable callback) {
        Intrinsics.m151744j(callback, "callback");
        this.thread.m95177a(callback);
    }

    /* JADX INFO: renamed from: a */
    public final void m97280a(@NotNull Runnable runnable, long delay) {
        Intrinsics.m151744j(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(runnable), delay);
    }

    /* JADX INFO: renamed from: a */
    public final void m97281a(@NotNull String adUnitId, int errorCode, @Nullable String errorMessage) throws JSONException {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", errorCode);
        jSONObject.putOpt("reason", errorMessage);
        jSONObject.put("mediationAdUnitId", adUnitId);
        jSONObject.put("isMultipleAdUnits", 1);
        C13674ks.m95745a(IronSourceConstants.TROUBLESHOOTING_AD_UNIT_CAPPING_PARSE_ERROR, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final void m97282a(@NotNull String placementName, @NotNull IronSource.AD_UNIT adFormat, int errorCode, @Nullable String errorMessage) throws JSONException {
        Intrinsics.m151744j(placementName, "placementName");
        Intrinsics.m151744j(adFormat, "adFormat");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", errorCode);
        jSONObject.putOpt("reason", errorMessage);
        jSONObject.put("placement", placementName);
        jSONObject.put(C13328bk.EVENTS_LEVEL_PLAY_AD_FORMAT_NAME, adFormat.toString());
        jSONObject.put("adf", C13674ks.m95748b(adFormat));
        jSONObject.put("isMultipleAdUnits", 1);
        C13674ks.m95745a(IronSourceConstants.TROUBLESHOOTING_PLACEMENT_CAPPING_PARSE_ERROR, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m97283a(@NotNull AdapterBaseInterface networkAdapter, @NotNull IronSource.AD_UNIT adFormat, @NotNull String providerName) {
        Intrinsics.m151744j(networkAdapter, "networkAdapter");
        Intrinsics.m151744j(adFormat, "adFormat");
        Intrinsics.m151744j(providerName, "providerName");
        return C13674ks.m95747a(networkAdapter, adFormat, providerName);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSource.AD_UNIT[] m97284a(@NotNull LevelPlay.AdFormat... adFormats) {
        Intrinsics.m151744j(adFormats, "adFormats");
        ArrayList arrayList = new ArrayList();
        for (LevelPlay.AdFormat adFormat : adFormats) {
            arrayList.add(m97273a(adFormat));
        }
        return (IronSource.AD_UNIT[]) arrayList.toArray(new IronSource.AD_UNIT[0]);
    }

    /* JADX INFO: renamed from: b */
    public final void m97285b(@NotNull AbstractRunnableC14298yp safeRunnable) {
        Intrinsics.m151744j(safeRunnable, "safeRunnable");
        this.thread.m95175a(safeRunnable);
    }

    /* JADX INFO: renamed from: b */
    public final void m97286b(@NotNull final Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        m97267a(this, new Runnable() { // from class: com.ironsource.zy
            @Override // java.lang.Runnable
            public final void run() {
                C13878ok.m97265a(this.f104950b, runnable);
            }
        }, 0L, 2, (Object) null);
    }

    /* JADX INFO: renamed from: c */
    public final void m97287c(@NotNull final Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        m97267a(this, new Runnable() { // from class: com.ironsource.bz
            @Override // java.lang.Runnable
            public final void run() {
                C13878ok.m97268b(this.f99473b, runnable);
            }
        }, 0L, 2, (Object) null);
    }

    /* JADX INFO: renamed from: d */
    public final void m97288d(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        this.thread.m95178b(runnable);
    }

    /* JADX INFO: renamed from: e */
    public final void m97289e(@NotNull Runnable callback) {
        Intrinsics.m151744j(callback, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, callback, 0L, 2, null);
    }
}
