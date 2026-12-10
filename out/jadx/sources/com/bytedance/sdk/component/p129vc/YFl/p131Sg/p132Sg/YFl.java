package com.bytedance.sdk.component.p129vc.YFl.p131Sg.p132Sg;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.C6166vc;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.DSW;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class YFl {
    private static String AlY() {
        return DSW.f64746Sg + "/ad_log_event/";
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57554Sg() {
        if (qsH.DSW().m57661vc() == null) {
            return;
        }
        try {
            ContentResolver contentResolverM57555tN = m57555tN();
            if (contentResolverM57555tN != null) {
                contentResolverM57555tN.getType(Uri.parse(AlY() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void YFl() {
        if (qsH.DSW().m57661vc() == null) {
            return;
        }
        try {
            ContentResolver contentResolverM57555tN = m57555tN();
            if (contentResolverM57555tN != null) {
                contentResolverM57555tN.getType(Uri.parse(AlY() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void YFl(com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl) {
        if (yFl == null) {
            return;
        }
        try {
            ContentResolver contentResolverM57555tN = m57555tN();
            if (contentResolverM57555tN != null) {
                contentResolverM57555tN.getType(Uri.parse(AlY() + "adLogDispatch?event=" + C6166vc.YFl(yFl.mo57534vc())));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public static void YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverM57555tN = m57555tN();
            if (contentResolverM57555tN != null) {
                contentResolverM57555tN.getType(Uri.parse(AlY() + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }

    public static void YFl(String str, List<String> list, boolean z2) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(C6166vc.YFl(it.next()));
                sb.append(StringUtils.COMMA);
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(C6166vc.YFl(sb.toString())) + "&replace=" + String.valueOf(z2);
            ContentResolver contentResolverM57555tN = m57555tN();
            if (contentResolverM57555tN != null) {
                contentResolverM57555tN.getType(Uri.parse(AlY() + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: tN */
    private static ContentResolver m57555tN() {
        try {
            if (qsH.DSW().m57661vc() != null) {
                return qsH.DSW().m57661vc().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
