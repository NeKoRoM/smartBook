package ru.yoomoney.sdk.yoopinning;

import android.content.Context;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlin.p400io.TextStreamsKt;
import kotlin.text.Charsets;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/CertificateRequest;", "", "Lru/yoomoney/sdk/yoopinning/ETagRepository;", "eTagRepository", "<init>", "(Lru/yoomoney/sdk/yoopinning/ETagRepository;)V", "Landroid/content/Context;", "context", "", "lastEtag", "Ljava/net/HttpURLConnection;", "a", "(Landroid/content/Context;Ljava/lang/String;)Ljava/net/HttpURLConnection;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Z", "getCertificates", "(Landroid/content/Context;)Ljava/lang/String;", "Lru/yoomoney/sdk/yoopinning/ETagRepository;", "Ljava/net/URL;", "Ljava/net/URL;", "url", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class CertificateRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ETagRepository eTagRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final URL url;

    public CertificateRequest(@NotNull ETagRepository eTagRepository) {
        Intrinsics.m151744j(eTagRepository, "eTagRepository");
        this.eTagRepository = eTagRepository;
        this.url = new URL("http://certs.yoomoney.ru/api/fingerprint-config/v1/fingerprints");
    }

    /* JADX INFO: renamed from: a */
    private final HttpURLConnection m167284a(Context context, String lastEtag) throws IOException {
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(this.url.openConnection());
        if (uRLConnection == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        httpURLConnection.setRequestMethod(C13293am.f99294a);
        httpURLConnection.setRequestProperty("If-None-Match", lastEtag);
        httpURLConnection.setRequestProperty("Content-Type", C13832nb.f102270L);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "context.applicationContext");
        httpURLConnection.setRequestProperty("User-Agent", new UserAgent(m167285b(applicationContext), null, null, 6, null).getName());
        httpURLConnection.setConnectTimeout((int) TimeUnit.SECONDS.toMillis(30L));
        httpURLConnection.connect();
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m167285b(Context context) {
        return context.getResources().getBoolean(R.bool.pinning_is_tablet);
    }

    @NotNull
    public final String getCertificates(@NotNull Context context) throws PinningException.CertificateNotModified, IOException {
        Intrinsics.m151744j(context, "context");
        HttpURLConnection httpURLConnectionM167284a = m167284a(context, this.eTagRepository.getLastETag());
        int responseCode = httpURLConnectionM167284a.getResponseCode();
        String strM151523e = null;
        if (responseCode != 200) {
            if (responseCode == 304) {
                throw PinningException.CertificateNotModified.INSTANCE;
            }
            InputStream errorStream = httpURLConnectionM167284a.getErrorStream();
            BufferedReader bufferedReader = errorStream == null ? null : new BufferedReader(new InputStreamReader(errorStream, Charsets.UTF_8), Segment.SIZE);
            try {
                if (bufferedReader != null) {
                    strM151523e = TextStreamsKt.m151523e(bufferedReader);
                }
                throw new PinningException.GetCertificateRequestError(strM151523e);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(bufferedReader, th);
                    throw th2;
                }
            }
        }
        ETagRepository eTagRepository = this.eTagRepository;
        String headerField = httpURLConnectionM167284a.getHeaderField(Command.HTTP_HEADER_ETAG);
        Intrinsics.m151743i(headerField, "getHeaderField(ETAG_HEADER_NAME)");
        eTagRepository.saveETag(headerField);
        InputStream inputStream = httpURLConnectionM167284a.getInputStream();
        Intrinsics.m151743i(inputStream, "inputStream");
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), Segment.SIZE);
        try {
            String string = new JSONObject(TextStreamsKt.m151523e(bufferedReader2)).getString("token");
            CloseableKt.m151481a(bufferedReader2, null);
            Intrinsics.m151743i(string, "with(connect(context, lastEtag)) {\n            when(responseCode){\n                HttpURLConnection.HTTP_OK -> {\n                    eTagRepository.saveETag(getHeaderField(ETAG_HEADER_NAME))\n                    inputStream.bufferedReader().use { reader ->\n                        val response = reader.readText()\n                        JSONObject(response).getString(TOKEN_KEY)\n                    }\n                }\n                HttpURLConnection.HTTP_NOT_MODIFIED -> {\n                   throw PinningException.CertificateNotModified\n                }\n                else -> {\n                    errorStream?.bufferedReader().use { reader ->\n                        throw PinningException.GetCertificateRequestError(reader?.readText())\n                    }\n                }\n            }\n        }");
            return string;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.m151481a(bufferedReader2, th3);
                throw th4;
            }
        }
    }
}
