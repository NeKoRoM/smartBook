package com.iab.omid.library.ironsrc.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.async.a */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractAsyncTaskC12796a extends AbstractAsyncTaskC12797b {

    /* JADX INFO: renamed from: c */
    protected final HashSet<String> f95011c;

    /* JADX INFO: renamed from: d */
    protected final JSONObject f95012d;

    /* JADX INFO: renamed from: e */
    protected final long f95013e;

    public AbstractAsyncTaskC12796a(AbstractAsyncTaskC12797b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar);
        this.f95011c = new HashSet<>(hashSet);
        this.f95012d = jSONObject;
        this.f95013e = j3;
    }
}
