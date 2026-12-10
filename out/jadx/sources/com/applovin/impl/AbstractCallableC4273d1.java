package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.d1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractCallableC4273d1 implements Callable {

    /* JADX INFO: renamed from: a */
    protected final C5018j f53776a;

    /* JADX INFO: renamed from: b */
    protected final String f53777b;

    /* JADX INFO: renamed from: c */
    protected final C5030n f53778c;

    /* JADX INFO: renamed from: e */
    protected final AtomicBoolean f53780e = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    private final Context f53779d = C5018j.m51984m();

    public AbstractCallableC4273d1(String str, C5018j c5018j) {
        this.f53777b = str;
        this.f53776a = c5018j;
        this.f53778c = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    public Context m47037a() {
        return this.f53779d;
    }

    /* JADX INFO: renamed from: a */
    public void m47038a(boolean z2) {
        this.f53780e.set(z2);
    }
}
