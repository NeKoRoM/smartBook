package com.kursx.smartbook.home;

import android.os.Build;
import com.android.installreferrer.api.ReferrerDetails;
import com.google.gson.Gson;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.dto.ReferrerDto;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import java.io.IOException;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.Referrer$listener$1$onInstallReferrerSetupFinished$1", m151441f = "Referrer.kt", m151442l = {46, 47, 48, 49, 153}, m151443m = "invokeSuspend")
final class Referrer$listener$1$onInstallReferrerSetupFinished$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f109801l;

    /* JADX INFO: renamed from: m */
    Object f109802m;

    /* JADX INFO: renamed from: n */
    Object f109803n;

    /* JADX INFO: renamed from: o */
    int f109804o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Referrer f109805p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f109806q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Referrer$listener$1$onInstallReferrerSetupFinished$1(Referrer referrer, int i3, Continuation continuation) {
        super(2, continuation);
        this.f109805p = referrer;
        this.f109806q = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Referrer$listener$1$onInstallReferrerSetupFinished$1(this.f109805p, this.f109806q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Referrer$listener$1$onInstallReferrerSetupFinished$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f3 A[Catch: HttpException -> 0x004f, IOException -> 0x0053, TryCatch #7 {IOException -> 0x0053, HttpException -> 0x004f, blocks: (B:19:0x0043, B:47:0x00cf, B:51:0x00f3, B:52:0x0158, B:54:0x01ad, B:65:0x0254, B:67:0x0260, B:68:0x02bb, B:26:0x005e, B:43:0x00b4, B:29:0x0069, B:39:0x009a, B:30:0x006f, B:36:0x0087, B:33:0x0078), top: B:92:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0158 A[Catch: HttpException -> 0x004f, IOException -> 0x0053, TryCatch #7 {IOException -> 0x0053, HttpException -> 0x004f, blocks: (B:19:0x0043, B:47:0x00cf, B:51:0x00f3, B:52:0x0158, B:54:0x01ad, B:65:0x0254, B:67:0x0260, B:68:0x02bb, B:26:0x005e, B:43:0x00b4, B:29:0x0069, B:39:0x009a, B:30:0x006f, B:36:0x0087, B:33:0x0078), top: B:92:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01ad A[Catch: HttpException -> 0x004f, IOException -> 0x0053, TRY_LEAVE, TryCatch #7 {IOException -> 0x0053, HttpException -> 0x004f, blocks: (B:19:0x0043, B:47:0x00cf, B:51:0x00f3, B:52:0x0158, B:54:0x01ad, B:65:0x0254, B:67:0x0260, B:68:0x02bb, B:26:0x005e, B:43:0x00b4, B:29:0x0069, B:39:0x009a, B:30:0x006f, B:36:0x0087, B:33:0x0078), top: B:92:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0200  */
    /* JADX WARN: Code duplicated, block: B:72:0x0339 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0348  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00f3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v44, types: [com.kursx.smartbook.server.dto.ReferrerDto] */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.gson.Gson] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.google.gson.Gson] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo102980d;
        String str;
        Object objMo102978b;
        String str2;
        Object objMo102982f;
        String str3;
        String str4;
        String str5;
        Object objMo102979c;
        String str6;
        String str7;
        String str8;
        String str9;
        int i3;
        Object obj2;
        int i4;
        ReferrerDto referrerDto;
        ReferrerDto referrerDto2;
        Object objM106204h;
        Object obj3;
        String installReferrer;
        ?? r2 = 1;
        r2 = 1;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = this.f109804o;
        ?? r10 = 0;
        try {
            try {
                if (i5 != 0) {
                    if (i5 == 1) {
                        ResultKt.m150695b(obj);
                        objMo102980d = obj;
                    } else if (i5 == 2) {
                        str = (String) this.f109801l;
                        ResultKt.m150695b(obj);
                        objMo102978b = obj;
                        str2 = (String) objMo102978b;
                        DeviceIds deviceIds = this.f109805p.deviceIds;
                        this.f109801l = str;
                        this.f109802m = str2;
                        this.f109804o = 3;
                        objMo102982f = deviceIds.mo102982f(this);
                        if (objMo102982f == objF) {
                            return objF;
                        }
                        str3 = str;
                        str4 = str2;
                        str5 = (String) objMo102982f;
                        DeviceIds deviceIds2 = this.f109805p.deviceIds;
                        this.f109801l = str3;
                        this.f109802m = str4;
                        this.f109803n = str5;
                        this.f109804o = 4;
                        objMo102979c = deviceIds2.mo102979c(this);
                        if (objMo102979c == objF) {
                            return objF;
                        }
                        str6 = str4;
                        str7 = str3;
                        str8 = (String) objMo102979c;
                        str9 = Build.VERSION.SDK_INT + " - " + Build.MODEL;
                        i3 = this.f109806q;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                obj2 = objF;
                                long j3 = 1000;
                                referrerDto = new ReferrerDto("SERVICE_UNAVAILABLE", Boxing.m151438f(new Date().getTime() / j3), Boxing.m151438f(new Date().getTime() / j3), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                            } else if (i3 != 2) {
                                obj2 = objF;
                                long j4 = 1000;
                                referrerDto2 = new ReferrerDto("UNKNOWN_ERROR " + i3, Boxing.m151438f(new Date().getTime() / j4), Boxing.m151438f(new Date().getTime() / j4), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                            } else {
                                obj2 = objF;
                                long j5 = 1000;
                                referrerDto = new ReferrerDto("FEATURE_NOT_SUPPORTED", Boxing.m151438f(new Date().getTime() / j5), Boxing.m151438f(new Date().getTime() / j5), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                            }
                            referrerDto2 = referrerDto;
                        } else {
                            obj2 = objF;
                            ReferrerDetails installReferrer2 = this.f109805p.mReferrerClient.getInstallReferrer();
                            i4 = 1000;
                            referrerDto2 = new ReferrerDto(installReferrer2.getInstallReferrer(), Boxing.m151438f(installReferrer2.getReferrerClickTimestampSeconds()), Boxing.m151438f(installReferrer2.getInstallBeginTimestampSeconds()), installReferrer2.getInstallVersion(), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                        }
                        this.f109805p.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "referrer"));
                        Api api = this.f109805p.api;
                        this.f109801l = referrerDto2;
                        this.f109802m = null;
                        this.f109803n = null;
                        this.f109804o = 5;
                        objM106204h = api.m106204h(referrerDto2, this);
                        obj3 = obj2;
                        r2 = referrerDto2;
                        if (objM106204h == obj3) {
                            return obj3;
                        }
                    } else if (i5 == 3) {
                        str4 = (String) this.f109802m;
                        String str10 = (String) this.f109801l;
                        ResultKt.m150695b(obj);
                        str3 = str10;
                        objMo102982f = obj;
                        str5 = (String) objMo102982f;
                        DeviceIds deviceIds3 = this.f109805p.deviceIds;
                        this.f109801l = str3;
                        this.f109802m = str4;
                        this.f109803n = str5;
                        this.f109804o = 4;
                        objMo102979c = deviceIds3.mo102979c(this);
                        if (objMo102979c == objF) {
                            return objF;
                        }
                        str6 = str4;
                        str7 = str3;
                        str8 = (String) objMo102979c;
                        str9 = Build.VERSION.SDK_INT + " - " + Build.MODEL;
                        i3 = this.f109806q;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                obj2 = objF;
                                long j6 = 1000;
                                referrerDto = new ReferrerDto("SERVICE_UNAVAILABLE", Boxing.m151438f(new Date().getTime() / j6), Boxing.m151438f(new Date().getTime() / j6), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                            } else if (i3 != 2) {
                                obj2 = objF;
                                long j7 = 1000;
                                referrerDto2 = new ReferrerDto("UNKNOWN_ERROR " + i3, Boxing.m151438f(new Date().getTime() / j7), Boxing.m151438f(new Date().getTime() / j7), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                            } else {
                                obj2 = objF;
                                long j8 = 1000;
                                referrerDto = new ReferrerDto("FEATURE_NOT_SUPPORTED", Boxing.m151438f(new Date().getTime() / j8), Boxing.m151438f(new Date().getTime() / j8), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                            }
                            referrerDto2 = referrerDto;
                        } else {
                            obj2 = objF;
                            ReferrerDetails installReferrer3 = this.f109805p.mReferrerClient.getInstallReferrer();
                            i4 = 1000;
                            referrerDto2 = new ReferrerDto(installReferrer3.getInstallReferrer(), Boxing.m151438f(installReferrer3.getReferrerClickTimestampSeconds()), Boxing.m151438f(installReferrer3.getInstallBeginTimestampSeconds()), installReferrer3.getInstallVersion(), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                        }
                        this.f109805p.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "referrer"));
                        Api api2 = this.f109805p.api;
                        this.f109801l = referrerDto2;
                        this.f109802m = null;
                        this.f109803n = null;
                        this.f109804o = 5;
                        objM106204h = api2.m106204h(referrerDto2, this);
                        obj3 = obj2;
                        r2 = referrerDto2;
                        if (objM106204h == obj3) {
                            return obj3;
                        }
                    } else if (i5 == 4) {
                        String str11 = (String) this.f109803n;
                        String str12 = (String) this.f109802m;
                        String str13 = (String) this.f109801l;
                        ResultKt.m150695b(obj);
                        str6 = str12;
                        str7 = str13;
                        objMo102979c = obj;
                        str5 = str11;
                        str8 = (String) objMo102979c;
                        str9 = Build.VERSION.SDK_INT + " - " + Build.MODEL;
                        i3 = this.f109806q;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                obj2 = objF;
                                long j9 = 1000;
                                referrerDto = new ReferrerDto("SERVICE_UNAVAILABLE", Boxing.m151438f(new Date().getTime() / j9), Boxing.m151438f(new Date().getTime() / j9), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                            } else if (i3 != 2) {
                                obj2 = objF;
                                long j10 = 1000;
                                referrerDto2 = new ReferrerDto("UNKNOWN_ERROR " + i3, Boxing.m151438f(new Date().getTime() / j10), Boxing.m151438f(new Date().getTime() / j10), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                            } else {
                                obj2 = objF;
                                long j11 = 1000;
                                referrerDto = new ReferrerDto("FEATURE_NOT_SUPPORTED", Boxing.m151438f(new Date().getTime() / j11), Boxing.m151438f(new Date().getTime() / j11), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                            }
                            referrerDto2 = referrerDto;
                        } else {
                            obj2 = objF;
                            try {
                                ReferrerDetails installReferrer4 = this.f109805p.mReferrerClient.getInstallReferrer();
                                i4 = 1000;
                                try {
                                    referrerDto2 = new ReferrerDto(installReferrer4.getInstallReferrer(), Boxing.m151438f(installReferrer4.getReferrerClickTimestampSeconds()), Boxing.m151438f(installReferrer4.getInstallBeginTimestampSeconds()), installReferrer4.getInstallVersion(), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                                } catch (Throwable th) {
                                    th = th;
                                    if (this.f109805p.mReferrerClient.isReady()) {
                                        LoggerKt.m108356c(new Exception("Referrer", th), null, 2, null);
                                        long j12 = i4;
                                        referrerDto = new ReferrerDto("IS_READY", Boxing.m151438f(new Date().getTime() / j12), Boxing.m151438f(new Date().getTime() / j12), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                                    } else {
                                        long j13 = i4;
                                        referrerDto = new ReferrerDto("IS_NOT_READY", Boxing.m151438f(new Date().getTime() / j13), Boxing.m151438f(new Date().getTime() / j13), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                                    }
                                    referrerDto2 = referrerDto;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i4 = 1000;
                            }
                        }
                        this.f109805p.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "referrer"));
                        Api api3 = this.f109805p.api;
                        this.f109801l = referrerDto2;
                        this.f109802m = null;
                        this.f109803n = null;
                        this.f109804o = 5;
                        objM106204h = api3.m106204h(referrerDto2, this);
                        obj3 = obj2;
                        r2 = referrerDto2;
                        if (objM106204h == obj3) {
                            return obj3;
                        }
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ReferrerDto referrerDto3 = (ReferrerDto) this.f109801l;
                        ResultKt.m150695b(obj);
                        r2 = referrerDto3;
                    }
                    Preferences preferences = this.f109805p.prefs;
                    SBKey.REFERRER referrer = SBKey.REFERRER.f112657c;
                    installReferrer = r2.getInstallReferrer();
                    if (installReferrer == null) {
                        installReferrer = "";
                    }
                    preferences.m104931C(referrer, installReferrer);
                    try {
                        this.f109805p.mReferrerClient.endConnection();
                    } catch (IllegalArgumentException e3) {
                        e3.printStackTrace();
                    }
                    return Unit.f175455a;
                }
                ResultKt.m150695b(obj);
                DeviceIds deviceIds4 = this.f109805p.deviceIds;
                this.f109804o = 1;
                objMo102980d = deviceIds4.mo102980d(this);
                if (objMo102980d == objF) {
                    return objF;
                }
                str = (String) objMo102980d;
                DeviceIds deviceIds5 = this.f109805p.deviceIds;
                this.f109801l = str;
                this.f109804o = 2;
                objMo102978b = deviceIds5.mo102978b(this);
                if (objMo102978b == objF) {
                    return objF;
                }
                str2 = (String) objMo102978b;
                DeviceIds deviceIds6 = this.f109805p.deviceIds;
                this.f109801l = str;
                this.f109802m = str2;
                this.f109804o = 3;
                objMo102982f = deviceIds6.mo102982f(this);
                if (objMo102982f == objF) {
                    return objF;
                }
                str3 = str;
                str4 = str2;
                str5 = (String) objMo102982f;
                DeviceIds deviceIds7 = this.f109805p.deviceIds;
                this.f109801l = str3;
                this.f109802m = str4;
                this.f109803n = str5;
                this.f109804o = 4;
                objMo102979c = deviceIds7.mo102979c(this);
                if (objMo102979c == objF) {
                    return objF;
                }
                str6 = str4;
                str7 = str3;
                str8 = (String) objMo102979c;
                str9 = Build.VERSION.SDK_INT + " - " + Build.MODEL;
                i3 = this.f109806q;
                if (i3 != 0) {
                    if (i3 != 1) {
                        obj2 = objF;
                        long j14 = 1000;
                        referrerDto = new ReferrerDto("SERVICE_UNAVAILABLE", Boxing.m151438f(new Date().getTime() / j14), Boxing.m151438f(new Date().getTime() / j14), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                    } else if (i3 != 2) {
                        obj2 = objF;
                        long j15 = 1000;
                        referrerDto2 = new ReferrerDto("UNKNOWN_ERROR " + i3, Boxing.m151438f(new Date().getTime() / j15), Boxing.m151438f(new Date().getTime() / j15), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                    } else {
                        obj2 = objF;
                        long j16 = 1000;
                        referrerDto = new ReferrerDto("FEATURE_NOT_SUPPORTED", Boxing.m151438f(new Date().getTime() / j16), Boxing.m151438f(new Date().getTime() / j16), ContextExtensionsKt.m101036h(this.f109805p.context), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                    }
                    referrerDto2 = referrerDto;
                } else {
                    obj2 = objF;
                    ReferrerDetails installReferrer5 = this.f109805p.mReferrerClient.getInstallReferrer();
                    i4 = 1000;
                    referrerDto2 = new ReferrerDto(installReferrer5.getInstallReferrer(), Boxing.m151438f(installReferrer5.getReferrerClickTimestampSeconds()), Boxing.m151438f(installReferrer5.getInstallBeginTimestampSeconds()), installReferrer5.getInstallVersion(), str7, str6, str5, str8, this.f109805p.getAndroidId(), str9, ((InstalledFrom.Store) this.f109805p.installedFrom.invoke()).getValue());
                }
                this.f109805p.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "referrer"));
                Api api4 = this.f109805p.api;
                this.f109801l = referrerDto2;
                this.f109802m = null;
                this.f109803n = null;
                this.f109804o = 5;
                objM106204h = api4.m106204h(referrerDto2, this);
                obj3 = obj2;
                r2 = referrerDto2;
                if (objM106204h == obj3) {
                    return obj3;
                }
                Preferences preferences2 = this.f109805p.prefs;
                SBKey.REFERRER referrer2 = SBKey.REFERRER.f112657c;
                installReferrer = r2.getInstallReferrer();
                if (installReferrer == null) {
                    installReferrer = "";
                }
                preferences2.m104931C(referrer2, installReferrer);
                this.f109805p.mReferrerClient.endConnection();
                return Unit.f175455a;
            } catch (IOException e4) {
                e = e4;
                Preferences preferences3 = this.f109805p.prefs;
                SBKey.NOT_SENT_REFERRER not_sent_referrer = SBKey.NOT_SENT_REFERRER.f112636c;
                String strM87090v = new Gson().m87090v(r10);
                Intrinsics.m151743i(strM87090v, "toJson(...)");
                preferences3.m104931C(not_sent_referrer, strM87090v);
                e.printStackTrace();
            } catch (HttpException e5) {
                e = e5;
                r2 = 0;
                Preferences preferences4 = this.f109805p.prefs;
                SBKey.NOT_SENT_REFERRER not_sent_referrer2 = SBKey.NOT_SENT_REFERRER.f112636c;
                String strM87090v2 = new Gson().m87090v(r2);
                Intrinsics.m151743i(strM87090v2, "toJson(...)");
                preferences4.m104931C(not_sent_referrer2, strM87090v2);
                LoggerKt.m108356c(new SmartBookHttpException(e, "referrer"), null, 2, null);
            }
        } catch (IOException e6) {
            e = e6;
            r10 = r2;
            Preferences preferences5 = this.f109805p.prefs;
            SBKey.NOT_SENT_REFERRER not_sent_referrer3 = SBKey.NOT_SENT_REFERRER.f112636c;
            String strM87090v3 = new Gson().m87090v(r10);
            Intrinsics.m151743i(strM87090v3, "toJson(...)");
            preferences5.m104931C(not_sent_referrer3, strM87090v3);
            e.printStackTrace();
        } catch (HttpException e7) {
            e = e7;
            Preferences preferences6 = this.f109805p.prefs;
            SBKey.NOT_SENT_REFERRER not_sent_referrer4 = SBKey.NOT_SENT_REFERRER.f112636c;
            String strM87090v4 = new Gson().m87090v(r2);
            Intrinsics.m151743i(strM87090v4, "toJson(...)");
            preferences6.m104931C(not_sent_referrer4, strM87090v4);
            LoggerKt.m108356c(new SmartBookHttpException(e, "referrer"), null, 2, null);
        }
    }
}
