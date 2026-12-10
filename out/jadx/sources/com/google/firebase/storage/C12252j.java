package com.google.firebase.storage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCanceledListener;

/* JADX INFO: renamed from: com.google.firebase.storage.j */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class C12252j implements OnCanceledListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CancellationTokenSource f92554a;

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.f92554a.cancel();
    }
}
