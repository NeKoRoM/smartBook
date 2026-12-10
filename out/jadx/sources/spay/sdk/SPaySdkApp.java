package spay.sdk;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.dynatrace.android.agent.DTXAction;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.conf.DataCollectionLevel;
import com.dynatrace.android.agent.conf.DynatraceConfigurationBuilder;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.google.gson.Gson;
import com.jakewharton.threetenabp.AndroidThreeTen;
import com.json.C13467f5;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import dagger.internal.Preconditions;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0006a4;
import p000a.C0010a8;
import p000a.C0025c1;
import p000a.C0055f;
import p000a.C0092i6;
import p000a.C0100j4;
import p000a.C0115l;
import p000a.C0125m;
import p000a.C0127m1;
import p000a.C0141n5;
import p000a.C0143n7;
import p000a.C0194s8;
import p000a.C0216v0;
import p000a.C0224v8;
import p000a.C0233w7;
import p000a.C0260z4;
import p000a.EnumC0042d7;
import p000a.EnumC0095j;
import p000a.InterfaceC0146o0;
import p000a.InterfaceC0192s6;
import p000a.InterfaceC0231w5;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.api.SPayStage;
import timber.log.Timber;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 82\u00020\u0001:\u00018B\t\b\u0002¢\u0006\u0004\b6\u00107J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001b\u001a\u00020\u001a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00069"}, m150671d2 = {"Lspay/sdk/SPaySdkApp;", "", "Landroid/app/Application;", "application", "", "enableBnpl", "Lspay/sdk/api/SPayStage;", C14170v8.h.f104194q, "", MobileAdsBridgeBase.initializeMethodName, "Lspay/sdk/a;", "a", "Lspay/sdk/a;", "getConfig$SPaySDK_release", "()Lspay/sdk/a;", "setConfig$SPaySDK_release", "(Lspay/sdk/a;)V", "config", "La/s6;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "La/s6;", "getSdkComponent$SPaySDK_release", "()La/s6;", "setSdkComponent$SPaySDK_release", "(La/s6;)V", "sdkComponent", "La/w5;", "sslInteractor", "La/w5;", "getSslInteractor$SPaySDK_release", "()La/w5;", "setSslInteractor$SPaySDK_release", "(La/w5;)V", "La/o0;", "networkApi", "La/o0;", "getNetworkApi$SPaySDK_release", "()La/o0;", "setNetworkApi$SPaySDK_release", "(La/o0;)V", "La/m;", "dynatraceUtil", "La/m;", "getDynatraceUtil$SPaySDK_release", "()La/m;", "setDynatraceUtil$SPaySDK_release", "(La/m;)V", "La/m1;", "bnplHandler", "La/m1;", "getBnplHandler$SPaySDK_release", "()La/m1;", "setBnplHandler$SPaySDK_release", "(La/m1;)V", "<init>", "()V", "Companion", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class SPaySdkApp {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    @Nullable
    public static SPaySdkApp f194701d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public C27904a config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0192s6 sdkComponent;

    @Inject
    public C0127m1 bnplHandler;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final CoroutineScope f194704c;

    @Inject
    public C0125m dynatraceUtil;

    @Inject
    public InterfaceC0146o0 networkApi;

    @Inject
    public InterfaceC0231w5 sslInteractor;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m150671d2 = {"Lspay/sdk/SPaySdkApp$Companion;", "", "()V", "APP_CONFIG", "", "CONFIGS", "NO_CONFIG_TAG", "SDK_LOG_TAG", C13467f5.f100128o, "Lspay/sdk/SPaySdkApp;", "getInstance", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final synchronized SPaySdkApp getInstance() {
            SPaySdkApp sPaySdkApp;
            try {
                if (SPaySdkApp.f194701d == null) {
                    SPaySdkApp.f194701d = new SPaySdkApp(null);
                }
                sPaySdkApp = SPaySdkApp.f194701d;
                Intrinsics.m151741g(sPaySdkApp);
            } catch (Throwable th) {
                throw th;
            }
            return sPaySdkApp;
        }
    }

    /* JADX INFO: renamed from: spay.sdk.SPaySdkApp$a */
    public /* synthetic */ class C27903a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f194705a;

        static {
            int[] iArr = new int[SPayStage.values().length];
            try {
                iArr[SPayStage.SandboxRealBankApp.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SPayStage.SandBoxWithoutBankApp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f194705a = iArr;
        }
    }

    public SPaySdkApp() {
        this.f194704c = CoroutineScopeKt.m158407a(Dispatchers.m158454b());
    }

    public /* synthetic */ SPaySdkApp(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final C27904a access$getConfigFromSharedPreferences(SPaySdkApp sPaySdkApp, Context context) {
        sPaySdkApp.getClass();
        try {
            return (C27904a) new Gson().m87082m(context.getSharedPreferences("CONFIGS", 0).getString("APP_CONFIG", "-1"), C27904a.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void access$initDynatrace(SPaySdkApp sPaySdkApp, Context context) {
        C27904a.d dVarM167464d;
        C27904a.d dVarM167464d2;
        sPaySdkApp.getClass();
        Companion companion = INSTANCE;
        C27904a c27904a = companion.getInstance().config;
        String strM167474c = null;
        String strM167473b = (c27904a == null || (dVarM167464d2 = c27904a.m167464d()) == null) ? null : dVarM167464d2.m167473b();
        C27904a c27904a2 = companion.getInstance().config;
        if (c27904a2 != null && (dVarM167464d = c27904a2.m167464d()) != null) {
            strM167474c = dVarM167464d.m167474c();
        }
        Dynatrace.m61047l(context, new DynatraceConfigurationBuilder(strM167473b, strM167474c).m61091b(false).m61094e(false).m61093d(true).m61096g(sPaySdkApp.getSslInteractor$SPaySDK_release().mo65b()).m61090a());
        Dynatrace.m61037b(UserPrivacyOptions.m61272e().m61281e(true).m61282f(true).m61283g(DataCollectionLevel.USER_BEHAVIOR).m61280d());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    public static final void access$processConfig(SPaySdkApp sPaySdkApp, C27904a config, Context context) {
        boolean zM151739e;
        Object obj;
        C0127m1 bnplHandler$SPaySDK_release = sPaySdkApp.getBnplHandler$SPaySDK_release();
        bnplHandler$SPaySDK_release.getClass();
        Intrinsics.m151744j(config, "config");
        ArrayList<C27904a.a> arrayListM167461a = config.m167461a();
        if (arrayListM167461a != null) {
            Iterator<T> it = arrayListM167461a.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C27904a.a aVar = (C27904a.a) next;
                if (Intrinsics.m151739e(aVar != null ? aVar.m167466a() : null, "bnpl")) {
                    obj = next;
                    break;
                }
            }
            C27904a.a aVar2 = (C27904a.a) obj;
            if (aVar2 != null) {
                zM151739e = Intrinsics.m151739e(aVar2.m167467b(), Boolean.TRUE);
            } else {
                zM151739e = false;
            }
        } else {
            zM151739e = false;
        }
        bnplHandler$SPaySDK_release.f674b = zM151739e;
        if (Intrinsics.m151739e(config.m167465e(), "1.2.2")) {
            return;
        }
        String string = context.getResources().getString(R.string.f191544x, config.m167465e());
        Intrinsics.m151743i(string, "context.resources.getStr…fig.version\n            )");
        Log.e("SPaySdk", string);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object access$requestConfig(SPaySdkApp sPaySdkApp, Context context, Continuation continuation) {
        C0100j4 c0100j4;
        Response response;
        sPaySdkApp.getClass();
        if (continuation instanceof C0100j4) {
            c0100j4 = (C0100j4) continuation;
            int i3 = c0100j4.f565n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0100j4.f565n = i3 - Integer.MIN_VALUE;
            } else {
                c0100j4 = new C0100j4(sPaySdkApp, continuation);
            }
        } else {
            c0100j4 = new C0100j4(sPaySdkApp, continuation);
        }
        Object objM117a = c0100j4.f563l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0100j4.f565n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM117a);
                InterfaceC0146o0 networkApi$SPaySDK_release = sPaySdkApp.getNetworkApi$SPaySDK_release();
                c0100j4.f565n = 1;
                objM117a = networkApi$SPaySDK_release.m117a(c0100j4);
                if (objM117a == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM117a);
            }
            response = (Response) objM117a;
        } catch (IllegalStateException | UnknownHostException | Exception unused) {
            response = null;
        }
        if (response == null || !response.m165521e() || response.m165518a() == null) {
            return null;
        }
        return (C27904a) response.m165518a();
    }

    public static final void access$saveConfigToSharedPreferences(SPaySdkApp sPaySdkApp, Context context, C27904a c27904a) {
        sPaySdkApp.getClass();
        String strM87090v = new Gson().m87090v(c27904a);
        if (c27904a != null) {
            context.getSharedPreferences("CONFIGS", 0).edit().putString("APP_CONFIG", strM87090v).apply();
        }
    }

    public static /* synthetic */ void initialize$default(SPaySdkApp sPaySdkApp, Application application, boolean z2, SPayStage sPayStage, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        sPaySdkApp.initialize(application, z2, sPayStage);
    }

    @NotNull
    public final C0127m1 getBnplHandler$SPaySDK_release() {
        C0127m1 c0127m1 = this.bnplHandler;
        if (c0127m1 != null) {
            return c0127m1;
        }
        Intrinsics.m151734B("bnplHandler");
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getConfig$SPaySDK_release, reason: from getter */
    public final C27904a getConfig() {
        return this.config;
    }

    @NotNull
    public final C0125m getDynatraceUtil$SPaySDK_release() {
        C0125m c0125m = this.dynatraceUtil;
        if (c0125m != null) {
            return c0125m;
        }
        Intrinsics.m151734B("dynatraceUtil");
        return null;
    }

    @NotNull
    public final InterfaceC0146o0 getNetworkApi$SPaySDK_release() {
        InterfaceC0146o0 interfaceC0146o0 = this.networkApi;
        if (interfaceC0146o0 != null) {
            return interfaceC0146o0;
        }
        Intrinsics.m151734B("networkApi");
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getSdkComponent$SPaySDK_release, reason: from getter */
    public final InterfaceC0192s6 getSdkComponent() {
        return this.sdkComponent;
    }

    @NotNull
    public final InterfaceC0231w5 getSslInteractor$SPaySDK_release() {
        InterfaceC0231w5 interfaceC0231w5 = this.sslInteractor;
        if (interfaceC0231w5 != null) {
            return interfaceC0231w5;
        }
        Intrinsics.m151734B("sslInteractor");
        return null;
    }

    public final void initialize(@NotNull Application application, boolean enableBnpl, @NotNull SPayStage stage) {
        String str;
        Intrinsics.m151744j(application, "application");
        Intrinsics.m151744j(stage, "stage");
        synchronized (this) {
            if (this.sdkComponent == null) {
                Context context = (Context) Preconditions.m143817b(application);
                List list = (List) Preconditions.m143817b(CollectionsKt.m151045q(Integer.valueOf(R.raw.f191447b), Integer.valueOf(R.raw.f191450e), Integer.valueOf(R.raw.f191446a), Integer.valueOf(R.raw.f191448c), Integer.valueOf(R.raw.f191454i), Integer.valueOf(R.raw.f191456k), Integer.valueOf(R.raw.f191452g), Integer.valueOf(R.raw.f191451f), Integer.valueOf(R.raw.f191453h), Integer.valueOf(R.raw.f191457l), Integer.valueOf(R.raw.f191458m)));
                Preconditions.m143816a(context, Context.class);
                Preconditions.m143816a(list, List.class);
                this.sdkComponent = new C0025c1(new C0143n7(), new C0141n5(), new C0115l(), new C0260z4(), new C0224v8(), new C0216v0(), new C0010a8(), context, list);
            }
        }
        InterfaceC0192s6 interfaceC0192s6 = this.sdkComponent;
        if (interfaceC0192s6 != null) {
            C0025c1 c0025c1 = (C0025c1) interfaceC0192s6;
            this.sslInteractor = (InterfaceC0231w5) c0025c1.f130g.get();
            C0260z4 c0260z4 = c0025c1.f124a;
            InterfaceC0231w5 interfaceC0231w5 = (InterfaceC0231w5) c0025c1.f130g.get();
            C0260z4 c0260z5 = c0025c1.f124a;
            C0216v0 c0216v0 = c0025c1.f125b;
            c0025c1.f126c.getClass();
            C0125m dynatraceUtil = (C0125m) Preconditions.m143820e(new C0125m());
            c0216v0.getClass();
            Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
            Interceptor interceptor = (Interceptor) Preconditions.m143820e(c0260z5.m164a((C0055f) Preconditions.m143820e(new C0055f(dynatraceUtil))));
            c0025c1.f124a.getClass();
            HttpLoggingInterceptor httpLoggingInterceptor = (HttpLoggingInterceptor) Preconditions.m143820e(new HttpLoggingInterceptor(new C0194s8()).setLevel(HttpLoggingInterceptor.Level.BODY));
            c0260z4.getClass();
            OkHttpClient okHttpClient = (OkHttpClient) Preconditions.m143820e(C0260z4.m160c((OkHttpClient.Builder) Preconditions.m143820e(C0260z4.m159b(interfaceC0231w5, interceptor, httpLoggingInterceptor))));
            Intrinsics.m151744j(okHttpClient, "okHttpClient");
            Retrofit.Builder builder = new Retrofit.Builder();
            int i3 = C0092i6.f507a;
            if (i3 == 0) {
                throw null;
            }
            switch (i3 - 1) {
                case 0:
                    str = "https://gate1.spaymentsplus.ru/sdk-gateway/v1/";
                    break;
                case 1:
                    str = "https://psi.gate1.spaymentsplus.ru/sdk-gateway/v1/";
                    break;
                case 2:
                    str = "https://ift.gate1.spaymentsplus.ru/sdk-gateway/v1/";
                    break;
                case 3:
                case 4:
                    str = "https://api.mocki.io/v2/071c7c55/";
                    break;
                case 5:
                case 6:
                    str = "https://ift.gate2.spaymentsplus.ru/sdk-gateway/v1/";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Retrofit retrofitM165538e = builder.m165536c(str).m165540g(okHttpClient).m165535b(GsonConverterFactory.m165570a()).m165538e();
            Intrinsics.m151743i(retrofitM165538e, "Builder()\n            .b…e())\n            .build()");
            Retrofit retrofit = (Retrofit) Preconditions.m143820e(retrofitM165538e);
            Intrinsics.m151744j(retrofit, "retrofit");
            Object objM165526b = retrofit.m165526b(InterfaceC0146o0.class);
            Intrinsics.m151743i(objM165526b, "retrofit.create(SPayApi::class.java)");
            this.networkApi = (InterfaceC0146o0) Preconditions.m143820e((InterfaceC0146o0) objM165526b);
            c0025c1.f126c.getClass();
            this.dynatraceUtil = (C0125m) Preconditions.m143820e(new C0125m());
            this.bnplHandler = (C0127m1) c0025c1.f131h.get();
        }
        int i4 = C27903a.f194705a[stage.ordinal()];
        if (i4 == 1) {
            C0092i6.f507a = 7;
        } else if (i4 != 2) {
            C0092i6.f507a = 1;
        } else {
            C0092i6.f507a = 6;
        }
        AndroidThreeTen.m99273a(application);
        if (stage == SPayStage.SandBoxWithoutBankApp || stage == SPayStage.SandboxRealBankApp) {
            Timber.INSTANCE.m168041l(new C0233w7());
        }
        CoroutineScope coroutineScope = this.f194704c;
        if (coroutineScope != null) {
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C0006a4(this, application, null), 3, null);
        }
        C0125m dynatraceUtil$SPaySDK_release = getDynatraceUtil$SPaySDK_release();
        EnumC0095j actionName = EnumC0095j.f538n;
        Map value = MapsKt.m151210o(TuplesKt.m150704a(EnumC0042d7.VERSION_NAME, "1.2.2"), TuplesKt.m150704a(EnumC0042d7.VERSION_CODE, 28));
        dynatraceUtil$SPaySDK_release.getClass();
        Intrinsics.m151744j(actionName, "actionName");
        Intrinsics.m151744j(value, "value");
        DTXAction dTXActionM61038c = Dynatrace.m61038c(C14170v8.i.f104272q);
        for (Map.Entry entry : value.entrySet()) {
            dTXActionM61038c.mo60994c(entry.getKey().toString(), entry.getValue().toString());
        }
        dTXActionM61038c.mo60995d();
        EnumC0095j actionName2 = EnumC0095j.f523G;
        Map value2 = MapsKt.m151210o(TuplesKt.m150704a(EnumC0042d7.IS_BNPL_ENABLED, Boolean.valueOf(enableBnpl)), TuplesKt.m150704a(EnumC0042d7.STAGE, stage));
        Intrinsics.m151744j(actionName2, "actionName");
        Intrinsics.m151744j(value2, "value");
        DTXAction dTXActionM61038c2 = Dynatrace.m61038c("Setup");
        for (Map.Entry entry2 : value2.entrySet()) {
            dTXActionM61038c2.mo60994c(entry2.getKey().toString(), entry2.getValue().toString());
        }
        dTXActionM61038c2.mo60995d();
        getBnplHandler$SPaySDK_release().f673a = enableBnpl;
    }

    public final void setBnplHandler$SPaySDK_release(@NotNull C0127m1 c0127m1) {
        Intrinsics.m151744j(c0127m1, "<set-?>");
        this.bnplHandler = c0127m1;
    }

    public final void setConfig$SPaySDK_release(@Nullable C27904a c27904a) {
        this.config = c27904a;
    }

    public final void setDynatraceUtil$SPaySDK_release(@NotNull C0125m c0125m) {
        Intrinsics.m151744j(c0125m, "<set-?>");
        this.dynatraceUtil = c0125m;
    }

    public final void setNetworkApi$SPaySDK_release(@NotNull InterfaceC0146o0 interfaceC0146o0) {
        Intrinsics.m151744j(interfaceC0146o0, "<set-?>");
        this.networkApi = interfaceC0146o0;
    }

    public final void setSdkComponent$SPaySDK_release(@Nullable InterfaceC0192s6 interfaceC0192s6) {
        this.sdkComponent = interfaceC0192s6;
    }

    public final void setSslInteractor$SPaySDK_release(@NotNull InterfaceC0231w5 interfaceC0231w5) {
        Intrinsics.m151744j(interfaceC0231w5, "<set-?>");
        this.sslInteractor = interfaceC0231w5;
    }
}
