package com.google.android.exoplayer2.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class DefaultDownloadIndex implements WritableDownloadIndex {

    /* JADX INFO: renamed from: f */
    private static final String f76696f = m70450p(3, 4);

    /* JADX INFO: renamed from: g */
    private static final String[] f76697g = {"id", "mime_type", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* JADX INFO: renamed from: a */
    private final String f76698a;

    /* JADX INFO: renamed from: b */
    private final String f76699b;

    /* JADX INFO: renamed from: c */
    private final DatabaseProvider f76700c;

    /* JADX INFO: renamed from: d */
    private final Object f76701d;

    /* JADX INFO: renamed from: e */
    private boolean f76702e;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class DownloadCursorImpl implements DownloadCursor {

        /* JADX INFO: renamed from: b */
        private final Cursor f76703b;

        private DownloadCursorImpl(Cursor cursor) {
            this.f76703b = cursor;
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        /* JADX INFO: renamed from: G */
        public Download mo70462G() {
            return DefaultDownloadIndex.m70448n(this.f76703b);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f76703b.close();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public int getPosition() {
            return this.f76703b.getPosition();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public /* synthetic */ boolean moveToNext() {
            return AbstractC10003a.m70598a(this);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public boolean moveToPosition(int i3) {
            return this.f76703b.moveToPosition(i3);
        }
    }

    /* JADX INFO: renamed from: j */
    private static List m70444j(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : Util.m73998U0(str, StringUtils.COMMA)) {
            String[] strArrM73998U0 = Util.m73998U0(str2, "\\.");
            Assertions.m73588g(strArrM73998U0.length == 3);
            arrayList.add(new StreamKey(Integer.parseInt(strArrM73998U0[0]), Integer.parseInt(strArrM73998U0[1]), Integer.parseInt(strArrM73998U0[2])));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    static String m70445k(List list) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            StreamKey streamKey = (StreamKey) list.get(i3);
            sb.append(streamKey.f76843b);
            sb.append('.');
            sb.append(streamKey.f76844c);
            sb.append('.');
            sb.append(streamKey.f76845d);
            sb.append(',');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    private void m70446l() {
        synchronized (this.f76701d) {
            if (this.f76702e) {
                return;
            }
            try {
                int iM69039b = VersionTable.m69039b(this.f76700c.getReadableDatabase(), 0, this.f76698a);
                if (iM69039b != 3) {
                    SQLiteDatabase writableDatabase = this.f76700c.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        VersionTable.m69041d(writableDatabase, 0, this.f76698a, 3);
                        List listM70452r = iM69039b == 2 ? m70452r(writableDatabase) : new ArrayList();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f76699b);
                        writableDatabase.execSQL("CREATE TABLE " + this.f76699b + " (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        Iterator it = listM70452r.iterator();
                        while (it.hasNext()) {
                            m70453s((Download) it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                this.f76702e = true;
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private Cursor m70447m(String str, String[] strArr) throws DatabaseIOException {
        try {
            return this.f76700c.getReadableDatabase().query(this.f76699b, f76697g, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static Download m70448n(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.Builder builderM70542f = new DownloadRequest.Builder((String) Assertions.m73586e(cursor.getString(0)), Uri.parse((String) Assertions.m73586e(cursor.getString(2)))).m70541e(cursor.getString(1)).m70542f(m70444j(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequestM70537a = builderM70542f.m70540d(blob).m70538b(cursor.getString(4)).m70539c(cursor.getBlob(5)).m70537a();
        DownloadProgress downloadProgress = new DownloadProgress();
        downloadProgress.f76763a = cursor.getLong(13);
        downloadProgress.f76764b = cursor.getFloat(12);
        int i3 = cursor.getInt(6);
        return new Download(downloadRequestM70537a, i3, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i3 == 4 ? cursor.getInt(11) : 0, downloadProgress);
    }

    /* JADX INFO: renamed from: o */
    private static Download m70449o(Cursor cursor) {
        DownloadRequest downloadRequestM70537a = new DownloadRequest.Builder((String) Assertions.m73586e(cursor.getString(0)), Uri.parse((String) Assertions.m73586e(cursor.getString(2)))).m70541e(m70451q(cursor.getString(1))).m70542f(m70444j(cursor.getString(3))).m70538b(cursor.getString(4)).m70539c(cursor.getBlob(5)).m70537a();
        DownloadProgress downloadProgress = new DownloadProgress();
        downloadProgress.f76763a = cursor.getLong(13);
        downloadProgress.f76764b = cursor.getFloat(12);
        int i3 = cursor.getInt(6);
        return new Download(downloadRequestM70537a, i3, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i3 == 4 ? cursor.getInt(11) : 0, downloadProgress);
    }

    /* JADX INFO: renamed from: p */
    private static String m70450p(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("state");
        sb.append(" IN (");
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i3 > 0) {
                sb.append(',');
            }
            sb.append(iArr[i3]);
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: q */
    private static String m70451q(String str) {
        if ("dash".equals(str)) {
            return MimeTypes.APPLICATION_MPD;
        }
        if ("hls".equals(str)) {
            return MimeTypes.APPLICATION_M3U8;
        }
        return "ss".equals(str) ? MimeTypes.APPLICATION_SS : MimeTypes.VIDEO_UNKNOWN;
    }

    /* JADX INFO: renamed from: r */
    private List m70452r(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!Util.m74008Z0(sQLiteDatabase, this.f76699b)) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabase.query(this.f76699b, new String[]{"id", "title", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(m70449o(cursorQuery));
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

    /* JADX INFO: renamed from: s */
    private void m70453s(Download download, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = download.f76707a.f76769g;
        if (bArr == null) {
            bArr = Util.f80622f;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", download.f76707a.f76765b);
        contentValues.put("mime_type", download.f76707a.f76767d);
        contentValues.put("uri", download.f76707a.f76766c.toString());
        contentValues.put("stream_keys", m70445k(download.f76707a.f76768f));
        contentValues.put("custom_cache_key", download.f76707a.f76770h);
        contentValues.put("data", download.f76707a.f76771i);
        contentValues.put("state", Integer.valueOf(download.f76708b));
        contentValues.put("start_time_ms", Long.valueOf(download.f76709c));
        contentValues.put("update_time_ms", Long.valueOf(download.f76710d));
        contentValues.put("content_length", Long.valueOf(download.f76711e));
        contentValues.put("stop_reason", Integer.valueOf(download.f76712f));
        contentValues.put("failure_reason", Integer.valueOf(download.f76713g));
        contentValues.put("percent_downloaded", Float.valueOf(download.m70468b()));
        contentValues.put("bytes_downloaded", Long.valueOf(download.m70467a()));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow(this.f76699b, null, contentValues);
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: a */
    public void mo70454a(String str, int i3) throws DatabaseIOException {
        m70446l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i3));
            this.f76700c.getWritableDatabase().update(this.f76699b, contentValues, f76696f + " AND id = ?", new String[]{str});
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: b */
    public void mo70455b(String str) throws DatabaseIOException {
        m70446l();
        try {
            this.f76700c.getWritableDatabase().delete(this.f76699b, "id = ?", new String[]{str});
        } catch (SQLiteException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.offline.DownloadIndex
    /* JADX INFO: renamed from: c */
    public DownloadCursor mo70456c(int... iArr) throws DatabaseIOException {
        m70446l();
        return new DownloadCursorImpl(m70447m(m70450p(iArr), null));
    }

    @Override // com.google.android.exoplayer2.offline.DownloadIndex
    /* JADX INFO: renamed from: d */
    public Download mo70457d(String str) throws DatabaseIOException {
        m70446l();
        try {
            Cursor cursorM70447m = m70447m("id = ?", new String[]{str});
            try {
                if (cursorM70447m.getCount() == 0) {
                    cursorM70447m.close();
                    return null;
                }
                cursorM70447m.moveToNext();
                Download downloadM70448n = m70448n(cursorM70447m);
                cursorM70447m.close();
                return downloadM70448n;
            } catch (Throwable th) {
                if (cursorM70447m != null) {
                    try {
                        cursorM70447m.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            throw new DatabaseIOException(e3);
        }
        throw new DatabaseIOException(e3);
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: e */
    public void mo70458e(int i3) throws DatabaseIOException {
        m70446l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i3));
            this.f76700c.getWritableDatabase().update(this.f76699b, contentValues, f76696f, null);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: f */
    public void mo70459f() throws DatabaseIOException {
        m70446l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.f76700c.getWritableDatabase().update(this.f76699b, contentValues, null, null);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: g */
    public void mo70460g() throws DatabaseIOException {
        m70446l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.f76700c.getWritableDatabase().update(this.f76699b, contentValues, "state = 2", null);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: h */
    public void mo70461h(Download download) throws DatabaseIOException {
        m70446l();
        try {
            m70453s(download, this.f76700c.getWritableDatabase());
        } catch (SQLiteException e3) {
            throw new DatabaseIOException(e3);
        }
    }
}
