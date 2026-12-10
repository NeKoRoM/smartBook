package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dd */
/* JADX INFO: loaded from: classes3.dex */
public final class C13081dd extends C13078da {
    /* JADX INFO: renamed from: ﻐ */
    public static <E extends View> E m92344(List<Object> list) {
        return (E) C13269kd.m93287((View) C13078da.m92277(list, 0, View.class), (Class) C13078da.m92277(list, 1, Class.class), ((Boolean) C13078da.m92277(list, 2, Boolean.class)).booleanValue());
    }

    /* JADX INFO: renamed from: ﻛ */
    public static WebView m92345(List<Object> list) {
        int iIntValue;
        Activity activity = (Activity) C13078da.m92277(list, 0, Activity.class);
        List arrayList = new ArrayList();
        String str = null;
        if (list.size() > 1) {
            iIntValue = ((Integer) C13078da.m92277(list, 1, Integer.class)).intValue();
            if (list.size() > 2) {
                str = (String) C13078da.m92277(list, 2, String.class);
                if (list.size() > 3) {
                    arrayList = (List) C13078da.m92277(list, 3, List.class);
                }
            }
        } else {
            iIntValue = -1;
        }
        return (WebView) C13269kd.m93277(activity, WebView.class, iIntValue, arrayList, str);
    }

    /* JADX INFO: renamed from: ﾇ */
    public static View m92346(List<Object> list) {
        return C13269kd.m93280((Activity) C13078da.m92277(list, 0, Activity.class));
    }

    /* JADX INFO: renamed from: ﾒ */
    public static boolean m92347(List<Object> list) {
        return C13269kd.m93289((View) C13078da.m92277(list, 0, View.class));
    }
}
