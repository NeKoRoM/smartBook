package com.json.adqualitysdk.sdk.p209i;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cx */
/* JADX INFO: loaded from: classes8.dex */
public final class C13074cx extends C13078da {
    /* JADX INFO: renamed from: ﻛ */
    public static Object m92264(List<Object> list) {
        Object objM92277;
        Class<?> cls;
        C13195hj c13195hj;
        Object objM92278;
        C13195hj c13195hj2;
        Object objM92279;
        int size = list.size();
        Object objM922710 = null;
        Class<?> cls2 = null;
        if (size != 2) {
            if (size == 3) {
                if (list.get(0) instanceof Class) {
                    cls = (Class) C13078da.m92277(list, 0, Class.class);
                    if (list.get(1) instanceof C13195hj) {
                        c13195hj2 = (C13195hj) C13078da.m92277(list, 1, C13195hj.class);
                        objM92279 = C13078da.m92277(list, 2, Object.class);
                    } else {
                        objM92277 = C13078da.m92277(list, 1, Object.class);
                        c13195hj = (C13195hj) C13078da.m92277(list, 2, C13195hj.class);
                    }
                } else {
                    objM922710 = C13078da.m92277(list, 0, Object.class);
                    cls = objM922710.getClass();
                    c13195hj2 = (C13195hj) C13078da.m92277(list, 1, C13195hj.class);
                    objM92279 = C13078da.m92277(list, 2, Object.class);
                }
                Class<?> cls3 = cls;
                objM92278 = objM92279;
                c13195hj = c13195hj2;
                objM92277 = objM922710;
                cls2 = cls3;
            } else if (size != 4) {
                c13195hj = null;
                objM92278 = null;
                objM92277 = null;
            } else {
                cls2 = (Class) C13078da.m92277(list, 0, Class.class);
                Object objM922711 = C13078da.m92277(list, 1, Object.class);
                C13195hj c13195hj3 = (C13195hj) C13078da.m92277(list, 2, C13195hj.class);
                objM92278 = C13078da.m92277(list, 3, Object.class);
                c13195hj = c13195hj3;
                objM92277 = objM922711;
            }
            C13203hr.m92755().m92757();
            return C13209hx.m92835(cls2, objM92277, c13195hj, objM92278);
        }
        if (list.get(0) instanceof Class) {
            cls = (Class) C13078da.m92277(list, 0, Class.class);
            objM92277 = null;
        } else {
            Object objM922712 = C13078da.m92277(list, 0, Object.class);
            if (objM922712 != null) {
                objM92277 = objM922712;
                cls = objM922712.getClass();
            } else {
                objM92277 = objM922712;
                cls = null;
            }
        }
        c13195hj = (C13195hj) C13078da.m92277(list, 1, C13195hj.class);
        cls2 = cls;
        objM92278 = null;
        C13203hr.m92755().m92757();
        return C13209hx.m92835(cls2, objM92277, c13195hj, objM92278);
    }

    /* JADX INFO: renamed from: ｋ */
    public static List<Object> m92265(List<Object> list) {
        Object objM92277;
        C13195hj c13195hj;
        Class<?> cls;
        int size = list.size();
        Class<?> cls2 = null;
        cls2 = null;
        Object objM92278 = null;
        if (size == 2) {
            if (list.get(0) instanceof Class) {
                cls2 = (Class) C13078da.m92277(list, 0, Class.class);
                objM92277 = null;
            } else {
                objM92277 = C13078da.m92277(list, 0, Object.class);
                if (objM92277 != null) {
                    cls2 = objM92277.getClass();
                }
            }
            c13195hj = (C13195hj) C13078da.m92277(list, 1, C13195hj.class);
        } else if (size != 3) {
            c13195hj = null;
            objM92277 = null;
        } else {
            if (list.get(0) instanceof Class) {
                cls = (Class) C13078da.m92277(list, 0, Class.class);
                if (list.get(1) instanceof C13195hj) {
                    c13195hj = (C13195hj) C13078da.m92277(list, 1, C13195hj.class);
                } else {
                    objM92278 = C13078da.m92277(list, 1, Object.class);
                    c13195hj = (C13195hj) C13078da.m92277(list, 2, C13195hj.class);
                }
            } else {
                objM92278 = C13078da.m92277(list, 0, Object.class);
                cls = objM92278.getClass();
                c13195hj = (C13195hj) C13078da.m92277(list, 1, C13195hj.class);
            }
            Object obj = objM92278;
            cls2 = cls;
            objM92277 = obj;
        }
        C13203hr.m92755().m92757();
        return C13209hx.m92842(cls2, objM92277, c13195hj);
    }

    /* JADX INFO: renamed from: ﾇ */
    public static C13067cq.a m92266(List<Object> list) {
        return new C13067cq.a((List) C13078da.m92277(list, 0, List.class), ((Integer) C13078da.m92277(list, 1, Integer.class)).intValue());
    }

    /* JADX INFO: renamed from: ﾒ */
    public static String m92267(List<Object> list) {
        if (list.get(0) instanceof Class) {
            return C13203hr.m92755().m92757().m92851((Class) C13078da.m92277(list, 0, Class.class), (String) C13078da.m92277(list, 1, String.class));
        }
        Object objM92277 = C13078da.m92277(list, 0, Object.class);
        if (list.get(1) instanceof List) {
            return C13203hr.m92755().m92757().m92857(objM92277, new JSONArray((Collection) C13078da.m92277(list, 1, List.class)));
        }
        if (list.get(1) instanceof JSONArray) {
            return C13203hr.m92755().m92757().m92857(objM92277, (JSONArray) C13078da.m92277(list, 1, JSONArray.class));
        }
        return C13203hr.m92755().m92757().m92856(objM92277, (String) C13078da.m92277(list, 1, String.class));
    }

    /* JADX INFO: renamed from: ﻐ */
    public final List<InterfaceC13204hs> m92268(final C13094dq c13094dq, final C13059ci c13059ci, List<Object> list) {
        Object objM92277 = C13078da.m92277(list, 0, Object.class);
        final C13067cq c13067cq = (C13067cq) C13078da.m92277(list, 1, C13067cq.class);
        final List<Object> listM92279 = C13078da.m92279(list, 2);
        if (c13067cq == null) {
            return null;
        }
        return C13203hr.m92755().m92757().m92852(objM92277, c13067cq.m92191(new InterfaceC13207hv() { // from class: com.ironsource.adqualitysdk.sdk.i.cx.5
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13207hv
            /* JADX INFO: renamed from: ｋ */
            public final boolean mo92272(InterfaceC13204hs interfaceC13204hs) {
                return c13067cq.m92192().m92114(interfaceC13204hs, c13094dq, c13059ci, listM92279);
            }
        }));
    }

    /* JADX INFO: renamed from: ﻛ */
    public final Object m92269(C13094dq c13094dq, C13059ci c13059ci, List<Object> list) {
        InterfaceC13204hs interfaceC13204hsM92271 = m92271(c13094dq, c13059ci, list);
        if (interfaceC13204hsM92271 != null) {
            return interfaceC13204hsM92271.mo92760();
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ */
    public final List<Object> m92270(C13094dq c13094dq, C13059ci c13059ci, List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC13204hs interfaceC13204hs : m92268(c13094dq, c13059ci, list)) {
            if (interfaceC13204hs != null) {
                arrayList.add(interfaceC13204hs.mo92760());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final <T> InterfaceC13204hs<T> m92271(final C13094dq c13094dq, final C13059ci c13059ci, List<Object> list) {
        Object objM92277 = C13078da.m92277(list, 0, Object.class);
        final C13067cq c13067cq = (C13067cq) C13078da.m92277(list, 1, C13067cq.class);
        final List<Object> listM92279 = C13078da.m92279(list, 2);
        if (c13067cq == null) {
            return null;
        }
        return C13203hr.m92755().m92757().m92854(objM92277, c13067cq.m92191(new InterfaceC13207hv() { // from class: com.ironsource.adqualitysdk.sdk.i.cx.3
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13207hv
            /* JADX INFO: renamed from: ｋ */
            public final boolean mo92272(InterfaceC13204hs interfaceC13204hs) {
                return c13067cq.m92192().m92114(interfaceC13204hs, c13094dq, c13059ci, listM92279);
            }
        }));
    }
}
