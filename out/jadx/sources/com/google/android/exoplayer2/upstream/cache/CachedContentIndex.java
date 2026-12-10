package com.google.android.exoplayer2.upstream.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.AtomicFile;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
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

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
class CachedContentIndex {

    /* JADX INFO: renamed from: a */
    private final HashMap f80303a;

    /* JADX INFO: renamed from: b */
    private final SparseArray f80304b;

    /* JADX INFO: renamed from: c */
    private final SparseBooleanArray f80305c;

    /* JADX INFO: renamed from: d */
    private final SparseBooleanArray f80306d;

    /* JADX INFO: renamed from: e */
    private Storage f80307e;

    /* JADX INFO: renamed from: f */
    private Storage f80308f;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class DatabaseStorage implements Storage {

        /* JADX INFO: renamed from: e */
        private static final String[] f80309e = {"id", C14170v8.h.f104159W, TtmlNode.TAG_METADATA};

        /* JADX INFO: renamed from: a */
        private final DatabaseProvider f80310a;

        /* JADX INFO: renamed from: b */
        private final SparseArray f80311b;

        /* JADX INFO: renamed from: c */
        private String f80312c;

        /* JADX INFO: renamed from: d */
        private String f80313d;

        /* JADX INFO: renamed from: h */
        private void m73496h(SQLiteDatabase sQLiteDatabase, CachedContent cachedContent) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CachedContentIndex.m73484r(cachedContent.m73466d(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(cachedContent.f80296a));
            contentValues.put(C14170v8.h.f104159W, cachedContent.f80297b);
            contentValues.put(TtmlNode.TAG_METADATA, byteArray);
            sQLiteDatabase.replaceOrThrow((String) Assertions.m73586e(this.f80313d), null, contentValues);
        }

        /* JADX INFO: renamed from: i */
        private static void m73497i(DatabaseProvider databaseProvider, String str) throws DatabaseIOException {
            try {
                String strM73501m = m73501m(str);
                SQLiteDatabase writableDatabase = databaseProvider.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.m69040c(writableDatabase, 1, str);
                    m73499k(writableDatabase, strM73501m);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }

        /* JADX INFO: renamed from: j */
        private void m73498j(SQLiteDatabase sQLiteDatabase, int i3) {
            sQLiteDatabase.delete((String) Assertions.m73586e(this.f80313d), "id = ?", new String[]{Integer.toString(i3)});
        }

        /* JADX INFO: renamed from: k */
        private static void m73499k(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        /* JADX INFO: renamed from: l */
        private Cursor m73500l() {
            return this.f80310a.getReadableDatabase().query((String) Assertions.m73586e(this.f80313d), f80309e, null, null, null, null, null);
        }

        /* JADX INFO: renamed from: m */
        private static String m73501m(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        /* JADX INFO: renamed from: n */
        private void m73502n(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException {
            VersionTable.m69041d(sQLiteDatabase, 1, (String) Assertions.m73586e(this.f80312c), 1);
            m73499k(sQLiteDatabase, (String) Assertions.m73586e(this.f80313d));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f80313d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: a */
        public void mo73503a(long j3) {
            String hexString = Long.toHexString(j3);
            this.f80312c = hexString;
            this.f80313d = m73501m(hexString);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: b */
        public void mo73504b(HashMap map) throws DatabaseIOException {
            try {
                SQLiteDatabase writableDatabase = this.f80310a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m73502n(writableDatabase);
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        m73496h(writableDatabase, (CachedContent) it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f80311b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: c */
        public boolean mo73505c() throws DatabaseIOException {
            try {
                return VersionTable.m69039b(this.f80310a.getReadableDatabase(), 1, (String) Assertions.m73586e(this.f80312c)) != -1;
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: d */
        public void mo73506d(HashMap map) throws DatabaseIOException {
            if (this.f80311b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f80310a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i3 = 0; i3 < this.f80311b.size(); i3++) {
                    try {
                        CachedContent cachedContent = (CachedContent) this.f80311b.valueAt(i3);
                        if (cachedContent == null) {
                            m73498j(writableDatabase, this.f80311b.keyAt(i3));
                        } else {
                            m73496h(writableDatabase, cachedContent);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f80311b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void delete() throws DatabaseIOException {
            m73497i(this.f80310a, (String) Assertions.m73586e(this.f80312c));
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: e */
        public void mo73507e(HashMap map, SparseArray sparseArray) throws DatabaseIOException {
            Assertions.m73588g(this.f80311b.size() == 0);
            try {
                if (VersionTable.m69039b(this.f80310a.getReadableDatabase(), 1, (String) Assertions.m73586e(this.f80312c)) != 1) {
                    SQLiteDatabase writableDatabase = this.f80310a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        m73502n(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorM73500l = m73500l();
                while (cursorM73500l.moveToNext()) {
                    try {
                        CachedContent cachedContent = new CachedContent(cursorM73500l.getInt(0), (String) Assertions.m73586e(cursorM73500l.getString(1)), CachedContentIndex.m73483o(new DataInputStream(new ByteArrayInputStream(cursorM73500l.getBlob(2)))));
                        map.put(cachedContent.f80297b, cachedContent);
                        sparseArray.put(cachedContent.f80296a, cachedContent.f80297b);
                    } catch (Throwable th2) {
                        if (cursorM73500l != null) {
                            try {
                                cursorM73500l.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                cursorM73500l.close();
            } catch (SQLiteException e3) {
                map.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e3);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: f */
        public void mo73508f(CachedContent cachedContent, boolean z2) {
            if (z2) {
                this.f80311b.delete(cachedContent.f80296a);
            } else {
                this.f80311b.put(cachedContent.f80296a, null);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: g */
        public void mo73509g(CachedContent cachedContent) {
            this.f80311b.put(cachedContent.f80296a, cachedContent);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class LegacyStorage implements Storage {

        /* JADX INFO: renamed from: a */
        private final boolean f80314a;

        /* JADX INFO: renamed from: b */
        private final Cipher f80315b;

        /* JADX INFO: renamed from: c */
        private final SecretKeySpec f80316c;

        /* JADX INFO: renamed from: d */
        private final SecureRandom f80317d;

        /* JADX INFO: renamed from: e */
        private final AtomicFile f80318e;

        /* JADX INFO: renamed from: f */
        private boolean f80319f;

        /* JADX INFO: renamed from: g */
        private ReusableBufferedOutputStream f80320g;

        /* JADX INFO: renamed from: h */
        private int m73510h(CachedContent cachedContent, int i3) {
            int iHashCode = (cachedContent.f80296a * 31) + cachedContent.f80297b.hashCode();
            if (i3 >= 2) {
                return (iHashCode * 31) + cachedContent.m73466d().hashCode();
            }
            long jM73558a = AbstractC10204c.m73558a(cachedContent.m73466d());
            return (iHashCode * 31) + ((int) (jM73558a ^ (jM73558a >>> 32)));
        }

        /* JADX INFO: renamed from: i */
        private CachedContent m73511i(int i3, DataInputStream dataInputStream) throws IOException {
            DefaultContentMetadata defaultContentMetadataM73483o;
            int i4 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i3 < 2) {
                long j3 = dataInputStream.readLong();
                ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                ContentMetadataMutations.m73516g(contentMetadataMutations, j3);
                defaultContentMetadataM73483o = DefaultContentMetadata.f80323c.m73528c(contentMetadataMutations);
            } else {
                defaultContentMetadataM73483o = CachedContentIndex.m73483o(dataInputStream);
            }
            return new CachedContent(i4, utf, defaultContentMetadataM73483o);
        }

        /* JADX INFO: renamed from: j */
        private boolean m73512j(HashMap map, SparseArray sparseArray) throws Throwable {
            if (!this.f80318e.m73595c()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f80318e.m73596d());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i3 = dataInputStream2.readInt();
                    if (i3 >= 0 && i3 <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.f80315b == null) {
                                Util.m74044n(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.f80315b.init(2, (Key) Util.m74036j(this.f80316c), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f80315b));
                            } catch (InvalidAlgorithmParameterException e3) {
                                e = e3;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e4) {
                                e = e4;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.f80314a) {
                            this.f80319f = true;
                        }
                        int i4 = dataInputStream2.readInt();
                        int iM73510h = 0;
                        for (int i5 = 0; i5 < i4; i5++) {
                            CachedContent cachedContentM73511i = m73511i(i3, dataInputStream2);
                            map.put(cachedContentM73511i.f80297b, cachedContentM73511i);
                            sparseArray.put(cachedContentM73511i.f80296a, cachedContentM73511i.f80297b);
                            iM73510h += m73510h(cachedContentM73511i, i3);
                        }
                        int i6 = dataInputStream2.readInt();
                        boolean z2 = dataInputStream2.read() == -1;
                        if (i6 == iM73510h && z2) {
                            Util.m74044n(dataInputStream2);
                            return true;
                        }
                        Util.m74044n(dataInputStream2);
                        return false;
                    }
                    Util.m74044n(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.m74044n(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.m74044n(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        /* JADX INFO: renamed from: k */
        private void m73513k(CachedContent cachedContent, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(cachedContent.f80296a);
            dataOutputStream.writeUTF(cachedContent.f80297b);
            CachedContentIndex.m73484r(cachedContent.m73466d(), dataOutputStream);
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
        /* JADX INFO: renamed from: l */
        private void m73514l(HashMap map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamM73597f = this.f80318e.m73597f();
                ReusableBufferedOutputStream reusableBufferedOutputStream = this.f80320g;
                if (reusableBufferedOutputStream == null) {
                    this.f80320g = new ReusableBufferedOutputStream(outputStreamM73597f);
                } else {
                    reusableBufferedOutputStream.m73531a(outputStreamM73597f);
                }
                ReusableBufferedOutputStream reusableBufferedOutputStream2 = this.f80320g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(reusableBufferedOutputStream2);
                try {
                    dataOutputStream2.writeInt(2);
                    int iM73510h = 0;
                    dataOutputStream2.writeInt(this.f80314a ? 1 : 0);
                    if (this.f80314a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) Util.m74036j(this.f80317d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) Util.m74036j(this.f80315b)).init(1, (Key) Util.m74036j(this.f80316c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(reusableBufferedOutputStream2, this.f80315b));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e4) {
                            e = e4;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    for (CachedContent cachedContent : map.values()) {
                        m73513k(cachedContent, dataOutputStream2);
                        iM73510h += m73510h(cachedContent, 2);
                    }
                    dataOutputStream2.writeInt(iM73510h);
                    this.f80318e.m73594b(dataOutputStream2);
                    Util.m74044n(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    Util.m74044n(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: a */
        public void mo73503a(long j3) {
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: b */
        public void mo73504b(HashMap map) throws Throwable {
            m73514l(map);
            this.f80319f = false;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: c */
        public boolean mo73505c() {
            return this.f80318e.m73595c();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: d */
        public void mo73506d(HashMap map) throws Throwable {
            if (this.f80319f) {
                mo73504b(map);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        public void delete() {
            this.f80318e.m73593a();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: e */
        public void mo73507e(HashMap map, SparseArray sparseArray) {
            Assertions.m73588g(!this.f80319f);
            if (m73512j(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f80318e.m73593a();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: f */
        public void mo73508f(CachedContent cachedContent, boolean z2) {
            this.f80319f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: g */
        public void mo73509g(CachedContent cachedContent) {
            this.f80319f = true;
        }
    }

    private interface Storage {
        /* JADX INFO: renamed from: a */
        void mo73503a(long j3);

        /* JADX INFO: renamed from: b */
        void mo73504b(HashMap map);

        /* JADX INFO: renamed from: c */
        boolean mo73505c();

        /* JADX INFO: renamed from: d */
        void mo73506d(HashMap map);

        void delete();

        /* JADX INFO: renamed from: e */
        void mo73507e(HashMap map, SparseArray sparseArray);

        /* JADX INFO: renamed from: f */
        void mo73508f(CachedContent cachedContent, boolean z2);

        /* JADX INFO: renamed from: g */
        void mo73509g(CachedContent cachedContent);
    }

    /* JADX INFO: renamed from: c */
    private CachedContent m73480c(String str) {
        int iM73481j = m73481j(this.f80304b);
        CachedContent cachedContent = new CachedContent(iM73481j, str);
        this.f80303a.put(str, cachedContent);
        this.f80304b.put(iM73481j, str);
        this.f80306d.put(iM73481j, true);
        this.f80307e.mo73509g(cachedContent);
        return cachedContent;
    }

    /* JADX INFO: renamed from: j */
    static int m73481j(SparseArray sparseArray) {
        int size = sparseArray.size();
        int i3 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i3 < size && i3 == sparseArray.keyAt(i3)) {
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m73482m(String str) {
        return str.startsWith(com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex.FILE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static DefaultContentMetadata m73483o(DataInputStream dataInputStream) throws IOException {
        int i3 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < i3; i4++) {
            String utf = dataInputStream.readUTF();
            int i5 = dataInputStream.readInt();
            if (i5 < 0) {
                throw new IOException("Invalid value size: " + i5);
            }
            int iMin = Math.min(i5, 10485760);
            byte[] bArrCopyOf = Util.f80622f;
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
        return new DefaultContentMetadata(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static void m73484r(DefaultContentMetadata defaultContentMetadata, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setM73529d = defaultContentMetadata.m73529d();
        dataOutputStream.writeInt(setM73529d.size());
        for (Map.Entry entry : setM73529d) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m73485d(String str, ContentMetadataMutations contentMetadataMutations) {
        CachedContent cachedContentM73491k = m73491k(str);
        if (cachedContentM73491k.m73464b(contentMetadataMutations)) {
            this.f80307e.mo73509g(cachedContentM73491k);
        }
    }

    /* JADX INFO: renamed from: e */
    public int m73486e(String str) {
        return m73491k(str).f80296a;
    }

    /* JADX INFO: renamed from: f */
    public CachedContent m73487f(String str) {
        return (CachedContent) this.f80303a.get(str);
    }

    /* JADX INFO: renamed from: g */
    public Collection m73488g() {
        return Collections.unmodifiableCollection(this.f80303a.values());
    }

    /* JADX INFO: renamed from: h */
    public ContentMetadata m73489h(String str) {
        CachedContent cachedContentM73487f = m73487f(str);
        return cachedContentM73487f != null ? cachedContentM73487f.m73466d() : DefaultContentMetadata.f80323c;
    }

    /* JADX INFO: renamed from: i */
    public String m73490i(int i3) {
        return (String) this.f80304b.get(i3);
    }

    /* JADX INFO: renamed from: k */
    public CachedContent m73491k(String str) {
        CachedContent cachedContent = (CachedContent) this.f80303a.get(str);
        return cachedContent == null ? m73480c(str) : cachedContent;
    }

    /* JADX INFO: renamed from: l */
    public void m73492l(long j3) {
        Storage storage;
        this.f80307e.mo73503a(j3);
        Storage storage2 = this.f80308f;
        if (storage2 != null) {
            storage2.mo73503a(j3);
        }
        if (this.f80307e.mo73505c() || (storage = this.f80308f) == null || !storage.mo73505c()) {
            this.f80307e.mo73507e(this.f80303a, this.f80304b);
        } else {
            this.f80308f.mo73507e(this.f80303a, this.f80304b);
            this.f80307e.mo73504b(this.f80303a);
        }
        Storage storage3 = this.f80308f;
        if (storage3 != null) {
            storage3.delete();
            this.f80308f = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m73493n(String str) {
        CachedContent cachedContent = (CachedContent) this.f80303a.get(str);
        if (cachedContent != null && cachedContent.m73469g() && cachedContent.m73471i()) {
            this.f80303a.remove(str);
            int i3 = cachedContent.f80296a;
            boolean z2 = this.f80306d.get(i3);
            this.f80307e.mo73508f(cachedContent, z2);
            if (z2) {
                this.f80304b.remove(i3);
                this.f80306d.delete(i3);
            } else {
                this.f80304b.put(i3, null);
                this.f80305c.put(i3, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public void m73494p() {
        UnmodifiableIterator it = ImmutableSet.m80311v(this.f80303a.keySet()).iterator();
        while (it.hasNext()) {
            m73493n((String) it.next());
        }
    }

    /* JADX INFO: renamed from: q */
    public void m73495q() {
        this.f80307e.mo73506d(this.f80303a);
        int size = this.f80305c.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f80304b.remove(this.f80305c.keyAt(i3));
        }
        this.f80305c.clear();
        this.f80306d.clear();
    }
}
