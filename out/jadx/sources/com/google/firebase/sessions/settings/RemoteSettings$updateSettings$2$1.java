package com.google.firebase.sessions.settings;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", m151441f = "RemoteSettings.kt", m151442l = {125, 128, 131, 133, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 136}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class RemoteSettings$updateSettings$2$1 extends SuspendLambda implements Function2<JSONObject, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f92316l;

    /* JADX INFO: renamed from: m */
    Object f92317m;

    /* JADX INFO: renamed from: n */
    int f92318n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f92319o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ RemoteSettings f92320p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteSettings$updateSettings$2$1(RemoteSettings remoteSettings, Continuation continuation) {
        super(2, continuation);
        this.f92320p = remoteSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this.f92320p, continuation);
        remoteSettings$updateSettings$2$1.f92319o = obj;
        return remoteSettings$updateSettings$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(JSONObject jSONObject, Continuation continuation) {
        return ((RemoteSettings$updateSettings$2$1) create(jSONObject, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:47:0x0114 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0158  */
    /* JADX WARN: Code duplicated, block: B:61:0x015b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0177 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0195 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Ref.ObjectRef objectRef;
        Boolean bool;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        SettingsCache settingsCacheM86807f;
        Integer num;
        SettingsCache settingsCacheM86807f2;
        Double d3;
        Unit unit;
        SettingsCache settingsCacheM86807f3;
        Integer num2;
        SettingsCache settingsCacheM86807f4;
        Integer numM151437e;
        SettingsCache settingsCacheM86807f5;
        Long lM151438f;
        Object objF = IntrinsicsKt.m151432f();
        switch (this.f92318n) {
            case 0:
                ResultKt.m150695b(obj);
                JSONObject jSONObject = (JSONObject) this.f92319o;
                Log.d("SessionConfigFetcher", "Fetched settings: " + jSONObject);
                Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                if (jSONObject.has("app_quality")) {
                    Object obj2 = jSONObject.get("app_quality");
                    Intrinsics.m151742h(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject2 = (JSONObject) obj2;
                    try {
                        bool = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            if (jSONObject2.has("sampling_rate")) {
                                objectRef6.f175969b = (Double) jSONObject2.get("sampling_rate");
                            }
                            if (jSONObject2.has("session_timeout_seconds")) {
                                objectRef.f175969b = (Integer) jSONObject2.get("session_timeout_seconds");
                            }
                            if (jSONObject2.has("cache_duration")) {
                                objectRef7.f175969b = (Integer) jSONObject2.get("cache_duration");
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            Log.e("SessionConfigFetcher", "Error parsing the configs remotely fetched: ", e);
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        bool = null;
                    }
                    break;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    SettingsCache settingsCacheM86807f6 = this.f92320p.m86807f();
                    this.f92319o = objectRef6;
                    this.f92316l = objectRef;
                    this.f92317m = objectRef7;
                    this.f92318n = 1;
                    if (settingsCacheM86807f6.m86844o(bool, this) == objF) {
                        return objF;
                    }
                    objectRef4 = objectRef6;
                    objectRef5 = objectRef;
                    objectRef3 = objectRef7;
                    objectRef = objectRef5;
                    objectRef2 = objectRef4;
                } else {
                    objectRef2 = objectRef6;
                    objectRef3 = objectRef7;
                }
                if (((Integer) objectRef.f175969b) != null) {
                    settingsCacheM86807f = this.f92320p.m86807f();
                    num = (Integer) objectRef.f175969b;
                    this.f92319o = objectRef2;
                    this.f92316l = objectRef3;
                    this.f92317m = null;
                    this.f92318n = 2;
                    if (settingsCacheM86807f.m86843n(num, this) == objF) {
                        return objF;
                    }
                }
                if (((Double) objectRef2.f175969b) != null) {
                    settingsCacheM86807f2 = this.f92320p.m86807f();
                    d3 = (Double) objectRef2.f175969b;
                    this.f92319o = objectRef3;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 3;
                    if (settingsCacheM86807f2.m86840j(d3, this) == objF) {
                        return objF;
                    }
                }
                if (((Integer) objectRef3.f175969b) != null) {
                    settingsCacheM86807f3 = this.f92320p.m86807f();
                    num2 = (Integer) objectRef3.f175969b;
                    this.f92319o = null;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 4;
                    if (settingsCacheM86807f3.m86841k(num2, this) == objF) {
                        return objF;
                    }
                    unit = Unit.f175455a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    settingsCacheM86807f4 = this.f92320p.m86807f();
                    numM151437e = Boxing.m151437e(86400);
                    this.f92319o = null;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 5;
                    if (settingsCacheM86807f4.m86841k(numM151437e, this) == objF) {
                        return objF;
                    }
                }
                settingsCacheM86807f5 = this.f92320p.m86807f();
                lM151438f = Boxing.m151438f(System.currentTimeMillis());
                this.f92319o = null;
                this.f92316l = null;
                this.f92317m = null;
                this.f92318n = 6;
                if (settingsCacheM86807f5.m86842l(lM151438f, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 1:
                objectRef3 = (Ref.ObjectRef) this.f92317m;
                objectRef5 = (Ref.ObjectRef) this.f92316l;
                objectRef4 = (Ref.ObjectRef) this.f92319o;
                ResultKt.m150695b(obj);
                objectRef = objectRef5;
                objectRef2 = objectRef4;
                if (((Integer) objectRef.f175969b) != null) {
                    settingsCacheM86807f = this.f92320p.m86807f();
                    num = (Integer) objectRef.f175969b;
                    this.f92319o = objectRef2;
                    this.f92316l = objectRef3;
                    this.f92317m = null;
                    this.f92318n = 2;
                    if (settingsCacheM86807f.m86843n(num, this) == objF) {
                        return objF;
                    }
                }
                if (((Double) objectRef2.f175969b) != null) {
                    settingsCacheM86807f2 = this.f92320p.m86807f();
                    d3 = (Double) objectRef2.f175969b;
                    this.f92319o = objectRef3;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 3;
                    if (settingsCacheM86807f2.m86840j(d3, this) == objF) {
                        return objF;
                    }
                }
                if (((Integer) objectRef3.f175969b) != null) {
                    settingsCacheM86807f3 = this.f92320p.m86807f();
                    num2 = (Integer) objectRef3.f175969b;
                    this.f92319o = null;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 4;
                    if (settingsCacheM86807f3.m86841k(num2, this) == objF) {
                        return objF;
                    }
                    unit = Unit.f175455a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    settingsCacheM86807f4 = this.f92320p.m86807f();
                    numM151437e = Boxing.m151437e(86400);
                    this.f92319o = null;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 5;
                    if (settingsCacheM86807f4.m86841k(numM151437e, this) == objF) {
                        return objF;
                    }
                }
                settingsCacheM86807f5 = this.f92320p.m86807f();
                lM151438f = Boxing.m151438f(System.currentTimeMillis());
                this.f92319o = null;
                this.f92316l = null;
                this.f92317m = null;
                this.f92318n = 6;
                if (settingsCacheM86807f5.m86842l(lM151438f, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 2:
                objectRef3 = (Ref.ObjectRef) this.f92316l;
                objectRef2 = (Ref.ObjectRef) this.f92319o;
                ResultKt.m150695b(obj);
                if (((Double) objectRef2.f175969b) != null) {
                    settingsCacheM86807f2 = this.f92320p.m86807f();
                    d3 = (Double) objectRef2.f175969b;
                    this.f92319o = objectRef3;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 3;
                    if (settingsCacheM86807f2.m86840j(d3, this) == objF) {
                        return objF;
                    }
                }
                if (((Integer) objectRef3.f175969b) != null) {
                    settingsCacheM86807f3 = this.f92320p.m86807f();
                    num2 = (Integer) objectRef3.f175969b;
                    this.f92319o = null;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 4;
                    if (settingsCacheM86807f3.m86841k(num2, this) == objF) {
                        return objF;
                    }
                    unit = Unit.f175455a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    settingsCacheM86807f4 = this.f92320p.m86807f();
                    numM151437e = Boxing.m151437e(86400);
                    this.f92319o = null;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 5;
                    if (settingsCacheM86807f4.m86841k(numM151437e, this) == objF) {
                        return objF;
                    }
                }
                settingsCacheM86807f5 = this.f92320p.m86807f();
                lM151438f = Boxing.m151438f(System.currentTimeMillis());
                this.f92319o = null;
                this.f92316l = null;
                this.f92317m = null;
                this.f92318n = 6;
                if (settingsCacheM86807f5.m86842l(lM151438f, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 3:
                objectRef3 = (Ref.ObjectRef) this.f92319o;
                ResultKt.m150695b(obj);
                if (((Integer) objectRef3.f175969b) != null) {
                    settingsCacheM86807f3 = this.f92320p.m86807f();
                    num2 = (Integer) objectRef3.f175969b;
                    this.f92319o = null;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 4;
                    if (settingsCacheM86807f3.m86841k(num2, this) == objF) {
                        return objF;
                    }
                    unit = Unit.f175455a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    settingsCacheM86807f4 = this.f92320p.m86807f();
                    numM151437e = Boxing.m151437e(86400);
                    this.f92319o = null;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 5;
                    if (settingsCacheM86807f4.m86841k(numM151437e, this) == objF) {
                        return objF;
                    }
                }
                settingsCacheM86807f5 = this.f92320p.m86807f();
                lM151438f = Boxing.m151438f(System.currentTimeMillis());
                this.f92319o = null;
                this.f92316l = null;
                this.f92317m = null;
                this.f92318n = 6;
                if (settingsCacheM86807f5.m86842l(lM151438f, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 4:
                ResultKt.m150695b(obj);
                unit = Unit.f175455a;
                if (unit == null) {
                    settingsCacheM86807f4 = this.f92320p.m86807f();
                    numM151437e = Boxing.m151437e(86400);
                    this.f92319o = null;
                    this.f92316l = null;
                    this.f92317m = null;
                    this.f92318n = 5;
                    if (settingsCacheM86807f4.m86841k(numM151437e, this) == objF) {
                        return objF;
                    }
                }
                settingsCacheM86807f5 = this.f92320p.m86807f();
                lM151438f = Boxing.m151438f(System.currentTimeMillis());
                this.f92319o = null;
                this.f92316l = null;
                this.f92317m = null;
                this.f92318n = 6;
                if (settingsCacheM86807f5.m86842l(lM151438f, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 5:
                ResultKt.m150695b(obj);
                settingsCacheM86807f5 = this.f92320p.m86807f();
                lM151438f = Boxing.m151438f(System.currentTimeMillis());
                this.f92319o = null;
                this.f92316l = null;
                this.f92317m = null;
                this.f92318n = 6;
                if (settingsCacheM86807f5.m86842l(lM151438f, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 6:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
