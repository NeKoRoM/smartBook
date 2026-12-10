package com.json.adqualitysdk.sdk.p209i;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cw */
/* JADX INFO: loaded from: classes12.dex */
public final class C13073cw extends C13078da {
    /* JADX INFO: renamed from: ﻐ */
    public static int m92260(List<Object> list) {
        return C13267kb.m93248((String) C13078da.m92277(list, 0, String.class), (String) C13078da.m92277(list, 1, String.class));
    }

    /* JADX INFO: renamed from: ｋ */
    public static List<String> m92261(List<Object> list) {
        String str = (String) C13078da.m92277(list, 0, String.class);
        return list.get(1) instanceof String ? C13267kb.m93242(str, (String) C13078da.m92277(list, 1, String.class)) : C13267kb.m93246(str, new JSONArray((Collection) C13078da.m92277(list, 1, List.class)));
    }

    /* JADX INFO: renamed from: ﾇ */
    public static List<String> m92262(List<Object> list) {
        return C13203hr.m92755().m92757().m92853(C13078da.m92277(list, 0, Object.class), (List<String>) C13078da.m92277(list, 1, List.class), ((Integer) C13078da.m92277(list, 2, Integer.class)).intValue());
    }

    /* JADX INFO: renamed from: ﾒ */
    public static String m92263(List<Object> list) {
        String str = (String) C13078da.m92277(list, 0, String.class);
        boolean zBooleanValue = list.size() > 2 ? ((Boolean) C13078da.m92277(list, 2, Boolean.class)).booleanValue() : true;
        return list.get(1) instanceof String ? C13267kb.m93250(str, (String) C13078da.m92277(list, 1, String.class), zBooleanValue) : C13267kb.m93245(str, new JSONArray((Collection) C13078da.m92277(list, 1, List.class)), zBooleanValue);
    }
}
