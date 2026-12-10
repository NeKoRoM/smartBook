package com.json.adqualitysdk.sdk.p209i;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ib */
/* JADX INFO: loaded from: classes10.dex */
public final class C13214ib {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98523 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static final String[] f98524;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98525;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98526;

    /* JADX INFO: renamed from: ﻛ */
    private final SQLiteDatabase f98527;

    /* JADX INFO: renamed from: ｋ */
    private final a f98528;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ib$a */
    /* JADX INFO: loaded from: classes12.dex */
    static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: ﾇ */
        private static int f98531 = 1;

        /* JADX INFO: renamed from: ﾒ */
        private static int f98532;

        /* JADX INFO: renamed from: ｋ */
        private static char[] f98530 = {'P', 60392, 55093, 50025, 44709, 39651, 34428, 29296, 23999, 18936, 13601, 8343, 3295, 63516, 58483, 53133, 48069, 42787, 37673, 32385, 27334, 'C', 60392, 55089, 50031, 44732, 39655, 34428, 29250, 23953, 18888, 13576, 8379, 3224, 63547, 58474, 53190, 48110, 42773, 37696, 32494, 27341, 22042, 16821, 11749, 6436, 1401, 61636, 56565, 51246, 46157, 40895, 35826, 30511, 25224, 20177, 14918, 9795, 4487, 64997, 59766, 54596, 49295, 44252, 39018, 33752, 28642, 23358, 18287, 12973, 7899, 2566, 63063, 57832, 52681, 47481, 42159, 37020, 31818, 26706, 21439, 16372, 11122, 5976, 643, 61144, 55918, 50653};

        /* JADX INFO: renamed from: ﻛ */
        private static long f98529 = 1003658352788630458L;

        public a(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m92882(char c3, int i3, int i4) {
            String str;
            synchronized (C13077d.f97765) {
                try {
                    char[] cArr = new char[i3];
                    C13077d.f97764 = 0;
                    while (true) {
                        int i5 = C13077d.f97764;
                        if (i5 < i3) {
                            cArr[i5] = (char) ((((long) f98530[i4 + i5]) ^ (((long) i5) * f98529)) ^ ((long) c3));
                            C13077d.f97764 = i5 + 1;
                        } else {
                            str = new String(cArr);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            int i3 = f98531 + 61;
            f98532 = i3 % 128;
            if (i3 % 2 != 0) {
                sQLiteDatabase.isReadOnly();
                throw null;
            }
            if (!sQLiteDatabase.isReadOnly()) {
                sQLiteDatabase.execSQL(m92882((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getPressedStateDuration() >> 16) + 21, (Process.getThreadPriority(0) + 20) >> 6).intern());
                f98531 = (f98532 + 113) % 128;
            }
            sQLiteDatabase.execSQL(m92882((char) Color.argb(0, 0, 0, 0), 67 - ExpandableListView.getPackedPositionGroup(0L), 21 - View.getDefaultSize(0, 0)).intern());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
            int i5 = f98532 + 61;
            f98531 = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }
    }

    static {
        m92876();
        f98524 = new String[]{m92875(false, "\ufffe\ufff8\f", 207 - View.MeasureSpec.makeMeasureSpec(0, 0), 3 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), KeyEvent.normalizeMetaState(0) + 3).intern(), m92875(true, "\u0001\ufff6\u000b", MotionEvent.axisFromString("") + InterfaceC13347c3.c.b.f99508g, 3 - Color.red(0), 3 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern()};
        f98526 = (f98523 + 91) % 128;
    }

    public C13214ib(Context context, String str) {
        a aVar = new a(context, str);
        this.f98528 = aVar;
        this.f98527 = aVar.getWritableDatabase();
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92875(boolean z2, String str, int i3, int i4, int i5) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C12995a.f96254) {
            try {
                char[] cArr2 = new char[i4];
                C12995a.f96253 = 0;
                while (true) {
                    int i6 = C12995a.f96253;
                    if (i6 >= i4) {
                        break;
                    }
                    C12995a.f96251 = cArr[i6];
                    cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                    int i7 = C12995a.f96253;
                    cArr2[i7] = (char) (cArr2[i7] - f98525);
                    C12995a.f96253 = i7 + 1;
                }
                if (i5 > 0) {
                    C12995a.f96252 = i5;
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr2, 0, cArr3, 0, i4);
                    int i8 = C12995a.f96252;
                    System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                    int i9 = C12995a.f96252;
                    System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C12995a.f96253 = 0;
                    while (true) {
                        int i10 = C12995a.f96253;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr4[i10] = cArr2[(i4 - i10) - 1];
                        C12995a.f96253 = i10 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ */
    static void m92876() {
        f98525 = 98;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final synchronized void m92877(String str) {
        f98526 = (f98523 + 79) % 128;
        this.f98527.delete(m92875(true, "\u0006\ufff2\t\ufffe\ufff8\u0005\u0002\u0007", 208 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 7 - ImageFormat.getBitsPerPixel(0), 4 - Color.blue(0)).intern(), m92875(true, "￥￣\u001f\u000b\u0011", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 188, 5 - (ViewConfiguration.getKeyRepeatDelay() >> 16), TextUtils.indexOf("", "", 0) + 5).intern(), new String[]{str});
        int i3 = f98523 + 39;
        f98526 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    protected final synchronized String m92878(String str) {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.f98527.query(m92875(true, "\u0006\ufff2\t\ufffe\ufff8\u0005\u0002\u0007", ExpandableListView.getPackedPositionGroup(0L) + 207, 8 - View.MeasureSpec.getMode(0), 3 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), f98524, m92875(true, "ￗ\ufff4ￗ0\u001c\"\ufff6", 171 - View.MeasureSpec.makeMeasureSpec(0, 0), 7 - View.MeasureSpec.makeMeasureSpec(0, 0), View.resolveSizeAndState(0, 0, 0) + 6).intern(), new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                int i3 = f98526 + 57;
                f98523 = i3 % 128;
                try {
                    if (i3 % 2 == 0) {
                        cursorQuery.moveToNext();
                        throw null;
                    }
                    if (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m92875(true, "\u0001\ufff6\u000b", TextUtils.indexOf("", "", 0, 0) + InterfaceC13347c3.c.b.f99507f, 3 - TextUtils.indexOf("", "", 0, 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 4).intern()));
                        f98526 = (f98523 + 119) % 128;
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final synchronized HashMap<String, String> m92879(String str, int i3) {
        String string;
        HashMap<String, String> map;
        Cursor cursorQuery = null;
        try {
            String strReplace = str.replace('*', '%');
            String strIntern = m92875(false, "\u001b/ￖ\u0002\uffff\u0001\ufffbￖ\ufff5!", ImageFormat.getBitsPerPixel(0) + 173, 9 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getTouchSlop() >> 8) + 9).intern();
            String[] strArr = {strReplace};
            if (i3 <= 0) {
                f98526 = (f98523 + InterfaceC13347c3.d.b.f99516g) % 128;
                string = null;
            } else {
                string = Integer.toString(i3);
            }
            cursorQuery = this.f98527.query(m92875(true, "\u0006\ufff2\t\ufffe\ufff8\u0005\u0002\u0007", View.combineMeasuredStates(0, 0) + 207, (ViewConfiguration.getScrollBarSize() >> 8) + 8, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3).intern(), f98524, strIntern, strArr, null, null, null, string);
            map = new HashMap<>();
            while (cursorQuery != null) {
                int i4 = f98526 + 35;
                f98523 = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 1 / 0;
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    try {
                        map.put(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m92875(false, "\ufffe\ufff8\f", 207 - Color.alpha(0), 2 - Process.getGidForName(""), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3).intern())), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m92875(true, "\u0001\ufff6\u000b", 205 - TextUtils.getOffsetBefore("", 0), 3 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 2 - Process.getGidForName("")).intern())));
                    } catch (IllegalArgumentException unused) {
                    }
                } else {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    map.put(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m92875(false, "\ufffe\ufff8\f", 207 - Color.alpha(0), 2 - Process.getGidForName(""), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3).intern())), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m92875(true, "\u0001\ufff6\u000b", 205 - TextUtils.getOffsetBefore("", 0), 3 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 2 - Process.getGidForName("")).intern())));
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized int m92880(String str) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = this.f98527.query(m92875(true, "\u0006\ufff2\t\ufffe\ufff8\u0005\u0002\u0007", Process.getGidForName("") + 208, (ViewConfiguration.getFadingEdgeLength() >> 16) + 8, 5 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), new String[]{m92875(true, "\u0006\u0000\ufff4ￚ\u001d\u0012'\uffd9\u0005\uffff", View.resolveSize(0, 0) + 177, 9 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), KeyEvent.normalizeMetaState(0) + 3).intern()}, m92875(false, "\u001b/ￖ\u0002\uffff\u0001\ufffbￖ\ufff5!", 172 - (ViewConfiguration.getScrollBarSize() >> 8), TextUtils.lastIndexOf("", '0', 0) + 11, (ViewConfiguration.getTouchSlop() >> 8) + 9).intern(), new String[]{str.replace('*', '%')}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int i3 = cursorQuery.getInt(0);
                            f98523 = (f98526 + 95) % 128;
                            cursorQuery.close();
                            return i3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    int i4 = f98526 + 87;
                    f98523 = i4 % 128;
                    if (i4 % 2 == 0) {
                        cursorQuery.close();
                        throw null;
                    }
                    cursorQuery.close();
                }
                return 0;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized void m92881(String str, String str2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(m92875(true, "\u0001\ufff6\u000b", View.MeasureSpec.getSize(0) + InterfaceC13347c3.c.b.f99507f, 3 - (ViewConfiguration.getJumpTapTimeout() >> 16), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 2).intern(), str2);
            if (this.f98527.update(m92875(true, "\u0006\ufff2\t\ufffe\ufff8\u0005\u0002\u0007", ImageFormat.getBitsPerPixel(0) + 208, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 8, 3 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), contentValues, m92875(true, "ￗ\ufff4ￗ0\u001c\"\ufff6", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 170, TextUtils.lastIndexOf("", '0', 0) + 8, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 7).intern(), new String[]{str}) == 0) {
                f98523 = (f98526 + 27) % 128;
                contentValues.put(m92875(false, "\ufffe\ufff8\f", TextUtils.getOffsetBefore("", 0) + 207, 3 - View.getDefaultSize(0, 0), 3 - (Process.myPid() >> 22)).intern(), str);
                this.f98527.replace(m92875(true, "\u0006\ufff2\t\ufffe\ufff8\u0005\u0002\u0007", 207 - Color.alpha(0), 7 - TextUtils.lastIndexOf("", '0', 0), (ViewConfiguration.getTapTimeout() >> 16) + 4).intern(), null, contentValues);
            }
            int i3 = f98526 + 125;
            f98523 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
