package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I8 */
/* JADX INFO: loaded from: classes11.dex */
public final class C20052I8 extends AbstractC20077J8 {

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Set<String> f145362e;

    @VisibleForTesting
    public C20052I8(@NotNull Context context, @NotNull String str, @NotNull C20119L0 c20119l0) {
        super(context, "appmetrica_vital_" + str + ".dat", c20119l0);
        this.f145362e = SetsKt.m151246i("first_event_done", "init_event_done", "report_request_id", "global_number", "numbers_of_type", "session_id", "referrer_handled", "open_id", "attribution_id", "last_migration_api_level");
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20077J8
    @NotNull
    /* JADX INFO: renamed from: a */
    protected Set<String> mo130407a() {
        return this.f145362e;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130457a(int i3) {
        JSONObject jSONObjectPut = m130597b().put("global_number", i3);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_GLOBAL_NUMBER, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130458a(long j3) {
        JSONObject jSONObjectPut = m130597b().put("session_id", j3);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_SESSION_ID, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130459a(boolean z2) {
        JSONObject jSONObjectPut = m130597b().put("first_event_done", z2);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(FIRST_EVENT_DONE, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130460a(boolean z2, boolean z3, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l2, @Nullable Boolean bool, @Nullable JSONObject jSONObject, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5) {
        JSONObject json = new JSONObject().put("first_event_done", z2).put("init_event_done", z3).put("report_request_id", num).put("global_number", num2).put("session_id", l2).put("referrer_handled", bool).put("open_id", num3).put("attribution_id", num4).put("numbers_of_type", jSONObject).put("last_migration_api_level", num5);
        Intrinsics.m151743i(json, "json");
        m130596a(json);
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    public final synchronized void m130461b(int i3) {
        JSONObject jSONObjectPut = m130597b().put("last_migration_api_level", i3);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_…GRATION_API_LEVEL, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    public final synchronized void m130462b(@Nullable JSONObject jSONObject) {
        JSONObject jSONObjectPut = m130597b().put("numbers_of_type", jSONObject);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_NUMBERS_OF_TYPE, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    public final synchronized void m130463b(boolean z2) {
        JSONObject jSONObjectPut = m130597b().put("init_event_done", z2);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(INIT_EVENT_DONE, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: c */
    public final synchronized int m130464c() {
        return m130597b().optInt("attribution_id", 1);
    }

    @WorkerThread
    /* JADX INFO: renamed from: c */
    public final synchronized void m130465c(int i3) {
        JSONObject jSONObjectPut = m130597b().put("report_request_id", i3);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_REPORT_REQUEST_ID, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: c */
    public final synchronized void m130466c(boolean z2) {
        JSONObject jSONObjectPut = m130597b().put("referrer_handled", z2);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_REFERRER_HANDLED, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: d */
    public final synchronized int m130467d() {
        return m130597b().optInt("global_number", 0);
    }

    @WorkerThread
    /* JADX INFO: renamed from: e */
    public final synchronized int m130468e() {
        return m130597b().optInt("last_migration_api_level", 0);
    }

    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: f */
    public final synchronized JSONObject m130469f() {
        return m130597b().optJSONObject("numbers_of_type");
    }

    @WorkerThread
    /* JADX INFO: renamed from: g */
    public final synchronized int m130470g() {
        return m130597b().optInt("open_id", 1);
    }

    @WorkerThread
    /* JADX INFO: renamed from: h */
    public final synchronized boolean m130471h() {
        return m130597b().optBoolean("referrer_handled", false);
    }

    @WorkerThread
    /* JADX INFO: renamed from: i */
    public final synchronized int m130472i() {
        return m130597b().optInt("report_request_id", -1);
    }

    @WorkerThread
    /* JADX INFO: renamed from: j */
    public final synchronized long m130473j() {
        return m130597b().optLong("session_id", -1L);
    }

    @WorkerThread
    /* JADX INFO: renamed from: k */
    public final synchronized void m130474k() {
        synchronized (this) {
        }
        int iOptInt = m130597b().optInt("attribution_id", 1) + 1;
        synchronized (this) {
            JSONObject jSONObjectPut = m130597b().put("attribution_id", iOptInt);
            Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_ATTRIBUTION_ID, value)");
            m130596a(jSONObjectPut);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: l */
    public final synchronized void m130475l() {
        synchronized (this) {
        }
        int iOptInt = m130597b().optInt("open_id", 1) + 1;
        synchronized (this) {
            JSONObject jSONObjectPut = m130597b().put("open_id", iOptInt);
            Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_OPEN_ID, value)");
            m130596a(jSONObjectPut);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: m */
    public final synchronized boolean m130476m() {
        return m130597b().optBoolean("first_event_done", false);
    }

    @WorkerThread
    /* JADX INFO: renamed from: n */
    public final synchronized boolean m130477n() {
        return m130597b().optBoolean("init_event_done", false);
    }
}
