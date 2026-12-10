package com.mbridge.msdk.tracker.network.toolbox;

import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.tracker.network.C17145ae;
import com.mbridge.msdk.tracker.network.C17152h;
import com.mbridge.msdk.tracker.network.C17162r;
import com.mbridge.msdk.tracker.network.InterfaceC17146b;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.f */
/* JADX INFO: loaded from: classes7.dex */
public final class C17170f {
    /* JADX INFO: renamed from: a */
    private static long m114736a(String str) {
        try {
            Date date = m114741b("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (ParseException e3) {
            if ("0".equals(str) || "-1".equals(str)) {
                C17145ae.m114659a("Unable to parse dateStr: %s, falling back to 0", str);
            } else {
                C17145ae.m114660a(e3, "Unable to parse dateStr: %s, falling back to 0", str);
            }
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC17146b.a m114737a(C17162r c17162r) {
        boolean z2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = c17162r.f125641c;
        if (map == null) {
            return null;
        }
        String str = map.get("Date");
        long jM114736a = str != null ? m114736a(str) : 0L;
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
        long jM114736a2 = str3 != null ? m114736a(str3) : 0L;
        String str4 = map.get("Last-Modified");
        long jM114736a3 = str4 != null ? m114736a(str4) : 0L;
        String str5 = map.get(Command.HTTP_HEADER_ETAG);
        if (i3 != 0) {
            j6 = jCurrentTimeMillis + (j3 * 1000);
            if (z2) {
                j7 = j6;
            } else {
                Long.signum(j4);
                j7 = (j4 * 1000) + j6;
            }
            j5 = j7;
        } else {
            j5 = 0;
            if (jM114736a <= 0 || jM114736a2 < jM114736a) {
                j6 = 0;
            } else {
                j6 = jCurrentTimeMillis + (jM114736a2 - jM114736a);
                j5 = j6;
            }
        }
        InterfaceC17146b.a aVar = new InterfaceC17146b.a();
        aVar.f125557a = c17162r.f125640b;
        aVar.f125558b = str5;
        aVar.f125562f = j6;
        aVar.f125561e = j5;
        aVar.f125559c = jM114736a;
        aVar.f125560d = jM114736a3;
        aVar.f125563g = map;
        aVar.f125564h = c17162r.f125642d;
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    static String m114738a(long j3) {
        return m114741b("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j3));
    }

    /* JADX INFO: renamed from: a */
    public static String m114739a(Map<String, String> map) {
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
    static List<C17152h> m114740a(List<C17152h> list, InterfaceC17146b.a aVar) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<C17152h> it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().m114672a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List<C17152h> list2 = aVar.f125564h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (C17152h c17152h : aVar.f125564h) {
                    if (!treeSet.contains(c17152h.m114672a())) {
                        arrayList.add(c17152h);
                    }
                }
            }
        } else if (!aVar.f125563g.isEmpty()) {
            for (Map.Entry<String, String> entry : aVar.f125563g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new C17152h(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static SimpleDateFormat m114741b(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }
}
