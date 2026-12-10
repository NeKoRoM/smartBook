package com.bytedance.sdk.openadsdk.core.p165Sg;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Sg.wN */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6642wN extends YFl {
    public AbstractC6642wN(@NonNull Context context, @NonNull Wwa wwa, @NonNull String str, int i3) {
        super(context, wwa, str, i3);
    }

    protected abstract void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, int i3, int i4, int i5, boolean z2);

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl, com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
    public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
        if (YFl(view, z2)) {
            YFl(view, f3, f4, f5, f6, sparseArray, this.Cfr, this.f66301Ga, this.dXO, z2);
        }
        super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
    }
}
