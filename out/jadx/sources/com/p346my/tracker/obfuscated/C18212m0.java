package com.p346my.tracker.obfuscated;

import android.text.TextUtils;
import com.p346my.tracker.MyTrackerConfig;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18212m0 extends AbstractC18275z<String> {

    /* JADX INFO: renamed from: a */
    final MyTrackerConfig.OkHttpClientProvider f129983a;

    C18212m0(MyTrackerConfig.OkHttpClientProvider okHttpClientProvider) {
        this.f129983a = okHttpClientProvider;
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // com.p346my.tracker.obfuscated.AbstractC18275z
    /* JADX INFO: renamed from: a */
    public AbstractC18275z.b<String> mo118725a(String str) {
        Throwable th;
        Response responseExecute;
        AbstractC18275z.b<String> bVarM119111c = AbstractC18275z.b.m119111c();
        try {
            C18276z0.m119114a("OkHttpGetRequest: send request to " + str);
            responseExecute = this.f129983a.getOkHttpClient().newCall(new Request.Builder().url(str).get().build()).execute();
            try {
                int iCode = responseExecute.code();
                if (iCode == 200) {
                    C18276z0.m119114a("OkHttpGetRequest: response successfully received");
                    bVarM119111c.f130351a = true;
                } else {
                    C18276z0.m119114a("OkHttpGetRequest error: response code " + iCode);
                    bVarM119111c.f130351a = false;
                }
                if (iCode == 200) {
                    C18276z0.m119114a("OkHttpGetRequest: processing server response");
                    ResponseBody responseBodyBody = responseExecute.body();
                    ?? String = responseBodyBody != null ? responseBodyBody.string() : 0;
                    if (TextUtils.isEmpty(String)) {
                        C18276z0.m119114a("OkHttpGetRequest: response data is empty");
                    } else {
                        bVarM119111c.f130352b = String;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    C18276z0.m119115a("OkHttpGetRequest error: error while sending data", th);
                    bVarM119111c.f130351a = false;
                    bVarM119111c.f130353c = "OkHttpGetRequest error: error while sending data";
                    return bVarM119111c;
                } finally {
                    if (responseExecute != null) {
                        responseExecute.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            responseExecute = null;
        }
        return bVarM119111c;
    }
}
