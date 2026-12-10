package com.p346my.tracker.obfuscated;

import android.text.TextUtils;
import com.p346my.tracker.MyTrackerConfig;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18217n0 extends AbstractC18275z<String> {

    /* JADX INFO: renamed from: d */
    static final MediaType f129992d = MediaType.parse("application/octet-stream");

    /* JADX INFO: renamed from: a */
    final AbstractC18275z.a f129993a;

    /* JADX INFO: renamed from: b */
    final MyTrackerConfig.OkHttpClientProvider f129994b;

    /* JADX INFO: renamed from: c */
    final boolean f129995c;

    C18217n0(AbstractC18275z.a aVar, MyTrackerConfig.OkHttpClientProvider okHttpClientProvider, boolean z2) {
        this.f129993a = aVar;
        this.f129994b = okHttpClientProvider;
        this.f129995c = z2;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.p346my.tracker.obfuscated.AbstractC18275z
    /* JADX INFO: renamed from: a */
    public AbstractC18275z.b<String> mo118725a(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        AbstractC18275z.b<String> bVarM119111c = AbstractC18275z.b.m119111c();
        Response response = null;
        try {
            C18276z0.m119114a("OkHttpPostRequest: send request to " + str);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    if (this.f129995c) {
                        C18276z0.m119114a("OkHttpPostRequest: populating post request body using gzip");
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            this.f129993a.mo118931a(gZIPOutputStream);
                            gZIPOutputStream.finish();
                        } catch (Throwable th) {
                            th = th;
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            throw th;
                        }
                    } else {
                        C18276z0.m119114a("OkHttpPostRequest: populating post request body without using gzip");
                        this.f129993a.mo118931a(byteArrayOutputStream);
                        byteArrayOutputStream.flush();
                        gZIPOutputStream = null;
                    }
                    Request requestBuild = new Request.Builder().url(str).header("Content-Encoding", "gzip").post(RequestBody.create(byteArrayOutputStream.toByteArray(), f129992d)).build();
                    if (gZIPOutputStream != null) {
                        gZIPOutputStream.close();
                    }
                    byteArrayOutputStream.close();
                    Response responseExecute = this.f129994b.getOkHttpClient().newCall(requestBuild).execute();
                    try {
                        int iCode = responseExecute.code();
                        if (iCode == 200 || iCode == 204) {
                            C18276z0.m119114a("OkHttpPostRequest: response successfully received");
                            bVarM119111c.f130351a = true;
                        } else {
                            C18276z0.m119114a("OkHttpPostRequest error: response code " + iCode);
                            bVarM119111c.f130351a = false;
                        }
                        if (iCode == 200) {
                            C18276z0.m119114a("OkHttpPostRequest: processing server response");
                            ResponseBody responseBodyBody = responseExecute.body();
                            ?? String = responseBodyBody != null ? responseBodyBody.string() : 0;
                            if (TextUtils.isEmpty(String)) {
                                C18276z0.m119114a("OkHttpPostRequest: response data is empty");
                            } else {
                                bVarM119111c.f130352b = String;
                            }
                        }
                    } catch (Throwable th2) {
                        response = responseExecute;
                        th = th2;
                        try {
                            C18276z0.m119115a("OkHttpPostRequest error: error while sending data", th);
                            bVarM119111c.f130351a = false;
                            bVarM119111c.f130353c = "OkHttpPostRequest error: error while sending data";
                            if (response != null) {
                                responseExecute = response;
                            }
                            return bVarM119111c;
                        } catch (Throwable th3) {
                            if (response != null) {
                                response.close();
                            }
                            throw th3;
                        }
                    }
                    responseExecute.close();
                    return bVarM119111c;
                } catch (Throwable th4) {
                    th = th4;
                    gZIPOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream = null;
                gZIPOutputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
