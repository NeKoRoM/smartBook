package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.sqlite.p010db.SupportSQLiteProgram;
import androidx.sqlite.p010db.SupportSQLiteQuery;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\r\b\u0007\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0002CDB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010*\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u0012\u0004\b)\u0010\u000eR\u001a\u0010.\u001a\u00020+8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010,\u0012\u0004\b-\u0010\u000eR\"\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u00101\u0012\u0004\b2\u0010\u000eR\"\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u00105\u0012\u0004\b6\u0010\u000eR\u001a\u0010<\u001a\u0002088\u0002X\u0082\u0004¢\u0006\f\n\u0004\b9\u0010:\u0012\u0004\b;\u0010\u000eR$\u0010?\u001a\u00020\u00032\u0006\u0010=\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b>\u0010\"\u001a\u0004\b%\u0010$R\u0014\u0010A\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010@¨\u0006E"}, m150671d2 = {"Landroidx/room/RoomSQLiteQuery;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "Landroidx/sqlite/db/SupportSQLiteProgram;", "", "capacity", "<init>", "(I)V", "", "query", "initArgCount", "", "e", "(Ljava/lang/String;I)V", "release", "()V", "statement", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/sqlite/db/SupportSQLiteProgram;)V", "index", "C0", "", "value", "u0", "(IJ)V", "", "T0", "(ID)V", "f", "(ILjava/lang/String;)V", "", "x0", "(I[B)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getCapacity", "()I", "c", "Ljava/lang/String;", "", "[J", "getLongBindings$annotations", "longBindings", "", "[D", "getDoubleBindings$annotations", "doubleBindings", "", "g", "[Ljava/lang/String;", "getStringBindings$annotations", "stringBindings", "h", "[[B", "getBlobBindings$annotations", "blobBindings", "", "i", "[I", "getBindingTypes$annotations", "bindingTypes", "<set-?>", "j", "argCount", "()Ljava/lang/String;", "sql", CampaignEx.JSON_KEY_AD_K, "Binding", "Companion", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@RestrictTo
public final class RoomSQLiteQuery implements SupportSQLiteQuery, SupportSQLiteProgram {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final TreeMap f47252l = new TreeMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private volatile String query;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long[] longBindings;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final double[] doubleBindings;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String[] stringBindings;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final byte[][] blobBindings;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int[] bindingTypes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int argCount;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m150671d2 = {"Landroidx/room/RoomSQLiteQuery$Binding;", "", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface Binding {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\u0003R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, m150671d2 = {"Landroidx/room/RoomSQLiteQuery$Companion;", "", "<init>", "()V", "", "query", "", "argumentCount", "Landroidx/room/RoomSQLiteQuery;", "a", "(Ljava/lang/String;I)Landroidx/room/RoomSQLiteQuery;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "BLOB", "I", "DOUBLE", "LONG", "NULL", "STRING", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final RoomSQLiteQuery m40591a(String query, int argumentCount) {
            Intrinsics.m151744j(query, "query");
            TreeMap treeMap = RoomSQLiteQuery.f47252l;
            synchronized (treeMap) {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(argumentCount));
                if (entryCeilingEntry == null) {
                    Unit unit = Unit.f175455a;
                    RoomSQLiteQuery roomSQLiteQuery = new RoomSQLiteQuery(argumentCount, null);
                    roomSQLiteQuery.m40590e(query, argumentCount);
                    return roomSQLiteQuery;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                RoomSQLiteQuery sqliteQuery = (RoomSQLiteQuery) entryCeilingEntry.getValue();
                sqliteQuery.m40590e(query, argumentCount);
                Intrinsics.m151743i(sqliteQuery, "sqliteQuery");
                return sqliteQuery;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m40592b() {
            TreeMap treeMap = RoomSQLiteQuery.f47252l;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator it = treeMap.descendingKeySet().iterator();
            Intrinsics.m151743i(it, "queryPool.descendingKeySet().iterator()");
            while (true) {
                int i3 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i3;
            }
        }
    }

    private RoomSQLiteQuery(int i3) {
        this.capacity = i3;
        int i4 = i3 + 1;
        this.bindingTypes = new int[i4];
        this.longBindings = new long[i4];
        this.doubleBindings = new double[i4];
        this.stringBindings = new String[i4];
        this.blobBindings = new byte[i4][];
    }

    public /* synthetic */ RoomSQLiteQuery(int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3);
    }

    /* JADX INFO: renamed from: a */
    public static final RoomSQLiteQuery m40586a(String str, int i3) {
        return INSTANCE.m40591a(str, i3);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: C0 */
    public void mo40382C0(int index) {
        this.bindingTypes[index] = 1;
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: T0 */
    public void mo40384T0(int index, double value) {
        this.bindingTypes[index] = 3;
        this.doubleBindings[index] = value;
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteQuery
    /* JADX INFO: renamed from: b */
    public String getQuery() {
        String str = this.query;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public int getArgCount() {
        return this.argCount;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteQuery
    /* JADX INFO: renamed from: d */
    public void mo40589d(SupportSQLiteProgram statement) {
        Intrinsics.m151744j(statement, "statement");
        int argCount = getArgCount();
        if (1 > argCount) {
            return;
        }
        int i3 = 1;
        while (true) {
            int i4 = this.bindingTypes[i3];
            if (i4 == 1) {
                statement.mo40382C0(i3);
            } else if (i4 == 2) {
                statement.mo40388u0(i3, this.longBindings[i3]);
            } else if (i4 == 3) {
                statement.mo40384T0(i3, this.doubleBindings[i3]);
            } else if (i4 == 4) {
                String str = this.stringBindings[i3];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo40386f(i3, str);
            } else if (i4 == 5) {
                byte[] bArr = this.blobBindings[i3];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo40390x0(i3, bArr);
            }
            if (i3 == argCount) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m40590e(String query, int initArgCount) {
        Intrinsics.m151744j(query, "query");
        this.query = query;
        this.argCount = initArgCount;
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: f */
    public void mo40386f(int index, String value) {
        Intrinsics.m151744j(value, "value");
        this.bindingTypes[index] = 4;
        this.stringBindings[index] = value;
    }

    public final void release() {
        TreeMap treeMap = f47252l;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.capacity), this);
            INSTANCE.m40592b();
            Unit unit = Unit.f175455a;
        }
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: u0 */
    public void mo40388u0(int index, long value) {
        this.bindingTypes[index] = 2;
        this.longBindings[index] = value;
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: x0 */
    public void mo40390x0(int index, byte[] value) {
        Intrinsics.m151744j(value, "value");
        this.bindingTypes[index] = 5;
        this.blobBindings[index] = value;
    }
}
