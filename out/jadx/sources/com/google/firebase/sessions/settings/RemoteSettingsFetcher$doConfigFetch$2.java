package com.google.firebase.sessions.settings;

import com.json.C13293am;
import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.settings.RemoteSettingsFetcher$doConfigFetch$2", m151441f = "RemoteSettingsFetcher.kt", m151442l = {68, IronSourceConstants.TEST_SUITE_LAUNCH_TS, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class RemoteSettingsFetcher$doConfigFetch$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f92327l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ RemoteSettingsFetcher f92328m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Map f92329n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f92330o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function2 f92331p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteSettingsFetcher$doConfigFetch$2(RemoteSettingsFetcher remoteSettingsFetcher, Map map, Function2 function2, Function2 function3, Continuation continuation) {
        super(2, continuation);
        this.f92328m = remoteSettingsFetcher;
        this.f92329n = map;
        this.f92330o = function2;
        this.f92331p = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RemoteSettingsFetcher$doConfigFetch$2(this.f92328m, this.f92329n, this.f92330o, this.f92331p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RemoteSettingsFetcher$doConfigFetch$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f92327l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                URLConnection uRLConnectionOpenConnection = this.f92328m.m86813c().openConnection();
                Intrinsics.m151742h(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setRequestMethod(C13293am.f99294a);
                httpsURLConnection.setRequestProperty("Accept", C13832nb.f102270L);
                for (Map.Entry entry : this.f92329n.entrySet()) {
                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder sb = new StringBuilder();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    while (true) {
                        String line = bufferedReader.readLine();
                        objectRef.f175969b = line;
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    bufferedReader.close();
                    inputStream.close();
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    Function2 function2 = this.f92330o;
                    this.f92327l = 1;
                    if (function2.invoke(jSONObject, this) == objF) {
                        return objF;
                    }
                } else {
                    Function2 function3 = this.f92331p;
                    String str = "Bad response code: " + responseCode;
                    this.f92327l = 2;
                    if (function3.invoke(str, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 != 1 && i3 != 2 && i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (Exception e3) {
            Function2 function4 = this.f92331p;
            String message = e3.getMessage();
            if (message == null) {
                message = e3.toString();
            }
            this.f92327l = 3;
            if (function4.invoke(message, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
