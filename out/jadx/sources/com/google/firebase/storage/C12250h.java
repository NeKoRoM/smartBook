package com.google.firebase.storage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: com.google.firebase.storage.h */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C12250h implements OnSuccessListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TaskCompletionSource f92531a;

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.f92531a.setResult(obj);
    }
}
