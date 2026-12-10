package com.iab.omid.library.mmadbridge.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC12848b;
import com.iab.omid.library.mmadbridge.walking.async.AsyncTaskC12850d;
import com.iab.omid.library.mmadbridge.walking.async.AsyncTaskC12851e;
import com.iab.omid.library.mmadbridge.walking.async.AsyncTaskC12852f;
import com.iab.omid.library.mmadbridge.walking.async.C12849c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.b */
/* JADX INFO: loaded from: classes8.dex */
public class C12853b implements AbstractAsyncTaskC12848b.b {

    /* JADX INFO: renamed from: a */
    private JSONObject f95155a;

    /* JADX INFO: renamed from: b */
    private final C12849c f95156b;

    public C12853b(C12849c c12849c) {
        this.f95156b = c12849c;
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC12848b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public JSONObject mo90363a() {
        return this.f95155a;
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC12848b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void mo90364a(JSONObject jSONObject) {
        this.f95155a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m90372a(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f95156b.m90366b(new AsyncTaskC12851e(this, hashSet, jSONObject, j3));
    }

    /* JADX INFO: renamed from: b */
    public void m90373b() {
        this.f95156b.m90366b(new AsyncTaskC12850d(this));
    }

    /* JADX INFO: renamed from: b */
    public void m90374b(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f95156b.m90366b(new AsyncTaskC12852f(this, hashSet, jSONObject, j3));
    }
}
