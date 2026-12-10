package com.yandex.div.internal.viewpool;

import androidx.collection.ArrayMap;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ProfilingSession;", "", "<init>", "()V", "", "durationNs", "", "e", "(J)V", "", "viewName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;J)V", "f", "", "c", "()Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Map;", "a", "Lcom/yandex/div/internal/viewpool/ProfilingSession$Accumulator;", "Lcom/yandex/div/internal/viewpool/ProfilingSession$Accumulator;", "mOverallTimeAccumulator", "mLongRequestAccumulator", "Landroidx/collection/ArrayMap;", "Landroidx/collection/ArrayMap;", "mBlockedViewAccumulators", "Accumulator", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ProfilingSession {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Accumulator mOverallTimeAccumulator = new Accumulator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Accumulator mLongRequestAccumulator = new Accumulator();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayMap mBlockedViewAccumulators = new ArrayMap();

    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003R$\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ProfilingSession$Accumulator;", "", "<init>", "()V", "", "value", "", "a", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "<set-?>", "J", "c", "()J", "accumulated", "", "I", "e", "()I", "count", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "avg", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Accumulator {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private long accumulated;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int count;

        /* JADX INFO: renamed from: a */
        public final void m123601a(long value) {
            this.accumulated += value;
        }

        /* JADX INFO: renamed from: b */
        public final void m123602b(long value) {
            m123601a(value);
            this.count++;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getAccumulated() {
            return this.accumulated;
        }

        /* JADX INFO: renamed from: d */
        public final long m123604d() {
            int i3 = this.count;
            if (i3 == 0) {
                return 0L;
            }
            return this.accumulated / ((long) i3);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: f */
        public final void m123606f() {
            this.accumulated = 0L;
            this.count = 0;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ProfilingSession$Companion;", "", "<init>", "()V", "", "timeNs", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "LONG_OPERATION_THRESHOLD_NS", "J", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final long m123608b(long timeNs) {
            return timeNs / 1000;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m123595a() {
        this.mOverallTimeAccumulator.m123606f();
        this.mLongRequestAccumulator.m123606f();
        Iterator it = this.mBlockedViewAccumulators.entrySet().iterator();
        while (it.hasNext()) {
            ((Accumulator) ((Map.Entry) it.next()).getValue()).m123606f();
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map m123596b() {
        HashMap map = new HashMap();
        map.put("view obtaining - total count", Integer.valueOf(this.mOverallTimeAccumulator.getCount()));
        map.put("view obtaining - total time (µs)", Long.valueOf(ProfilingSessionKt.m123610b(INSTANCE.m123608b(this.mOverallTimeAccumulator.getAccumulated()))));
        Iterator it = this.mBlockedViewAccumulators.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Accumulator accumulator = (Accumulator) entry.getValue();
            if (accumulator.getCount() > 0) {
                map.put("blocking view obtaining for " + str + " - count", Integer.valueOf(accumulator.getCount()));
                map.put("blocking view obtaining for " + str + " - avg time (µs)", Long.valueOf(ProfilingSessionKt.m123610b(INSTANCE.m123608b(accumulator.m123604d()))));
            }
        }
        if (this.mLongRequestAccumulator.getCount() > 0) {
            map.put("long view requests - count", Integer.valueOf(this.mLongRequestAccumulator.getCount()));
            map.put("long view requests - avg time (µs)", Long.valueOf(ProfilingSessionKt.m123610b(INSTANCE.m123608b(this.mLongRequestAccumulator.m123604d()))));
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m123597c() {
        if (this.mLongRequestAccumulator.getCount() > 0) {
            return true;
        }
        Iterator it = this.mBlockedViewAccumulators.entrySet().iterator();
        while (it.hasNext()) {
            if (((Accumulator) ((Map.Entry) it.next()).getValue()).getCount() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m123598d(String viewName, long durationNs) {
        Intrinsics.m151744j(viewName, "viewName");
        this.mOverallTimeAccumulator.m123602b(durationNs);
        ArrayMap arrayMap = this.mBlockedViewAccumulators;
        Object accumulator = arrayMap.get(viewName);
        if (accumulator == null) {
            accumulator = new Accumulator();
            arrayMap.put(viewName, accumulator);
        }
        ((Accumulator) accumulator).m123602b(durationNs);
    }

    /* JADX INFO: renamed from: e */
    public final void m123599e(long durationNs) {
        this.mOverallTimeAccumulator.m123602b(durationNs);
    }

    /* JADX INFO: renamed from: f */
    public final void m123600f(long durationNs) {
        this.mOverallTimeAccumulator.m123601a(durationNs);
        if (durationNs >= 1000000) {
            this.mLongRequestAccumulator.m123602b(durationNs);
        }
    }
}
