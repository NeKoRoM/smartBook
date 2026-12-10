package io.reactivex.exceptions;

import io.reactivex.internal.util.ExceptionHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class Exceptions {
    /* JADX INFO: renamed from: a */
    public static RuntimeException m149473a(Throwable th) {
        throw ExceptionHelper.m150459e(th);
    }

    /* JADX INFO: renamed from: b */
    public static void m149474b(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
