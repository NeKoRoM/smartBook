package sberid.sdk.auth.network.okhttp;

import android.util.Log;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import sberid.sdk.auth.model.response.SberIDServerException;
import sberid.sdk.auth.network.parser.Parser;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015J-\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m150671d2 = {"Lsberid/sdk/auth/network/okhttp/OkHttpConnector;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lokhttp3/Request;", "request", "Ljava/lang/Class;", "clazz", "a", "(Lokhttp3/Request;Ljava/lang/Class;)Ljava/lang/Object;", "", "Ljava/lang/Integer;", "httpResponseCode", "Lsberid/sdk/auth/network/parser/Parser;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lsberid/sdk/auth/network/parser/Parser;", "parser", "Lokhttp3/OkHttpClient;", "c", "Lokhttp3/OkHttpClient;", "okHttpClient", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class OkHttpConnector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Integer httpResponseCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Parser parser;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final OkHttpClient okHttpClient;

    /* JADX INFO: renamed from: a */
    public final Object m167381a(Request request, Class clazz) throws SberIDServerException {
        ResponseBody responseBodyBody;
        InputStream inputStreamByteStream;
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(clazz, "clazz");
        try {
            Response responseExecute = FirebasePerfOkHttpClient.execute(this.okHttpClient.newCall(request));
            try {
                this.httpResponseCode = Integer.valueOf(responseExecute.code());
                if (responseExecute.isSuccessful() && (responseBodyBody = responseExecute.body()) != null && (inputStreamByteStream = responseBodyBody.byteStream()) != null) {
                    Object objM167382a = this.parser.m167382a(inputStreamByteStream, clazz);
                    Log.d("OkHttpConnector", "Success loaded " + request.url() + " from network: " + objM167382a);
                    CloseableKt.m151481a(responseExecute, null);
                    return objM167382a;
                }
                Log.d("OkHttpConnector", "Response is unSuccessful " + request.url() + ": HttpCode - " + this.httpResponseCode + ' ' + responseExecute.message());
                throw new SberIDServerException(this.httpResponseCode, responseExecute.message());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(responseExecute, th);
                    throw th2;
                }
            }
        } catch (IOException e3) {
            Log.e("OkHttpConnector", "Failed loading with IOException " + request.url() + ": " + e3.getMessage());
            throw new SberIDServerException(this.httpResponseCode, e3.getMessage());
        }
    }
}
