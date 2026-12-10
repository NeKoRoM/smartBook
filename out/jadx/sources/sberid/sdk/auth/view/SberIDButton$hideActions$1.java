package sberid.sdk.auth.view;

import android.content.Context;
import android.os.Handler;
import android.transition.TransitionManager;
import android.util.Log;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<no name provided>", "", "invoke"}, m150672k = 3, m150673mv = {1, 4, 0})
final class SberIDButton$hideActions$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ SberIDButton f194675g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Context f194676h;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168851invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168851invoke() {
        new Handler(this.f194676h.getMainLooper()).post(new Runnable() { // from class: sberid.sdk.auth.view.SberIDButton$hideActions$1.1
            @Override // java.lang.Runnable
            public final void run() {
                if (SberIDButton$hideActions$1.this.f194675g.hideObservable.hasChanged()) {
                    return;
                }
                Log.d("SberIDButton", "start hide");
                TransitionManager.beginDelayedTransition(SberIDButton$hideActions$1.this.f194675g);
                SberIDButton$hideActions$1.this.f194675g.setVisibility(8);
                SberIDButton$hideActions$1.this.f194675g.m167433j();
                SberIDButton$hideActions$1.this.f194675g.hideObservable.setChanged();
                SberIDButton$hideActions$1.this.f194675g.hideObservable.notifyObservers();
            }
        });
    }
}
