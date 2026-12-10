package com.bytedance.sdk.openadsdk.core.p175vc.YFl;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT;
import com.bytedance.sdk.openadsdk.core.model.pDU;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class YFl extends AbstractViewOnClickListenerC6640tN implements com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl {

    /* JADX INFO: renamed from: Sg */
    protected WeakReference<View> f67061Sg;
    protected WeakReference<View> YFl;

    /* JADX INFO: renamed from: tN */
    private InterfaceC5984eT f67062tN;

    private void YFl(View view, int i3, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray) {
        if (this.f67062tN != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.f67061Sg;
            if (weakReference != null) {
                int[] iArrYFl = C6957GS.YFl(weakReference.get());
                if (iArrYFl != null) {
                    iArr = iArrYFl;
                }
                int[] iArrM60093tN = C6957GS.m60093tN(this.f67061Sg.get());
                if (iArrM60093tN != null) {
                    iArr2 = iArrM60093tN;
                }
            }
            String strValueOf = "";
            try {
                int i4 = com.bytedance.sdk.component.adexpress.dynamic.YFl.wXo;
                if (view.getTag(i4) != null) {
                    strValueOf = String.valueOf(view.getTag(i4));
                }
            } catch (Exception unused) {
            }
            this.f67062tN.YFl(view, i3, new pDU.YFl().AlY(f3).m59464tN(f4).m59459Sg(f5).YFl(f6).m59461Sg(this.UZM).YFl(this.f66303YI).m59465tN(iArr[0]).AlY(iArr[1]).m59467wN(iArr2[0]).m59466vc(iArr2[1]).YFl(sparseArray).YFl(this.f66306pq).YFl(strValueOf).YFl());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo57328Sg(View view) {
        this.f67061Sg = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl
    public void YFl(View view) {
        this.YFl = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
    public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
        YFl(view, ((Integer) view.getTag()).intValue(), f3, f4, f5, f6, sparseArray);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl
    public void YFl(InterfaceC5984eT interfaceC5984eT) {
        this.f67062tN = interfaceC5984eT;
    }
}
