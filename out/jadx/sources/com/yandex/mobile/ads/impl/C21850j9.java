package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21850j9 {

    /* JADX INFO: renamed from: a */
    private static final long f154106a = (long) (Math.floor(Math.random() * 4294967295L) + ((double) 1));

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f154107b = 0;

    /* JADX INFO: renamed from: a */
    public static long m137709a() {
        return f154106a;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static Bitmap m137710a(@NotNull String data) {
        Intrinsics.m151744j(data, "data");
        try {
            String strSubstring = data.substring(StringsKt.m158035k0(data, StringUtils.COMMA, 0, false, 6, null) + 1);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            if (strSubstring.length() <= 0) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> String m137711a(T t2) {
        String string = t2 != null ? t2.toString() : null;
        return string == null ? "" : string;
    }

    /* JADX INFO: renamed from: a */
    private static String m137712a(String str, Map map) {
        if (map == null) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            Uri uri = Uri.parse("?" + ((String) entry.getKey()) + C14170v8.i.f104242b + ((String) entry.getValue()));
            for (String str2 : uri.getQueryParameterNames()) {
                builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final ArrayList m137713a(@NotNull C21976l7 adResponse, @Nullable Map map) {
        lr1 lr1Var;
        Intrinsics.m151744j(adResponse, "adResponse");
        List<String> listM138423l = adResponse.m138423l();
        List<Long> listM138417f = adResponse.m138417f();
        List<Integer> listM138428q = adResponse.m138428q();
        ArrayList arrayList = new ArrayList();
        if (listM138423l != null && listM138417f != null && listM138428q != null) {
            int size = listM138423l.size();
            int i3 = 0;
            while (i3 < size) {
                String url = m137712a(listM138423l.get(i3), map);
                long jLongValue = listM138417f.size() > i3 ? listM138417f.get(i3).longValue() : 0L;
                int iIntValue = listM138428q.size() > i3 ? listM138428q.get(i3).intValue() : 0;
                Intrinsics.m151744j(url, "url");
                if (StringsKt.m158007W(url, "/rtbcount/", false, 2, null)) {
                    lr1Var = lr1.f155222c;
                } else {
                    lr1Var = StringsKt.m158007W(url, "/count/", false, 2, null) ? lr1.f155221b : lr1.f155223d;
                }
                arrayList.add(new kr1(iIntValue, jLongValue, lr1Var, url));
                i3++;
            }
        }
        return arrayList;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m137714a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            return qb2.m140028a(context) != null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m137715a(@Nullable InterfaceC21875jm interfaceC21875jm) {
        return interfaceC21875jm == null || interfaceC21875jm.mo134462a();
    }
}
