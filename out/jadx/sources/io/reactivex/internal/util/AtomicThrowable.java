package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    /* JADX INFO: renamed from: a */
    public boolean m150436a(Throwable th) {
        return ExceptionHelper.m150455a(this, th);
    }

    /* JADX INFO: renamed from: b */
    public Throwable m150437b() {
        return ExceptionHelper.m150456b(this);
    }
}
