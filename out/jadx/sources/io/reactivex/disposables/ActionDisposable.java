package io.reactivex.disposables;

import io.reactivex.functions.Action;
import io.reactivex.internal.util.ExceptionHelper;

/* JADX INFO: loaded from: classes6.dex */
final class ActionDisposable extends ReferenceDisposable<Action> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.reactivex.disposables.ReferenceDisposable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo149454a(Action action) {
        try {
            action.run();
        } catch (Throwable th) {
            throw ExceptionHelper.m150459e(th);
        }
    }
}
