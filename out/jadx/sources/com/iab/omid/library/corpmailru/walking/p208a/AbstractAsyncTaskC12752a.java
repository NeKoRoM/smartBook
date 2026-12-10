package com.iab.omid.library.corpmailru.walking.p208a;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a.a */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractAsyncTaskC12752a extends AbstractAsyncTaskC12753b {

    /* JADX INFO: renamed from: a */
    protected final HashSet<String> f94886a;

    /* JADX INFO: renamed from: b */
    protected final JSONObject f94887b;

    /* JADX INFO: renamed from: c */
    protected final long f94888c;

    public AbstractAsyncTaskC12752a(AbstractAsyncTaskC12753b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar);
        this.f94886a = new HashSet<>(hashSet);
        this.f94887b = jSONObject;
        this.f94888c = j3;
    }
}
