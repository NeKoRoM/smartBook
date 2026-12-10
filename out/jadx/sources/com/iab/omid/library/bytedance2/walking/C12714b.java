package com.iab.omid.library.bytedance2.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC12709b;
import com.iab.omid.library.bytedance2.walking.async.AsyncTaskC12711d;
import com.iab.omid.library.bytedance2.walking.async.AsyncTaskC12712e;
import com.iab.omid.library.bytedance2.walking.async.AsyncTaskC12713f;
import com.iab.omid.library.bytedance2.walking.async.C12710c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.b */
/* JADX INFO: loaded from: classes12.dex */
public class C12714b implements AbstractAsyncTaskC12709b.b {

    /* JADX INFO: renamed from: a */
    private JSONObject f94782a;

    /* JADX INFO: renamed from: b */
    private final C12710c f94783b;

    public C12714b(C12710c c12710c) {
        this.f94783b = c12710c;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC12709b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public JSONObject mo89666a() {
        return this.f94782a;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC12709b.b
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void mo89667a(JSONObject jSONObject) {
        this.f94782a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m89675a(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f94783b.m89669b(new AsyncTaskC12712e(this, hashSet, jSONObject, j3));
    }

    /* JADX INFO: renamed from: b */
    public void m89676b() {
        this.f94783b.m89669b(new AsyncTaskC12711d(this));
    }

    /* JADX INFO: renamed from: b */
    public void m89677b(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f94783b.m89669b(new AsyncTaskC12713f(this, hashSet, jSONObject, j3));
    }
}
