package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.Command;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
final class zzvr {
    private static final Pattern zza = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    private final Context zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final zzwb zzf;

    public zzvr(Context context, String str, String str2, String str3, long j3, long j4, zzwb zzwbVar) {
        this.zzb = context;
        this.zzc = str;
        this.zzd = str2;
        Matcher matcher = zza.matcher(str);
        this.zze = matcher.matches() ? matcher.group(1) : null;
        this.zzf = zzwbVar;
    }

    final zzvt zza(HttpURLConnection httpURLConnection, String str, String str2, Map map, String str3, Map map2, Date date, String str4, @Nullable String str5, zzud zzudVar) throws zzwa {
        String strBytesToStringUppercase;
        String str6;
        InputStream errorStream;
        JSONObject jSONObject;
        zzvt zzvtVarZzc;
        httpURLConnection.setDoOutput(true);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(5L));
        httpURLConnection.setReadTimeout((int) timeUnit.toMillis(5L));
        JSONArray jSONArray = null;
        httpURLConnection.setRequestProperty("If-None-Match", null);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.zzd);
        httpURLConnection.setRequestProperty("X-Android-Package", this.zzb.getPackageName());
        try {
            Context context = this.zzb;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes == null) {
                Log.e("MLKitRemoteConfigFetch", "Could not get fingerprint hash for package: " + this.zzb.getPackageName());
                strBytesToStringUppercase = null;
            } else {
                strBytesToStringUppercase = Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
        } catch (PackageManager.NameNotFoundException e3) {
            Log.e("MLKitRemoteConfigFetch", "No such package: ".concat(String.valueOf(this.zzb.getPackageName())), e3);
        }
        httpURLConnection.setRequestProperty("X-Android-Cert", strBytesToStringUppercase);
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("Content-Type", C13832nb.f102270L);
        httpURLConnection.setRequestProperty("Accept", C13832nb.f102270L);
        for (Map.Entry entry : ((zzw) map2).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (Log.isLoggable("MLKitRemoteConfigFetch", 3)) {
            for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getRequestProperties().entrySet()) {
                String key = entry2.getKey();
                if (!zzb.zza(key).contains("api-key") && !zzb.zza(key).contains("android-cert")) {
                    Iterator<String> it = entry2.getValue().iterator();
                    while (it.hasNext()) {
                        Log.d("MLKitRemoteConfigFetch", "HTTP Request Header: " + key + ": " + it.next());
                    }
                }
            }
        }
        HashMap map3 = new HashMap();
        if (str == null) {
            throw new zzvz("Fetch failed: Firebase instance id is null.");
        }
        map3.put("appInstanceId", str);
        map3.put("appInstanceIdToken", str2);
        map3.put("appId", this.zzc);
        Locale locale = this.zzb.getResources().getConfiguration().locale;
        map3.put("countryCode", locale.getCountry());
        map3.put("languageCode", locale.toString());
        map3.put("platformVersion", Integer.toString(Build.VERSION.SDK_INT));
        map3.put("timeZone", TimeZone.getDefault().getID());
        try {
            PackageInfo packageInfo = this.zzb.getPackageManager().getPackageInfo(this.zzb.getPackageName(), 0);
            str6 = packageInfo != null ? packageInfo.versionName : null;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        String str7 = String.format("%s-MLKit-%s", str6, null);
        Log.d("MLKitRemoteConfigFetch", "APP_VERSION: ".concat(str7));
        map3.put(C14170v8.i.f104237W, str7);
        map3.put(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.zzb.getPackageName());
        map3.put("sdkVersion", "o:a:mlkit:1.0.0");
        map3.put("analyticsUserProperties", new JSONObject(map));
        JSONObject jSONObject2 = new JSONObject(map3);
        if (Log.isLoggable("MLKitRemoteConfigFetch", 3)) {
            JSONObject jSONObject3 = new JSONObject();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject3.put(next, jSONObject2.get(next));
                } catch (JSONException e4) {
                    throw new IllegalStateException("shallowCopyJsonObject: concurrent mutation?", e4);
                }
            }
            jSONObject3.remove("appInstanceIdToken");
            Log.d("MLKitRemoteConfigFetch", "HTTP Request Body: ".concat(jSONObject3.toString()));
        }
        byte[] bytes = jSONObject2.toString().getBytes(StandardCharsets.UTF_8);
        zzud zzudVar2 = new zzud();
        zzudVar2.zzg();
        try {
            Log.d("MLKitRemoteConfigFetch", "Getting remote config");
            Log.d("MLKitRemoteConfigFetch", "Connecting: ".concat(String.valueOf(httpURLConnection)));
            try {
                httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                bufferedOutputStream.write(bytes);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    zzudVar2.zzf(responseCode);
                    Log.d("MLKitRemoteConfigFetch", "Remote config: got response code " + responseCode);
                    if (responseCode != 200) {
                        zzsi zzsiVar = zzsi.RPC_ERROR;
                        zzudVar2.zzd(zzsiVar);
                        zzudVar.zzb(zzsiVar);
                        if (Log.isLoggable("MLKitRemoteConfigFetch", 4)) {
                            for (Map.Entry<String, List<String>> entry3 : httpURLConnection.getHeaderFields().entrySet()) {
                                for (String str8 : entry3.getValue()) {
                                    Log.i("MLKitRemoteConfigFetch", "HTTP Response Header: " + entry3.getKey() + ": " + str8);
                                }
                            }
                        }
                        if (Log.isLoggable("MLKitRemoteConfigFetch", 5) && (errorStream = httpURLConnection.getErrorStream()) != null) {
                            Scanner scannerUseDelimiter = new Scanner(errorStream).useDelimiter("\\A");
                            if (scannerUseDelimiter.hasNext()) {
                                Log.w("MLKitRemoteConfigFetch", "HTTP Error Stream: ".concat(String.valueOf(scannerUseDelimiter.next())));
                            }
                        }
                        try {
                            throw new zzwe(responseCode, httpURLConnection.getResponseMessage());
                        } catch (IOException e5) {
                            throw new zzwe(responseCode, "<error reading HTTP response>", e5);
                        }
                    }
                    if (Log.isLoggable("MLKitRemoteConfigFetch", 3)) {
                        for (Map.Entry<String, List<String>> entry4 : httpURLConnection.getHeaderFields().entrySet()) {
                            for (String str9 : entry4.getValue()) {
                                Log.d("MLKitRemoteConfigFetch", "HTTP Response Header: " + entry4.getKey() + ": " + str9);
                            }
                        }
                    }
                    String headerField = httpURLConnection.getHeaderField(Command.HTTP_HEADER_ETAG);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), StandardCharsets.UTF_8));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            int i3 = bufferedReader.read();
                            if (i3 == -1) {
                                break;
                            }
                            sb.append((char) i3);
                        }
                        JSONObject jSONObject4 = new JSONObject(sb.toString());
                        Log.d("MLKitRemoteConfigFetch", "Remote config: got response ETag: " + headerField);
                        Log.d("MLKitRemoteConfigFetch", "Remote config: got response: " + jSONObject4.toString());
                        Log.d("MLKitRemoteConfigFetch", "Remote config: disconnecting...");
                        httpURLConnection.disconnect();
                        Log.d("MLKitRemoteConfigFetch", "Remote config: disconnected");
                        try {
                            if (jSONObject4.get("state").equals("NO_CHANGE")) {
                                zzvtVarZzc = zzvt.zzb(date);
                            } else {
                                try {
                                    zzvp zzvpVar = new zzvp(null);
                                    zzvpVar.zzc(date);
                                    try {
                                        jSONObject = jSONObject4.getJSONObject("entries");
                                    } catch (JSONException unused2) {
                                        jSONObject = null;
                                    }
                                    if (jSONObject != null) {
                                        zzvpVar.zza(jSONObject);
                                    }
                                    try {
                                        jSONArray = jSONObject4.getJSONArray("experimentDescriptions");
                                    } catch (JSONException unused3) {
                                    }
                                    if (jSONArray != null) {
                                        zzvpVar.zzb(jSONArray);
                                    }
                                    zzvtVarZzc = zzvt.zzc(zzvpVar.zzd(), headerField);
                                } catch (JSONException e6) {
                                    zzsi zzsiVar2 = zzsi.RPC_RETURNED_INVALID_RESULT;
                                    zzudVar2.zzd(zzsiVar2);
                                    zzudVar.zzb(zzsiVar2);
                                    throw new zzvz("Fetch failed: fetch response could not be parsed.", e6);
                                }
                            }
                        } catch (JSONException unused4) {
                        }
                        zzudVar2.zze();
                        this.zzf.zzd(zzudVar2);
                        return zzvtVarZzc;
                    } catch (IOException e7) {
                        zzsi zzsiVar3 = zzsi.RPC_ERROR;
                        zzudVar2.zzd(zzsiVar3);
                        zzudVar.zzb(zzsiVar3);
                        throw new zzvz("The client had an error while calling the backend!", e7);
                    } catch (JSONException e8) {
                        zzsi zzsiVar4 = zzsi.RPC_RETURNED_MALFORMED_RESULT;
                        zzudVar2.zzd(zzsiVar4);
                        zzudVar.zzb(zzsiVar4);
                        throw new zzvz("Error parsing the server output", e8);
                    }
                } catch (Throwable th) {
                    Log.d("MLKitRemoteConfigFetch", "Remote config: disconnecting...");
                    httpURLConnection.disconnect();
                    Log.d("MLKitRemoteConfigFetch", "Remote config: disconnected");
                    throw th;
                }
            } catch (IOException e9) {
                zzsi zzsiVar5 = zzsi.NO_CONNECTION;
                zzudVar2.zzd(zzsiVar5);
                zzudVar.zzb(zzsiVar5);
                throw new zzvz("Error connecting to ".concat(String.valueOf(httpURLConnection)), e9);
            }
        } catch (Throwable th2) {
            zzudVar2.zze();
            this.zzf.zzd(zzudVar2);
            throw th2;
        }
    }

    public final HttpURLConnection zzb() throws zzwa {
        try {
            return (HttpURLConnection) new URL(String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", this.zze, "firebase")).openConnection();
        } catch (IOException e3) {
            throw new zzwa(e3.getMessage());
        }
    }
}
