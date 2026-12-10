package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.GlobalMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.firebase.transport.LogSourceMetrics;
import com.google.android.datatransport.runtime.firebase.transport.StorageMetrics;
import com.google.android.datatransport.runtime.firebase.transport.TimeWindow;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Provider;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes7.dex */
@Singleton
@WorkerThread
public class SQLiteEventStore implements EventStore, SynchronizationGuard, ClientHealthMetricsStore {

    /* JADX INFO: renamed from: h */
    private static final Encoding f73238h = Encoding.m66585b("proto");

    /* JADX INFO: renamed from: b */
    private final SchemaManager f73239b;

    /* JADX INFO: renamed from: c */
    private final Clock f73240c;

    /* JADX INFO: renamed from: d */
    private final Clock f73241d;

    /* JADX INFO: renamed from: f */
    private final EventStoreConfig f73242f;

    /* JADX INFO: renamed from: g */
    private final Provider f73243g;

    /* JADX INFO: loaded from: classes2.dex */
    interface Function<T, U> {
        Object apply(Object obj);
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class Metadata {

        /* JADX INFO: renamed from: a */
        final String f73244a;

        /* JADX INFO: renamed from: b */
        final String f73245b;

        private Metadata(String str, String str2) {
            this.f73244a = str;
            this.f73245b = str2;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    interface Producer<T> {
        /* JADX INFO: renamed from: a */
        Object mo67108a();
    }

    SQLiteEventStore(Clock clock, Clock clock2, EventStoreConfig eventStoreConfig, SchemaManager schemaManager, Provider provider) {
        this.f73239b = schemaManager;
        this.f73240c = clock;
        this.f73241d = clock2;
        this.f73242f = eventStoreConfig;
        this.f73243g = provider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A1 */
    public static /* synthetic */ Object m67035A1(String str, LogEventDropped.Reason reason, long j3, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) m67068f2(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.n
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67103y1((Cursor) obj);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j3 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j3));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: renamed from: B0 */
    private boolean m67036B0() {
        return m67092s0() * m67044I() >= this.f73242f.mo66992f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B1 */
    public static /* synthetic */ Object m67037B1(long j3, TransportContext transportContext, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j3));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{transportContext.mo66777b(), String.valueOf(PriorityMapping.m67144a(transportContext.mo66779d()))}) < 1) {
            contentValues.put("backend_name", transportContext.mo66777b());
            contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(PriorityMapping.m67144a(transportContext.mo66779d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C1 */
    public /* synthetic */ Object m67038C1(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f73240c.mo67133a()).execute();
        return null;
    }

    /* JADX INFO: renamed from: D0 */
    private List m67039D0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            PersistedEvent persistedEvent = (PersistedEvent) listIterator.next();
            if (map.containsKey(Long.valueOf(persistedEvent.mo67000c()))) {
                EventInternal.Builder builderM66797p = persistedEvent.mo66999b().m66797p();
                for (Metadata metadata : (Set) map.get(Long.valueOf(persistedEvent.mo67000c()))) {
                    builderM66797p.m66800c(metadata.f73244a, metadata.f73245b);
                }
                listIterator.set(PersistedEvent.m67034a(persistedEvent.mo67000c(), persistedEvent.mo67001d(), builderM66797p.mo66754d()));
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public /* synthetic */ Object m67040F0(Cursor cursor) {
        while (cursor.moveToNext()) {
            mo67004c(cursor.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public /* synthetic */ Integer m67041G0(long j3, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j3)};
        m67068f2(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.h
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73280a.m67040F0((Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public static /* synthetic */ Object m67042H0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: renamed from: H1 */
    private List m67043H1(SQLiteDatabase sQLiteDatabase, final TransportContext transportContext, int i3) {
        final ArrayList arrayList = new ArrayList();
        Long lM67102y0 = m67102y0(sQLiteDatabase, transportContext);
        if (lM67102y0 == null) {
            return arrayList;
        }
        m67068f2(sQLiteDatabase.query("events", new String[]{BaseEntity.f107935ID, "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", MRAIDCommunicatorUtil.PLACEMENT_INLINE, "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lM67102y0.toString()}, null, null, null, String.valueOf(i3)), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.m
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73286a.m67083m1(arrayList, transportContext, (Cursor) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: I */
    private long m67044I() {
        return m67106l0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public static /* synthetic */ Object m67047K0(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: renamed from: K1 */
    private Map m67048K1(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i3 = 0; i3 < list.size(); i3++) {
            sb.append(((PersistedEvent) list.get(i3)).mo67000c());
            if (i3 < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        m67068f2(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.o
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67085o1(map, (Cursor) obj);
            }
        });
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public static /* synthetic */ SQLiteDatabase m67049L0(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public static /* synthetic */ Long m67050M0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: renamed from: O1 */
    private static byte[] m67051O1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* JADX INFO: renamed from: R1 */
    private void m67053R1(ClientMetrics.Builder builder, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            builder.m66868a(LogSourceMetrics.m66883c().m66888c((String) entry.getKey()).m66887b((List) entry.getValue()).m66886a());
        }
    }

    /* JADX INFO: renamed from: T1 */
    private byte[] m67054T1(long j3) {
        return (byte[]) m67068f2(m67106l0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j3)}, null, null, "sequence_num"), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.q
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67093s1((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ TimeWindow m67055U0(long j3, Cursor cursor) {
        cursor.moveToNext();
        return TimeWindow.m66895c().m66900c(cursor.getLong(0)).m66899b(j3).m66898a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public static /* synthetic */ TimeWindow m67056V0(final long j3, SQLiteDatabase sQLiteDatabase) {
        return (TimeWindow) m67068f2(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.s
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67055U0(j3, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public static /* synthetic */ Long m67058W0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public /* synthetic */ Boolean m67059X0(TransportContext transportContext, SQLiteDatabase sQLiteDatabase) {
        Long lM67102y0 = m67102y0(sQLiteDatabase, transportContext);
        return lM67102y0 == null ? Boolean.FALSE : (Boolean) m67068f2(m67106l0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM67102y0.toString()}), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.j
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: renamed from: X1 */
    private Object m67060X1(Producer producer, Function function) {
        long jMo67133a = this.f73241d.mo67133a();
        while (true) {
            try {
                return producer.mo67108a();
            } catch (SQLiteDatabaseLockedException e3) {
                if (this.f73241d.mo67133a() >= ((long) this.f73242f.mo66988b()) + jMo67133a) {
                    return function.apply(e3);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static /* synthetic */ List m67063Z0(SQLiteDatabase sQLiteDatabase) {
        return (List) m67068f2(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.z
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67072h1((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a2 */
    private static Encoding m67064a2(String str) {
        return str == null ? f73238h : Encoding.m66585b(str);
    }

    /* JADX INFO: renamed from: b2 */
    private static String m67066b2(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((PersistedEvent) it.next()).mo67000c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: f2 */
    static Object m67068f2(Cursor cursor, Function function) {
        try {
            return function.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: h0 */
    private LogEventDropped.Reason m67071h0(int i3) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i3 == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i3 == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i3 == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i3 == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i3 == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i3 == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i3 == reason7.getNumber()) {
            return reason7;
        }
        Logging.m66902b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i3));
        return reason;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static /* synthetic */ List m67072h1(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(TransportContext.m66811a().mo66781b(cursor.getString(1)).mo66783d(PriorityMapping.m67145b(cursor.getInt(2))).mo66782c(m67051O1(cursor.getString(3))).mo66780a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i0 */
    private void m67074i0(final SQLiteDatabase sQLiteDatabase) {
        m67060X1(new Producer() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.a
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Producer
            /* JADX INFO: renamed from: a */
            public final Object mo67108a() {
                return SQLiteEventStore.m67042H0(sQLiteDatabase);
            }
        }, new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.l
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67047K0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public /* synthetic */ List m67075i1(TransportContext transportContext, SQLiteDatabase sQLiteDatabase) {
        List listM67043H1 = m67043H1(sQLiteDatabase, transportContext, this.f73242f.mo66990d());
        for (Priority priority : Priority.values()) {
            if (priority != transportContext.mo66779d()) {
                int iMo66990d = this.f73242f.mo66990d() - listM67043H1.size();
                if (iMo66990d <= 0) {
                    break;
                }
                listM67043H1.addAll(m67043H1(sQLiteDatabase, transportContext.m66813f(priority), iMo66990d));
            }
        }
        return m67039D0(listM67043H1, m67048K1(sQLiteDatabase, listM67043H1));
    }

    /* JADX INFO: renamed from: j0 */
    private long m67077j0(SQLiteDatabase sQLiteDatabase, TransportContext transportContext) {
        Long lM67102y0 = m67102y0(sQLiteDatabase, transportContext);
        if (lM67102y0 != null) {
            return lM67102y0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", transportContext.mo66777b());
        contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(PriorityMapping.m67144a(transportContext.mo66779d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (transportContext.mo66778c() != null) {
            contentValues.put("extras", Base64.encodeToString(transportContext.mo66778c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public /* synthetic */ ClientMetrics m67078j1(Map map, ClientMetrics.Builder builder, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason reasonM67071h0 = m67071h0(cursor.getInt(1));
            long j3 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.m66877c().m66882c(reasonM67071h0).m66881b(j3).m66880a());
        }
        m67053R1(builder, map);
        return builder.m66872e(m67098w0()).m66871d(m67089r0()).m66870c((String) this.f73243g.get()).m66869b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public /* synthetic */ ClientMetrics m67080k1(String str, final Map map, final ClientMetrics.Builder builder, SQLiteDatabase sQLiteDatabase) {
        return (ClientMetrics) m67068f2(sQLiteDatabase.rawQuery(str, new String[0]), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.p
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73290a.m67078j1(map, builder, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public /* synthetic */ Object m67083m1(List list, TransportContext transportContext, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j3 = cursor.getLong(0);
            boolean z2 = cursor.getInt(7) != 0;
            EventInternal.Builder builderMo66765o = EventInternal.m66792a().mo66764n(cursor.getString(1)).mo66759i(cursor.getLong(2)).mo66765o(cursor.getLong(3));
            if (z2) {
                builderMo66765o.mo66758h(new EncodedPayload(m67064a2(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                builderMo66765o.mo66758h(new EncodedPayload(m67064a2(cursor.getString(4)), m67054T1(j3)));
            }
            if (!cursor.isNull(6)) {
                builderMo66765o.mo66757g(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                builderMo66765o.mo66762l(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                builderMo66765o.mo66763m(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                builderMo66765o.mo66760j(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                builderMo66765o.mo66761k(cursor.getBlob(11));
            }
            list.add(PersistedEvent.m67034a(j3, transportContext, builderMo66765o.mo66754d()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1 */
    public static /* synthetic */ Object m67085o1(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j3 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j3));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j3), hashSet);
            }
            hashSet.add(new Metadata(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: renamed from: r0 */
    private GlobalMetrics m67089r0() {
        return GlobalMetrics.m66873b().m66876b(StorageMetrics.m66889c().m66893b(m67105k0()).m66894c(EventStoreConfig.f73233a.mo66992f()).m66892a()).m66875a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r1 */
    public /* synthetic */ Long m67090r1(EventInternal eventInternal, TransportContext transportContext, SQLiteDatabase sQLiteDatabase) {
        if (m67036B0()) {
            mo67004c(1L, LogEventDropped.Reason.CACHE_FULL, eventInternal.mo66752n());
            return -1L;
        }
        long jM67077j0 = m67077j0(sQLiteDatabase, transportContext);
        int iMo66991e = this.f73242f.mo66991e();
        byte[] bArrM66790a = eventInternal.mo66746e().m66790a();
        boolean z2 = bArrM66790a.length <= iMo66991e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM67077j0));
        contentValues.put("transport_name", eventInternal.mo66752n());
        contentValues.put("timestamp_ms", Long.valueOf(eventInternal.mo66747f()));
        contentValues.put("uptime_ms", Long.valueOf(eventInternal.mo66753o()));
        contentValues.put("payload_encoding", eventInternal.mo66746e().m66791b().m66586a());
        contentValues.put("code", eventInternal.mo66745d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put(MRAIDCommunicatorUtil.PLACEMENT_INLINE, Boolean.valueOf(z2));
        contentValues.put("payload", z2 ? bArrM66790a : new byte[0]);
        contentValues.put("product_id", eventInternal.mo66750l());
        contentValues.put("pseudonymous_id", eventInternal.mo66751m());
        contentValues.put("experiment_ids_clear_blob", eventInternal.mo66748g());
        contentValues.put("experiment_ids_encrypted_blob", eventInternal.mo66749h());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z2) {
            int iCeil = (int) Math.ceil(((double) bArrM66790a.length) / ((double) iMo66991e));
            for (int i3 = 1; i3 <= iCeil; i3++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM66790a, (i3 - 1) * iMo66991e, Math.min(i3 * iMo66991e, bArrM66790a.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i3));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : eventInternal.m66796k().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: renamed from: s0 */
    private long m67092s0() {
        return m67106l0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s1 */
    public static /* synthetic */ byte[] m67093s1(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr2 = (byte[]) arrayList.get(i3);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: w0 */
    private TimeWindow m67098w0() {
        final long jMo67133a = this.f73240c.mo67133a();
        return (TimeWindow) m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.r
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67056V0(jMo67133a, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w1 */
    public /* synthetic */ Object m67099w1(Cursor cursor) {
        while (cursor.moveToNext()) {
            mo67004c(cursor.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x1 */
    public /* synthetic */ Object m67101x1(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        m67068f2(sQLiteDatabase.rawQuery(str2, null), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.k
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73285a.m67099w1((Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    private Long m67102y0(SQLiteDatabase sQLiteDatabase, TransportContext transportContext) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(transportContext.mo66777b(), String.valueOf(PriorityMapping.m67144a(transportContext.mo66779d()))));
        if (transportContext.mo66778c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(transportContext.mo66778c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) m67068f2(sQLiteDatabase.query("transport_contexts", new String[]{BaseEntity.f107935ID}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.c
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67058W0((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y1 */
    public static /* synthetic */ Boolean m67103y1(Cursor cursor) {
        return Boolean.valueOf(cursor.getCount() > 0);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* JADX INFO: renamed from: D1 */
    public Iterable mo67005D1(final TransportContext transportContext) {
        return (Iterable) m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.b
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73270a.m67075i1(transportContext, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* JADX INFO: renamed from: M */
    public int mo67006M() {
        final long jMo67133a = this.f73240c.mo67133a() - this.f73242f.mo66989c();
        return ((Integer) m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.y
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73299a.m67041G0(jMo67133a, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* JADX INFO: renamed from: O0 */
    public void mo67007O0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            m67106l0().compileStatement("DELETE FROM events WHERE _id in " + m67066b2(iterable)).execute();
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* JADX INFO: renamed from: R */
    public void mo67008R(final TransportContext transportContext, final long j3) {
        m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.e
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67037B1(j3, transportContext, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* JADX INFO: renamed from: Y0 */
    public Iterable mo67009Y0() {
        return (Iterable) m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.v
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67063Z0((SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* JADX INFO: renamed from: Y1 */
    public PersistedEvent mo67010Y1(final TransportContext transportContext, final EventInternal eventInternal) {
        Logging.m66903c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", transportContext.mo66779d(), eventInternal.mo66752n(), transportContext.mo66777b());
        long jLongValue = ((Long) m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.x
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73296a.m67090r1(eventInternal, transportContext, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return PersistedEvent.m67034a(jLongValue, transportContext, eventInternal);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore
    /* JADX INFO: renamed from: a */
    public void mo67002a() {
        m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.f
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73276a.m67038C1((SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore
    /* JADX INFO: renamed from: b */
    public ClientMetrics mo67003b() {
        final ClientMetrics.Builder builderM66862e = ClientMetrics.m66862e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (ClientMetrics) m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.i
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73281a.m67080k1(str, map, builderM66862e, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore
    /* JADX INFO: renamed from: c */
    public void mo67004c(final long j3, final LogEventDropped.Reason reason, final String str) {
        m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.g
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67035A1(str, reason, j3, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f73239b.close();
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard
    /* JADX INFO: renamed from: d */
    public Object mo67104d(SynchronizationGuard.CriticalSection criticalSection) {
        SQLiteDatabase sQLiteDatabaseM67106l0 = m67106l0();
        m67074i0(sQLiteDatabaseM67106l0);
        try {
            Object objExecute = criticalSection.execute();
            sQLiteDatabaseM67106l0.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseM67106l0.endTransaction();
        }
    }

    /* JADX INFO: renamed from: k0 */
    long m67105k0() {
        return m67092s0() * m67044I();
    }

    /* JADX INFO: renamed from: l0 */
    SQLiteDatabase m67106l0() {
        final SchemaManager schemaManager = this.f73239b;
        Objects.requireNonNull(schemaManager);
        return (SQLiteDatabase) m67060X1(new Producer() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.t
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Producer
            /* JADX INFO: renamed from: a */
            public final Object mo67108a() {
                return schemaManager.getWritableDatabase();
            }
        }, new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.u
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67049L0((Throwable) obj);
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* JADX INFO: renamed from: n1 */
    public long mo67011n1(TransportContext transportContext) {
        return ((Long) m67068f2(m67106l0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{transportContext.mo66777b(), String.valueOf(PriorityMapping.m67144a(transportContext.mo66779d()))}), new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.w
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return SQLiteEventStore.m67050M0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* JADX INFO: renamed from: p1 */
    public boolean mo67012p1(final TransportContext transportContext) {
        return ((Boolean) m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.d
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
            public final Object apply(Object obj) {
                return this.f73272a.m67059X0(transportContext, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* JADX INFO: renamed from: q1 */
    public void mo67013q1(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m67066b2(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            m67107z0(new Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.a0
                @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
                public final Object apply(Object obj) {
                    return this.f73267a.m67101x1(str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: z0 */
    Object m67107z0(Function function) {
        SQLiteDatabase sQLiteDatabaseM67106l0 = m67106l0();
        sQLiteDatabaseM67106l0.beginTransaction();
        try {
            Object objApply = function.apply(sQLiteDatabaseM67106l0);
            sQLiteDatabaseM67106l0.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM67106l0.endTransaction();
        }
    }
}
