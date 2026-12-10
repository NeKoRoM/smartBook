package com.iab.omid.library.unity3d.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.async.a */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractAsyncTaskC12893a extends AbstractAsyncTaskC12894b {

    /* JADX INFO: renamed from: c */
    protected final HashSet<String> f95274c;

    /* JADX INFO: renamed from: d */
    protected final JSONObject f95275d;

    /* JADX INFO: renamed from: e */
    protected final long f95276e;

    public AbstractAsyncTaskC12893a(AbstractAsyncTaskC12894b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar);
        this.f95274c = new HashSet<>(hashSet);
        this.f95275d = jSONObject;
        this.f95276e = j3;
    }
}
