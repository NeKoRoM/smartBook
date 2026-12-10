package androidx.room.util;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RestrictTo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\b\u001a%\u0010\u0001\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0001\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroid/database/Cursor;", "c", "a", "(Landroid/database/Cursor;)Landroid/database/Cursor;", "", "name", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/database/Cursor;Ljava/lang/String;)I", "e", "cursor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "columnNames", "([Ljava/lang/String;Ljava/lang/String;)I", "room-runtime_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@RestrictTo
@JvmName
public final class CursorUtil {
    /* JADX INFO: renamed from: a */
    public static final Cursor m40621a(Cursor c3) {
        Intrinsics.m151744j(c3, "c");
        try {
            MatrixCursor matrixCursor = new MatrixCursor(c3.getColumnNames(), c3.getCount());
            while (c3.moveToNext()) {
                Object[] objArr = new Object[c3.getColumnCount()];
                int columnCount = c3.getColumnCount();
                for (int i3 = 0; i3 < columnCount; i3++) {
                    int type = c3.getType(i3);
                    if (type == 0) {
                        objArr[i3] = null;
                    } else if (type == 1) {
                        objArr[i3] = Long.valueOf(c3.getLong(i3));
                    } else if (type == 2) {
                        objArr[i3] = Double.valueOf(c3.getDouble(i3));
                    } else if (type == 3) {
                        objArr[i3] = c3.getString(i3);
                    } else {
                        if (type != 4) {
                            throw new IllegalStateException();
                        }
                        objArr[i3] = c3.getBlob(i3);
                    }
                }
                matrixCursor.addRow(objArr);
            }
            CloseableKt.m151481a(c3, null);
            return matrixCursor;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(c3, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static final int m40622b(Cursor cursor, String str) {
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        Intrinsics.m151743i(columnNames, "columnNames");
        return m40623c(columnNames, str);
    }

    /* JADX INFO: renamed from: c */
    public static final int m40623c(String[] columnNames, String name) {
        Intrinsics.m151744j(columnNames, "columnNames");
        Intrinsics.m151744j(name, "name");
        String str = '.' + name;
        String str2 = '.' + name + '`';
        int length = columnNames.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            String str3 = columnNames[i3];
            int i5 = i4 + 1;
            if (str3.length() >= name.length() + 2) {
                if (StringsKt.m157980z(str3, str, false, 2, null)) {
                    return i4;
                }
                if (str3.charAt(0) == '`' && StringsKt.m157980z(str3, str2, false, 2, null)) {
                    return i4;
                }
            }
            i3++;
            i4 = i5;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static final int m40624d(Cursor c3, String name) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(name, "name");
        int columnIndex = c3.getColumnIndex(name);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = c3.getColumnIndex('`' + name + '`');
        return columnIndex2 >= 0 ? columnIndex2 : m40622b(c3, name);
    }

    /* JADX INFO: renamed from: e */
    public static final int m40625e(Cursor c3, String name) {
        String strM0;
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(name, "name");
        int iM40624d = m40624d(c3, name);
        if (iM40624d >= 0) {
            return iM40624d;
        }
        try {
            String[] columnNames = c3.getColumnNames();
            Intrinsics.m151743i(columnNames, "c.columnNames");
            strM0 = ArraysKt.m150946M0(columnNames, null, null, null, 0, null, null, 63, null);
        } catch (Exception e3) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e3);
            strM0 = "unknown";
        }
        throw new IllegalArgumentException("column '" + name + "' does not exist. Available columns: " + strM0);
    }
}
