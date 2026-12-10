package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.util.IOUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes7.dex */
public final class zzebu implements zzfiv {
    protected final Context zza;
    protected final String zzb;

    public zzebu(Context context, String str, zzbwf zzbwfVar, int i3) {
        this.zza = context;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfiv
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzebt zza(zzebs zzebsVar) throws zzdwn {
        return zzc(zzebsVar.zza, zzebsVar.zzb, zzebsVar.zzc, zzebsVar.zzd, zzebsVar.zze, com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime());
    }

    protected final zzebt zzc(String str, int i3, Map map, byte[] bArr, String str2, long j3) throws zzdwn {
        HttpURLConnection httpURLConnection;
        try {
            zzebt zzebtVar = new zzebt();
            com.google.android.gms.ads.internal.util.client.zzm.zzi("SDK version: " + this.zzb);
            com.google.android.gms.ads.internal.util.client.zzm.zze("AdRequestServiceImpl: Sending request: " + str);
            URL url = new URL(str);
            HashMap map2 = new HashMap();
            URL url2 = url;
            int i4 = 0;
            while (true) {
                httpURLConnection = (HttpURLConnection) url2.openConnection();
                try {
                    try {
                        com.google.android.gms.ads.internal.zzv.zzq().zzf(this.zza, this.zzb, false, httpURLConnection, false, i3);
                        for (Map.Entry entry : map.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            httpURLConnection.setRequestProperty("Content-Type", str2);
                        }
                        Closeable closeable = null;
                        com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                        try {
                            zzlVar.zzc(httpURLConnection, bArr);
                        } catch (Throwable th) {
                            com.google.android.gms.ads.internal.util.client.zzm.zzh("Network request logging failed.", th);
                            com.google.android.gms.ads.internal.zzv.zzp().zzv(th, "HttpRequestFunction.logAdRequest");
                        }
                        int length = bArr.length;
                        if (length > 0) {
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            try {
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream.write(bArr);
                                    IOUtils.closeQuietly(bufferedOutputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    closeable = bufferedOutputStream;
                                    IOUtils.closeQuietly(closeable);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                            String key = entry2.getKey();
                            List<String> value = entry2.getValue();
                            if (map2.containsKey(key)) {
                                ((List) map2.get(key)).addAll(value);
                            } else {
                                map2.put(key, new ArrayList(value));
                            }
                        }
                        zzlVar.zze(httpURLConnection, responseCode);
                        zzebtVar.zza = responseCode;
                        zzebtVar.zzb = map2;
                        zzebtVar.zzc = "";
                        if (responseCode >= 200 && responseCode < 300) {
                            try {
                                InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                                try {
                                    com.google.android.gms.ads.internal.zzv.zzq();
                                    String strZzN = com.google.android.gms.ads.internal.util.zzs.zzN(inputStreamReader);
                                    IOUtils.closeQuietly(inputStreamReader);
                                    zzlVar.zzg(strZzN);
                                    zzebtVar.zzc = strZzN;
                                    if (TextUtils.isEmpty(strZzN)) {
                                        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfu)).booleanValue()) {
                                            throw new zzdwn(3);
                                        }
                                    }
                                    zzebtVar.zzd = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - j3;
                                    break;
                                } catch (Throwable th4) {
                                    th = th4;
                                    closeable = inputStreamReader;
                                    IOUtils.closeQuietly(closeable);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } else {
                            if (responseCode < 300 || responseCode >= 400) {
                                com.google.android.gms.ads.internal.util.client.zzm.zzj("Received error HTTP response code: " + responseCode);
                                throw new zzdwn(1, "Received error HTTP response code: " + responseCode);
                            }
                            String headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
                            if (TextUtils.isEmpty(headerField)) {
                                com.google.android.gms.ads.internal.util.client.zzm.zzj("No location header to follow redirect.");
                                throw new zzdwn(1, "No location header to follow redirect");
                            }
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhw)).booleanValue()) {
                                try {
                                    url2 = new URI(headerField).toURL();
                                } catch (URISyntaxException e3) {
                                    throw new zzdwn(1, e3.getMessage(), e3);
                                }
                            } else {
                                url2 = new URL(headerField);
                            }
                            i4++;
                            if (i4 > ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfa)).intValue()) {
                                com.google.android.gms.ads.internal.util.client.zzm.zzj("Too many redirects.");
                                throw new zzdwn(1, "Too many redirects");
                            }
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable th6) {
                        httpURLConnection.disconnect();
                        throw th6;
                    }
                } catch (zzdwn e4) {
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhW)).booleanValue()) {
                        throw e4;
                    }
                    zzebtVar.zzd = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - j3;
                }
            }
            httpURLConnection.disconnect();
            return zzebtVar;
        } catch (IOException e5) {
            String strConcat = "Error while connecting to ad server: ".concat(String.valueOf(e5.getMessage()));
            com.google.android.gms.ads.internal.util.client.zzm.zzj(strConcat);
            throw new zzdwn(1, strConcat, e5);
        }
    }
}
