package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.AtomicFile;
import androidx.media3.common.util.Util;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.VersionTable;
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

/* JADX INFO: loaded from: classes3.dex */
class CachedContentIndex {

    /* JADX INFO: renamed from: a */
    private final HashMap f40266a;

    /* JADX INFO: renamed from: b */
    private final SparseArray f40267b;

    /* JADX INFO: renamed from: c */
    private final SparseBooleanArray f40268c;

    /* JADX INFO: renamed from: d */
    private final SparseBooleanArray f40269d;

    /* JADX INFO: renamed from: e */
    private Storage f40270e;

    /* JADX INFO: renamed from: f */
    private Storage f40271f;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class DatabaseStorage implements Storage {

        /* JADX INFO: renamed from: e */
        private static final String[] f40272e = {"id", C14170v8.h.f104159W, TtmlNode.TAG_METADATA};

        /* JADX INFO: renamed from: a */
        private final DatabaseProvider f40273a;

        /* JADX INFO: renamed from: b */
        private final SparseArray f40274b;

        /* JADX INFO: renamed from: c */
        private String f40275c;

        /* JADX INFO: renamed from: d */
        private String f40276d;

        /* JADX INFO: renamed from: h */
        private void m33285h(SQLiteDatabase sQLiteDatabase, CachedContent cachedContent) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CachedContentIndex.m33273r(cachedContent.m33255d(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(cachedContent.f40259a));
            contentValues.put(C14170v8.h.f104159W, cachedContent.f40260b);
            contentValues.put(TtmlNode.TAG_METADATA, byteArray);
            sQLiteDatabase.replaceOrThrow((String) Assertions.m32644e(this.f40276d), null, contentValues);
        }

        /* JADX INFO: renamed from: i */
        private static void m33286i(DatabaseProvider databaseProvider, String str) throws DatabaseIOException {
            try {
                String strM33290m = m33290m(str);
                SQLiteDatabase writableDatabase = databaseProvider.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.m33103c(writableDatabase, 1, str);
                    m33288k(writableDatabase, strM33290m);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }

        /* JADX INFO: renamed from: j */
        private void m33287j(SQLiteDatabase sQLiteDatabase, int i3) {
            sQLiteDatabase.delete((String) Assertions.m32644e(this.f40276d), "id = ?", new String[]{Integer.toString(i3)});
        }

        /* JADX INFO: renamed from: k */
        private static void m33288k(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        /* JADX INFO: renamed from: l */
        private Cursor m33289l() {
            return this.f40273a.getReadableDatabase().query((String) Assertions.m32644e(this.f40276d), f40272e, null, null, null, null, null);
        }

        /* JADX INFO: renamed from: m */
        private static String m33290m(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        /* JADX INFO: renamed from: n */
        private void m33291n(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException {
            VersionTable.m33104d(sQLiteDatabase, 1, (String) Assertions.m32644e(this.f40275c), 1);
            m33288k(sQLiteDatabase, (String) Assertions.m32644e(this.f40276d));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f40276d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: a */
        public void mo33292a(long j3) {
            String hexString = Long.toHexString(j3);
            this.f40275c = hexString;
            this.f40276d = m33290m(hexString);
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: b */
        public void mo33293b(HashMap map) throws DatabaseIOException {
            try {
                SQLiteDatabase writableDatabase = this.f40273a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m33291n(writableDatabase);
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        m33285h(writableDatabase, (CachedContent) it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f40274b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: c */
        public boolean mo33294c() throws DatabaseIOException {
            try {
                return VersionTable.m33102b(this.f40273a.getReadableDatabase(), 1, (String) Assertions.m32644e(this.f40275c)) != -1;
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: d */
        public void mo33295d(HashMap map) throws DatabaseIOException {
            if (this.f40274b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f40273a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i3 = 0; i3 < this.f40274b.size(); i3++) {
                    try {
                        CachedContent cachedContent = (CachedContent) this.f40274b.valueAt(i3);
                        if (cachedContent == null) {
                            m33287j(writableDatabase, this.f40274b.keyAt(i3));
                        } else {
                            m33285h(writableDatabase, cachedContent);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f40274b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e3) {
                throw new DatabaseIOException(e3);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public void delete() throws DatabaseIOException {
            m33286i(this.f40273a, (String) Assertions.m32644e(this.f40275c));
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: e */
        public void mo33296e(HashMap map, SparseArray sparseArray) throws DatabaseIOException {
            Assertions.m32646g(this.f40274b.size() == 0);
            try {
                if (VersionTable.m33102b(this.f40273a.getReadableDatabase(), 1, (String) Assertions.m32644e(this.f40275c)) != 1) {
                    SQLiteDatabase writableDatabase = this.f40273a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        m33291n(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorM33289l = m33289l();
                while (cursorM33289l.moveToNext()) {
                    try {
                        CachedContent cachedContent = new CachedContent(cursorM33289l.getInt(0), (String) Assertions.m32644e(cursorM33289l.getString(1)), CachedContentIndex.m33272o(new DataInputStream(new ByteArrayInputStream(cursorM33289l.getBlob(2)))));
                        map.put(cachedContent.f40260b, cachedContent);
                        sparseArray.put(cachedContent.f40259a, cachedContent.f40260b);
                    } catch (Throwable th2) {
                        if (cursorM33289l != null) {
                            try {
                                cursorM33289l.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                cursorM33289l.close();
            } catch (SQLiteException e3) {
                map.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e3);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: f */
        public void mo33297f(CachedContent cachedContent) {
            this.f40274b.put(cachedContent.f40259a, cachedContent);
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: g */
        public void mo33298g(CachedContent cachedContent, boolean z2) {
            if (z2) {
                this.f40274b.delete(cachedContent.f40259a);
            } else {
                this.f40274b.put(cachedContent.f40259a, null);
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class LegacyStorage implements Storage {

        /* JADX INFO: renamed from: a */
        private final boolean f40277a;

        /* JADX INFO: renamed from: b */
        private final Cipher f40278b;

        /* JADX INFO: renamed from: c */
        private final SecretKeySpec f40279c;

        /* JADX INFO: renamed from: d */
        private final SecureRandom f40280d;

        /* JADX INFO: renamed from: e */
        private final AtomicFile f40281e;

        /* JADX INFO: renamed from: f */
        private boolean f40282f;

        /* JADX INFO: renamed from: g */
        private ReusableBufferedOutputStream f40283g;

        /* JADX INFO: renamed from: h */
        private int m33299h(CachedContent cachedContent, int i3) {
            int iHashCode = (cachedContent.f40259a * 31) + cachedContent.f40260b.hashCode();
            if (i3 >= 2) {
                return (iHashCode * 31) + cachedContent.m33255d().hashCode();
            }
            long jM33347a = AbstractC2563c.m33347a(cachedContent.m33255d());
            return (iHashCode * 31) + ((int) (jM33347a ^ (jM33347a >>> 32)));
        }

        /* JADX INFO: renamed from: i */
        private CachedContent m33300i(int i3, DataInputStream dataInputStream) throws IOException {
            DefaultContentMetadata defaultContentMetadataM33272o;
            int i4 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i3 < 2) {
                long j3 = dataInputStream.readLong();
                ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                ContentMetadataMutations.m33305g(contentMetadataMutations, j3);
                defaultContentMetadataM33272o = DefaultContentMetadata.f40286c.m33317c(contentMetadataMutations);
            } else {
                defaultContentMetadataM33272o = CachedContentIndex.m33272o(dataInputStream);
            }
            return new CachedContent(i4, utf, defaultContentMetadataM33272o);
        }

        /* JADX INFO: renamed from: j */
        private boolean m33301j(HashMap map, SparseArray sparseArray) throws Throwable {
            if (!this.f40281e.m32653c()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f40281e.m32654d());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i3 = dataInputStream2.readInt();
                    if (i3 >= 0 && i3 <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.f40278b == null) {
                                Util.m33011m(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.f40278b.init(2, (Key) Util.m32999i(this.f40279c), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f40278b));
                            } catch (InvalidAlgorithmParameterException e3) {
                                e = e3;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e4) {
                                e = e4;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.f40277a) {
                            this.f40282f = true;
                        }
                        int i4 = dataInputStream2.readInt();
                        int iM33299h = 0;
                        for (int i5 = 0; i5 < i4; i5++) {
                            CachedContent cachedContentM33300i = m33300i(i3, dataInputStream2);
                            map.put(cachedContentM33300i.f40260b, cachedContentM33300i);
                            sparseArray.put(cachedContentM33300i.f40259a, cachedContentM33300i.f40260b);
                            iM33299h += m33299h(cachedContentM33300i, i3);
                        }
                        int i6 = dataInputStream2.readInt();
                        boolean z2 = dataInputStream2.read() == -1;
                        if (i6 == iM33299h && z2) {
                            Util.m33011m(dataInputStream2);
                            return true;
                        }
                        Util.m33011m(dataInputStream2);
                        return false;
                    }
                    Util.m33011m(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.m33011m(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.m33011m(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        /* JADX INFO: renamed from: k */
        private void m33302k(CachedContent cachedContent, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(cachedContent.f40259a);
            dataOutputStream.writeUTF(cachedContent.f40260b);
            CachedContentIndex.m33273r(cachedContent.m33255d(), dataOutputStream);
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
        private void m33303l(HashMap map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamM32655f = this.f40281e.m32655f();
                ReusableBufferedOutputStream reusableBufferedOutputStream = this.f40283g;
                if (reusableBufferedOutputStream == null) {
                    this.f40283g = new ReusableBufferedOutputStream(outputStreamM32655f);
                } else {
                    reusableBufferedOutputStream.m33320a(outputStreamM32655f);
                }
                ReusableBufferedOutputStream reusableBufferedOutputStream2 = this.f40283g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(reusableBufferedOutputStream2);
                try {
                    dataOutputStream2.writeInt(2);
                    int iM33299h = 0;
                    dataOutputStream2.writeInt(this.f40277a ? 1 : 0);
                    if (this.f40277a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) Util.m32999i(this.f40280d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) Util.m32999i(this.f40278b)).init(1, (Key) Util.m32999i(this.f40279c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(reusableBufferedOutputStream2, this.f40278b));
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
                        m33302k(cachedContent, dataOutputStream2);
                        iM33299h += m33299h(cachedContent, 2);
                    }
                    dataOutputStream2.writeInt(iM33299h);
                    this.f40281e.m32652b(dataOutputStream2);
                    Util.m33011m(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    Util.m33011m(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: a */
        public void mo33292a(long j3) {
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: b */
        public void mo33293b(HashMap map) throws Throwable {
            m33303l(map);
            this.f40282f = false;
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: c */
        public boolean mo33294c() {
            return this.f40281e.m32653c();
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: d */
        public void mo33295d(HashMap map) throws Throwable {
            if (this.f40282f) {
                mo33293b(map);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public void delete() {
            this.f40281e.m32651a();
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: e */
        public void mo33296e(HashMap map, SparseArray sparseArray) {
            Assertions.m32646g(!this.f40282f);
            if (m33301j(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f40281e.m32651a();
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: f */
        public void mo33297f(CachedContent cachedContent) {
            this.f40282f = true;
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: g */
        public void mo33298g(CachedContent cachedContent, boolean z2) {
            this.f40282f = true;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private interface Storage {
        /* JADX INFO: renamed from: a */
        void mo33292a(long j3);

        /* JADX INFO: renamed from: b */
        void mo33293b(HashMap map);

        /* JADX INFO: renamed from: c */
        boolean mo33294c();

        /* JADX INFO: renamed from: d */
        void mo33295d(HashMap map);

        void delete();

        /* JADX INFO: renamed from: e */
        void mo33296e(HashMap map, SparseArray sparseArray);

        /* JADX INFO: renamed from: f */
        void mo33297f(CachedContent cachedContent);

        /* JADX INFO: renamed from: g */
        void mo33298g(CachedContent cachedContent, boolean z2);
    }

    /* JADX INFO: renamed from: c */
    private CachedContent m33269c(String str) {
        int iM33270j = m33270j(this.f40267b);
        CachedContent cachedContent = new CachedContent(iM33270j, str);
        this.f40266a.put(str, cachedContent);
        this.f40267b.put(iM33270j, str);
        this.f40269d.put(iM33270j, true);
        this.f40270e.mo33297f(cachedContent);
        return cachedContent;
    }

    /* JADX INFO: renamed from: j */
    static int m33270j(SparseArray sparseArray) {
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
    public static boolean m33271m(String str) {
        return str.startsWith(com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex.FILE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static DefaultContentMetadata m33272o(DataInputStream dataInputStream) throws IOException {
        int i3 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < i3; i4++) {
            String utf = dataInputStream.readUTF();
            int i5 = dataInputStream.readInt();
            if (i5 < 0) {
                throw new IOException("Invalid value size: " + i5);
            }
            int iMin = Math.min(i5, 10485760);
            byte[] bArrCopyOf = Util.f39948f;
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
    public static void m33273r(DefaultContentMetadata defaultContentMetadata, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setM33318d = defaultContentMetadata.m33318d();
        dataOutputStream.writeInt(setM33318d.size());
        for (Map.Entry entry : setM33318d) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m33274d(String str, ContentMetadataMutations contentMetadataMutations) {
        CachedContent cachedContentM33280k = m33280k(str);
        if (cachedContentM33280k.m33253b(contentMetadataMutations)) {
            this.f40270e.mo33297f(cachedContentM33280k);
        }
    }

    /* JADX INFO: renamed from: e */
    public int m33275e(String str) {
        return m33280k(str).f40259a;
    }

    /* JADX INFO: renamed from: f */
    public CachedContent m33276f(String str) {
        return (CachedContent) this.f40266a.get(str);
    }

    /* JADX INFO: renamed from: g */
    public Collection m33277g() {
        return Collections.unmodifiableCollection(this.f40266a.values());
    }

    /* JADX INFO: renamed from: h */
    public ContentMetadata m33278h(String str) {
        CachedContent cachedContentM33276f = m33276f(str);
        return cachedContentM33276f != null ? cachedContentM33276f.m33255d() : DefaultContentMetadata.f40286c;
    }

    /* JADX INFO: renamed from: i */
    public String m33279i(int i3) {
        return (String) this.f40267b.get(i3);
    }

    /* JADX INFO: renamed from: k */
    public CachedContent m33280k(String str) {
        CachedContent cachedContent = (CachedContent) this.f40266a.get(str);
        return cachedContent == null ? m33269c(str) : cachedContent;
    }

    /* JADX INFO: renamed from: l */
    public void m33281l(long j3) {
        Storage storage;
        this.f40270e.mo33292a(j3);
        Storage storage2 = this.f40271f;
        if (storage2 != null) {
            storage2.mo33292a(j3);
        }
        if (this.f40270e.mo33294c() || (storage = this.f40271f) == null || !storage.mo33294c()) {
            this.f40270e.mo33296e(this.f40266a, this.f40267b);
        } else {
            this.f40271f.mo33296e(this.f40266a, this.f40267b);
            this.f40270e.mo33293b(this.f40266a);
        }
        Storage storage3 = this.f40271f;
        if (storage3 != null) {
            storage3.delete();
            this.f40271f = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m33282n(String str) {
        CachedContent cachedContent = (CachedContent) this.f40266a.get(str);
        if (cachedContent != null && cachedContent.m33258g() && cachedContent.m33260i()) {
            this.f40266a.remove(str);
            int i3 = cachedContent.f40259a;
            boolean z2 = this.f40269d.get(i3);
            this.f40270e.mo33298g(cachedContent, z2);
            if (z2) {
                this.f40267b.remove(i3);
                this.f40269d.delete(i3);
            } else {
                this.f40267b.put(i3, null);
                this.f40268c.put(i3, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public void m33283p() {
        UnmodifiableIterator it = ImmutableSet.m80311v(this.f40266a.keySet()).iterator();
        while (it.hasNext()) {
            m33282n((String) it.next());
        }
    }

    /* JADX INFO: renamed from: q */
    public void m33284q() {
        this.f40270e.mo33295d(this.f40266a);
        int size = this.f40268c.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f40267b.remove(this.f40268c.keyAt(i3));
        }
        this.f40268c.clear();
        this.f40269d.clear();
    }
}
