package com.json;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.server.HttpFunctions;
import com.json.mediationsdk.server.ServerURL;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceAES;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ar */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0012\u0010\n\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0002J&\u0010\n\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/ar;", "", "Landroid/content/Context;", "context", "Lcom/ironsource/sq;", "tools", "Lcom/ironsource/iq;", "request", "Lcom/ironsource/nq;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "", "encryptedResponse", "", "hasCompression", "reason", "Lcom/ironsource/dq;", "Lcom/ironsource/hq;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13298ar {
    /* JADX INFO: renamed from: a */
    private final SdkError m93586a(String reason) {
        return reason != null ? new SdkError(2110, reason) : new SdkError(SdkError.f99930d, "noServerResponse");
    }

    /* JADX INFO: renamed from: a */
    private final C13847nq m93587a(Context context, C14077sq tools, SdkInitRequest request) {
        try {
            String strM98275a = tools.m98275a(context);
            if (TextUtils.isEmpty(strM98275a)) {
                strM98275a = tools.m98285b(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str = strM98275a;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String strSendPostRequest = HttpFunctions.sendPostRequest(ServerURL.buildInitURL(context, request.m95401d(), request.m95403f(), str, null, true, null, false), C13288ah.m93542a().toString(), new C13784p.c() { // from class: com.ironsource.zu
                @Override // com.json.mediationsdk.C13784p.c
                /* JADX INFO: renamed from: a */
                public final void mo96667a(String str2) {
                    C13298ar.m93589a(objectRef, str2);
                }
            });
            if (strSendPostRequest == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return new C13847nq(m93586a((String) objectRef.f175969b));
            }
            if (tools.m98289c()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                JSONObject jSONObject = new JSONObject(strSendPostRequest);
                String encryptedResponse = jSONObject.optString(C13371cr.f99728n);
                if (TextUtils.isEmpty(encryptedResponse)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return new C13847nq(new SdkError(2100, C13525gq.FALSE_AVAILABILITY_REASON_NO_RESPONSE_KEY));
                }
                boolean zOptBoolean = jSONObject.optBoolean("compression", false);
                Intrinsics.m151743i(encryptedResponse, "encryptedResponse");
                strSendPostRequest = m93588a(encryptedResponse, zOptBoolean);
                if (TextUtils.isEmpty(strSendPostRequest)) {
                    ironLog.warning("encoded response invalid - return null");
                    tools.m98291d();
                    return new C13847nq(new SdkError(SdkError.f99932f, C13525gq.FALSE_AVAILABILITY_REASON_DECRYPTION_FAILED));
                }
            }
            C13371cr c13371cr = new C13371cr(context, request.m95401d(), request.m95403f(), strSendPostRequest);
            c13371cr.m94102a(C13371cr.a.SERVER);
            if (c13371cr.m94112p()) {
                return new C13847nq(new C13635jq(c13371cr));
            }
            IronLog.INTERNAL.warning("response invalid - return null");
            return new C13847nq(new SdkError(SdkError.f99931e, "serverResponseIsNotValid"));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.warning("exception = " + e3);
            return new C13847nq(e3 instanceof JSONException ? new SdkError(SdkError.f99931e, "serverResponseIsNotValid") : new SdkError(510, "internal error"));
        }
    }

    /* JADX INFO: renamed from: a */
    private final String m93588a(String encryptedResponse, boolean hasCompression) {
        String strDecryptAndDecompress = hasCompression ? IronSourceAES.decryptAndDecompress(C14246xa.m98926b().m98928c(), encryptedResponse) : IronSourceAES.decode(C14246xa.m98926b().m98928c(), encryptedResponse);
        Intrinsics.m151743i(strDecryptAndDecompress, "{\n      IronSourceAES.de… encryptedResponse)\n    }");
        return strDecryptAndDecompress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m93589a(Ref.ObjectRef reason, String errorMessage) {
        Intrinsics.m151744j(reason, "$reason");
        Intrinsics.m151744j(errorMessage, "errorMessage");
        reason.f175969b = errorMessage;
    }

    /* JADX INFO: renamed from: b */
    private final C13847nq m93590b(Context context, C14077sq tools, SdkInitRequest request) {
        C13847nq c13847nqM93587a = m93587a(context, tools, request);
        if (c13847nqM93587a.m97155c()) {
            return c13847nqM93587a;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
        C13371cr c13371crM98274a = tools.m98274a(context, request.m95401d());
        if (c13371crM98274a == null) {
            return c13847nqM93587a;
        }
        C13847nq c13847nq = new C13847nq(new C13635jq(c13371crM98274a));
        IronSourceError ironSourceErrorBuildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(request.m95401d(), request.m95403f());
        IronSourceLoggerManager.getLogger().log(ironSourceTag, ironSourceErrorBuildUsingCachedConfigurationError + ": " + c13847nq.getSdkInitResponse(), 1);
        tools.m98293e();
        return c13847nq;
    }

    /* JADX INFO: renamed from: a */
    public final void m93592a(@NotNull Context context, @NotNull SdkInitRequest request, @NotNull C14077sq tools, @NotNull InterfaceC13562hq listener) {
        SdkError error;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(tools, "tools");
        Intrinsics.m151744j(listener, "listener");
        String strM95403f = request.m95403f();
        if (strM95403f == null) {
            strM95403f = "";
        }
        tools.m98283a("userId", strM95403f);
        tools.m98283a("appKey", request.m95401d());
        tools.getGlobalDataWriter().m98713i(request.m95403f());
        C13847nq c13847nqM93590b = m93590b(context, tools, request);
        if (c13847nqM93590b.getSdkInitResponse() != null) {
            C13334bq c13334bq = new C13334bq(c13847nqM93590b.getSdkInitResponse());
            if (c13847nqM93590b.m97155c()) {
                listener.mo95260a(c13334bq);
                return;
            }
            error = new SdkError(SdkError.f99931e, "serverResponseIsNotValid");
        } else {
            error = c13847nqM93590b.getError();
            if (error == null) {
                error = new SdkError(510, MBridgeError.ERROR_MESSAGE_UN_KNOWN);
            }
        }
        listener.mo95261a(error);
    }
}
