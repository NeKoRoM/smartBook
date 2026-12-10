package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C13293am;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.Command;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
final class zzcev extends zzfw implements zzgy {
    private static final Pattern zza = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    private final int zzb;
    private final int zzc;
    private final String zzd;
    private final zzgx zze;
    private zzgi zzf;
    private HttpURLConnection zzg;
    private final Queue zzh;
    private InputStream zzi;
    private boolean zzj;
    private int zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private final long zzq;
    private final long zzr;

    zzcev(String str, zzhd zzhdVar, int i3, int i4, long j3, long j4) {
        super(true);
        zzdb.zzc(str);
        this.zzd = str;
        this.zze = new zzgx();
        this.zzb = i3;
        this.zzc = i4;
        this.zzh = new ArrayDeque();
        this.zzq = j3;
        this.zzr = j4;
        if (zzhdVar != null) {
            zzf(zzhdVar);
        }
    }

    private final void zzl() {
        while (!this.zzh.isEmpty()) {
            try {
                ((HttpURLConnection) this.zzh.remove()).disconnect();
            } catch (Exception e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzh("Unexpected error while disconnecting", e3);
            }
        }
        this.zzg = null;
    }

    @Override // com.google.android.gms.internal.ads.zzn
    public final int zza(byte[] bArr, int i3, int i4) throws zzgu {
        if (i4 == 0) {
            return 0;
        }
        try {
            long j3 = this.zzl;
            long j4 = this.zzm;
            if (j3 - j4 == 0) {
                return -1;
            }
            long j5 = this.zzn + j4;
            long j6 = i4;
            long j7 = this.zzr;
            long j8 = j5 + j6 + j7;
            long j9 = this.zzp;
            long j10 = j9 + 1;
            if (j8 > j10) {
                long j11 = this.zzo;
                if (j9 < j11) {
                    long jMin = Math.min(j11, Math.max(((this.zzq + j10) - j7) - 1, (-1) + j10 + j6));
                    zzk(j10, jMin, 2);
                    this.zzp = jMin;
                    j9 = jMin;
                }
            }
            int i5 = this.zzi.read(bArr, i3, (int) Math.min(j6, ((j9 + 1) - this.zzn) - this.zzm));
            if (i5 == -1) {
                throw new EOFException();
            }
            this.zzm += (long) i5;
            zzg(i5);
            return i5;
        } catch (IOException e3) {
            throw new zzgu(e3, this.zzf, 2000, 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final long zzb(zzgi zzgiVar) throws zzgu {
        this.zzf = zzgiVar;
        this.zzm = 0L;
        long j3 = zzgiVar.zze;
        long j4 = zzgiVar.zzf;
        long jMin = j4 == -1 ? this.zzq : Math.min(this.zzq, j4);
        this.zzn = j3;
        HttpURLConnection httpURLConnectionZzk = zzk(j3, (jMin + j3) - 1, 1);
        this.zzg = httpURLConnectionZzk;
        String headerField = httpURLConnectionZzk.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = zza.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long j5 = Long.parseLong(matcher.group(2));
                    long j6 = Long.parseLong(matcher.group(3));
                    long j7 = zzgiVar.zzf;
                    if (j7 != -1) {
                        this.zzl = j7;
                        this.zzo = Math.max(j5, (this.zzn + j7) - 1);
                    } else {
                        this.zzl = j6 - this.zzn;
                        this.zzo = j6 - 1;
                    }
                    this.zzp = j5;
                    this.zzj = true;
                    zzj(zzgiVar);
                    return this.zzl;
                } catch (NumberFormatException unused) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzg("Unexpected Content-Range [" + headerField + C14170v8.i.f104248e);
                }
            }
        }
        throw new zzcet(headerField, zzgiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    @Nullable
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.zzg;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzd() throws zzgu {
        try {
            InputStream inputStream = this.zzi;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    throw new zzgu(e3, this.zzf, 2000, 3);
                }
            }
            this.zzi = null;
            zzl();
            if (this.zzj) {
                this.zzj = false;
                zzh();
            }
        } catch (Throwable th) {
            this.zzi = null;
            zzl();
            if (this.zzj) {
                this.zzj = false;
                zzh();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfw, com.google.android.gms.internal.ads.zzgd
    @Nullable
    public final Map zze() {
        HttpURLConnection httpURLConnection = this.zzg;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @VisibleForTesting
    final HttpURLConnection zzk(long j3, long j4, int i3) throws zzgu {
        String string = this.zzf.zza.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            httpURLConnection.setConnectTimeout(this.zzb);
            httpURLConnection.setReadTimeout(this.zzc);
            for (Map.Entry entry : this.zze.zza().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setRequestProperty(Command.HTTP_HEADER_RANGE, "bytes=" + j3 + "-" + j4);
            httpURLConnection.setRequestProperty("User-Agent", this.zzd);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod(C13293am.f99294a);
            httpURLConnection.connect();
            this.zzh.add(httpURLConnection);
            String string2 = this.zzf.zza.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.zzk = responseCode;
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    zzl();
                    throw new zzceu(this.zzk, headerFields, this.zzf, i3);
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (this.zzi != null) {
                        inputStream = new SequenceInputStream(this.zzi, inputStream);
                    }
                    this.zzi = inputStream;
                    return httpURLConnection;
                } catch (IOException e3) {
                    zzl();
                    throw new zzgu(e3, this.zzf, 2000, i3);
                }
            } catch (IOException e4) {
                zzl();
                throw new zzgu("Unable to connect to ".concat(String.valueOf(string2)), e4, this.zzf, 2000, i3);
            }
        } catch (IOException e5) {
            throw new zzgu("Unable to connect to ".concat(String.valueOf(string)), e5, this.zzf, 2000, i3);
        }
    }
}
