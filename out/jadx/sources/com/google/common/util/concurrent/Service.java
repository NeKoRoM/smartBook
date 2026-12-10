package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.DoNotMock;

/* JADX INFO: loaded from: classes13.dex */
@DoNotMock
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public interface Service {

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class Listener {
        /* JADX INFO: renamed from: a */
        public void mo81968a(State state, Throwable th) {
        }

        /* JADX INFO: renamed from: b */
        public void mo82193b() {
        }

        /* JADX INFO: renamed from: c */
        public void mo82194c() {
        }

        /* JADX INFO: renamed from: d */
        public void mo82195d(State state) {
        }

        /* JADX INFO: renamed from: e */
        public void mo81969e(State state) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public enum State {
        NEW,
        STARTING,
        RUNNING,
        STOPPING,
        TERMINATED,
        FAILED
    }

    /* JADX INFO: renamed from: a */
    State mo81908a();
}
