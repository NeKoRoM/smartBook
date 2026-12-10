package com.kursx.smartbook.translation.usecase;

import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$sam$com_google_android_gms_tasks_OnSuccessListener$0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class C16045x5d8f672e implements OnSuccessListener {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Function1 f120942a;

    C16045x5d8f672e(Function1 function) {
        Intrinsics.m151744j(function, "function");
        this.f120942a = function;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        this.f120942a.invoke(obj);
    }
}
