package com.yandex.mobile.ads.impl;

import java.util.ArrayDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class kg2 implements gg2.InterfaceC21672a {

    /* JADX INFO: renamed from: b */
    private final ArrayDeque<gg2> f154656b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    private gg2 f154657c = null;

    /* JADX INFO: renamed from: a */
    private final ThreadPoolExecutor f154655a = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: b */
    private void m138214b() {
        gg2 gg2VarPoll = this.f154656b.poll();
        this.f154657c = gg2VarPoll;
        if (gg2VarPoll != null) {
            gg2VarPoll.m136699a(this.f154655a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138215a() {
        this.f154657c = null;
        m138214b();
    }

    /* JADX INFO: renamed from: a */
    public final void m138216a(gg2 gg2Var) {
        gg2Var.m136697a(this);
        this.f154656b.add(gg2Var);
        if (this.f154657c == null) {
            m138214b();
        }
    }
}
