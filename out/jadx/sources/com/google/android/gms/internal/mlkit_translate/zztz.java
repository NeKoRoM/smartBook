package com.google.android.gms.internal.mlkit_translate;

import android.util.Log;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public final class zztz {
    private static final MediaType zzb = MediaType.parse("application/json; charset=utf-8");
    public final zzua zza;
    private final OkHttpClient zzc;

    @Nullable
    private zzuh zzd;
    private final zzue zze;
    private final String zzf;

    public zztz(zzua zzuaVar, zzue zzueVar) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.zzc = builder.connectTimeout(10000L, timeUnit).readTimeout(10000L, timeUnit).writeTimeout(10000L, timeUnit).build();
        this.zza = zzuaVar;
        this.zze = zzueVar;
        this.zzd = null;
        this.zzf = "https://firebaseinstallations.googleapis.com/v1";
    }

    private static long zze(long j3, String str) {
        return j3 + (Long.parseLong(str.replaceFirst("s$", "")) * 1000);
    }

    @Nullable
    private final String zzf(Headers headers, String str, String str2, zzud zzudVar, zzud zzudVar2) {
        String strString;
        try {
            Response responseExecute = this.zzc.newCall(new Request.Builder().headers(headers).url(str).post(RequestBody.create(zzb, str2)).build()).execute();
            int iCode = responseExecute.code();
            zzudVar2.zzf(iCode);
            if (iCode >= 200 && iCode < 300) {
                try {
                    ResponseBody responseBodyBody = responseExecute.body();
                    try {
                        String strString2 = responseBodyBody.string();
                        responseBodyBody.close();
                        return strString2;
                    } catch (Throwable th) {
                        if (responseBodyBody != null) {
                            try {
                                responseBodyBody.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    Log.e("MLKitFbInstsRestClient", "Error retrieving response body from HTTPS POST request to <" + str + ">", e3);
                    zzsi zzsiVar = zzsi.RPC_ERROR;
                    zzudVar2.zzd(zzsiVar);
                    zzudVar.zzb(zzsiVar);
                    return null;
                }
            }
            Log.e("MLKitFbInstsRestClient", "Got HTTP status " + iCode + " from HTTPS POST request to <" + str + ">");
            try {
                ResponseBody responseBodyBody2 = responseExecute.body();
                try {
                    strString = responseBodyBody2.string();
                    responseBodyBody2.close();
                } catch (Throwable th3) {
                    if (responseBodyBody2 != null) {
                        try {
                            responseBodyBody2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (IOException unused) {
                strString = "<none>";
            }
            Log.d("MLKitFbInstsRestClient", "HTTP Response Body:\n".concat(String.valueOf(strString)));
            zzsi zzsiVar2 = zzsi.RPC_ERROR;
            zzudVar2.zzd(zzsiVar2);
            zzudVar.zzb(zzsiVar2);
            return null;
        } catch (IOException e4) {
            Log.e("MLKitFbInstsRestClient", "Connection error (or timeout) sending HTTPS POST request to <" + str + ">", e4);
            zzudVar2.zzd(zzsi.NO_CONNECTION);
            zzudVar.zzb(zzsi.NO_CONNECTION);
            return null;
        }
    }

    @Nullable
    public final zzuh zza() {
        return this.zzd;
    }

    final /* synthetic */ boolean zzb(zztw zztwVar, zzud zzudVar) throws zzwf, InterruptedException, IOException {
        boolean z2 = false;
        String str = String.format("%s/projects/%s/installations", this.zzf, this.zza.zzc());
        Headers headersBuild = new Headers.Builder().add("x-goog-api-key", this.zza.zza()).build();
        String str2 = String.format("{fid: '%s', appId: '%s', authVersion: '%s', sdkVersion: '%s'}", zztwVar.zza(), this.zza.zzb(), "FIS_v2", "o:a:mlkit:1.0.0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzud zzudVar2 = new zzud();
        zzudVar2.zzg();
        String strZzf = zzf(headersBuild, str, str2, zzudVar, zzudVar2);
        zzudVar2.zze();
        try {
            if (strZzf != null) {
                try {
                    zzce zzceVarZzb = zzcg.zzb(strZzf).zzb();
                    try {
                        String strZze = zzceVarZzb.zzd("name").zze();
                        zztw zztwVar2 = new zztw(zzceVarZzb.zzd("fid").zze());
                        String strZze2 = zzceVarZzb.zzd("refreshToken").zze();
                        zzce zzceVarZzc = zzceVarZzb.zzc("authToken");
                        String strZze3 = zzceVarZzc.zzd("token").zze();
                        String strZze4 = zzceVarZzc.zzd("expiresIn").zze();
                        long jZze = zze(jCurrentTimeMillis, strZze4);
                        Log.i("MLKitFbInstsRestClient", "installation name: " + strZze);
                        Log.d("MLKitFbInstsRestClient", "fid: " + zztwVar2.zza());
                        Log.d("MLKitFbInstsRestClient", "refresh_token: " + strZze2);
                        Log.d("MLKitFbInstsRestClient", "auth token: " + String.valueOf(zzceVarZzc));
                        Log.d("MLKitFbInstsRestClient", "auth token expires in: " + strZze4);
                        Log.d("MLKitFbInstsRestClient", "auth token expiry: " + jZze);
                        this.zzd = new zzuh(zztwVar2, strZze2, strZze3, jZze);
                        z2 = true;
                    } catch (ClassCastException | IllegalStateException | NullPointerException e3) {
                        Log.e("MLKitFbInstsRestClient", "Error traversing JSON object returned from url <" + str + ">:\nraw json:\n" + strZzf + "\nparsed json:\n" + zzceVarZzb.toString(), e3);
                        zzsi zzsiVar = zzsi.RPC_RETURNED_INVALID_RESULT;
                        zzudVar2.zzd(zzsiVar);
                        zzudVar.zzb(zzsiVar);
                        z2 = false;
                    }
                } catch (zzci e4) {
                    e = e4;
                    Log.e("MLKitFbInstsRestClient", "Error parsing JSON object returned from <" + str + ">:\n" + strZzf, e);
                    zzsi zzsiVar2 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                    zzudVar2.zzd(zzsiVar2);
                    zzudVar.zzb(zzsiVar2);
                    z2 = false;
                    return z2;
                } catch (IllegalStateException e5) {
                    e = e5;
                    Log.e("MLKitFbInstsRestClient", "Error parsing JSON object returned from <" + str + ">:\n" + strZzf, e);
                    zzsi zzsiVar3 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                    zzudVar2.zzd(zzsiVar3);
                    zzudVar.zzb(zzsiVar3);
                    z2 = false;
                    return z2;
                } catch (NullPointerException e6) {
                    e = e6;
                    Log.e("MLKitFbInstsRestClient", "Error parsing JSON object returned from <" + str + ">:\n" + strZzf, e);
                    zzsi zzsiVar4 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                    zzudVar2.zzd(zzsiVar4);
                    zzudVar.zzb(zzsiVar4);
                    z2 = false;
                    return z2;
                }
            }
            return z2;
        } finally {
            this.zze.zza(zzoq.INSTALLATION_ID_FIS_CREATE_INSTALLATION, zzudVar2);
        }
    }

    public final boolean zzc(final zzud zzudVar) throws InterruptedException {
        if (this.zzd == null) {
            return false;
        }
        boolean zZza = zzwh.zza(new zzwg() { // from class: com.google.android.gms.internal.mlkit_translate.zztx
            @Override // com.google.android.gms.internal.mlkit_translate.zzwg
            public final boolean zza() {
                return this.zza.zzd(zzudVar);
            }
        });
        if (!zZza) {
            zzudVar.zzc(zzsi.RPC_EXPONENTIAL_BACKOFF_FAILED);
        }
        return zZza;
    }

    public final boolean zzd(zzud zzudVar) {
        boolean z2 = false;
        String str = String.format("%s/projects/%s/installations/%s/authTokens:generate", this.zzf, this.zza.zzc(), this.zzd.zzb().zza());
        Headers headersBuild = new Headers.Builder().add("authorization", "FIS_v2 ".concat(String.valueOf(this.zzd.zzc()))).add("x-goog-api-key", this.zza.zza()).build();
        String str2 = String.format("{installation:{sdkVersion:'%s'}}", "o:a:mlkit:1.0.0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzud zzudVar2 = new zzud();
        zzudVar2.zzg();
        String strZzf = zzf(headersBuild, str, str2, zzudVar, zzudVar2);
        zzudVar2.zze();
        try {
            if (strZzf != null) {
                try {
                    zzce zzceVarZzb = zzcg.zzb(strZzf).zzb();
                    try {
                        String strZze = zzceVarZzb.zzd("token").zze();
                        String strZze2 = zzceVarZzb.zzd("expiresIn").zze();
                        long jZze = zze(jCurrentTimeMillis, strZze2);
                        Log.d("MLKitFbInstsRestClient", "refreshed auth token: " + strZze);
                        Log.d("MLKitFbInstsRestClient", "auth token expires in: " + strZze2);
                        Log.d("MLKitFbInstsRestClient", "auth token expiry: " + jZze);
                        this.zzd = new zzuh(this.zzd.zzb(), this.zzd.zzc(), strZze, jZze);
                        z2 = true;
                    } catch (ClassCastException | IllegalStateException | NullPointerException e3) {
                        zzsi zzsiVar = zzsi.RPC_RETURNED_INVALID_RESULT;
                        zzudVar2.zzd(zzsiVar);
                        zzudVar.zzb(zzsiVar);
                        Log.e("MLKitFbInstsRestClient", "Error traversing JSON object returned from <" + str + ">:\nraw json:\n" + strZzf + "\nparsed json:\n" + zzceVarZzb.toString(), e3);
                    }
                } catch (zzci e4) {
                    Log.e("MLKitFbInstsRestClient", "Error parsing JSON object returned from <" + str + ">:\n" + strZzf, e4);
                    zzsi zzsiVar2 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                    zzudVar2.zzd(zzsiVar2);
                    zzudVar.zzb(zzsiVar2);
                }
            }
            return z2;
        } finally {
            this.zze.zza(zzoq.INSTALLATION_ID_FIS_GENERATE_AUTH_TOKEN, zzudVar2);
        }
    }
}
