package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes.dex */
public final class sg2 {
    /* JADX INFO: renamed from: a */
    public static void m140723a(qf2 qf2Var) {
        if (!qf2Var.m140056h()) {
            throw new IllegalStateException("AdSession is not started");
        }
        if (qf2Var.m140059k()) {
            throw new IllegalStateException("AdSession is finished");
        }
    }
}
