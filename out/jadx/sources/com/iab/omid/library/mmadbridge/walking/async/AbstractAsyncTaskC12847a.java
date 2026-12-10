package com.iab.omid.library.mmadbridge.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.async.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC12847a extends AbstractAsyncTaskC12848b {

    /* JADX INFO: renamed from: c */
    protected final HashSet<String> f95146c;

    /* JADX INFO: renamed from: d */
    protected final JSONObject f95147d;

    /* JADX INFO: renamed from: e */
    protected final long f95148e;

    public AbstractAsyncTaskC12847a(AbstractAsyncTaskC12848b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar);
        this.f95146c = new HashSet<>(hashSet);
        this.f95147d = jSONObject;
        this.f95148e = j3;
    }
}
