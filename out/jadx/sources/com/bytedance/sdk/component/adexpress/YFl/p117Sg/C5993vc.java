package com.bytedance.sdk.component.adexpress.YFl.p117Sg;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.bytedance.sdk.component.adexpress.YFl.YFl.YFl;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.C5998Sg;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.C6000tN;
import com.bytedance.sdk.component.utils.YoT;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.YFl.Sg.vc */
/* JADX INFO: loaded from: classes11.dex */
public class C5993vc {

    /* JADX INFO: renamed from: Sg */
    private static volatile C5993vc f64140Sg = null;
    public static int YFl = 20;

    /* JADX INFO: renamed from: wN */
    private volatile ConcurrentHashMap<String, C6000tN> f64143wN;
    private final Object AlY = new Object();

    /* JADX INFO: renamed from: vc */
    private AtomicBoolean f64142vc = new AtomicBoolean(false);
    private LruCache<String, C5998Sg> DSW = new LruCache<String, C5998Sg>(YFl) { // from class: com.bytedance.sdk.component.adexpress.YFl.Sg.vc.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, C5998Sg c5998Sg) {
            return 1;
        }
    };

    /* JADX INFO: renamed from: tN */
    private Set<String> f64141tN = Collections.synchronizedSet(new HashSet());

    private C5993vc() {
    }

    private void AlY(String str) {
        LruCache<String, C5998Sg> lruCache;
        if (TextUtils.isEmpty(str) || (lruCache = this.DSW) == null || lruCache.size() <= 0) {
            return;
        }
        synchronized (this.AlY) {
            this.DSW.remove(str);
        }
    }

    public static C5993vc YFl() {
        if (f64140Sg == null) {
            synchronized (C5993vc.class) {
                try {
                    if (f64140Sg == null) {
                        f64140Sg = new C5993vc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f64140Sg;
    }

    public static void YFl(int i3) {
        YFl = i3;
    }

    /* JADX INFO: renamed from: tN */
    public static String m57036tN() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }

    /* JADX INFO: renamed from: Sg */
    List<C5998Sg> m57037Sg() {
        if (YFl.YFl().m57047Sg() == null) {
            return null;
        }
        boolean z2 = this.f64142vc.get();
        this.f64142vc.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor cursorYFl = YFl.YFl().m57047Sg().YFl("template_diff_new", null, null, null, null, null, null);
        if (cursorYFl != null) {
            while (cursorYFl.moveToNext()) {
                try {
                    String string = cursorYFl.getString(cursorYFl.getColumnIndex("rit"));
                    String string2 = cursorYFl.getString(cursorYFl.getColumnIndex("id"));
                    String string3 = cursorYFl.getString(cursorYFl.getColumnIndex("md5"));
                    String string4 = cursorYFl.getString(cursorYFl.getColumnIndex("url"));
                    String string5 = cursorYFl.getString(cursorYFl.getColumnIndex("data"));
                    String string6 = cursorYFl.getString(cursorYFl.getColumnIndex("version"));
                    arrayList.add(new C5998Sg().YFl(string).m57063Sg(string2).m57065tN(string3).AlY(string4).m57069wN(string5).m57067vc(string6).YFl(Long.valueOf(cursorYFl.getLong(cursorYFl.getColumnIndex("update_time")))));
                    synchronized (this.AlY) {
                        this.DSW.put(string2, (C5998Sg) arrayList.get(arrayList.size() - 1));
                    }
                    this.f64141tN.add(string2);
                    if (!z2 && YFl.YFl().m57049vc() != null) {
                        if (this.f64143wN == null) {
                            this.f64143wN = new ConcurrentHashMap<>();
                        }
                        if (string2 != null && !this.f64143wN.contains(string2)) {
                            this.f64143wN.put(string2, new C6000tN(string, string2, string3));
                        }
                    }
                } catch (Throwable th) {
                    try {
                        YoT.YFl("TmplDbHelper", "getTemplate error", th);
                    } finally {
                        cursorYFl.close();
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Sg */
    Set<String> m57038Sg(String str) {
        if (!TextUtils.isEmpty(str) && YFl.YFl().m57047Sg() != null) {
            HashSet hashSet = new HashSet();
            Cursor cursorYFl = YFl.YFl().m57047Sg().YFl("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
            if (cursorYFl != null) {
                try {
                    try {
                        if (cursorYFl.moveToFirst()) {
                            do {
                                hashSet.add(cursorYFl.getString(cursorYFl.getColumnIndex("id")));
                            } while (cursorYFl.moveToNext());
                            return hashSet;
                        }
                    } catch (Exception e3) {
                        Log.e("TmplDbHelper", "", e3);
                    }
                } finally {
                    cursorYFl.close();
                }
            }
        }
        return null;
    }

    C5998Sg YFl(String str) {
        C5998Sg c5998Sg;
        C5998Sg c5998SgYFl;
        if (TextUtils.isEmpty(str) || YFl.YFl().m57047Sg() == null) {
            return null;
        }
        synchronized (this.AlY) {
            c5998Sg = this.DSW.get(String.valueOf(str));
        }
        if (c5998Sg != null) {
            return c5998Sg;
        }
        Cursor cursorYFl = YFl.YFl().m57047Sg().YFl("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (cursorYFl != null) {
            try {
                if (cursorYFl.moveToFirst()) {
                    do {
                        String string = cursorYFl.getString(cursorYFl.getColumnIndex("rit"));
                        String string2 = cursorYFl.getString(cursorYFl.getColumnIndex("id"));
                        String string3 = cursorYFl.getString(cursorYFl.getColumnIndex("md5"));
                        String string4 = cursorYFl.getString(cursorYFl.getColumnIndex("url"));
                        String string5 = cursorYFl.getString(cursorYFl.getColumnIndex("data"));
                        String string6 = cursorYFl.getString(cursorYFl.getColumnIndex("version"));
                        c5998SgYFl = new C5998Sg().YFl(string).m57063Sg(string2).m57065tN(string3).AlY(string4).m57069wN(string5).m57067vc(string6).YFl(Long.valueOf(cursorYFl.getLong(cursorYFl.getColumnIndex("update_time"))));
                        synchronized (this.AlY) {
                            this.DSW.put(string2, c5998SgYFl);
                        }
                        this.f64141tN.add(string2);
                    } while (cursorYFl.moveToNext());
                    cursorYFl.close();
                    return c5998SgYFl;
                }
            } catch (Throwable th) {
                try {
                    YoT.YFl("TmplDbHelper", "getTemplate error", th);
                } finally {
                    cursorYFl.close();
                }
            }
        }
        return null;
    }

    void YFl(C5998Sg c5998Sg, boolean z2) {
        if (c5998Sg == null || YFl.YFl().m57047Sg() == null || TextUtils.isEmpty(c5998Sg.m57064Sg())) {
            return;
        }
        Cursor cursorYFl = YFl.YFl().m57047Sg().YFl("template_diff_new", null, "id=?", new String[]{c5998Sg.m57064Sg()}, null, null, null);
        boolean z3 = cursorYFl != null && cursorYFl.getCount() > 0;
        String string = null;
        if (cursorYFl != null) {
            try {
                string = cursorYFl.moveToFirst() ? cursorYFl.getString(cursorYFl.getColumnIndex("rit")) : null;
                cursorYFl.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", c5998Sg.YFl());
        contentValues.put("id", c5998Sg.m57064Sg());
        contentValues.put("md5", c5998Sg.m57066tN());
        contentValues.put("url", c5998Sg.AlY());
        contentValues.put("data", c5998Sg.m57070wN());
        contentValues.put("version", c5998Sg.m57068vc());
        contentValues.put("update_time", c5998Sg.DSW());
        if (z3) {
            YFl.YFl().m57047Sg().YFl("template_diff_new", contentValues, "id=?", new String[]{c5998Sg.m57064Sg()});
        } else {
            YFl.YFl().m57047Sg().YFl("template_diff_new", contentValues);
        }
        synchronized (this.AlY) {
            this.DSW.put(c5998Sg.m57064Sg(), c5998Sg);
        }
        this.f64141tN.add(c5998Sg.m57064Sg());
        if (z2) {
            return;
        }
        try {
            if (YFl.YFl().m57049vc() == null) {
                return;
            }
            if (this.f64143wN == null) {
                this.f64143wN = new ConcurrentHashMap<>();
            }
            C6000tN c6000tN = new C6000tN(c5998Sg.YFl(), c5998Sg.m57064Sg(), c5998Sg.m57066tN());
            this.f64143wN.put(c5998Sg.m57064Sg(), c6000tN);
            if (string != null) {
                YFl.YFl().m57049vc();
                c6000tN.m57083Sg();
            }
            YFl.YFl().m57049vc();
            c5998Sg.YFl();
        } catch (Throwable unused2) {
        }
    }

    void YFl(Set<String> set) {
        if (set == null || set.isEmpty() || YFl.YFl().m57047Sg() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i3 = 0; i3 < strArr.length; i3++) {
                AlY(strArr[i3]);
                YFl.YFl().m57047Sg().YFl("template_diff_new", "id=?", new String[]{strArr[i3]});
                m57039tN(strArr[i3]);
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    void m57039tN(String str) {
        C6000tN c6000tN;
        try {
            if (this.f64143wN == null || this.f64143wN.isEmpty() || (c6000tN = this.f64143wN.get(str)) == null) {
                return;
            }
            if (!TextUtils.isEmpty(c6000tN.YFl()) && YFl.YFl().m57049vc() != null) {
                YFl.YFl().m57049vc();
            }
            this.f64143wN.remove(str);
        } catch (Throwable unused) {
        }
    }
}
