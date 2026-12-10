package com.bytedance.sdk.component.p129vc.YFl.p131Sg.p132Sg;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.p129vc.YFl.AlY;
import com.bytedance.sdk.component.p129vc.YFl.AlY.YFl;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.C6166vc;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.DSW;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import com.json.sdk.controller.InterfaceC14040f;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.Sg.Sg.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C6150Sg {
    public static InterfaceC6173vc YFl;

    private static String AlY() {
        return DSW.f64746Sg + "/ad_log_event/";
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57552Sg() {
        if (qsH.DSW().m57661vc() == null) {
            return;
        }
        try {
            InterfaceC6173vc interfaceC6173vcYFl = YFl(qsH.DSW().m57661vc());
            if (interfaceC6173vcYFl != null) {
                interfaceC6173vcYFl.YFl(Uri.parse(AlY() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    public static InterfaceC6173vc YFl(Context context) {
        try {
            if (YFl == null) {
                YFl = qsH.DSW().rkt().mo57695eT();
            }
        } catch (Exception unused) {
        }
        return YFl;
    }

    public static void YFl() {
        if (qsH.DSW().m57661vc() == null) {
            return;
        }
        try {
            InterfaceC6173vc interfaceC6173vcYFl = YFl(qsH.DSW().m57661vc());
            if (interfaceC6173vcYFl != null) {
                interfaceC6173vcYFl.YFl(Uri.parse(AlY() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void YFl(YFl yFl) {
        if (yFl == null) {
            return;
        }
        try {
            InterfaceC6173vc interfaceC6173vcYFl = YFl(qsH.DSW().m57661vc());
            if (interfaceC6173vcYFl != null) {
                interfaceC6173vcYFl.YFl(Uri.parse(AlY() + "adLogDispatch?event=" + C6166vc.YFl(yFl.mo57534vc())));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public static void YFl(String str, List<String> list, boolean z2, int i3, String str2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(C6166vc.YFl(it.next()));
                sb.append(StringUtils.COMMA);
            }
            String str3 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(C6166vc.YFl(sb.toString())) + "&replace=" + String.valueOf(z2) + "&urlType=" + String.valueOf(i3) + "&adId=" + str2;
            InterfaceC6173vc interfaceC6173vcYFl = YFl(qsH.DSW().m57661vc());
            if (interfaceC6173vcYFl != null) {
                interfaceC6173vcYFl.YFl(Uri.parse(AlY() + "trackAdUrl" + str3));
            }
        } catch (Throwable unused) {
        }
    }

    public static void YFl(String str, boolean z2) {
        if (qsH.DSW().rkt().mo57699vc() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        try {
            InterfaceC6173vc interfaceC6173vcYFl = YFl(qsH.DSW().m57661vc());
            if (interfaceC6173vcYFl != null) {
                interfaceC6173vcYFl.YFl(Uri.parse(AlY() + "trackAdFailed?did=" + String.valueOf(str) + "&triggerOnInit=" + z2));
            }
        } catch (Throwable unused) {
        }
    }

    public int YFl(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public int YFl(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Cursor YFl(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public Uri YFl(Uri uri, ContentValues contentValues) {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    public String YFl(Uri uri) {
        int i3;
        YFl yFlM57540tN;
        byte b3 = 2;
        String str = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)[2];
        str.hashCode();
        switch (str.hashCode()) {
            case -482705237:
                if (str.equals("trackAdFailed")) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
                break;
            case -171493183:
                if (str.equals("adLogStart")) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
                break;
            case 964299715:
                if (!str.equals("adLogStop")) {
                    b3 = -1;
                }
                break;
            case 1025736635:
                if (str.equals("adLogDispatch")) {
                    b3 = 3;
                } else {
                    b3 = -1;
                }
                break;
            case 1131732929:
                if (str.equals("trackAdUrl")) {
                    b3 = 4;
                } else {
                    b3 = -1;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                com.bytedance.sdk.component.p129vc.YFl.p136vc.YFl.YFl().YFl(uri.getQueryParameter("did"), uri.getBooleanQueryParameter("triggerOnInit", false));
                break;
            case 1:
                qsH.DSW().NjR();
                break;
            case 2:
                qsH.DSW().m57656eT();
                break;
            case 3:
                String queryParameter = uri.getQueryParameter(NotificationCompat.CATEGORY_EVENT);
                if (!TextUtils.isEmpty(queryParameter) && (yFlM57540tN = com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.YFl.m57540tN(C6166vc.m57644Sg(queryParameter))) != null) {
                    AlY.YFl.YFl(yFlM57540tN);
                    break;
                }
                break;
            case 4:
                try {
                    String queryParameter2 = uri.getQueryParameter("did");
                    boolean zBooleanValue = Boolean.valueOf(uri.getQueryParameter("replace")).booleanValue();
                    String queryParameter3 = uri.getQueryParameter("track");
                    String queryParameter4 = uri.getQueryParameter("urlType");
                    String queryParameter5 = uri.getQueryParameter(InterfaceC14040f.b.f103168c);
                    String[] strArrSplit = C6166vc.m57644Sg(queryParameter3).split(StringUtils.COMMA);
                    if (strArrSplit.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : strArrSplit) {
                            String strM57644Sg = C6166vc.m57644Sg(str2);
                            if (!TextUtils.isEmpty(strM57644Sg)) {
                                arrayList.add(strM57644Sg);
                            }
                        }
                        try {
                            i3 = TextUtils.isEmpty(queryParameter4) ? 0 : Integer.parseInt(queryParameter4);
                        } catch (Exception unused) {
                            i3 = 0;
                        }
                        com.bytedance.sdk.component.p129vc.YFl.p136vc.YFl.YFl().YFl(queryParameter2, arrayList, zBooleanValue, null, i3, queryParameter5);
                    }
                } catch (Throwable unused2) {
                    return null;
                }
                break;
        }
        return null;
    }

    /* JADX INFO: renamed from: tN */
    public String m57553tN() {
        return "ad_log_event";
    }
}
