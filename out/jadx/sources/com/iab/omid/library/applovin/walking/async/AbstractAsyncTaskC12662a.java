package com.iab.omid.library.applovin.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.async.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC12662a extends AbstractAsyncTaskC12663b {

    /* JADX INFO: renamed from: c */
    protected final HashSet<String> f94647c;

    /* JADX INFO: renamed from: d */
    protected final JSONObject f94648d;

    /* JADX INFO: renamed from: e */
    protected final long f94649e;

    public AbstractAsyncTaskC12662a(AbstractAsyncTaskC12663b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar);
        this.f94647c = new HashSet<>(hashSet);
        this.f94648d = jSONObject;
        this.f94649e = j3;
    }
}
