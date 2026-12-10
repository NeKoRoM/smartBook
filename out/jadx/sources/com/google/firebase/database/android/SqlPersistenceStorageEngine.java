package com.google.firebase.database.android;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.UserWriteRecord;
import com.google.firebase.database.core.persistence.PersistenceStorageEngine;
import com.google.firebase.database.core.persistence.PruneForest;
import com.google.firebase.database.core.persistence.TrackedQuery;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.NodeSizeEstimator;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.util.JsonMapper;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes7.dex */
public class SqlPersistenceStorageEngine implements PersistenceStorageEngine {

    /* JADX INFO: renamed from: e */
    private static final Charset f90046e = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    private final SQLiteDatabase f90047a;

    /* JADX INFO: renamed from: b */
    private final LogWrapper f90048b;

    /* JADX INFO: renamed from: c */
    private boolean f90049c;

    /* JADX INFO: renamed from: d */
    private long f90050d = 0;

    /* JADX INFO: loaded from: classes12.dex */
    private static class PersistentCacheOpenHelper extends SQLiteOpenHelper {
        public PersistentCacheOpenHelper(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 2);
        }

        /* JADX INFO: renamed from: a */
        private void m83826a(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);");
            sQLiteDatabase.execSQL("CREATE TABLE writes (id INTEGER, path TEXT, type TEXT, part INTEGER, node BLOB, UNIQUE (id, part));");
            sQLiteDatabase.execSQL("CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);");
            sQLiteDatabase.execSQL("CREATE TABLE trackedKeys (id INTEGER, key TEXT);");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
            Utilities.m84588g(i4 == 2, "Why is onUpgrade() called with a different version?");
            if (i3 > 1) {
                throw new AssertionError("We don't handle upgrading to " + i4);
            }
            m83826a(sQLiteDatabase, "serverCache");
            sQLiteDatabase.execSQL("CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);");
            m83826a(sQLiteDatabase, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
            sQLiteDatabase.execSQL("CREATE TABLE trackedKeys (id INTEGER, key TEXT);");
            sQLiteDatabase.execSQL("CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);");
        }
    }

    public SqlPersistenceStorageEngine(Context context, com.google.firebase.database.core.Context context2, String str) {
        try {
            String strEncode = URLEncoder.encode(str, C13832nb.f102272N);
            this.f90048b = context2.m84159q("Persistence");
            this.f90047a = m83781A(context, strEncode);
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: A */
    private SQLiteDatabase m83781A(Context context, String str) {
        try {
            SQLiteDatabase writableDatabase = new PersistentCacheOpenHelper(context, str).getWritableDatabase();
            writableDatabase.rawQuery("PRAGMA locking_mode = EXCLUSIVE", null).close();
            writableDatabase.beginTransaction();
            writableDatabase.endTransaction();
            return writableDatabase;
        } catch (SQLiteException e3) {
            if (e3 instanceof SQLiteDatabaseLockedException) {
                throw new DatabaseException("Failed to gain exclusive lock to Firebase Database's offline persistence. This generally means you are using Firebase Database from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing FirebaseDatabase in your Application class. If you are intentionally using Firebase Database from multiple processes, you can only enable offline persistence (i.e. call setPersistenceEnabled(true)) in one of them.", e3);
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: C */
    private String m83782C(Path path, int i3) {
        return m83784F(path) + String.format(Locale.US, ".part-%04d", Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: E */
    private static String m83783E(String str) {
        Utilities.m84588g(str.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH), "Path keys must end with a '/'");
        return str.substring(0, str.length() - 1) + '0';
    }

    /* JADX INFO: renamed from: F */
    private static String m83784F(Path path) {
        if (path.isEmpty()) {
            return UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
        }
        return path.toString() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
    }

    /* JADX INFO: renamed from: G */
    private void m83785G(Path path, final Path path2, ImmutableTree immutableTree, final ImmutableTree immutableTree2, PruneForest pruneForest, final List list) {
        if (immutableTree.getValue() == null) {
            for (Map.Entry entry : immutableTree.m84550l()) {
                ChildKey childKey = (ChildKey) entry.getKey();
                m83785G(path, path2.m84188h(childKey), (ImmutableTree) entry.getValue(), immutableTree2.m84549k(childKey), pruneForest.m84491a((ChildKey) entry.getKey()), list);
            }
            return;
        }
        Integer num = (Integer) pruneForest.m84492b(0, new ImmutableTree.TreeVisitor<Void, Integer>() { // from class: com.google.firebase.database.android.SqlPersistenceStorageEngine.1
            @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer mo83823a(Path path3, Void r2, Integer num2) {
                return Integer.valueOf(immutableTree2.m84548j(path3) == null ? num2.intValue() + 1 : num2.intValue());
            }
        });
        if (num.intValue() > 0) {
            Path pathM84187g = path.m84187g(path2);
            if (this.f90048b.m84764f()) {
                this.f90048b.m84761b(String.format(Locale.US, "Need to rewrite %d nodes below path %s", num, pathM84187g), new Object[0]);
            }
            final Node nodeM83799x = m83799x(pathM84187g);
            pruneForest.m84492b(null, new ImmutableTree.TreeVisitor<Void, Void>() { // from class: com.google.firebase.database.android.SqlPersistenceStorageEngine.2
                @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Void mo83823a(Path path3, Void r4, Void r5) {
                    if (immutableTree2.m84548j(path3) != null) {
                        return null;
                    }
                    list.add(new Pair(path2.m84187g(path3), nodeM83799x.mo84790Q(path3)));
                    return null;
                }
            });
        }
    }

    /* JADX INFO: renamed from: H */
    private int m83786H(String str, Path path) {
        String strM83784F = m83784F(path);
        return this.f90047a.delete(str, "path >= ? AND path < ?", new String[]{strM83784F, m83783E(strM83784F)});
    }

    /* JADX INFO: renamed from: I */
    private int m83787I(Path path, Node node) {
        int iM83787I = 0;
        long jM84562b = NodeSizeEstimator.m84562b(node);
        if (!(node instanceof ChildrenNode) || jM84562b <= 16384) {
            m83788J(path, node);
            return 1;
        }
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Node estimated serialized size at path %s of %d bytes exceeds limit of %d bytes. Splitting up.", path, Long.valueOf(jM84562b), Integer.valueOf(Http2.INITIAL_MAX_FRAME_SIZE)), new Object[0]);
        }
        for (NamedNode namedNode : node) {
            iM83787I += m83787I(path.m84188h(namedNode.m84866c()), namedNode.m84867d());
        }
        if (!node.mo84788K().isEmpty()) {
            m83788J(path.m84188h(ChildKey.m84778h()), node.mo84788K());
            iM83787I++;
        }
        m83788J(path, EmptyNode.m84834k());
        return iM83787I + 1;
    }

    /* JADX INFO: renamed from: J */
    private void m83788J(Path path, Node node) {
        byte[] bArrM83790L = m83790L(node.mo84799k0(true));
        if (bArrM83790L.length < 262144) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("path", m83784F(path));
            contentValues.put("value", bArrM83790L);
            this.f90047a.insertWithOnConflict("serverCache", null, contentValues, 5);
            return;
        }
        List listM83791M = m83791M(bArrM83790L, 262144);
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b("Saving huge leaf node with " + listM83791M.size() + " parts.", new Object[0]);
        }
        for (int i3 = 0; i3 < listM83791M.size(); i3++) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("path", m83782C(path, i3));
            contentValues2.put("value", (byte[]) listM83791M.get(i3));
            this.f90047a.insertWithOnConflict("serverCache", null, contentValues2, 5);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m83789K(Path path, long j3, String str, byte[] bArr) {
        m83794P();
        this.f90047a.delete("writes", "id = ?", new String[]{String.valueOf(j3)});
        if (bArr.length < 262144) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Long.valueOf(j3));
            contentValues.put("path", m83784F(path));
            contentValues.put("type", str);
            contentValues.put("part", (Integer) null);
            contentValues.put("node", bArr);
            this.f90047a.insertWithOnConflict("writes", null, contentValues, 5);
            return;
        }
        List listM83791M = m83791M(bArr, 262144);
        for (int i3 = 0; i3 < listM83791M.size(); i3++) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("id", Long.valueOf(j3));
            contentValues2.put("path", m83784F(path));
            contentValues2.put("type", str);
            contentValues2.put("part", Integer.valueOf(i3));
            contentValues2.put("node", (byte[]) listM83791M.get(i3));
            this.f90047a.insertWithOnConflict("writes", null, contentValues2, 5);
        }
    }

    /* JADX INFO: renamed from: L */
    private byte[] m83790L(Object obj) {
        try {
            return JsonMapper.m84942d(obj).getBytes(f90046e);
        } catch (IOException e3) {
            throw new RuntimeException("Could not serialize leaf node", e3);
        }
    }

    /* JADX INFO: renamed from: M */
    private static List m83791M(byte[] bArr, int i3) {
        int length = ((bArr.length - 1) / i3) + 1;
        ArrayList arrayList = new ArrayList(length);
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = i4 * i3;
            int iMin = Math.min(i3, bArr.length - i5);
            byte[] bArr2 = new byte[iMin];
            System.arraycopy(bArr, i5, bArr2, 0, iMin);
            arrayList.add(bArr2);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: N */
    private int m83792N(Path path, List list, int i3) {
        int i4 = i3 + 1;
        String strM83784F = m83784F(path);
        if (!((String) list.get(i3)).startsWith(strM83784F)) {
            throw new IllegalStateException("Extracting split nodes needs to start with path prefix");
        }
        while (i4 < list.size() && ((String) list.get(i4)).equals(m83782C(path, i4 - i3))) {
            i4++;
        }
        if (i4 < list.size()) {
            if (((String) list.get(i4)).startsWith(strM83784F + ".part-")) {
                throw new IllegalStateException("Run did not finish with all parts");
            }
        }
        return i4 - i3;
    }

    /* JADX INFO: renamed from: O */
    private void m83793O(Path path, Node node, boolean z2) {
        int iM83787I;
        int iM83786H;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z2) {
            int iM83787I2 = 0;
            int iM83786H2 = 0;
            for (NamedNode namedNode : node) {
                iM83786H2 += m83786H("serverCache", path.m84188h(namedNode.m84866c()));
                iM83787I2 += m83787I(path.m84188h(namedNode.m84866c()), namedNode.m84867d());
            }
            iM83787I = iM83787I2;
            iM83786H = iM83786H2;
        } else {
            iM83786H = m83786H("serverCache", path);
            iM83787I = m83787I(path, node);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Persisted a total of %d rows and deleted %d rows for a set at %s in %dms", Integer.valueOf(iM83787I), Integer.valueOf(iM83786H), path.toString(), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: P */
    private void m83794P() {
        Utilities.m84588g(this.f90049c, "Transaction expected to already be in progress.");
    }

    /* JADX INFO: renamed from: t */
    private static String m83795t(Path path, String[] strArr) {
        int i3 = 0;
        Utilities.m84587f(strArr.length >= path.size() + 1);
        StringBuilder sb = new StringBuilder("(");
        while (!path.isEmpty()) {
            sb.append("path");
            sb.append(" = ? OR ");
            strArr[i3] = m83784F(path);
            path = path.m84193p();
            i3++;
        }
        sb.append("path");
        sb.append(" = ?)");
        strArr[i3] = m83784F(Path.m84184m());
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    private String m83796u(Collection collection) {
        StringBuilder sb = new StringBuilder();
        Iterator it = collection.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            long jLongValue = ((Long) it.next()).longValue();
            if (!z2) {
                sb.append(StringUtils.COMMA);
            }
            sb.append(jLongValue);
            z2 = false;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: v */
    private Node m83797v(byte[] bArr) {
        try {
            return NodeUtilities.m84869a(JsonMapper.m84940b(new String(bArr, f90046e)));
        } catch (IOException e3) {
            throw new RuntimeException("Could not deserialize node: " + new String(bArr, f90046e), e3);
        }
    }

    /* JADX INFO: renamed from: w */
    private byte[] m83798w(List list) {
        Iterator it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        byte[] bArr = new byte[length];
        Iterator it2 = list.iterator();
        int length2 = 0;
        while (it2.hasNext()) {
            byte[] bArr2 = (byte[]) it2.next();
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: x */
    private Node m83799x(Path path) {
        Path path2;
        Node nodeM83797v;
        int i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorM83800y = m83800y(path, new String[]{"path", "value"});
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        while (cursorM83800y.moveToNext()) {
            try {
                arrayList.add(cursorM83800y.getString(0));
                arrayList2.add(cursorM83800y.getBlob(1));
            } catch (Throwable th) {
                cursorM83800y.close();
                throw th;
            }
        }
        cursorM83800y.close();
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        Node nodeM84834k = EmptyNode.m84834k();
        HashMap map = new HashMap();
        int i4 = 0;
        boolean z2 = false;
        while (i4 < arrayList2.size()) {
            long j3 = jCurrentTimeMillis4;
            if (((String) arrayList.get(i4)).endsWith(".part-0000")) {
                String str = (String) arrayList.get(i4);
                Path path3 = new Path(str.substring(0, str.length() - 10));
                int iM83792N = m83792N(path3, arrayList, i4);
                if (this.f90048b.m84764f()) {
                    this.f90048b.m84761b("Loading split node with " + iM83792N + " parts.", new Object[0]);
                }
                int i5 = iM83792N + i4;
                nodeM83797v = m83797v(m83798w(arrayList2.subList(i4, i5)));
                i3 = i5 - 1;
                path2 = path3;
            } else {
                Node nodeM83797v2 = m83797v((byte[]) arrayList2.get(i4));
                path2 = new Path((String) arrayList.get(i4));
                int i6 = i4;
                nodeM83797v = nodeM83797v2;
                i3 = i6;
            }
            if (path2.m84191l() != null && path2.m84191l().m84783k()) {
                map.put(path2, nodeM83797v);
            } else if (path2.m84190k(path)) {
                Utilities.m84588g(!z2, "Descendants of path must come after ancestors.");
                nodeM84834k = nodeM83797v.mo84790Q(Path.m84185s(path2, path));
            } else {
                if (!path.m84190k(path2)) {
                    throw new IllegalStateException(String.format("Loading an unrelated row with path %s for %s", path2, path));
                }
                nodeM84834k = nodeM84834k.mo84791W(Path.m84185s(path, path2), nodeM83797v);
                z2 = true;
            }
            i4 = i3 + 1;
            jCurrentTimeMillis4 = j3;
            jCurrentTimeMillis2 = jCurrentTimeMillis2;
        }
        long j4 = jCurrentTimeMillis2;
        long j5 = jCurrentTimeMillis4;
        for (Map.Entry entry : map.entrySet()) {
            nodeM84834k = nodeM84834k.mo84791W(Path.m84185s(path, (Path) entry.getKey()), (Node) entry.getValue());
        }
        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
        long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Loaded a total of %d rows for a total of %d nodes at %s in %dms (Query: %dms, Loading: %dms, Serializing: %dms)", Integer.valueOf(arrayList2.size()), Integer.valueOf(NodeSizeEstimator.m84563c(nodeM84834k)), path, Long.valueOf(jCurrentTimeMillis7), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(jCurrentTimeMillis6)), new Object[0]);
        }
        return nodeM84834k;
    }

    /* JADX INFO: renamed from: y */
    private Cursor m83800y(Path path, String[] strArr) {
        String strM83784F = m83784F(path);
        String strM83783E = m83783E(strM83784F);
        String[] strArr2 = new String[path.size() + 3];
        String str = m83795t(path, strArr2) + " OR (path > ? AND path < ?)";
        strArr2[path.size() + 1] = strM83784F;
        strArr2[path.size() + 2] = strM83783E;
        return this.f90047a.query("serverCache", strArr, str, strArr2, null, null, "path");
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: B */
    public void mo83801B() {
        this.f90047a.setTransactionSuccessful();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: D */
    public void mo83802D() {
        this.f90047a.endTransaction();
        this.f90049c = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f90050d;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Transaction completed. Elapsed: %dms", Long.valueOf(jCurrentTimeMillis)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: a */
    public List mo83803a() {
        byte[] bArrM83798w;
        UserWriteRecord userWriteRecord;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorQuery = this.f90047a.query("writes", new String[]{"id", "path", "type", "part", "node"}, null, null, null, null, "id, part");
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            try {
                try {
                    long j3 = cursorQuery.getLong(0);
                    Path path = new Path(cursorQuery.getString(1));
                    String string = cursorQuery.getString(2);
                    if (cursorQuery.isNull(3)) {
                        bArrM83798w = cursorQuery.getBlob(4);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        do {
                            arrayList2.add(cursorQuery.getBlob(4));
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                        } while (cursorQuery.getLong(0) == j3);
                        cursorQuery.moveToPrevious();
                        bArrM83798w = m83798w(arrayList2);
                    }
                    Object objM84940b = JsonMapper.m84940b(new String(bArrM83798w, f90046e));
                    if ("o".equals(string)) {
                        userWriteRecord = new UserWriteRecord(j3, path, NodeUtilities.m84869a(objM84940b), true);
                    } else {
                        if (!"m".equals(string)) {
                            throw new IllegalStateException("Got invalid write type: " + string);
                        }
                        userWriteRecord = new UserWriteRecord(j3, path, CompoundWrite.m84117l((Map) objM84940b));
                    }
                    arrayList.add(userWriteRecord);
                } catch (IOException e3) {
                    throw new RuntimeException("Failed to load writes", e3);
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Loaded %d writes in %dms", Integer.valueOf(arrayList.size()), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
        cursorQuery.close();
        return arrayList;
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: b */
    public void mo83804b() {
        m83794P();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iDelete = this.f90047a.delete("writes", null, null);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Deleted %d (all) write(s) in %dms", Integer.valueOf(iDelete), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: c */
    public void mo83805c(long j3) {
        m83794P();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iDelete = this.f90047a.delete("writes", "id = ?", new String[]{String.valueOf(j3)});
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Deleted %d write(s) with writeId %d in %dms", Integer.valueOf(iDelete), Long.valueOf(j3), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: d */
    public void mo83806d(Path path, Node node, long j3) {
        m83794P();
        long jCurrentTimeMillis = System.currentTimeMillis();
        m83789K(path, j3, "o", m83790L(node.mo84799k0(true)));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Persisted user overwrite in %dms", Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: e */
    public void mo83807e(Path path, CompoundWrite compoundWrite, long j3) {
        m83794P();
        long jCurrentTimeMillis = System.currentTimeMillis();
        m83789K(path, j3, "m", m83790L(compoundWrite.m84126o(true)));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Persisted user merge in %dms", Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: f */
    public void mo83808f(Path path, Node node) {
        m83794P();
        m83793O(path, node, true);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: g */
    public Set mo83809g(long j3) {
        return mo83813k(Collections.singleton(Long.valueOf(j3)));
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: h */
    public void mo83810h(long j3, Set set, Set set2) {
        m83794P();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strValueOf = String.valueOf(j3);
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            this.f90047a.delete("trackedKeys", "id = ? AND key = ?", new String[]{strValueOf, ((ChildKey) it.next()).m84779b()});
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            ChildKey childKey = (ChildKey) it2.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Long.valueOf(j3));
            contentValues.put(C14170v8.h.f104159W, childKey.m84779b());
            this.f90047a.insertWithOnConflict("trackedKeys", null, contentValues, 5);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Updated tracked query keys (%d added, %d removed) for tracked query id %d in %dms", Integer.valueOf(set.size()), Integer.valueOf(set2.size()), Long.valueOf(j3), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: i */
    public void mo83811i(long j3) {
        m83794P();
        String strValueOf = String.valueOf(j3);
        this.f90047a.delete("trackedQueries", "id = ?", new String[]{strValueOf});
        this.f90047a.delete("trackedKeys", "id = ?", new String[]{strValueOf});
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: j */
    public void mo83812j(Path path, CompoundWrite compoundWrite) {
        m83794P();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM83786H = 0;
        int iM83787I = 0;
        for (Map.Entry<Path, Node> entry : compoundWrite) {
            iM83786H += m83786H("serverCache", path.m84187g(entry.getKey()));
            iM83787I += m83787I(path.m84187g(entry.getKey()), entry.getValue());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Persisted a total of %d rows and deleted %d rows for a merge at %s in %dms", Integer.valueOf(iM83787I), Integer.valueOf(iM83786H), path.toString(), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: k */
    public Set mo83813k(Set set) {
        String[] strArr = {C14170v8.h.f104159W};
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorQuery = this.f90047a.query(true, "trackedKeys", strArr, "id IN (" + m83796u(set) + ")", null, null, null, null, null);
        HashSet hashSet = new HashSet();
        while (cursorQuery.moveToNext()) {
            try {
                hashSet.add(ChildKey.m84775d(cursorQuery.getString(0)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Loaded %d tracked queries keys for tracked queries %s in %dms", Integer.valueOf(hashSet.size()), set.toString(), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
        cursorQuery.close();
        return hashSet;
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: l */
    public void mo83814l(long j3) {
        m83794P();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.FALSE);
        contentValues.put("lastUse", Long.valueOf(j3));
        this.f90047a.updateWithOnConflict("trackedQueries", contentValues, "active = 1", new String[0], 5);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Reset active tracked queries in %dms", Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: m */
    public void mo83815m(TrackedQuery trackedQuery) {
        m83794P();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Long.valueOf(trackedQuery.f90613a));
        contentValues.put("path", m83784F(trackedQuery.f90614b.m84693e()));
        contentValues.put("queryParams", trackedQuery.f90614b.m84692d().m84687q());
        contentValues.put("lastUse", Long.valueOf(trackedQuery.f90615c));
        contentValues.put(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, Boolean.valueOf(trackedQuery.f90616d));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.valueOf(trackedQuery.f90617e));
        this.f90047a.insertWithOnConflict("trackedQueries", null, contentValues, 5);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Saved new tracked query in %dms", Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: n */
    public long mo83816n() {
        Cursor cursorRawQuery = this.f90047a.rawQuery(String.format("SELECT sum(length(%s) + length(%s)) FROM %s", "value", "path", "serverCache"), null);
        try {
            if (!cursorRawQuery.moveToFirst()) {
                throw new IllegalStateException("Couldn't read database result!");
            }
            long j3 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j3;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: o */
    public void mo83817o(Path path, PruneForest pruneForest) {
        int size;
        int size2;
        if (pruneForest.m84495e()) {
            m83794P();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Cursor cursorM83800y = m83800y(path, new String[]{"rowid", "path"});
            ImmutableTree immutableTree = new ImmutableTree(null);
            ImmutableTree immutableTree2 = new ImmutableTree(null);
            while (cursorM83800y.moveToNext()) {
                long j3 = cursorM83800y.getLong(0);
                Path path2 = new Path(cursorM83800y.getString(1));
                if (path.m84190k(path2)) {
                    Path pathM84185s = Path.m84185s(path, path2);
                    if (pruneForest.m84497g(pathM84185s)) {
                        immutableTree = immutableTree.m84555s(pathM84185s, Long.valueOf(j3));
                    } else if (pruneForest.m84496f(pathM84185s)) {
                        immutableTree2 = immutableTree2.m84555s(pathM84185s, Long.valueOf(j3));
                    } else {
                        this.f90048b.m84765i("We are pruning at " + path + " and have data at " + path2 + " that isn't marked for pruning or keeping. Ignoring.");
                    }
                } else {
                    this.f90048b.m84765i("We are pruning at " + path + " but we have data stored higher up at " + path2 + ". Ignoring.");
                }
            }
            if (immutableTree.isEmpty()) {
                size = 0;
                size2 = 0;
            } else {
                ArrayList<Pair> arrayList = new ArrayList();
                m83785G(path, Path.m84184m(), immutableTree, immutableTree2, pruneForest, arrayList);
                Collection collectionM84558w = immutableTree.m84558w();
                this.f90047a.delete("serverCache", "rowid IN (" + m83796u(collectionM84558w) + ")", null);
                for (Pair pair : arrayList) {
                    m83787I(path.m84187g((Path) pair.m84565a()), (Node) pair.m84566b());
                }
                size = collectionM84558w.size();
                size2 = arrayList.size();
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (this.f90048b.m84764f()) {
                this.f90048b.m84761b(String.format(Locale.US, "Pruned %d rows with %d nodes resaved in %dms", Integer.valueOf(size), Integer.valueOf(size2), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
            }
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: p */
    public Node mo83818p(Path path) {
        return m83799x(path);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: q */
    public void mo83819q(long j3, Set set) {
        m83794P();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f90047a.delete("trackedKeys", "id = ?", new String[]{String.valueOf(j3)});
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ChildKey childKey = (ChildKey) it.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Long.valueOf(j3));
            contentValues.put(C14170v8.h.f104159W, childKey.m84779b());
            this.f90047a.insertWithOnConflict("trackedKeys", null, contentValues, 5);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Set %d tracked query keys for tracked query %d in %dms", Integer.valueOf(set.size()), Long.valueOf(j3), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: r */
    public void mo83820r(Path path, Node node) {
        m83794P();
        m83793O(path, node, false);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: s */
    public List mo83821s() {
        String[] strArr = {"id", "path", "queryParams", "lastUse", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, AppMeasurementSdk.ConditionalUserProperty.ACTIVE};
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorQuery = this.f90047a.query("trackedQueries", strArr, null, null, null, null, "id");
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            try {
                try {
                    arrayList.add(new TrackedQuery(cursorQuery.getLong(0), QuerySpec.m84690b(new Path(cursorQuery.getString(1)), JsonMapper.m84939a(cursorQuery.getString(2))), cursorQuery.getLong(3), cursorQuery.getInt(4) != 0, cursorQuery.getInt(5) != 0));
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b(String.format(Locale.US, "Loaded %d tracked queries in %dms", Integer.valueOf(arrayList.size()), Long.valueOf(jCurrentTimeMillis2)), new Object[0]);
        }
        cursorQuery.close();
        return arrayList;
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    /* JADX INFO: renamed from: z */
    public void mo83822z() {
        Utilities.m84588g(!this.f90049c, "runInTransaction called when an existing transaction is already in progress.");
        if (this.f90048b.m84764f()) {
            this.f90048b.m84761b("Starting transaction.", new Object[0]);
        }
        this.f90047a.beginTransaction();
        this.f90049c = true;
        this.f90050d = System.currentTimeMillis();
    }
}
