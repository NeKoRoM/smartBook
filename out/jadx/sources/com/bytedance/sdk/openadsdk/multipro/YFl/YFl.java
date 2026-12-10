package com.bytedance.sdk.openadsdk.multipro.YFl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6822wN;
import com.bytedance.sdk.openadsdk.multipro.AlY;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.BinderC6882vc;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private static final ConcurrentHashMap<String, Object> f67181Sg = new ConcurrentHashMap<>();
    public static InterfaceC6173vc YFl;

    public static int YFl(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            synchronized (YFl(str)) {
                try {
                    try {
                        if (!C6863Sg.m59812tN()) {
                            return C6822wN.YFl(context).YFl().YFl(str, contentValues, str2, strArr);
                        }
                        InterfaceC6173vc interfaceC6173vcYFl = YFl(context);
                        if (interfaceC6173vcYFl != null) {
                            return interfaceC6173vcYFl.YFl(Uri.parse(YFl() + str), contentValues, str2, strArr);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return 0;
    }

    public static int YFl(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (YFl(str)) {
            try {
                try {
                    if (!C6863Sg.m59812tN()) {
                        return C6822wN.YFl(context).YFl().YFl(str, str2, strArr);
                    }
                    InterfaceC6173vc interfaceC6173vcYFl = YFl(context);
                    if (interfaceC6173vcYFl != null) {
                        return interfaceC6173vcYFl.YFl(Uri.parse(YFl() + str), str2, strArr);
                    }
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0002, B:4:0x0005, B:6:0x0009, B:8:0x000f, B:9:0x001f), top: B:14:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x000f A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0002, B:4:0x0005, B:6:0x0009, B:8:0x000f, B:9:0x001f), top: B:14:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x001f A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0002, B:4:0x0005, B:6:0x0009, B:8:0x000f, B:9:0x001f), top: B:14:0x0002 }] */
    public static InterfaceC6173vc YFl(Context context) {
        if (context == null) {
            try {
                C6707lG.YFl();
                if (YFl == null) {
                    if (C6863Sg.m59812tN()) {
                        YFl = InterfaceC6173vc.YFl.YFl(com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl().YFl(5));
                    } else {
                        YFl = BinderC6882vc.m59827Sg();
                    }
                }
            } catch (Throwable unused) {
                Sco.qsH("binder error");
            }
        } else if (YFl == null) {
            if (C6863Sg.m59812tN()) {
                YFl = InterfaceC6173vc.YFl.YFl(com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl().YFl(5));
            } else {
                YFl = BinderC6882vc.m59827Sg();
            }
        }
        return YFl;
    }

    private static Object YFl(String str) {
        Object obj;
        ConcurrentHashMap<String, Object> concurrentHashMap = f67181Sg;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 != null) {
            return obj2;
        }
        synchronized (YFl.class) {
            try {
                obj = concurrentHashMap.get(str);
                if (obj == null) {
                    obj = new Object();
                    concurrentHashMap.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    private static String YFl() {
        return AlY.f67175Sg + "/t_db/ttopensdk.db/";
    }

    public static Map<String, List<String>> YFl(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (YFl(str)) {
            try {
                try {
                    if (!C6863Sg.m59812tN()) {
                        return YFl(C6822wN.YFl(context).YFl().YFl(str, strArr, str2, strArr2, str3, str4, str5));
                    }
                    InterfaceC6173vc interfaceC6173vcYFl = YFl(context);
                    if (interfaceC6173vcYFl != null) {
                        return interfaceC6173vcYFl.YFl(Uri.parse(YFl() + str), strArr, str2, strArr2, str5);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static Map<String, List<String>> YFl(Cursor cursor) {
        HashMap map = new HashMap();
        if (cursor != null) {
            try {
                String[] columnNames = cursor.getColumnNames();
                while (cursor.getCount() > 0 && cursor.moveToNext()) {
                    for (String str : columnNames) {
                        if (!map.containsKey(str)) {
                            map.put(str, new LinkedList());
                        }
                        ((List) map.get(str)).add(cursor.getString(cursor.getColumnIndex(str)));
                    }
                }
            } catch (Throwable unused) {
            }
            cursor.close();
        }
        return map;
    }

    public static void YFl(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (YFl(str)) {
            try {
                try {
                    if (!C6863Sg.m59812tN()) {
                        C6822wN.YFl(context).YFl().YFl(str, (String) null, contentValues);
                        return;
                    }
                    InterfaceC6173vc interfaceC6173vcYFl = YFl(context);
                    if (interfaceC6173vcYFl != null) {
                        interfaceC6173vcYFl.YFl(Uri.parse(YFl() + str), contentValues);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable unused) {
            }
        }
    }
}
