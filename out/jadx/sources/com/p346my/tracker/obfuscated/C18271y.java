package com.p346my.tracker.obfuscated;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.FilterOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.y */
/* JADX INFO: loaded from: classes7.dex */
public final class C18271y extends AbstractC18275z<String> {

    /* JADX INFO: renamed from: a */
    final AbstractC18275z.a f130344a;

    /* JADX INFO: renamed from: b */
    final boolean f130345b;

    C18271y(AbstractC18275z.a aVar, boolean z2) {
        this.f130344a = aVar;
        this.f130345b = z2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0117 A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:5:0x002f, B:24:0x009a, B:29:0x00aa, B:45:0x0103, B:49:0x010e, B:54:0x011a, B:32:0x00c4, B:53:0x0117), top: B:65:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:81:? A[Catch: all -> 0x00c1, SYNTHETIC, TRY_LEAVE, TryCatch #0 {all -> 0x00c1, blocks: (B:5:0x002f, B:24:0x009a, B:29:0x00aa, B:45:0x0103, B:49:0x010e, B:54:0x011a, B:32:0x00c4, B:53:0x0117), top: B:65:0x002f }] */
    /* JADX WARN: Type inference failed for: r3v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.p346my.tracker.obfuscated.AbstractC18275z
    /* JADX INFO: renamed from: a */
    public AbstractC18275z.b<String> mo118725a(String str) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        FilterOutputStream bufferedOutputStream;
        String str2;
        AbstractC18275z.b<String> bVarM119111c = AbstractC18275z.b.m119111c();
        FilterOutputStream filterOutputStream = null;
        BufferedReader bufferedReader = null;
        try {
            C18276z0.m119114a("HttpPostRequest: send request to " + str);
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestMethod(C13293am.f99295b);
                httpURLConnection.setRequestProperty("Connection", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                httpURLConnection.setRequestProperty("Content-Type", this.f130344a.mo118924a());
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoOutput(true);
                try {
                    if (this.f130345b) {
                        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                        bufferedOutputStream = new GZIPOutputStream(new BufferedOutputStream(httpURLConnection.getOutputStream()));
                        str2 = "HttpPostRequest: populating post request body using gzip";
                    } else {
                        bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        str2 = "HttpPostRequest: populating post request body without using gzip";
                    }
                    try {
                        C18276z0.m119114a(str2);
                        try {
                            this.f130344a.mo118931a(bufferedOutputStream);
                            if (this.f130345b) {
                                ((GZIPOutputStream) bufferedOutputStream).finish();
                            }
                            bufferedOutputStream.close();
                            int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode == 200 || responseCode == 204) {
                                C18276z0.m119114a("HttpPostRequest: response successfully received");
                                bVarM119111c.f130351a = true;
                            } else {
                                C18276z0.m119114a("HttpPostRequest error: response code " + responseCode);
                                bVarM119111c.f130351a = false;
                            }
                            if (responseCode == 200) {
                                try {
                                    C18276z0.m119114a("HttpPostRequest: processing server response");
                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                    try {
                                        StringBuilder sb = new StringBuilder();
                                        while (true) {
                                            String line = bufferedReader2.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            sb.append(line);
                                        }
                                        if (sb.length() > 0) {
                                            bVarM119111c.f130352b = sb.toString();
                                        } else {
                                            C18276z0.m119114a("HttpPostRequest: response data is empty");
                                        }
                                        bufferedReader2.close();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bufferedReader = bufferedReader2;
                                        if (bufferedReader == null) {
                                            throw th;
                                        }
                                        bufferedReader.close();
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            filterOutputStream = bufferedOutputStream;
                            bufferedOutputStream = filterOutputStream;
                            if (bufferedOutputStream != null) {
                                throw th;
                            }
                            bufferedOutputStream.close();
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        if (bufferedOutputStream != null) {
                            throw th;
                        }
                        bufferedOutputStream.close();
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                try {
                    C18276z0.m119115a("HttpPostRequest error: error while sending data", th);
                    bVarM119111c.f130351a = false;
                    bVarM119111c.f130353c = "HttpPostRequest error: error while sending data";
                    return bVarM119111c;
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
        }
        return bVarM119111c;
    }
}
