package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.H8 */
/* JADX INFO: loaded from: classes11.dex */
public final class C20027H8 extends AbstractC20077J8 {

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Set<String> f145308e;

    @VisibleForTesting
    public C20027H8(@NotNull Context context, @NotNull C20119L0 c20119l0) {
        super(context, "appmetrica_vital.dat", c20119l0);
        this.f145308e = SetsKt.m151246i("device_id", "device_id_hash", "location_id", "lbs_id", "referrer", "referrer_checked", "location_request_id", "last_migration_api_level");
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20077J8
    @NotNull
    /* JADX INFO: renamed from: a */
    protected Set<String> mo130407a() {
        return this.f145308e;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130408a(int i3) {
        JSONObject jSONObjectPut = m130597b().put("last_migration_api_level", i3);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_…GRATION_API_LEVEL, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130409a(long j3) {
        JSONObject jSONObjectPut = m130597b().put("location_request_id", j3);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_…CATION_REQUEST_ID, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130410a(@Nullable C19985Fg c19985Fg) {
        String str;
        try {
            JSONObject jSONObjectM130597b = m130597b();
            if (c19985Fg != null) {
                byte[] bArrEncode = Base64.encode(c19985Fg.m130309a(), 0);
                Intrinsics.m151743i(bArrEncode, "Base64.encode(toProto(), 0)");
                str = new String(bArrEncode, Charsets.UTF_8);
            } else {
                str = null;
            }
            JSONObject jSONObjectPut = jSONObjectM130597b.put("referrer", str);
            Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_…value?.toEncodedString())");
            m130596a(jSONObjectPut);
        } catch (Throwable th) {
            throw th;
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130411a(@Nullable String str) {
        JSONObject jSONObjectPut = m130597b().put("device_id", str);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_DEVICE_ID, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130412a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable Long l2, @Nullable Long l3, @Nullable Long l4, @Nullable Integer num) {
        JSONObject json = new JSONObject().put("device_id", str).put("device_id_hash", str2).put("referrer", str3).put("referrer_checked", bool).put("location_id", l2).put("lbs_id", l3).put("location_request_id", l4).put("last_migration_api_level", num);
        Intrinsics.m151743i(json, "json");
        m130596a(json);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m130413a(boolean z2) {
        JSONObject jSONObjectPut = m130597b().put("referrer_checked", z2);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_REFERRER_CHECKED, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    public final synchronized void m130414b(@Nullable String str) {
        JSONObject jSONObjectPut = m130597b().put("device_id_hash", str);
        Intrinsics.m151743i(jSONObjectPut, "getOrLoadData().put(KEY_DEVICE_ID_HASH, value)");
        m130596a(jSONObjectPut);
    }

    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: c */
    public final synchronized String m130415c() {
        return C21166ym.m133499e(m130597b(), "device_id");
    }

    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: d */
    public final synchronized String m130416d() {
        return C21166ym.m133499e(m130597b(), "device_id_hash");
    }

    @WorkerThread
    /* JADX INFO: renamed from: e */
    public final synchronized int m130417e() {
        return m130597b().optInt("last_migration_api_level", -1);
    }

    @WorkerThread
    /* JADX INFO: renamed from: f */
    public final synchronized long m130418f() {
        return m130597b().optLong("location_request_id", -1L);
    }

    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: g */
    public final synchronized C19985Fg m130419g() {
        C19985Fg c19985FgM130308a;
        String strM133499e = C21166ym.m133499e(m130597b(), "referrer");
        if (strM133499e != null) {
            try {
                byte[] bytes = strM133499e.getBytes(Charsets.UTF_8);
                Intrinsics.m151743i(bytes, "(this as java.lang.String).getBytes(charset)");
                c19985FgM130308a = C19985Fg.m130308a(Base64.decode(bytes, 0));
            } catch (Throwable unused) {
                c19985FgM130308a = null;
            }
        } else {
            c19985FgM130308a = null;
        }
        return c19985FgM130308a;
    }

    @WorkerThread
    /* JADX INFO: renamed from: h */
    public final synchronized boolean m130420h() {
        return m130597b().optBoolean("referrer_checked", false);
    }
}
