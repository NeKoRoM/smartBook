package com.iab.omid.library.ironsrc.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC12797b;
import com.iab.omid.library.ironsrc.walking.async.AsyncTaskC12799d;
import com.iab.omid.library.ironsrc.walking.async.AsyncTaskC12800e;
import com.iab.omid.library.ironsrc.walking.async.AsyncTaskC12801f;
import com.iab.omid.library.ironsrc.walking.async.C12798c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.b */
/* JADX INFO: loaded from: classes.dex */
public class C12802b implements AbstractAsyncTaskC12797b.b {

    /* JADX INFO: renamed from: a */
    private JSONObject f95020a;

    /* JADX INFO: renamed from: b */
    private final C12798c f95021b;

    public C12802b(C12798c c12798c) {
        this.f95021b = c12798c;
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC12797b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public JSONObject mo90110a() {
        return this.f95020a;
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC12797b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void mo90111a(JSONObject jSONObject) {
        this.f95020a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m90119a(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f95021b.m90113b(new AsyncTaskC12800e(this, hashSet, jSONObject, j3));
    }

    /* JADX INFO: renamed from: b */
    public void m90120b() {
        this.f95021b.m90113b(new AsyncTaskC12799d(this));
    }

    /* JADX INFO: renamed from: b */
    public void m90121b(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f95021b.m90113b(new AsyncTaskC12801f(this, hashSet, jSONObject, j3));
    }
}
