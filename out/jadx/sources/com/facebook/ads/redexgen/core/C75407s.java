package com.facebook.ads.redexgen.core;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.AsyncTask;
import android.os.Looper;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7s */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C75407s {
    public static byte[] A04;
    public static final String A05;
    public static final Lock A06;
    public static final Lock A07;
    public static final ReentrantReadWriteLock A08;
    public SQLiteOpenHelper A00;
    public final C9236Zr A01;
    public final C9234Zp A03 = new C9234Zp(this);
    public final C9235Zq A02 = new C9235Zq(this);

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A04 = new byte[]{-82, -53, -82, 109, -117, 109, -116, 85, 118, -120, 120, -102, -64, -52, -55, -57, -102, Ascii.DEL, -87, -82, -88, -83, Ascii.DEL, 94, -118, -121, -117, -121, -110, 94, -93, -46, -47, -93, 87, -122, -119, 123, 124, -119, 87, 121, -112, 87, 85, -120, 122, -119, 85, -115, -60, -75, -78, -65, -78, -115, 110, 116, -82, -94, 94, 110, -101, -99, -55, -25, -12, -12, -11, -6, -90, -23, -25, -14, -14, -90, -19, -21, -6, -54, -25, -6, -25, -24, -25, -7, -21, -90, -20, -8, -11, -13, -90, -6, -18, -21, -90, -37, -49, -90, -6, -18, -8, -21, -25, -22, -89, -112, -126, -119, -126, -128, -111, 93, -79, -84, -88, -94, -85, -80, 107, -64, -69, -81, -84, -65, -80, -117, -29, -32, -13, -32, -31, -32, -14, -28, -112, -95, -112, -103, -97, -98, -116, -121, -125, 125, -122, -117};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized void A0J() {
        for (int i3 = 0; i3 < A0M().length; i3++) {
        }
        if (this.A00 != null) {
            this.A00.close();
            this.A00 = null;
        }
    }

    static {
        A07();
        StringBuilder sbAppend = new StringBuilder().append(A05(107, 14, 44)).append(C9234Zp.A03.A01);
        String strA05 = A05(58, 2, 113);
        StringBuilder sbAppend2 = sbAppend.append(strA05);
        String strA06 = A05(142, 6, 7);
        StringBuilder sbAppend3 = sbAppend2.append(strA06);
        String strA07 = A05(60, 1, 31);
        StringBuilder sbAppend4 = sbAppend3.append(strA07).append(C9234Zp.A02.A01).append(strA05);
        String strA08 = A05(136, 6, 26);
        A05 = sbAppend4.append(strA08).append(strA07).append(C9235Zq.A04.A01).append(strA05).append(strA08).append(strA07).append(C9235Zq.A05.A01).append(strA05).append(strA08).append(strA07).append(C9235Zq.A0A.A01).append(strA05).append(strA08).append(strA07).append(C9235Zq.A08.A01).append(strA05).append(strA08).append(strA07).append(C9235Zq.A07.A01).append(strA05).append(strA08).append(strA07).append(C9235Zq.A06.A01).append(strA05).append(strA08).append(strA07).append(C9235Zq.A03.A01).append(strA05).append(strA08).append(strA07).append(C9235Zq.A02.A01).append(A05(11, 6, 105)).append(strA08).append(A05(17, 6, 78)).append(strA06).append(A05(30, 4, IronSourceConstants.FIRST_INSTANCE_RESULT)).append(strA08).append(strA07).append(C9235Zq.A09.A01).append(A05(0, 3, 125)).append(strA06).append(strA07).append(C9234Zp.A03.A01).append(A05(34, 10, 38)).append(strA08).append(strA07).append(C9235Zq.A08.A01).append(A05(7, 4, 36)).toString();
        A08 = new ReentrantReadWriteLock();
        A06 = A08.readLock();
        A07 = A08.writeLock();
    }

    public C75407s(C9236Zr c9236Zr) {
        this.A01 = c9236Zr;
    }

    private synchronized SQLiteDatabase A00() {
        if (this.A00 == null) {
            final C9236Zr c9236Zr = this.A01;
            this.A00 = new SQLiteOpenHelper(c9236Zr, this) { // from class: com.facebook.ads.redexgen.X.7t
                public static byte[] A01;
                public static String[] A02 = {"XfAyR2vU0BibGbkW5sl", "72EQRqCB7z", "pQj0Q1BmcNSJNmsLpeVJ6qN75i73IOus", "lsxje2C6xdGld5UPkxYO", "GgAbEVzt1AOENmbxI3KXH96Z5ccDQ2lY", "3OXRqiMUeM1s", "WQkJsHQStWfxe", "yOid3ecrxpkgxviYKYk6NUThnYl"};
                public static final String A03;
                public final C75407s A00;

                public static String A00(int i3, int i4, int i5) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
                    for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
                        bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 67);
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A02() {
                    A01 = new byte[]{-105, 101, -119, -118, -117, -122, -102, -111, -103, 101, 117, 0, Ascii.f52493VT, 19, 4, 17, -33, 19, 0, 1, Ascii.f52493VT, 4, -33, 36, 53, 36, 45, 51, 50, -33, 0, 3, 3, -33, 2, Ascii.f52490SO, Ascii.f52493VT, Ascii.DC4, Ascii.f52482FF, Ascii.f52480CR, -33, -122, -87, -119, -90, -71, -90, -89, -90, -72, -86, -115, -86, -79, -75, -86, -73, 101, -88, -90, -77, 101, -77, -76, -71, 101, -89, -86, 101, -77, -70, -79, -79, -16, -2, -5, -4, -52, 0, -19, -18, -8, -15, -52, -11, -14, -52, -15, 4, -11, -1, 0, -1, -52, Ascii.f52489SI, Ascii.f52488RS, Ascii.f52480CR, Ascii.f52492US, Ascii.DC4, 17, Ascii.f52492US, -10, -8, -25, -19, -13, -25, -58, Ascii.f52482FF, Ascii.NAK, Ascii.CAN, Ascii.f52493VT, Ascii.f52489SI, Ascii.f52480CR, Ascii.DC4, 5, 17, Ascii.f52493VT, Ascii.f52492US, Ascii.f52481EM, -58, -29, -58, -11, -12, -31, -51, -48, -33, -111, -33, -102, -48, -50};
                    if (A02[7].length() == 23) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A02;
                    strArr[4] = "z4ETzKVSWwABxmvmOp0bWtQm6ZVGd83i";
                    strArr[2] = "IiBR5v01IEKLzmVqyabUzMw7zaZ4VOx3";
                }

                static {
                    A02();
                    A03 = C75417t.class.getSimpleName();
                }

                {
                    super(c9236Zr, A01(c9236Zr), (SQLiteDatabase.CursorFactory) null, 4);
                    if (this != null) {
                        this.A00 = this;
                        return;
                    }
                    throw new IllegalArgumentException(A00(41, 32, 2));
                }

                public static String A01(C9236Zr c9236Zr2) {
                    Locale locale = Locale.US;
                    Object[] objArr = {A00(0, 0, 19)};
                    String strA00 = A00(WebSocketProtocol.PAYLOAD_SHORT, 8, 41);
                    String str = String.format(locale, strA00, objArr);
                    if (!C8187Im.A2X(c9236Zr2)) {
                        return str;
                    }
                    String defaultDbName = c9236Zr2.getPackageName();
                    String processName = ProcessUtils.getProcessName(c9236Zr2);
                    if (!defaultDbName.equals(processName) && !TextUtils.isEmpty(processName)) {
                        String defaultDbName2 = String.format(Locale.US, strA00, '_' + processName);
                        return defaultDbName2;
                    }
                    return str;
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase sQLiteDatabase) {
                    for (AbstractC75447w abstractC75447w : this.A00.A0M()) {
                        abstractC75447w.A07(sQLiteDatabase);
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
                    for (AbstractC75447w abstractC75447w : this.A00.A0M()) {
                        abstractC75447w.A08(sQLiteDatabase);
                        abstractC75447w.A07(sQLiteDatabase);
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onOpen(SQLiteDatabase sQLiteDatabase) {
                    super.onOpen(sQLiteDatabase);
                    if (!sQLiteDatabase.isReadOnly()) {
                        sQLiteDatabase.execSQL(A00(101, 25, 99));
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
                    if (i3 == 2 && i4 >= 3) {
                        sQLiteDatabase.execSQL(A00(73, 28, 105));
                    }
                    if (i3 <= 3 && i4 >= 4) {
                        C75387q c75387q = C9235Zq.A02;
                        sQLiteDatabase.execSQL(A00(11, 30, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES) + c75387q.A01 + A00(0, 1, 52) + c75387q.A02 + A00(1, 10, 2));
                    }
                }
            };
        }
        return this.A00.getWritableDatabase();
    }

    private synchronized SQLiteDatabase A01() {
        SQLiteException e3 = null;
        for (int i3 = 0; i3 < 10; i3++) {
            try {
            } catch (SQLiteException e4) {
                e3 = e4;
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                }
            }
        }
        this.A01.A07().AA0(A05(128, 8, InterfaceC13347c3.d.b.f99517h), AbstractC75628E.A0v, new C75638F(e3));
        throw e3;
        return A00();
    }

    public final int A08(int i3) {
        A07.lock();
        try {
            return A0E().delete(A05(136, 6, 26), C9235Zq.A02.A01 + A05(3, 4, 60), new String[]{String.valueOf(i3 - 1)});
        } finally {
            A07.unlock();
        }
    }

    public final Cursor A09() {
        A06.lock();
        try {
            return this.A02.A0B();
        } finally {
            A06.unlock();
        }
    }

    public final Cursor A0A() {
        A06.lock();
        try {
            return this.A02.A0C();
        } finally {
            A06.unlock();
        }
    }

    public final Cursor A0B() {
        A06.lock();
        try {
            return this.A03.A0B();
        } finally {
            A06.unlock();
        }
    }

    public final Cursor A0C(int i3) {
        A06.lock();
        try {
            return A0E().rawQuery(A05 + A05(23, 7, 45) + String.valueOf(i3), null);
        } finally {
            A06.unlock();
        }
    }

    public final Cursor A0D(String str) {
        A06.lock();
        try {
            return this.A02.A0D(str);
        } finally {
            A06.unlock();
        }
    }

    public final SQLiteDatabase A0E() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return A01();
        }
        throw new IllegalStateException(A05(64, 43, 117));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7v != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8y != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<T> */
    public final <T> AsyncTask A0F(final AbstractC75437v<T> abstractC75437v, final AbstractC76078y<T> abstractC76078y) {
        Executor executor = ExecutorC8390M8.A07;
        final C9236Zr c9236Zr = this.A01;
        return AbstractC8387M5.A00(executor, new AsyncTask<Void, Void, T>(c9236Zr, abstractC75437v, abstractC76078y) { // from class: com.facebook.ads.redexgen.X.7r
            public static byte[] A04;
            public EnumC75427u A00;
            public final C9236Zr A01;
            public final AbstractC75437v<T> A02;
            public final AbstractC76078y<T> A03;

            static {
                A02();
            }

            public static String A01(int i3, int i4, int i5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
                for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
                    bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 72);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A02() {
                A04 = new byte[]{5, 2, Ascii.NAK, 2, 3, 2, Ascii.DC4, 6};
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7r != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7v != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8y != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<T> */
            {
                this.A02 = abstractC75437v;
                this.A03 = abstractC76078y;
                this.A01 = c9236Zr;
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7r != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            private final T A00(Void... voidArr) throws Throwable {
                if (AbstractC8286KQ.A02(this)) {
                    return null;
                }
                T tA03 = null;
                try {
                    try {
                        tA03 = this.A02.A03();
                        this.A00 = this.A02.A00();
                        return tA03;
                    } catch (Exception e3) {
                        this.A01.A07().AA0(A01(0, 8, 89), AbstractC75628E.A0w, new C75638F(e3));
                        this.A00 = EnumC75427u.A08;
                        return tA03;
                    }
                } catch (Throwable th) {
                    AbstractC8286KQ.A00(th, this);
                    return null;
                }
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7r != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            @Override // android.os.AsyncTask
            public final /* bridge */ /* synthetic */ Object doInBackground(Void[] voidArr) throws Throwable {
                if (AbstractC8286KQ.A02(this)) {
                    return null;
                }
                try {
                    return A00(voidArr);
                } catch (Throwable th) {
                    AbstractC8286KQ.A00(th, this);
                    return null;
                }
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7r != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            @Override // android.os.AsyncTask
            public final void onPostExecute(T result) throws Throwable {
                if (AbstractC8286KQ.A02(this)) {
                    return;
                }
                try {
                    if (this.A00 == null) {
                        this.A03.A02(result);
                    } else {
                        this.A03.A01(this.A00.A03(), this.A00.A04());
                    }
                } catch (Throwable th) {
                    AbstractC8286KQ.A00(th, this);
                }
            }
        }, new Void[0]);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8y != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    public final AsyncTask A0G(String str, int i3, String str2, double d3, double d4, String str3, Map<String, String> data, AbstractC76078y<String> abstractC76078y) {
        return A0F(new C7940Eh(this, str2, str, i3, d3, d4, str3, data), abstractC76078y);
    }

    public final void A0H() {
        A07.lock();
        try {
            this.A02.A09();
            this.A03.A09();
        } finally {
            A07.unlock();
        }
    }

    public final void A0I() {
        A07.lock();
        try {
            this.A03.A0D(this.A01);
        } finally {
            A07.unlock();
        }
    }

    public final boolean A0K(String str) {
        A07.lock();
        try {
            return this.A02.A0F(str);
        } finally {
            A07.unlock();
        }
    }

    public final boolean A0L(String str) {
        boolean z2;
        A07.lock();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(A05(121, 7, 90)).append(A05(136, 6, 26)).append(A05(44, 5, 36)).append(C9235Zq.A02.A01).append(A05(61, 1, 32)).append(C9235Zq.A02.A01).append(A05(56, 2, 50)).append(A05(49, 7, 92)).append(C9235Zq.A04.A01).append(A05(62, 2, 77));
            A0E().execSQL(sb.toString(), new String[]{str});
            z2 = true;
        } catch (SQLiteException unused) {
            z2 = false;
        }
        A07.unlock();
        return z2;
    }

    public final AbstractC75447w[] A0M() {
        return new AbstractC75447w[]{this.A03, this.A02};
    }
}
