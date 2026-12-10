package com.json.adqualitysdk.sdk.p209i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cs */
/* JADX INFO: loaded from: classes12.dex */
public final class C13069cs extends C13078da {
    /* JADX INFO: renamed from: ﻐ */
    public static C13195hj.b m92200() {
        C13203hr.m92755().m92758();
        return C13200ho.m92737();
    }

    /* JADX INFO: renamed from: ﻐ */
    public static Field m92201(List<Object> list) {
        return C13203hr.m92755().m92758().m92745((Class) C13078da.m92277(list, 0, Class.class), (String) C13078da.m92277(list, 1, String.class));
    }

    /* JADX INFO: renamed from: ﻛ */
    public static Field m92202(List<Object> list) {
        if (!(list.get(0) instanceof Class)) {
            Object objM92277 = C13078da.m92277(list, 0, Object.class);
            return C13203hr.m92755().m92758().m92742(objM92277.getClass(), (Class) C13078da.m92277(list, 1, Class.class));
        }
        Class cls = (Class) C13078da.m92277(list, 0, Class.class);
        if (list.get(1) instanceof Class) {
            return C13203hr.m92755().m92758().m92742(cls, (Class) C13078da.m92277(list, 1, Class.class));
        }
        return C13203hr.m92755().m92758().m92744(cls, (C13195hj) C13078da.m92277(list, 1, C13195hj.class));
    }

    /* JADX INFO: renamed from: ｋ */
    public static Field m92203(List<Object> list) {
        return C13203hr.m92755().m92758().m92744((Class) C13078da.m92277(list, 0, Class.class), (C13195hj) C13078da.m92277(list, 1, C13195hj.class));
    }

    /* JADX INFO: renamed from: ﾒ */
    public static List<Field> m92204(List<Object> list) {
        if (!(list.get(0) instanceof Class)) {
            Object objM92277 = C13078da.m92277(list, 0, Object.class);
            boolean zBooleanValue = list.size() > 1 ? ((Boolean) C13078da.m92277(list, 1, Boolean.class)).booleanValue() : false;
            C13203hr.m92755().m92758();
            Field[] fieldArrM92740 = C13200ho.m92740(objM92277.getClass(), zBooleanValue, -1, null);
            if (fieldArrM92740 != null) {
                return Arrays.asList(fieldArrM92740);
            }
        } else if (list.size() > 1) {
            return C13203hr.m92755().m92758().m92743((Class) C13078da.m92277(list, 0, Class.class), (C13195hj) C13078da.m92277(list, 1, C13195hj.class));
        }
        return new ArrayList();
    }
}
