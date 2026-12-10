package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.tN */
/* JADX INFO: loaded from: classes10.dex */
public class C6884tN implements Cursor {

    /* JADX INFO: renamed from: Sg */
    String[] f67199Sg;
    Map<String, List<String>> YFl;

    /* JADX INFO: renamed from: tN */
    int f67200tN = 0;

    public C6884tN(Map<String, List<String>> map) {
        if (map == null || map.keySet() == null) {
            this.YFl = new HashMap();
            return;
        }
        this.YFl = map;
        try {
            this.f67199Sg = (String[]) map.keySet().toArray(new String[map.keySet().size()]);
        } catch (Exception unused) {
        }
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i3, CharArrayBuffer charArrayBuffer) {
    }

    @Override // android.database.Cursor
    public void deactivate() {
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i3) {
        return new byte[0];
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        String[] strArr = this.f67199Sg;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        String[] strArr = this.f67199Sg;
        if (strArr == null || strArr.length == 0) {
            return -1;
        }
        int i3 = 0;
        while (true) {
            String[] strArr2 = this.f67199Sg;
            if (i3 >= strArr2.length) {
                return 0;
            }
            if (str.equals(strArr2[i3])) {
                return i3;
            }
            i3++;
        }
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
        return 0;
    }

    @Override // android.database.Cursor
    public String getColumnName(int i3) {
        if (i3 < 0) {
            return "";
        }
        String[] strArr = this.f67199Sg;
        return i3 < strArr.length ? strArr[i3] : "";
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return this.f67199Sg;
    }

    @Override // android.database.Cursor
    public int getCount() {
        try {
            String[] strArr = this.f67199Sg;
            if (strArr != null && strArr.length != 0) {
                return this.YFl.get(strArr[0]).size();
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.database.Cursor
    public double getDouble(int i3) {
        try {
            return Double.parseDouble(getString(i3));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return null;
    }

    @Override // android.database.Cursor
    public float getFloat(int i3) {
        try {
            return Float.parseFloat(getString(i3));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    @Override // android.database.Cursor
    public int getInt(int i3) {
        try {
            return Integer.parseInt(getString(i3));
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.database.Cursor
    public long getLong(int i3) {
        try {
            return Long.parseLong(getString(i3));
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.f67200tN;
    }

    @Override // android.database.Cursor
    public short getShort(int i3) {
        try {
            return Short.parseShort(getString(i3));
        } catch (Exception unused) {
            return (short) 0;
        }
    }

    @Override // android.database.Cursor
    public String getString(int i3) {
        return (i3 < 0 || i3 >= getColumnCount()) ? "" : this.YFl.get(this.f67199Sg[i3]).get(getPosition());
    }

    @Override // android.database.Cursor
    public int getType(int i3) {
        return 0;
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.f67200tN == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.f67200tN == getCount() - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i3) {
        return getString(i3) == null;
    }

    @Override // android.database.Cursor
    public boolean move(int i3) {
        if (this.f67200tN + i3 >= getCount()) {
            return false;
        }
        this.f67200tN += i3;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        if (getCount() <= 0) {
            return false;
        }
        this.f67200tN = 0;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        if (getCount() <= 0) {
            return false;
        }
        this.f67200tN = this.YFl.get(this.f67199Sg[0]).size() - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        if (this.f67200tN + 1 >= getCount()) {
            return false;
        }
        this.f67200tN++;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i3) {
        if (i3 >= getCount()) {
            return false;
        }
        this.f67200tN = i3;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i3 = this.f67200tN;
        if (i3 - 1 < 0) {
            return false;
        }
        this.f67200tN = i3 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    @Override // android.database.Cursor
    public boolean requery() {
        return false;
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        return null;
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle bundle) {
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }
}
