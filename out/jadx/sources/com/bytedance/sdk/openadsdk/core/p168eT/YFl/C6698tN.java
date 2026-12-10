package com.bytedance.sdk.openadsdk.core.p168eT.YFl;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.multipro.YFl.YFl;
import com.bytedance.sdk.openadsdk.multipro.aidl.C6884tN;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.YFl.tN */
/* JADX INFO: loaded from: classes10.dex */
public class C6698tN {

    /* JADX INFO: renamed from: Sg */
    private static volatile C6698tN f66541Sg = null;
    public static int YFl = 20;

    /* JADX INFO: renamed from: tN */
    private final Object f66542tN = new Object();
    private final LruCache<String, YFl> AlY = new LruCache<String, YFl>(YFl) { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.tN.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, YFl yFl) {
            return 1;
        }
    };

    private C6698tN() {
    }

    public static String AlY() {
        return "ALTER TABLE ugen_template ADD COLUMN rit TEXT ";
    }

    /* JADX INFO: renamed from: Sg */
    private void m59131Sg(String str) {
        if (!TextUtils.isEmpty(str) && this.AlY.size() > 0) {
            synchronized (this.f66542tN) {
                this.AlY.remove(str);
            }
        }
    }

    public static C6698tN YFl() {
        if (f66541Sg == null) {
            synchronized (C6698tN.class) {
                try {
                    if (f66541Sg == null) {
                        f66541Sg = new C6698tN();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f66541Sg;
    }

    /* JADX INFO: renamed from: tN */
    public static String m59132tN() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }

    /* JADX INFO: renamed from: Sg */
    List<YFl> m59133Sg() {
        ArrayList arrayList = new ArrayList();
        C6884tN c6884tN = new C6884tN(YFl.YFl(C6707lG.YFl(), "ugen_template", null, null, null, null, null, null));
        try {
            if (c6884tN.moveToFirst()) {
                do {
                    int columnIndex = c6884tN.getColumnIndex("id");
                    int columnIndex2 = c6884tN.getColumnIndex("md5");
                    int columnIndex3 = c6884tN.getColumnIndex("url");
                    int columnIndex4 = c6884tN.getColumnIndex("data");
                    int columnIndex5 = c6884tN.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = c6884tN.getColumnIndex("rit");
                        String string = columnIndex6 != -1 ? c6884tN.getString(columnIndex6) : null;
                        String string2 = c6884tN.getString(columnIndex);
                        String string3 = c6884tN.getString(columnIndex2);
                        String string4 = c6884tN.getString(columnIndex3);
                        YFl YFl2 = new YFl().YFl(string2).m59124Sg(string3).m59126tN(string4).AlY(c6884tN.getString(columnIndex4)).m59129wN(string).YFl(Long.valueOf(c6884tN.getLong(columnIndex5)));
                        arrayList.add(YFl2);
                        synchronized (this.f66542tN) {
                            this.AlY.put(string2, YFl2);
                        }
                    }
                } while (c6884tN.moveToNext());
            }
        } catch (Throwable th) {
            try {
                YoT.YFl("UGTmplDbHelper", "getUgenTemplate error", th);
            } finally {
                c6884tN.close();
            }
        }
        return arrayList;
    }

    YFl YFl(String str, String str2) {
        YFl yFl;
        YFl YFl2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f66542tN) {
            yFl = this.AlY.get(str);
        }
        if (yFl != null) {
            if (TextUtils.equals(str2, yFl.m59125Sg())) {
                return yFl;
            }
            m59131Sg(str2);
            return null;
        }
        C6884tN c6884tN = new C6884tN(YFl.YFl(C6707lG.YFl(), "ugen_template", null, "id=? AND md5=?", new String[]{str, str2}, null, null, null));
        try {
            if (c6884tN.moveToFirst()) {
                do {
                    int columnIndex = c6884tN.getColumnIndex("id");
                    int columnIndex2 = c6884tN.getColumnIndex("md5");
                    int columnIndex3 = c6884tN.getColumnIndex("url");
                    int columnIndex4 = c6884tN.getColumnIndex("data");
                    int columnIndex5 = c6884tN.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = c6884tN.getColumnIndex("rit");
                        String string = c6884tN.getString(columnIndex);
                        String string2 = c6884tN.getString(columnIndex2);
                        String string3 = c6884tN.getString(columnIndex3);
                        String string4 = c6884tN.getString(columnIndex4);
                        if (TextUtils.isEmpty(string4)) {
                            c6884tN.close();
                            return null;
                        }
                        YFl2 = new YFl().YFl(string).m59124Sg(string2).AlY(string4).m59126tN(string3).m59129wN(columnIndex6 != -1 ? c6884tN.getString(columnIndex6) : null).YFl(Long.valueOf(c6884tN.getLong(columnIndex5)));
                        synchronized (this.f66542tN) {
                            this.AlY.put(string, YFl2);
                        }
                    }
                    c6884tN.close();
                    return null;
                } while (c6884tN.moveToNext());
                c6884tN.close();
                return YFl2;
            }
        } catch (Throwable th) {
            try {
                YoT.YFl("UGTmplDbHelper", "getGgenTemplate error", th);
            } finally {
                c6884tN.close();
            }
        }
        return null;
    }

    Set<YFl> YFl(String str) {
        YFl yFl;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        C6884tN c6884tN = new C6884tN(YFl.YFl(C6707lG.YFl(), "ugen_template", null, "rit=?", new String[]{str}, null, null, null));
        try {
            if (c6884tN.moveToFirst()) {
                do {
                    int columnIndex = c6884tN.getColumnIndex("id");
                    if (columnIndex != -1) {
                        String string = c6884tN.getString(columnIndex);
                        if (!TextUtils.isEmpty(string)) {
                            synchronized (this.f66542tN) {
                                yFl = this.AlY.get(string);
                            }
                            if (yFl != null) {
                                hashSet.add(yFl);
                            } else {
                                YFl yFl2 = new YFl();
                                int columnIndex2 = c6884tN.getColumnIndex("data");
                                if (columnIndex2 != -1) {
                                    String string2 = c6884tN.getString(columnIndex2);
                                    if (!TextUtils.isEmpty(string2)) {
                                        yFl2.AlY(string2);
                                        yFl2.YFl(string);
                                        yFl2.m59129wN(str);
                                        int columnIndex3 = c6884tN.getColumnIndex("md5");
                                        int columnIndex4 = c6884tN.getColumnIndex("url");
                                        int columnIndex5 = c6884tN.getColumnIndex("update_time");
                                        if (columnIndex3 != -1) {
                                            yFl2.m59124Sg(c6884tN.getString(columnIndex3));
                                        }
                                        if (columnIndex4 != -1) {
                                            yFl2.m59126tN(c6884tN.getString(columnIndex4));
                                        }
                                        if (columnIndex5 != -1) {
                                            yFl2.YFl(Long.valueOf(c6884tN.getLong(columnIndex5)));
                                        }
                                        hashSet.add(yFl2);
                                        synchronized (this.f66542tN) {
                                            this.AlY.put(string, yFl2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } while (c6884tN.moveToNext());
            }
        } catch (Throwable th) {
            try {
                YoT.YFl("UGTmplDbHelper", "getUgenTemplateFormRit error", th);
            } finally {
                c6884tN.close();
            }
        }
        return hashSet;
    }

    void YFl(YFl yFl) {
        if (yFl == null || TextUtils.isEmpty(yFl.YFl())) {
            return;
        }
        C6884tN c6884tN = new C6884tN(YFl.YFl(C6707lG.YFl(), "ugen_template", null, "id=?", new String[]{yFl.YFl()}, null, null, null));
        boolean z2 = c6884tN.getCount() > 0;
        try {
            c6884tN.close();
        } catch (Throwable unused) {
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", yFl.YFl());
        contentValues.put("md5", yFl.m59125Sg());
        contentValues.put("url", yFl.m59127tN());
        contentValues.put("data", yFl.m59130wN());
        contentValues.put("rit", yFl.m59128vc());
        contentValues.put("update_time", yFl.AlY());
        if (z2) {
            YFl.YFl(C6707lG.YFl(), "ugen_template", contentValues, "id=?", new String[]{yFl.YFl()});
        } else {
            YFl.YFl(C6707lG.YFl(), "ugen_template", contentValues);
        }
        synchronized (this.f66542tN) {
            this.AlY.put(yFl.YFl(), yFl);
        }
    }

    void YFl(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (String str : strArr) {
                m59131Sg(str);
                YFl.YFl(C6707lG.YFl(), "ugen_template", "id=?", new String[]{str});
            }
        }
    }
}
