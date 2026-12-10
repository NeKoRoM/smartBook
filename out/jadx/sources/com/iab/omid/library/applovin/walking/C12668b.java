package com.iab.omid.library.applovin.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC12663b;
import com.iab.omid.library.applovin.walking.async.AsyncTaskC12665d;
import com.iab.omid.library.applovin.walking.async.AsyncTaskC12666e;
import com.iab.omid.library.applovin.walking.async.AsyncTaskC12667f;
import com.iab.omid.library.applovin.walking.async.C12664c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.b */
/* JADX INFO: loaded from: classes10.dex */
public class C12668b implements AbstractAsyncTaskC12663b.b {

    /* JADX INFO: renamed from: a */
    private JSONObject f94656a;

    /* JADX INFO: renamed from: b */
    private final C12664c f94657b;

    public C12668b(C12664c c12664c) {
        this.f94657b = c12664c;
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC12663b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public JSONObject mo89431a() {
        return this.f94656a;
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC12663b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void mo89432a(JSONObject jSONObject) {
        this.f94656a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m89440a(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f94657b.m89434b(new AsyncTaskC12666e(this, hashSet, jSONObject, j3));
    }

    /* JADX INFO: renamed from: b */
    public void m89441b() {
        this.f94657b.m89434b(new AsyncTaskC12665d(this));
    }

    /* JADX INFO: renamed from: b */
    public void m89442b(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f94657b.m89434b(new AsyncTaskC12667f(this, hashSet, jSONObject, j3));
    }
}
