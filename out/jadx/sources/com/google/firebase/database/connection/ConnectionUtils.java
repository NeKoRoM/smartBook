package com.google.firebase.database.connection;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ConnectionUtils {
    /* JADX INFO: renamed from: a */
    public static void m83927a(boolean z2) {
        m83928b(z2, "", new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public static void m83928b(boolean z2, String str, Object... objArr) {
        if (z2) {
            return;
        }
        throw new AssertionError("hardAssert failed: " + String.format(str, objArr));
    }

    /* JADX INFO: renamed from: c */
    public static Long m83929c(Object obj) {
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static String m83930d(List list) {
        if (list.isEmpty()) {
            return UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!z2) {
                sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            }
            sb.append(str);
            z2 = false;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    public static List m83931e(String str) {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, -1);
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            if (!strArrSplit[i3].isEmpty()) {
                arrayList.add(strArrSplit[i3]);
            }
        }
        return arrayList;
    }
}
