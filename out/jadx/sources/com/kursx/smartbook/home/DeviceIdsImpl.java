package com.kursx.smartbook.home;

import android.content.Context;
import android.provider.Settings;
import com.fingerprintjs.android.fingerprint.DeviceIdResult;
import com.fingerprintjs.android.fingerprint.Fingerprinter;
import com.fingerprintjs.android.fingerprint.FingerprinterFactory;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R$\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/home/DeviceIdsImpl;", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/prefs/Preferences;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "c", "a", "Landroid/content/Context;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter;", "Lcom/fingerprintjs/android/fingerprint/Fingerprinter;", "fingerprinter", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "setAndroidId", "(Ljava/lang/String;)V", "androidId", "h", "fingerprint", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DeviceIdsImpl implements DeviceIds {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Fingerprinter fingerprinter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String androidId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String fingerprint;

    /* JADX INFO: renamed from: com.kursx.smartbook.home.DeviceIdsImpl$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.home.DeviceIdsImpl$1", m151441f = "DeviceIdsImpl.kt", m151442l = {48}, m151443m = "invokeSuspend")
    static final class C147711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f109648l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f109649m;

        C147711(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C147711 c147711 = DeviceIdsImpl.this.new C147711(continuation);
            c147711.f109649m = obj;
            return c147711;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C147711) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DeviceIdsImpl deviceIdsImpl;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f109648l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    DeviceIdsImpl deviceIdsImpl2 = DeviceIdsImpl.this;
                    Result.Companion companion = Result.INSTANCE;
                    this.f109649m = deviceIdsImpl2;
                    this.f109648l = 1;
                    Object objMo102980d = deviceIdsImpl2.mo102980d(this);
                    if (objMo102980d == objF) {
                        return objF;
                    }
                    deviceIdsImpl = deviceIdsImpl2;
                    obj = objMo102980d;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    deviceIdsImpl = (DeviceIdsImpl) this.f109649m;
                    ResultKt.m150695b(obj);
                }
                deviceIdsImpl.m102983h((String) obj);
                Result.m150685b(Unit.f175455a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m150685b(ResultKt.m150694a(th));
            }
            return Unit.f175455a;
        }
    }

    public DeviceIdsImpl(Context context, CoroutineScope scope, Preferences prefs) {
        Fingerprinter fingerprinterM65839a;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(prefs, "prefs");
        this.context = context;
        this.scope = scope;
        this.prefs = prefs;
        try {
            fingerprinterM65839a = FingerprinterFactory.m65839a(context);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (!KotlinExtensionsKt.m108754i(message != null ? Boolean.valueOf(StringsKt.m158007W(message, "android.media.MediaCodecList.<init>", false, 2, null)) : null)) {
                LoggerKt.m108356c(th, null, 2, null);
            }
            fingerprinterM65839a = null;
        }
        this.fingerprinter = fingerprinterM65839a;
        this.androidId = Settings.Secure.getString(this.context.getContentResolver(), "android_id");
        this.fingerprint = this.prefs.m104958u(SBKey.FINGERPRINT.f112596c);
        BuildersKt__Builders_commonKt.m158294d(this.scope, null, null, new C147711(null), 3, null);
    }

    @Override // com.kursx.smartbook.shared.interfaces.DeviceIds
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getAndroidId() {
        return this.androidId;
    }

    @Override // com.kursx.smartbook.shared.interfaces.DeviceIds
    /* JADX INFO: renamed from: b */
    public Object mo102978b(Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        try {
            Fingerprinter fingerprinter = this.fingerprinter;
            if (fingerprinter != null) {
                fingerprinter.m65831c(Fingerprinter.Version.V_5, new Function1<DeviceIdResult, Unit>() { // from class: com.kursx.smartbook.home.DeviceIdsImpl$deviceId$2$1
                    /* JADX INFO: renamed from: b */
                    public final void m102984b(DeviceIdResult deviceId) {
                        Intrinsics.m151744j(deviceId, "deviceId");
                        Continuation continuation2 = safeContinuation;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m150685b(deviceId.getDeviceId()));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m102984b((DeviceIdResult) obj);
                        return Unit.f175455a;
                    }
                });
            }
        } catch (Throwable unused) {
            safeContinuation.resumeWith(Result.m150685b(null));
        }
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a;
    }

    @Override // com.kursx.smartbook.shared.interfaces.DeviceIds
    /* JADX INFO: renamed from: c */
    public Object mo102979c(Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        try {
            Fingerprinter fingerprinter = this.fingerprinter;
            if (fingerprinter != null) {
                fingerprinter.m65831c(Fingerprinter.Version.V_5, new Function1<DeviceIdResult, Unit>() { // from class: com.kursx.smartbook.home.DeviceIdsImpl$mediaDrmId$2$1
                    /* JADX INFO: renamed from: b */
                    public final void m102987b(DeviceIdResult deviceId) {
                        Intrinsics.m151744j(deviceId, "deviceId");
                        Continuation continuation2 = safeContinuation;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m150685b(deviceId.getMediaDrmId()));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m102987b((DeviceIdResult) obj);
                        return Unit.f175455a;
                    }
                });
            }
        } catch (Throwable unused) {
            safeContinuation.resumeWith(Result.m150685b(null));
        }
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a;
    }

    @Override // com.kursx.smartbook.shared.interfaces.DeviceIds
    /* JADX INFO: renamed from: d */
    public Object mo102980d(Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        try {
            Fingerprinter fingerprinter = this.fingerprinter;
            if (fingerprinter != null) {
                Fingerprinter.m65828g(fingerprinter, Fingerprinter.Version.V_5, null, null, new Function1<String, Unit>() { // from class: com.kursx.smartbook.home.DeviceIdsImpl$getFingerprint$2$1
                    /* JADX INFO: renamed from: b */
                    public final void m102985b(String fingerprint) {
                        Intrinsics.m151744j(fingerprint, "fingerprint");
                        this.f109652b.prefs.m104931C(SBKey.FINGERPRINT.f112596c, fingerprint);
                        safeContinuation.resumeWith(Result.m150685b(fingerprint));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m102985b((String) obj);
                        return Unit.f175455a;
                    }
                }, 6, null);
            }
        } catch (Throwable unused) {
            safeContinuation.resumeWith(Result.m150685b(null));
        }
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a;
    }

    @Override // com.kursx.smartbook.shared.interfaces.DeviceIds
    /* JADX INFO: renamed from: e, reason: from getter */
    public String getFingerprint() {
        return this.fingerprint;
    }

    @Override // com.kursx.smartbook.shared.interfaces.DeviceIds
    /* JADX INFO: renamed from: f */
    public Object mo102982f(Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        try {
            Fingerprinter fingerprinter = this.fingerprinter;
            if (fingerprinter != null) {
                fingerprinter.m65831c(Fingerprinter.Version.V_5, new Function1<DeviceIdResult, Unit>() { // from class: com.kursx.smartbook.home.DeviceIdsImpl$gsfId$2$1
                    /* JADX INFO: renamed from: b */
                    public final void m102986b(DeviceIdResult deviceId) {
                        Intrinsics.m151744j(deviceId, "deviceId");
                        Continuation continuation2 = safeContinuation;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m150685b(deviceId.getGsfId()));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m102986b((DeviceIdResult) obj);
                        return Unit.f175455a;
                    }
                });
            }
        } catch (Throwable unused) {
            safeContinuation.resumeWith(Result.m150685b(null));
        }
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a;
    }

    /* JADX INFO: renamed from: h */
    public void m102983h(String str) {
        this.fingerprint = str;
    }
}
