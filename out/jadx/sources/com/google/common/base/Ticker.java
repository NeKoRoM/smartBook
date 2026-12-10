package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Ticker {

    /* JADX INFO: renamed from: a */
    private static final Ticker f86131a = new Ticker() { // from class: com.google.common.base.Ticker.1
        @Override // com.google.common.base.Ticker
        /* JADX INFO: renamed from: a */
        public long mo79390a() {
            return Platform.m79285g();
        }
    };

    protected Ticker() {
    }

    /* JADX INFO: renamed from: b */
    public static Ticker m79389b() {
        return f86131a;
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo79390a();
}
