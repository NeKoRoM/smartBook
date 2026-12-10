package com.yandex.mobile.ads.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fl */
/* JADX INFO: loaded from: classes6.dex */
final class C21618fl {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, C21556el> f152441a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final SparseArray<String> f152442b = new SparseArray<>();

    /* JADX INFO: renamed from: c */
    private final SparseBooleanArray f152443c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d */
    private final SparseBooleanArray f152444d = new SparseBooleanArray();

    /* JADX INFO: renamed from: e */
    private c f152445e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private c f152446f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fl$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class a implements c {

        /* JADX INFO: renamed from: e */
        private static final String[] f152447e = {"id", C14170v8.h.f104159W, TtmlNode.TAG_METADATA};

        /* JADX INFO: renamed from: a */
        private final InterfaceC22020lt f152448a;

        /* JADX INFO: renamed from: b */
        private final SparseArray<C21556el> f152449b = new SparseArray<>();

        /* JADX INFO: renamed from: c */
        private String f152450c;

        /* JADX INFO: renamed from: d */
        private String f152451d;

        public a(s20 s20Var) {
            this.f152448a = s20Var;
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136233a(long j3) {
            String hexString = Long.toHexString(j3);
            this.f152450c = hexString;
            this.f152451d = "ExoPlayerCacheIndex" + hexString;
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136234a(C21556el c21556el) {
            this.f152449b.put(c21556el.f152007a, c21556el);
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136235a(C21556el c21556el, boolean z2) {
            if (z2) {
                this.f152449b.delete(c21556el.f152007a);
            } else {
                this.f152449b.put(c21556el.f152007a, null);
            }
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136236a(HashMap<String, C21556el> map) throws Throwable {
            if (this.f152449b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f152448a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i3 = 0; i3 < this.f152449b.size(); i3++) {
                    try {
                        C21556el c21556elValueAt = this.f152449b.valueAt(i3);
                        if (c21556elValueAt == null) {
                            int iKeyAt = this.f152449b.keyAt(i3);
                            String str = this.f152451d;
                            str.getClass();
                            writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(iKeyAt)});
                        } else {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            C22789xw c22789xwM135861a = c21556elValueAt.m135861a();
                            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                            Set<Map.Entry<String, byte[]>> setM142876a = c22789xwM135861a.m142876a();
                            dataOutputStream.writeInt(setM142876a.size());
                            for (Map.Entry<String, byte[]> entry : setM142876a) {
                                dataOutputStream.writeUTF(entry.getKey());
                                byte[] value = entry.getValue();
                                dataOutputStream.writeInt(value.length);
                                dataOutputStream.write(value);
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("id", Integer.valueOf(c21556elValueAt.f152007a));
                            contentValues.put(C14170v8.h.f104159W, c21556elValueAt.f152008b);
                            contentValues.put(TtmlNode.TAG_METADATA, byteArray);
                            String str2 = this.f152451d;
                            str2.getClass();
                            writableDatabase.replaceOrThrow(str2, null, contentValues);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f152449b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e3) {
                throw new C21954kt(e3);
            }
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136237a(HashMap<String, C21556el> map, SparseArray<String> sparseArray) throws Throwable {
            if (this.f152449b.size() != 0) {
                throw new IllegalStateException();
            }
            try {
                SQLiteDatabase readableDatabase = this.f152448a.getReadableDatabase();
                String str = this.f152450c;
                str.getClass();
                if (s32.m140609a(readableDatabase, 1, str) != 1) {
                    SQLiteDatabase writableDatabase = this.f152448a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        String str2 = this.f152450c;
                        str2.getClass();
                        s32.m140610a(writableDatabase, 1, str2, 1);
                        String str3 = this.f152451d;
                        str3.getClass();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str3));
                        writableDatabase.execSQL("CREATE TABLE " + this.f152451d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                SQLiteDatabase readableDatabase2 = this.f152448a.getReadableDatabase();
                String str4 = this.f152451d;
                str4.getClass();
                Cursor cursorQuery = readableDatabase2.query(str4, f152447e, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    try {
                        int i3 = cursorQuery.getInt(0);
                        String string = cursorQuery.getString(1);
                        string.getClass();
                        map.put(string, new C21556el(i3, string, C21618fl.m136221a(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2))))));
                        sparseArray.put(i3, string);
                    } catch (Throwable th2) {
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                cursorQuery.close();
            } catch (SQLiteException e3) {
                map.clear();
                sparseArray.clear();
                throw new C21954kt(e3);
            }
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final boolean mo136238a() throws Throwable {
            SQLiteDatabase readableDatabase = this.f152448a.getReadableDatabase();
            String str = this.f152450c;
            str.getClass();
            return s32.m140609a(readableDatabase, 1, str) != -1;
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: b */
        public final void mo136239b() throws Throwable {
            InterfaceC22020lt interfaceC22020lt = this.f152448a;
            String str = this.f152450c;
            str.getClass();
            try {
                String strConcat = "ExoPlayerCacheIndex".concat(str);
                SQLiteDatabase writableDatabase = interfaceC22020lt.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    int i3 = s32.f158188a;
                    try {
                        if (u12.m141299a(writableDatabase, "ExoPlayerVersions")) {
                            writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                        }
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + strConcat);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (SQLException e3) {
                        throw new C21954kt(e3);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            } catch (SQLException e4) {
                throw new C21954kt(e4);
            }
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: b */
        public final void mo136240b(HashMap<String, C21556el> map) throws Throwable {
            try {
                SQLiteDatabase writableDatabase = this.f152448a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    String str = this.f152450c;
                    str.getClass();
                    s32.m140610a(writableDatabase, 1, str, 1);
                    String str2 = this.f152451d;
                    str2.getClass();
                    writableDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
                    writableDatabase.execSQL("CREATE TABLE " + this.f152451d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
                    for (C21556el c21556el : map.values()) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        C22789xw c22789xwM135861a = c21556el.m135861a();
                        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                        Set<Map.Entry<String, byte[]>> setM142876a = c22789xwM135861a.m142876a();
                        dataOutputStream.writeInt(setM142876a.size());
                        for (Map.Entry<String, byte[]> entry : setM142876a) {
                            dataOutputStream.writeUTF(entry.getKey());
                            byte[] value = entry.getValue();
                            dataOutputStream.writeInt(value.length);
                            dataOutputStream.write(value);
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("id", Integer.valueOf(c21556el.f152007a));
                        contentValues.put(C14170v8.h.f104159W, c21556el.f152008b);
                        contentValues.put(TtmlNode.TAG_METADATA, byteArray);
                        String str3 = this.f152451d;
                        str3.getClass();
                        writableDatabase.replaceOrThrow(str3, null, contentValues);
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f152449b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e3) {
                throw new C21954kt(e3);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fl$b */
    /* JADX INFO: loaded from: classes8.dex */
    private static class b implements c {

        /* JADX INFO: renamed from: a */
        private final boolean f152452a = false;

        /* JADX INFO: renamed from: b */
        @Nullable
        private final Cipher f152453b = null;

        /* JADX INFO: renamed from: c */
        @Nullable
        private final SecretKeySpec f152454c = null;

        /* JADX INFO: renamed from: d */
        @Nullable
        private final SecureRandom f152455d = null;

        /* JADX INFO: renamed from: e */
        private final C22243pf f152456e;

        /* JADX INFO: renamed from: f */
        private boolean f152457f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private bl1 f152458g;

        public b(File file) {
            this.f152456e = new C22243pf(file);
        }

        /* JADX INFO: renamed from: a */
        private static int m136241a(C21556el c21556el, int i3) {
            int iHashCode = c21556el.f152008b.hashCode() + (c21556el.f152007a * 31);
            if (i3 >= 2) {
                return (iHashCode * 31) + c21556el.m135861a().hashCode();
            }
            long jM142877b = c21556el.m135861a().m142877b();
            return (iHashCode * 31) + ((int) (jM142877b ^ (jM142877b >>> 32)));
        }

        /* JADX INFO: renamed from: a */
        private static C21556el m136242a(int i3, DataInputStream dataInputStream) throws IOException {
            C22789xw c22789xwM136221a;
            int i4 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i3 < 2) {
                long j3 = dataInputStream.readLong();
                C22456sp c22456sp = new C22456sp();
                C22456sp.m140796a(c22456sp, j3);
                c22789xwM136221a = C22789xw.f161082c.m142875a(c22456sp);
            } else {
                c22789xwM136221a = C21618fl.m136221a(dataInputStream);
            }
            return new C21556el(i4, utf, c22789xwM136221a);
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136233a(long j3) {
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136234a(C21556el c21556el) {
            this.f152457f = true;
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136235a(C21556el c21556el, boolean z2) {
            this.f152457f = true;
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136236a(HashMap<String, C21556el> map) throws Throwable {
            if (this.f152457f) {
                mo136240b(map);
            }
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final void mo136237a(HashMap<String, C21556el> map, SparseArray<String> sparseArray) throws Throwable {
            if (this.f152457f) {
                throw new IllegalStateException();
            }
            if (this.f152456e.m139784b()) {
                DataInputStream dataInputStream = null;
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f152456e.m139785c());
                    DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                    try {
                        int i3 = dataInputStream2.readInt();
                        if (i3 < 0 || i3 > 2) {
                            u12.m141297a((Closeable) dataInputStream2);
                        } else {
                            if ((dataInputStream2.readInt() & 1) != 0) {
                                if (this.f152453b == null) {
                                    u12.m141297a((Closeable) dataInputStream2);
                                } else {
                                    byte[] bArr = new byte[16];
                                    dataInputStream2.readFully(bArr);
                                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                                    try {
                                        Cipher cipher = this.f152453b;
                                        SecretKeySpec secretKeySpec = this.f152454c;
                                        int i4 = u12.f159069a;
                                        cipher.init(2, secretKeySpec, ivParameterSpec);
                                        dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f152453b));
                                    } catch (InvalidAlgorithmParameterException e3) {
                                        e = e3;
                                        throw new IllegalStateException(e);
                                    } catch (InvalidKeyException e4) {
                                        e = e4;
                                        throw new IllegalStateException(e);
                                    }
                                }
                            } else if (this.f152452a) {
                                this.f152457f = true;
                            }
                            int i5 = dataInputStream2.readInt();
                            int iM136241a = 0;
                            for (int i6 = 0; i6 < i5; i6++) {
                                C21556el c21556elM136242a = m136242a(i3, dataInputStream2);
                                map.put(c21556elM136242a.f152008b, c21556elM136242a);
                                sparseArray.put(c21556elM136242a.f152007a, c21556elM136242a.f152008b);
                                iM136241a += m136241a(c21556elM136242a, i3);
                            }
                            int i7 = dataInputStream2.readInt();
                            boolean z2 = dataInputStream2.read() == -1;
                            if (i7 == iM136241a && z2) {
                                u12.m141297a((Closeable) dataInputStream2);
                                return;
                            }
                            u12.m141297a((Closeable) dataInputStream2);
                        }
                    } catch (IOException unused) {
                        dataInputStream = dataInputStream2;
                        if (dataInputStream != null) {
                            u12.m141297a((Closeable) dataInputStream);
                        }
                    } catch (Throwable th) {
                        th = th;
                        dataInputStream = dataInputStream2;
                        if (dataInputStream != null) {
                            u12.m141297a((Closeable) dataInputStream);
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                } catch (Throwable th2) {
                    th = th2;
                }
                map.clear();
                sparseArray.clear();
                this.f152456e.m139782a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: a */
        public final boolean mo136238a() {
            return this.f152456e.m139784b();
        }

        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: b */
        public final void mo136239b() {
            this.f152456e.m139782a();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.yandex.mobile.ads.impl.C21618fl.c
        /* JADX INFO: renamed from: b */
        public final void mo136240b(HashMap<String, C21556el> map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamM139786d = this.f152456e.m139786d();
                bl1 bl1Var = this.f152458g;
                if (bl1Var == null) {
                    this.f152458g = new bl1(outputStreamM139786d);
                } else {
                    bl1Var.m134532a(outputStreamM139786d);
                }
                bl1 bl1Var2 = this.f152458g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(bl1Var2);
                try {
                    dataOutputStream2.writeInt(2);
                    dataOutputStream2.writeInt(this.f152452a ? 1 : 0);
                    if (this.f152452a) {
                        byte[] bArr = new byte[16];
                        SecureRandom secureRandom = this.f152455d;
                        int i3 = u12.f159069a;
                        secureRandom.nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            this.f152453b.init(1, this.f152454c, new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(bl1Var2, this.f152453b));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e4) {
                            e = e4;
                            throw new IllegalStateException(e);
                        }
                    }
                    try {
                        dataOutputStream2.writeInt(map.size());
                        int iM136241a = 0;
                        for (C21556el c21556el : map.values()) {
                            dataOutputStream2.writeInt(c21556el.f152007a);
                            dataOutputStream2.writeUTF(c21556el.f152008b);
                            Set<Map.Entry<String, byte[]>> setM142876a = c21556el.m135861a().m142876a();
                            dataOutputStream2.writeInt(setM142876a.size());
                            for (Map.Entry<String, byte[]> entry : setM142876a) {
                                dataOutputStream2.writeUTF(entry.getKey());
                                byte[] value = entry.getValue();
                                dataOutputStream2.writeInt(value.length);
                                dataOutputStream2.write(value);
                            }
                            iM136241a += m136241a(c21556el, 2);
                        }
                        dataOutputStream2.writeInt(iM136241a);
                        this.f152456e.m139783a(dataOutputStream2);
                        int i4 = u12.f159069a;
                        this.f152457f = false;
                    } catch (Throwable th) {
                        th = th;
                        dataOutputStream = dataOutputStream2;
                        dataOutputStream2 = dataOutputStream;
                        u12.m141297a((Closeable) dataOutputStream2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    u12.m141297a((Closeable) dataOutputStream2);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fl$c */
    private interface c {
        /* JADX INFO: renamed from: a */
        void mo136233a(long j3);

        /* JADX INFO: renamed from: a */
        void mo136234a(C21556el c21556el);

        /* JADX INFO: renamed from: a */
        void mo136235a(C21556el c21556el, boolean z2);

        /* JADX INFO: renamed from: a */
        void mo136236a(HashMap<String, C21556el> map) throws Throwable;

        /* JADX INFO: renamed from: a */
        void mo136237a(HashMap<String, C21556el> map, SparseArray<String> sparseArray) throws Throwable;

        /* JADX INFO: renamed from: a */
        boolean mo136238a() throws Throwable;

        /* JADX INFO: renamed from: b */
        void mo136239b() throws Throwable;

        /* JADX INFO: renamed from: b */
        void mo136240b(HashMap<String, C21556el> map) throws Throwable;
    }

    public C21618fl(@Nullable s20 s20Var, @Nullable File file) {
        a aVar = new a(s20Var);
        b bVar = new b(new File(file, "monetization_cached_content_index.exi"));
        this.f152445e = aVar;
        this.f152446f = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C22789xw m136221a(DataInputStream dataInputStream) throws IOException {
        int i3 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < i3; i4++) {
            String utf = dataInputStream.readUTF();
            int i5 = dataInputStream.readInt();
            if (i5 < 0) {
                throw new IOException(C22550uc.m141386a("Invalid value size: ", i5));
            }
            int iMin = Math.min(i5, 10485760);
            byte[] bArrCopyOf = u12.f159074f;
            int i6 = 0;
            while (i6 != i5) {
                int i7 = i6 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i7);
                dataInputStream.readFully(bArrCopyOf, i6, iMin);
                iMin = Math.min(i5 - i7, 10485760);
                i6 = i7;
            }
            map.put(utf, bArrCopyOf);
        }
        return new C22789xw(map);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21556el m136223a(String str) {
        return this.f152441a.get(str);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m136224a(int i3) {
        return this.f152442b.get(i3);
    }

    /* JADX INFO: renamed from: a */
    public final Collection<C21556el> m136225a() {
        return Collections.unmodifiableCollection(this.f152441a.values());
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m136226a(long j3) throws Throwable {
        c cVar;
        this.f152445e.mo136233a(j3);
        c cVar2 = this.f152446f;
        if (cVar2 != null) {
            cVar2.mo136233a(j3);
        }
        if (this.f152445e.mo136238a() || (cVar = this.f152446f) == null || !cVar.mo136238a()) {
            this.f152445e.mo136237a(this.f152441a, this.f152442b);
        } else {
            this.f152446f.mo136237a(this.f152441a, this.f152442b);
            this.f152445e.mo136240b(this.f152441a);
        }
        c cVar3 = this.f152446f;
        if (cVar3 != null) {
            cVar3.mo136239b();
            this.f152446f = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136227a(String str, C22456sp c22456sp) {
        C21556el c21556elM136230c = m136230c(str);
        if (c21556elM136230c.m135865a(c22456sp)) {
            this.f152445e.mo136234a(c21556elM136230c);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C22789xw m136228b(String str) {
        C21556el c21556el = this.f152441a.get(str);
        return c21556el != null ? c21556el.m135861a() : C22789xw.f161082c;
    }

    /* JADX INFO: renamed from: b */
    public final void m136229b() {
        Iterator it = ag0.m133945a(this.f152441a.keySet()).iterator();
        while (it.hasNext()) {
            m136232d((String) it.next());
        }
    }

    /* JADX INFO: renamed from: c */
    public final C21556el m136230c(String str) {
        C21556el c21556el = this.f152441a.get(str);
        if (c21556el != null) {
            return c21556el;
        }
        SparseArray<String> sparseArray = this.f152442b;
        int size = sparseArray.size();
        int i3 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i3 < size && i3 == sparseArray.keyAt(i3)) {
                i3++;
            }
            iKeyAt = i3;
        }
        C21556el c21556el2 = new C21556el(iKeyAt, str, C22789xw.f161082c);
        this.f152441a.put(str, c21556el2);
        this.f152442b.put(iKeyAt, str);
        this.f152444d.put(iKeyAt, true);
        this.f152445e.mo136234a(c21556el2);
        return c21556el2;
    }

    @WorkerThread
    /* JADX INFO: renamed from: c */
    public final void m136231c() throws Throwable {
        this.f152445e.mo136236a(this.f152441a);
        int size = this.f152443c.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f152442b.remove(this.f152443c.keyAt(i3));
        }
        this.f152443c.clear();
        this.f152444d.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m136232d(String str) {
        C21556el c21556el = this.f152441a.get(str);
        if (c21556el != null && c21556el.m135868c() && c21556el.m135870d()) {
            this.f152441a.remove(str);
            int i3 = c21556el.f152007a;
            boolean z2 = this.f152444d.get(i3);
            this.f152445e.mo136235a(c21556el, z2);
            if (z2) {
                this.f152442b.remove(i3);
                this.f152444d.delete(i3);
            } else {
                this.f152442b.put(i3, null);
                this.f152443c.put(i3, true);
            }
        }
    }
}
