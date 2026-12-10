package com.monetization.ads.exo.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.yandex.mobile.ads.impl.C21954kt;
import com.yandex.mobile.ads.impl.InterfaceC22020lt;
import com.yandex.mobile.ads.impl.jv1;
import com.yandex.mobile.ads.impl.s32;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.w00;
import com.yandex.mobile.ads.impl.wc2;
import com.yandex.mobile.ads.impl.x00;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.monetization.ads.exo.offline.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C17652a implements wc2 {

    /* JADX INFO: renamed from: e */
    private static final String f127630e;

    /* JADX INFO: renamed from: f */
    private static final String[] f127631f;

    /* JADX INFO: renamed from: b */
    private final InterfaceC22020lt f127633b;

    /* JADX INFO: renamed from: d */
    @GuardedBy
    private boolean f127635d;

    /* JADX INFO: renamed from: a */
    private final String f127632a = "ExoPlayerDownloads";

    /* JADX INFO: renamed from: c */
    private final Object f127634c = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.monetization.ads.exo.offline.a$a */
    /* JADX INFO: loaded from: classes10.dex */
    static final class a implements w00 {

        /* JADX INFO: renamed from: b */
        private final Cursor f127636b;

        private a(Cursor cursor) {
            this.f127636b = cursor;
        }

        /* JADX INFO: renamed from: a */
        public final C17653b m116300a() {
            return C17652a.m116285a(this.f127636b);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m116301a(int i3) {
            return this.f127636b.moveToPosition(i3);
        }

        /* JADX INFO: renamed from: b */
        public final int m116302b() {
            return this.f127636b.getPosition();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f127636b.close();
        }
    }

    static {
        int[] iArr = {3, 4};
        StringBuilder sb = new StringBuilder("state IN (");
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 > 0) {
                sb.append(',');
            }
            sb.append(iArr[i3]);
        }
        sb.append(')');
        f127630e = sb.toString();
        f127631f = new String[]{"id", "mime_type", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};
    }

    public C17652a(jv1 jv1Var, int i3) {
        this.f127633b = jv1Var;
    }

    /* JADX INFO: renamed from: a */
    private Cursor m116284a(String str, @Nullable String[] strArr) throws C21954kt {
        try {
            return this.f127633b.getReadableDatabase().query(this.f127632a, f127631f, str, strArr, null, null, "start_time_ms ASC");
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C17653b m116285a(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        String string = cursor.getString(0);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        DownloadRequest.C17650b c17650bM116279a = new DownloadRequest.C17650b(Uri.parse(string2), string).m116282b(cursor.getString(1)).m116279a(m116287a(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequestM116281a = c17650bM116279a.m116283b(blob).m116278a(cursor.getString(4)).m116280a(cursor.getBlob(5)).m116281a();
        x00 x00Var = new x00();
        x00Var.f160707a = cursor.getLong(13);
        x00Var.f160708b = cursor.getFloat(12);
        int i3 = cursor.getInt(6);
        return new C17653b(downloadRequestM116281a, i3, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i3 == 4 ? cursor.getInt(11) : 0, x00Var);
    }

    /* JADX INFO: renamed from: a */
    private ArrayList m116286a(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!u12.m141299a(sQLiteDatabase, this.f127632a)) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabase.query(this.f127632a, new String[]{"id", "title", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(m116290b(cursorQuery));
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList m116287a(@Nullable String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        int i3 = u12.f159069a;
        for (String str2 : str.split(StringUtils.COMMA, -1)) {
            String[] strArrSplit = str2.split("\\.", -1);
            if (strArrSplit.length != 3) {
                throw new IllegalStateException();
            }
            arrayList.add(new StreamKey(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2])));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m116288a() throws C21954kt {
        synchronized (this.f127634c) {
            if (this.f127635d) {
                return;
            }
            try {
                int iM140609a = s32.m140609a(this.f127633b.getReadableDatabase(), 0, "");
                if (iM140609a != 3) {
                    SQLiteDatabase writableDatabase = this.f127633b.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        s32.m140610a(writableDatabase, 0, "", 3);
                        ArrayList arrayListM116286a = iM140609a == 2 ? m116286a(writableDatabase) : new ArrayList();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f127632a);
                        writableDatabase.execSQL("CREATE TABLE " + this.f127632a + " (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        Iterator it = arrayListM116286a.iterator();
                        while (it.hasNext()) {
                            m116289a((C17653b) it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                this.f127635d = true;
            } catch (Throwable th2) {
                throw new C21954kt(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m116289a(C17653b c17653b, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = c17653b.f127637a.f127617f;
        if (bArr == null) {
            bArr = u12.f159074f;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", c17653b.f127637a.f127613b);
        contentValues.put("mime_type", c17653b.f127637a.f127615d);
        contentValues.put("uri", c17653b.f127637a.f127614c.toString());
        List<StreamKey> list = c17653b.f127637a.f127616e;
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            StreamKey streamKey = list.get(i3);
            sb.append(streamKey.f127627b);
            sb.append('.');
            sb.append(streamKey.f127628c);
            sb.append('.');
            sb.append(streamKey.f127629d);
            sb.append(',');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        contentValues.put("stream_keys", sb.toString());
        contentValues.put("custom_cache_key", c17653b.f127637a.f127618g);
        contentValues.put("data", c17653b.f127637a.f127619h);
        contentValues.put("state", Integer.valueOf(c17653b.f127638b));
        contentValues.put("start_time_ms", Long.valueOf(c17653b.f127639c));
        contentValues.put("update_time_ms", Long.valueOf(c17653b.f127640d));
        contentValues.put("content_length", Long.valueOf(c17653b.f127641e));
        contentValues.put("stop_reason", Integer.valueOf(c17653b.f127642f));
        contentValues.put("failure_reason", Integer.valueOf(c17653b.f127643g));
        contentValues.put("percent_downloaded", Float.valueOf(c17653b.f127644h.f160708b));
        contentValues.put("bytes_downloaded", Long.valueOf(c17653b.f127644h.f160707a));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow(this.f127632a, null, contentValues);
    }

    /* JADX INFO: renamed from: b */
    private static C17653b m116290b(Cursor cursor) {
        String str;
        String string = cursor.getString(0);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        DownloadRequest.C17650b c17650b = new DownloadRequest.C17650b(Uri.parse(string2), string);
        String string3 = cursor.getString(1);
        if ("dash".equals(string3)) {
            str = MimeTypes.APPLICATION_MPD;
        } else if ("hls".equals(string3)) {
            str = MimeTypes.APPLICATION_M3U8;
        } else {
            str = "ss".equals(string3) ? MimeTypes.APPLICATION_SS : MimeTypes.VIDEO_UNKNOWN;
        }
        DownloadRequest downloadRequestM116281a = c17650b.m116282b(str).m116279a(m116287a(cursor.getString(3))).m116278a(cursor.getString(4)).m116280a(cursor.getBlob(5)).m116281a();
        x00 x00Var = new x00();
        x00Var.f160707a = cursor.getLong(13);
        x00Var.f160708b = cursor.getFloat(12);
        int i3 = cursor.getInt(6);
        return new C17653b(downloadRequestM116281a, i3, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i3 == 4 ? cursor.getInt(11) : 0, x00Var);
    }

    /* JADX INFO: renamed from: a */
    public final w00 m116292a(int... iArr) throws C21954kt {
        String string;
        m116288a();
        if (iArr.length == 0) {
            string = "1";
        } else {
            StringBuilder sb = new StringBuilder("state IN (");
            for (int i3 = 0; i3 < iArr.length; i3++) {
                if (i3 > 0) {
                    sb.append(',');
                }
                sb.append(iArr[i3]);
            }
            sb.append(')');
            string = sb.toString();
        }
        return new a(m116284a(string, (String[]) null));
    }

    /* JADX INFO: renamed from: a */
    public final void m116293a(int i3) throws C21954kt {
        m116288a();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i3));
            this.f127633b.getWritableDatabase().update(this.f127632a, contentValues, f127630e, null);
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116294a(int i3, String str) throws C21954kt {
        m116288a();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i3));
            this.f127633b.getWritableDatabase().update(this.f127632a, contentValues, f127630e + " AND id = ?", new String[]{str});
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116295a(C17653b c17653b) throws C21954kt {
        m116288a();
        try {
            m116289a(c17653b, this.f127633b.getWritableDatabase());
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C17653b m116296b(String str) throws C21954kt {
        m116288a();
        try {
            Cursor cursorM116284a = m116284a("id = ?", new String[]{str});
            try {
                if (cursorM116284a.getCount() == 0) {
                    cursorM116284a.close();
                    return null;
                }
                cursorM116284a.moveToNext();
                C17653b c17653bM116285a = m116285a(cursorM116284a);
                cursorM116284a.close();
                return c17653bM116285a;
            } catch (Throwable th) {
                if (cursorM116284a != null) {
                    try {
                        cursorM116284a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            throw new C21954kt(e3);
        }
        throw new C21954kt(e3);
    }

    /* JADX INFO: renamed from: b */
    public final void m116297b() throws C21954kt {
        m116288a();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.f127633b.getWritableDatabase().update(this.f127632a, contentValues, "state = 2", null);
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m116298c() throws C21954kt {
        m116288a();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.f127633b.getWritableDatabase().update(this.f127632a, contentValues, null, null);
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m116299c(String str) throws C21954kt {
        m116288a();
        try {
            this.f127633b.getWritableDatabase().delete(this.f127632a, "id = ?", new String[]{str});
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }
}
