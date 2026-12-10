package com.json.adqualitysdk.sdk.p209i;

import android.os.Process;
import android.widget.ExpandableListView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.da */
/* JADX INFO: loaded from: classes12.dex */
public class C13078da {

    /* JADX INFO: renamed from: ﻐ */
    private static long f97766 = 7534770081518769207L;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97767 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f97768 = 1;

    /* JADX INFO: renamed from: ﻐ */
    public static <T> T m92277(List<Object> list, int i3, Class<T> cls) {
        T t2 = (T) list.get(i3);
        if (t2 != null) {
            f97767 = (f97768 + 11) % 128;
            if (!cls.isAssignableFrom(t2.getClass())) {
                StringBuilder sb = new StringBuilder();
                sb.append(m92278("鱤เ箑鰧ᝏ\uda16펑殄쳗⬧苻\udaad㶽篜㇃ल", -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
                sb.append(t2.getClass().getName());
                sb.append(m92278("㋓证旲㋳ㆁ徂췳䴄", (Process.myTid() >> 22) + 1).intern());
                sb.append(cls.getName());
                throw new ClassCastException(sb.toString());
            }
        }
        int i4 = f97767 + 107;
        f97768 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return t2;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92278(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f97766, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f97766));
                        C13212i.f98521++;
                    } else {
                        str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ */
    protected static List<Object> m92279(List<Object> list, int i3) {
        List<Object> arrayList = new ArrayList<>();
        if (list.size() > i3 && m92280(list, i3, List.class)) {
            arrayList = (List) m92277(list, i3, List.class);
            f97768 = (f97767 + 23) % 128;
        }
        int i4 = f97768 + 51;
        f97767 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ */
    protected static <T> boolean m92280(List<Object> list, int i3, Class<T> cls) {
        Object obj = list.get(i3);
        if (obj != null) {
            int i4 = f97767 + 27;
            f97768 = i4 % 128;
            int i5 = i4 % 2;
            Class<?> cls2 = obj.getClass();
            if (i5 == 0) {
                cls.isAssignableFrom(cls2);
                throw null;
            }
            if (!cls.isAssignableFrom(cls2)) {
                return false;
            }
        }
        f97767 = (f97768 + 81) % 128;
        return true;
    }
}
