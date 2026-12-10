package com.iab.omid.library.bytedance2.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.async.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractAsyncTaskC12708a extends AbstractAsyncTaskC12709b {

    /* JADX INFO: renamed from: c */
    protected final HashSet<String> f94773c;

    /* JADX INFO: renamed from: d */
    protected final JSONObject f94774d;

    /* JADX INFO: renamed from: e */
    protected final long f94775e;

    public AbstractAsyncTaskC12708a(AbstractAsyncTaskC12709b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar);
        this.f94773c = new HashSet<>(hashSet);
        this.f94774d = jSONObject;
        this.f94775e = j3;
    }
}
