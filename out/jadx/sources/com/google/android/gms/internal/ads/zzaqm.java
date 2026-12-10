package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.download.Command;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public final class zzaqm {
    public static long zza(String str) {
        try {
            return zzd("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str).getTime();
        } catch (ParseException e3) {
            if ("0".equals(str) || "-1".equals(str)) {
                zzaqb.zzd("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            zzaqb.zzc(e3, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    @Nullable
    public static zzaoy zzb(zzapl zzaplVar) {
        boolean z2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = zzaplVar.zzc;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        long jZza = str != null ? zza(str) : 0L;
        String str2 = (String) map.get("Cache-Control");
        int i3 = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(StringUtils.COMMA, 0);
            z2 = false;
            j3 = 0;
            j4 = 0;
            while (i3 < strArrSplit.length) {
                String strTrim = strArrSplit[i3].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j4 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j3 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z2 = true;
                }
                i3++;
            }
            i3 = 1;
        } else {
            z2 = false;
            j3 = 0;
            j4 = 0;
        }
        String str3 = (String) map.get("Expires");
        long jZza2 = str3 != null ? zza(str3) : 0L;
        String str4 = (String) map.get("Last-Modified");
        long jZza3 = str4 != null ? zza(str4) : 0L;
        String str5 = (String) map.get(Command.HTTP_HEADER_ETAG);
        if (i3 != 0) {
            j6 = jCurrentTimeMillis + (j4 * 1000);
            if (z2) {
                j7 = j6;
            } else {
                Long.signum(j3);
                j7 = (j3 * 1000) + j6;
            }
            j5 = j7;
        } else {
            j5 = 0;
            if (jZza <= 0 || jZza2 < jZza) {
                j6 = 0;
            } else {
                j6 = jCurrentTimeMillis + (jZza2 - jZza);
                j5 = j6;
            }
        }
        zzaoy zzaoyVar = new zzaoy();
        zzaoyVar.zza = zzaplVar.zzb;
        zzaoyVar.zzb = str5;
        zzaoyVar.zzf = j6;
        zzaoyVar.zze = j5;
        zzaoyVar.zzc = jZza;
        zzaoyVar.zzd = jZza3;
        zzaoyVar.zzg = map;
        zzaoyVar.zzh = zzaplVar.zzd;
        return zzaoyVar;
    }

    static String zzc(long j3) {
        return zzd("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j3));
    }

    private static SimpleDateFormat zzd(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }
}
