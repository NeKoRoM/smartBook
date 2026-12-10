package com.json;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.sdk.utils.Logger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.l3 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0002\u0007\u0016B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J-\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0083@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0010J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/l3;", "", "Landroid/content/Context;", "context", "Lcom/ironsource/n3$a;", PglCryptUtils.KEY_MESSAGE, "Lcom/ironsource/l3$a;", "a", "Landroid/adservices/measurement/MeasurementManager;", "measurementManager", "Lcom/ironsource/n3$a$a;", "Landroid/net/Uri;", "uri", "Landroid/view/MotionEvent;", "inputEvent", "", "(Landroid/adservices/measurement/MeasurementManager;Landroid/net/Uri;Landroid/view/MotionEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ironsource/n3;", "", "reason", "<init>", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13686l3 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final String f101044b;

    /* JADX INFO: renamed from: com.ironsource.l3$a, reason: from toString */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0013\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J\t\u0010\r\u001a\u00020\tHÆ\u0003J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J1\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0013\u001a\u00020\tHÖ\u0001R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, m150671d2 = {"Lcom/ironsource/l3$a;", "", "Lorg/json/JSONObject;", "i", "other", "", "equals", "", "hashCode", "", "a", "Lcom/ironsource/qf$e;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "name", C14170v8.h.f104186m, "demandSourceName", "params", "toString", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Lcom/ironsource/qf$e;", "h", "()Lcom/ironsource/qf$e;", "e", "Lorg/json/JSONObject;", "g", "()Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Lcom/ironsource/qf$e;Ljava/lang/String;Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class CallbackResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final C13947qf.e productType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final String demandSourceName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        private final JSONObject params;

        public CallbackResult(@NotNull String name, @NotNull C13947qf.e productType, @NotNull String demandSourceName, @NotNull JSONObject params) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(productType, "productType");
            Intrinsics.m151744j(demandSourceName, "demandSourceName");
            Intrinsics.m151744j(params, "params");
            this.name = name;
            this.productType = productType;
            this.demandSourceName = demandSourceName;
            this.params = params;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ CallbackResult m95816a(CallbackResult callbackResult, String str, C13947qf.e eVar, String str2, JSONObject jSONObject, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = callbackResult.name;
            }
            if ((i3 & 2) != 0) {
                eVar = callbackResult.productType;
            }
            if ((i3 & 4) != 0) {
                str2 = callbackResult.demandSourceName;
            }
            if ((i3 & 8) != 0) {
                jSONObject = callbackResult.params;
            }
            return callbackResult.m95817a(str, eVar, str2, jSONObject);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final CallbackResult m95817a(@NotNull String name, @NotNull C13947qf.e productType, @NotNull String demandSourceName, @NotNull JSONObject params) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(productType, "productType");
            Intrinsics.m151744j(demandSourceName, "demandSourceName");
            Intrinsics.m151744j(params, "params");
            return new CallbackResult(name, productType, demandSourceName, params);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final C13947qf.e getProductType() {
            return this.productType;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDemandSourceName() {
            return this.demandSourceName;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final JSONObject getParams() {
            return this.params;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final String m95822e() {
            return this.demandSourceName;
        }

        public boolean equals(@Nullable Object other) {
            if (!(other instanceof CallbackResult)) {
                return false;
            }
            if (this == other) {
                return true;
            }
            CallbackResult callbackResult = (CallbackResult) other;
            return Intrinsics.m151739e(this.name, callbackResult.name) && this.productType == callbackResult.productType && Intrinsics.m151739e(this.demandSourceName, callbackResult.demandSourceName) && Intrinsics.m151739e(this.params.toString(), callbackResult.params.toString());
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final String m95823f() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final JSONObject m95824g() {
            return this.params;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final C13947qf.e m95825h() {
            return this.productType;
        }

        public int hashCode() {
            return super.hashCode();
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final JSONObject m95826i() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject(this.params.toString()).put(C14170v8.h.f104186m, this.productType).put("demandSourceName", this.demandSourceName);
            Intrinsics.m151743i(jSONObjectPut, "JSONObject(params.toStri…eName\", demandSourceName)");
            return jSONObjectPut;
        }

        @NotNull
        public String toString() {
            return "CallbackResult(name=" + this.name + ", productType=" + this.productType + ", demandSourceName=" + this.demandSourceName + ", params=" + this.params + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l3$c */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, m150671d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, m150672k = 3, m150673mv = {1, 8, 0})
    @DebugMetadata(m151440c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionClick$1", m151441f = "AndroidSandboxJSHandler.kt", m151442l = {80}, m151443m = "invokeSuspend")
    static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        int f101049a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ MeasurementManager f101051c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Uri f101052d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ MotionEvent f101053e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f101051c = measurementManager;
            this.f101052d = uri;
            this.f101053e = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C13686l3.this.new c(this.f101051c, this.f101052d, this.f101053e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f101049a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C13686l3 c13686l3 = C13686l3.this;
                MeasurementManager measurementManager = this.f101051c;
                Uri uri = this.f101052d;
                Intrinsics.m151743i(uri, "uri");
                MotionEvent motionEvent = this.f101053e;
                this.f101049a = 1;
                if (c13686l3.m95813a(measurementManager, uri, motionEvent, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l3$d */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, m150671d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, m150672k = 3, m150673mv = {1, 8, 0})
    @DebugMetadata(m151440c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionImpression$1", m151441f = "AndroidSandboxJSHandler.kt", m151442l = {C13864o6.f102389f}, m151443m = "invokeSuspend")
    static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        int f101054a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ MeasurementManager f101056c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Uri f101057d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(MeasurementManager measurementManager, Uri uri, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f101056c = measurementManager;
            this.f101057d = uri;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C13686l3.this.new d(this.f101056c, this.f101057d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f101054a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C13686l3 c13686l3 = C13686l3.this;
                MeasurementManager measurementManager = this.f101056c;
                Uri uri = this.f101057d;
                Intrinsics.m151743i(uri, "uri");
                this.f101054a = 1;
                if (c13686l3.m95813a(measurementManager, uri, null, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    static {
        String name = Companion.class.getName();
        Intrinsics.m151743i(name, "this::class.java.name");
        f101044b = name;
    }

    /* JADX INFO: renamed from: a */
    private final CallbackResult m95808a(Context context, InterfaceC13824n3.a message) {
        MeasurementManager measurementManagerM94768a = C13500g1.m94768a(context);
        if (measurementManagerM94768a == null) {
            Logger.m98226i(f101044b, "could not obtain measurement manager");
            return m95812a(message, "could not obtain measurement manager");
        }
        try {
            if (message instanceof InterfaceC13824n3.a.Impression) {
                return m95811a(message, measurementManagerM94768a);
            }
            if (message instanceof InterfaceC13824n3.a.Click) {
                return m95809a((InterfaceC13824n3.a.Click) message, measurementManagerM94768a);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return m95812a(message, "failed to handle attribution, message: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private final CallbackResult m95809a(InterfaceC13824n3.a.Click message, MeasurementManager measurementManager) {
        Uri uri = Uri.parse(message.getUrl());
        long jUptimeMillis = SystemClock.uptimeMillis();
        BuildersKt__BuildersKt.m158290b(null, new c(measurementManager, uri, MotionEvent.obtain(jUptimeMillis, jUptimeMillis, message.m97047m(), message.m97048n().m97054c(), message.m97048n().m97055d(), message.m97049o()), null), 1, null);
        return m95810a(message);
    }

    /* JADX INFO: renamed from: a */
    private final CallbackResult m95810a(InterfaceC13824n3.a message) throws JSONException {
        JSONObject params = new JSONObject().put("params", new JSONObject().put("type", message instanceof InterfaceC13824n3.a.Click ? "click" : "impression"));
        String successCallback = message.getSuccessCallback();
        C13947qf.e productType = message.getProductType();
        String demandSourceName = message.getDemandSourceName();
        Intrinsics.m151743i(params, "params");
        return new CallbackResult(successCallback, productType, demandSourceName, params);
    }

    /* JADX INFO: renamed from: a */
    private final CallbackResult m95811a(InterfaceC13824n3.a message, MeasurementManager measurementManager) {
        BuildersKt__BuildersKt.m158290b(null, new d(measurementManager, Uri.parse(message.getUrl()), null), 1, null);
        return m95810a(message);
    }

    /* JADX INFO: renamed from: a */
    private final CallbackResult m95812a(InterfaceC13824n3 message, String reason) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("reason", reason).put("type", message instanceof InterfaceC13824n3.a.Click ? "click" : "impression");
        String failCallback = message.getFailCallback();
        C13947qf.e productType = message.getProductType();
        String demandSourceName = message.getDemandSourceName();
        JSONObject jSONObjectPut2 = new JSONObject().put("params", jSONObjectPut);
        Intrinsics.m151743i(jSONObjectPut2, "JSONObject().put(\"params\", payload)");
        return new CallbackResult(failCallback, productType, demandSourceName, jSONObjectPut2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public final Object m95813a(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, Continuation<? super Unit> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        measurementManager.registerSource(uri, motionEvent, Executors.newSingleThreadExecutor(), C13730m3.m96004a(safeContinuation));
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a == IntrinsicsKt.m151432f() ? objM151425a : Unit.f175455a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final CallbackResult m95815a(@NotNull Context context, @NotNull InterfaceC13824n3 message) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(message, "message");
        if (message instanceof InterfaceC13824n3.a) {
            return m95808a(context, (InterfaceC13824n3.a) message);
        }
        throw new NoWhenBranchMatchedException();
    }
}
