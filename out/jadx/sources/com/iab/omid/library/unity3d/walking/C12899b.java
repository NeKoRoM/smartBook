package com.iab.omid.library.unity3d.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.unity3d.walking.async.AbstractAsyncTaskC12894b;
import com.iab.omid.library.unity3d.walking.async.AsyncTaskC12896d;
import com.iab.omid.library.unity3d.walking.async.AsyncTaskC12897e;
import com.iab.omid.library.unity3d.walking.async.AsyncTaskC12898f;
import com.iab.omid.library.unity3d.walking.async.C12895c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.b */
/* JADX INFO: loaded from: classes7.dex */
public class C12899b implements AbstractAsyncTaskC12894b.b {

    /* JADX INFO: renamed from: a */
    private JSONObject f95283a;

    /* JADX INFO: renamed from: b */
    private final C12895c f95284b;

    public C12899b(C12895c c12895c) {
        this.f95284b = c12895c;
    }

    @Override // com.iab.omid.library.unity3d.walking.async.AbstractAsyncTaskC12894b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public JSONObject mo90597a() {
        return this.f95283a;
    }

    @Override // com.iab.omid.library.unity3d.walking.async.AbstractAsyncTaskC12894b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void mo90598a(JSONObject jSONObject) {
        this.f95283a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m90606a(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f95284b.m90600b(new AsyncTaskC12897e(this, hashSet, jSONObject, j3));
    }

    /* JADX INFO: renamed from: b */
    public void m90607b() {
        this.f95284b.m90600b(new AsyncTaskC12896d(this));
    }

    /* JADX INFO: renamed from: b */
    public void m90608b(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f95284b.m90600b(new AsyncTaskC12898f(this, hashSet, jSONObject, j3));
    }
}
