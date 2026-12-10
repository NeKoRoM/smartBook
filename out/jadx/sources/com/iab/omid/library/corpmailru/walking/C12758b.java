package com.iab.omid.library.corpmailru.walking;

import android.support.annotation.VisibleForTesting;
import com.iab.omid.library.corpmailru.walking.p208a.AbstractAsyncTaskC12753b;
import com.iab.omid.library.corpmailru.walking.p208a.AsyncTaskC12755d;
import com.iab.omid.library.corpmailru.walking.p208a.AsyncTaskC12756e;
import com.iab.omid.library.corpmailru.walking.p208a.AsyncTaskC12757f;
import com.iab.omid.library.corpmailru.walking.p208a.C12754c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.b */
/* JADX INFO: loaded from: classes9.dex */
public class C12758b implements AbstractAsyncTaskC12753b.b {

    /* JADX INFO: renamed from: a */
    private JSONObject f94895a;

    /* JADX INFO: renamed from: b */
    private final C12754c f94896b;

    public C12758b(C12754c c12754c) {
        this.f94896b = c12754c;
    }

    /* JADX INFO: renamed from: a */
    public void m89884a() {
        this.f94896b.m89878b(new AsyncTaskC12755d(this));
    }

    @Override // com.iab.omid.library.corpmailru.walking.p208a.AbstractAsyncTaskC12753b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void mo89875a(JSONObject jSONObject) {
        this.f94895a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m89885a(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f94896b.m89878b(new AsyncTaskC12757f(this, hashSet, jSONObject, j3));
    }

    @Override // com.iab.omid.library.corpmailru.walking.p208a.AbstractAsyncTaskC12753b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public JSONObject mo89876b() {
        return this.f94895a;
    }

    /* JADX INFO: renamed from: b */
    public void m89886b(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f94896b.m89878b(new AsyncTaskC12756e(this, hashSet, jSONObject, j3));
    }
}
