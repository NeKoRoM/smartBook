package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.foundation.download.Command;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes9.dex */
public final class sd0 {
    /* JADX INFO: renamed from: a */
    public static long m140692a(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException unused) {
            if ("0".equals(str) || "-1".equals(str)) {
                Object[] objArr = {str};
                boolean z2 = ta2.f158706a;
                dl0.m135500e(objArr);
                return 0L;
            }
            Object[] objArr2 = {str};
            boolean z3 = ta2.f158706a;
            dl0.m135498c(objArr2);
            return 0L;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static InterfaceC22194ok.a m140693a(d71 d71Var) {
        boolean z2;
        long j3;
        long j4;
        long j5;
        long j6;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = d71Var.f151318c;
        if (map == null) {
            return null;
        }
        String str = map.get("Date");
        long jM140692a = str != null ? m140692a(str) : 0L;
        String str2 = map.get("Cache-Control");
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
                        j3 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j4 = Long.parseLong(strTrim.substring(23));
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
        String str3 = map.get("Expires");
        long jM140692a2 = str3 != null ? m140692a(str3) : 0L;
        String str4 = map.get("Last-Modified");
        long jM140692a3 = str4 != null ? m140692a(str4) : 0L;
        String str5 = map.get(Command.HTTP_HEADER_ETAG);
        if (i3 != 0) {
            j6 = jCurrentTimeMillis + (j3 * 1000);
            if (z2) {
                j5 = j6;
            } else {
                Long.signum(j4);
                j5 = j6;
                j6 = (j4 * 1000) + j6;
            }
        } else {
            j5 = 0;
            if (jM140692a <= 0 || jM140692a2 < jM140692a) {
                j6 = 0;
            } else {
                j6 = jCurrentTimeMillis + (jM140692a2 - jM140692a);
                j5 = j6;
            }
        }
        InterfaceC22194ok.a aVar = new InterfaceC22194ok.a();
        aVar.f156352a = d71Var.f151317b;
        aVar.f156353b = str5;
        aVar.f156357f = j5;
        aVar.f156356e = j6;
        aVar.f156354c = jM140692a;
        aVar.f156355d = jM140692a3;
        aVar.f156358g = map;
        aVar.f156359h = d71Var.f151319d;
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public static String m140694a(@Nullable Map<String, String> map) {
        String str;
        if (map != null && (str = map.get("Content-Type")) != null) {
            String[] strArrSplit = str.split(Word.TAGS_SPLITTER, 0);
            for (int i3 = 1; i3 < strArrSplit.length; i3++) {
                String[] strArrSplit2 = strArrSplit[i3].trim().split(C14170v8.i.f104242b, 0);
                if (strArrSplit2.length == 2 && strArrSplit2[0].equals(C13832nb.f102271M)) {
                    return strArrSplit2[1];
                }
            }
        }
        return "ISO-8859-1";
    }

    /* JADX INFO: renamed from: a */
    static Map<String, String> m140695a(InterfaceC22194ok.a aVar) {
        if (aVar == null) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        String str = aVar.f156353b;
        if (str != null) {
            map.put("If-None-Match", str);
        }
        long j3 = aVar.f156355d;
        if (j3 > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            map.put("If-Modified-Since", simpleDateFormat.format(new Date(j3)));
        }
        return map;
    }
}
