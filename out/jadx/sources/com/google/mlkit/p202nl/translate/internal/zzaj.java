package com.google.mlkit.p202nl.translate.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.p202nl.translate.TranslateRemoteModel;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class zzaj implements Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f93573a;

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        List list = (List) task.getResult();
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((Boolean) list.get(i3)).booleanValue()) {
                hashSet.add((TranslateRemoteModel) this.f93573a.get(i3));
            }
        }
        return hashSet;
    }
}
