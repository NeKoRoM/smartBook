package androidx.media3.exoplayer.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.VersionTable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class DefaultDownloadIndex implements WritableDownloadIndex {

    /* JADX INFO: renamed from: f */
    private static final String f42306f = m35650p(3, 4);

    /* JADX INFO: renamed from: g */
    private static final String[] f42307g = {"id", "mime_type", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* JADX INFO: renamed from: a */
    private final String f42308a;

    /* JADX INFO: renamed from: b */
    private final String f42309b;

    /* JADX INFO: renamed from: c */
    private final DatabaseProvider f42310c;

    /* JADX INFO: renamed from: d */
    private final Object f42311d;

    /* JADX INFO: renamed from: e */
    private boolean f42312e;

    /* JADX INFO: loaded from: classes14.dex */
    private static final class DownloadCursorImpl implements DownloadCursor {

        /* JADX INFO: renamed from: b */
        private final Cursor f42313b;

        private DownloadCursorImpl(Cursor cursor) {
            this.f42313b = cursor;
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        /* JADX INFO: renamed from: G */
        public Download mo35662G() {
            return DefaultDownloadIndex.m35648n(this.f42313b);
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f42313b.close();
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public int getPosition() {
            return this.f42313b.getPosition();
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public /* synthetic */ boolean moveToNext() {
            return AbstractC2896a.m35792a(this);
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public boolean moveToPosition(int i3) {
            return this.f42313b.moveToPosition(i3);
        }
    }

    /* JADX INFO: renamed from: j */
    private static List m35644j(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : Util.m32977a1(str, StringUtils.COMMA)) {
            String[] strArrM32977a1 = Util.m32977a1(str2, "\\.");
            Assertions.m32646g(strArrM32977a1.length == 3);
            arrayList.add(new StreamKey(Integer.parseInt(strArrM32977a1[0]), Integer.parseInt(strArrM32977a1[1]), Integer.parseInt(strArrM32977a1[2])));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    static String m35645k(List list) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            StreamKey streamKey = (StreamKey) list.get(i3);
            sb.append(streamKey.f39452b);
            sb.append('.');
            sb.append(streamKey.f39453c);
            sb.append('.');
            sb.append(streamKey.f39454d);
            sb.append(',');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    private void m35646l() {
        synchronized (this.f42311d) {
            if (this.f42312e) {
                return;
            }
            try {
                int iM33102b = VersionTable.m33102b(this.f42310c.getReadableDatabase(), 0, this.f42308a);
                if (iM33102b != 3) {
                    SQLiteDatabase writableDatabase = this.f42310c.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        VersionTable.m33104d(writableDatabase, 0, this.f42308a, 3);
                        List listM35652r = iM33102b == 2 ? m35652r(writableDatabase) : new ArrayList();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f42309b);
                        writableDatabase.execSQL("CREATE TABLE " + this.f42309b + " (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        Iterator it = listM35652r.iterator();
                        while (it.hasNext()) {
                            m35653s((Download) it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                this.f42312e = true;
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private Cursor m35647m(String str, String[] strArr) throws DatabaseIOException {
        try {
            return this.f42310c.getReadableDatabase().query(this.f42309b, f42307g, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static Download m35648n(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.Builder builderM35744f = new DownloadRequest.Builder((String) Assertions.m32644e(cursor.getString(0)), Uri.parse((String) Assertions.m32644e(cursor.getString(2)))).m35743e(cursor.getString(1)).m35744f(m35644j(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequestM35739a = builderM35744f.m35742d(blob).m35740b(cursor.getString(4)).m35741c(cursor.getBlob(5)).m35739a();
        DownloadProgress downloadProgress = new DownloadProgress();
        downloadProgress.f42373a = cursor.getLong(13);
        downloadProgress.f42374b = cursor.getFloat(12);
        int i3 = cursor.getInt(6);
        return new Download(downloadRequestM35739a, i3, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i3 == 4 ? cursor.getInt(11) : 0, downloadProgress);
    }

    /* JADX INFO: renamed from: o */
    private static Download m35649o(Cursor cursor) {
        DownloadRequest downloadRequestM35739a = new DownloadRequest.Builder((String) Assertions.m32644e(cursor.getString(0)), Uri.parse((String) Assertions.m32644e(cursor.getString(2)))).m35743e(m35651q(cursor.getString(1))).m35744f(m35644j(cursor.getString(3))).m35740b(cursor.getString(4)).m35741c(cursor.getBlob(5)).m35739a();
        DownloadProgress downloadProgress = new DownloadProgress();
        downloadProgress.f42373a = cursor.getLong(13);
        downloadProgress.f42374b = cursor.getFloat(12);
        int i3 = cursor.getInt(6);
        return new Download(downloadRequestM35739a, i3, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i3 == 4 ? cursor.getInt(11) : 0, downloadProgress);
    }

    /* JADX INFO: renamed from: p */
    private static String m35650p(int... iArr) {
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
    private static String m35651q(String str) {
        if ("dash".equals(str)) {
            return MimeTypes.APPLICATION_MPD;
        }
        if ("hls".equals(str)) {
            return MimeTypes.APPLICATION_M3U8;
        }
        return "ss".equals(str) ? MimeTypes.APPLICATION_SS : MimeTypes.VIDEO_UNKNOWN;
    }

    /* JADX INFO: renamed from: r */
    private List m35652r(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!Util.m32992f1(sQLiteDatabase, this.f42309b)) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabase.query(this.f42309b, new String[]{"id", "title", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(m35649o(cursorQuery));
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
    private void m35653s(Download download, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = download.f42317a.f42379g;
        if (bArr == null) {
            bArr = Util.f39948f;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", download.f42317a.f42375b);
        contentValues.put("mime_type", download.f42317a.f42377d);
        contentValues.put("uri", download.f42317a.f42376c.toString());
        contentValues.put("stream_keys", m35645k(download.f42317a.f42378f));
        contentValues.put("custom_cache_key", download.f42317a.f42380h);
        contentValues.put("data", download.f42317a.f42381i);
        contentValues.put("state", Integer.valueOf(download.f42318b));
        contentValues.put("start_time_ms", Long.valueOf(download.f42319c));
        contentValues.put("update_time_ms", Long.valueOf(download.f42320d));
        contentValues.put("content_length", Long.valueOf(download.f42321e));
        contentValues.put("stop_reason", Integer.valueOf(download.f42322f));
        contentValues.put("failure_reason", Integer.valueOf(download.f42323g));
        contentValues.put("percent_downloaded", Float.valueOf(download.m35668b()));
        contentValues.put("bytes_downloaded", Long.valueOf(download.m35667a()));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow(this.f42309b, null, contentValues);
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: a */
    public void mo35654a(String str, int i3) throws DatabaseIOException {
        m35646l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i3));
            this.f42310c.getWritableDatabase().update(this.f42309b, contentValues, f42306f + " AND id = ?", new String[]{str});
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: b */
    public void mo35655b(String str) throws DatabaseIOException {
        m35646l();
        try {
            this.f42310c.getWritableDatabase().delete(this.f42309b, "id = ?", new String[]{str});
        } catch (SQLiteException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // androidx.media3.exoplayer.offline.DownloadIndex
    /* JADX INFO: renamed from: c */
    public DownloadCursor mo35656c(int... iArr) throws DatabaseIOException {
        m35646l();
        return new DownloadCursorImpl(m35647m(m35650p(iArr), null));
    }

    @Override // androidx.media3.exoplayer.offline.DownloadIndex
    /* JADX INFO: renamed from: d */
    public Download mo35657d(String str) throws DatabaseIOException {
        m35646l();
        try {
            Cursor cursorM35647m = m35647m("id = ?", new String[]{str});
            try {
                if (cursorM35647m.getCount() == 0) {
                    cursorM35647m.close();
                    return null;
                }
                cursorM35647m.moveToNext();
                Download downloadM35648n = m35648n(cursorM35647m);
                cursorM35647m.close();
                return downloadM35648n;
            } catch (Throwable th) {
                if (cursorM35647m != null) {
                    try {
                        cursorM35647m.close();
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

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: e */
    public void mo35658e(int i3) throws DatabaseIOException {
        m35646l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i3));
            this.f42310c.getWritableDatabase().update(this.f42309b, contentValues, f42306f, null);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: f */
    public void mo35659f() throws DatabaseIOException {
        m35646l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.f42310c.getWritableDatabase().update(this.f42309b, contentValues, null, null);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: g */
    public void mo35660g() throws DatabaseIOException {
        m35646l();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.f42310c.getWritableDatabase().update(this.f42309b, contentValues, "state = 2", null);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: h */
    public void mo35661h(Download download) throws DatabaseIOException {
        m35646l();
        try {
            m35653s(download, this.f42310c.getWritableDatabase());
        } catch (SQLiteException e3) {
            throw new DatabaseIOException(e3);
        }
    }
}
