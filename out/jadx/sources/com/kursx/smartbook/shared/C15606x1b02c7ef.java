package com.kursx.smartbook.shared;

import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.kursx.smartbook.shared.UpdatesManager$sam$com_google_android_gms_tasks_OnSuccessListener$0 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class C15606x1b02c7ef implements OnSuccessListener {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Function1 f118024a;

    C15606x1b02c7ef(Function1 function) {
        Intrinsics.m151744j(function, "function");
        this.f118024a = function;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        this.f118024a.invoke(obj);
    }
}
