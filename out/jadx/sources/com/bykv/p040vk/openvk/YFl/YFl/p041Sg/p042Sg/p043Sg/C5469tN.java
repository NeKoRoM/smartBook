package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.qsH.NjR;
import com.json.C14170v8;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.Sg.tN */
/* JADX INFO: loaded from: classes7.dex */
public class C5469tN {

    /* JADX INFO: renamed from: e */
    private static volatile C5469tN f62108e;

    /* JADX INFO: renamed from: a */
    private final SparseArray f62109a;

    /* JADX INFO: renamed from: b */
    private final AlY f62110b;

    /* JADX INFO: renamed from: c */
    private final Executor f62111c;

    /* JADX INFO: renamed from: d */
    private volatile SQLiteStatement f62112d;

    private C5469tN(Context context) {
        SparseArray sparseArray = new SparseArray(2);
        this.f62109a = sparseArray;
        this.f62111c = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new NjR(5, "video_proxy_db"));
        this.f62110b = new AlY(context.getApplicationContext());
        sparseArray.put(0, new ConcurrentHashMap());
        sparseArray.put(1, new ConcurrentHashMap());
    }

    /* JADX INFO: renamed from: b */
    private String m55459b(int i3) {
        if (i3 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i3 << 1);
        sb.append("?");
        for (int i4 = 1; i4 < i3; i4++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static C5469tN m55462f(Context context) {
        if (f62108e == null) {
            synchronized (C5469tN.class) {
                try {
                    if (f62108e == null) {
                        f62108e = new C5469tN(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f62108e;
    }

    /* JADX INFO: renamed from: e */
    public YFl m55463e(String str, int i3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map map = (Map) this.f62109a.get(i3);
        YFl yFl = map == null ? null : (YFl) map.get(str);
        if (yFl != null) {
            return yFl;
        }
        try {
            Cursor cursorQuery = this.f62110b.getReadableDatabase().query("video_http_header_t", null, "key=? AND flag=?", new String[]{str, String.valueOf(i3)}, null, null, null, "1");
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                    yFl = new YFl(cursorQuery.getString(cursorQuery.getColumnIndex(C14170v8.h.f104159W)), cursorQuery.getString(cursorQuery.getColumnIndex("mime")), cursorQuery.getInt(cursorQuery.getColumnIndex("contentLength")), i3, cursorQuery.getString(cursorQuery.getColumnIndex("extra")));
                }
                cursorQuery.close();
            }
            if (yFl != null && map != null) {
                map.put(str, yFl);
            }
            return yFl;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m55464g(final int i3) {
        Map map = (Map) this.f62109a.get(i3);
        if (map != null) {
            map.clear();
        }
        this.f62111c.execute(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.Sg.tN.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C5469tN.this.f62110b.getWritableDatabase().delete("video_http_header_t", "flag=?", new String[]{String.valueOf(i3)});
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public void m55465h(final YFl yFl) {
        if (yFl != null) {
            Map map = (Map) this.f62109a.get(yFl.f62106d);
            if (map != null) {
                map.put(yFl.f62103a, yFl);
            }
            this.f62111c.execute(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.Sg.tN.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (C5469tN.this.f62112d == null) {
                            C5469tN c5469tN = C5469tN.this;
                            c5469tN.f62112d = c5469tN.f62110b.getWritableDatabase().compileStatement("INSERT INTO video_http_header_t (key,mime,contentLength,flag,extra) VALUES(?,?,?,?,?)");
                        } else {
                            C5469tN.this.f62112d.clearBindings();
                        }
                        C5469tN.this.f62112d.bindString(1, yFl.f62103a);
                        C5469tN.this.f62112d.bindString(2, yFl.f62104b);
                        C5469tN.this.f62112d.bindLong(3, yFl.f62105c);
                        C5469tN.this.f62112d.bindLong(4, yFl.f62106d);
                        C5469tN.this.f62112d.bindString(5, yFl.f62107e);
                        C5469tN.this.f62112d.executeInsert();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public void m55466i(Collection collection, int i3) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        int size = collection.size() + 1;
        String[] strArr = new String[size];
        Map map = (Map) this.f62109a.get(i3);
        Iterator it = collection.iterator();
        int i4 = -1;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (map != null) {
                map.remove(str);
            }
            i4++;
            strArr[i4] = str;
        }
        strArr[i4 + 1] = String.valueOf(i3);
        try {
            this.f62110b.getWritableDatabase().delete("video_http_header_t", "key IN(" + m55459b(size) + ") AND flag=?", strArr);
        } catch (Throwable unused) {
        }
    }
}
