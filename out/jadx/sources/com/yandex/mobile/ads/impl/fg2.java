package com.yandex.mobile.ads.impl;

import androidx.annotation.VisibleForTesting;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class fg2 implements gg2.InterfaceC21673b {

    /* JADX INFO: renamed from: a */
    private JSONObject f152399a;

    /* JADX INFO: renamed from: b */
    private final kg2 f152400b;

    public fg2(kg2 kg2Var) {
        this.f152400b = kg2Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m136175a() {
        this.f152400b.m138216a(new og2(this));
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final void m136176a(JSONObject jSONObject) {
        this.f152399a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m136177a(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f152400b.m138216a(new wg2(this, hashSet, jSONObject, j3));
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final JSONObject m136178b() {
        return this.f152399a;
    }

    /* JADX INFO: renamed from: b */
    public final void m136179b(JSONObject jSONObject, HashSet<String> hashSet, long j3) {
        this.f152400b.m138216a(new tg2(this, hashSet, jSONObject, j3));
    }
}
