package com.mbridge.msdk.video.module.p334a.p335a;

import androidx.annotation.RequiresApi;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.video.module.MBridgeClickMiniCardView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C17373g extends C17375i {

    /* JADX INFO: renamed from: a */
    private MBridgeClickMiniCardView f126632a;

    public C17373g(MBridgeClickMiniCardView mBridgeClickMiniCardView, InterfaceC17366a interfaceC17366a) {
        super(interfaceC17366a);
        this.f126632a = mBridgeClickMiniCardView;
    }

    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17375i, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final void mo115024a(int i3, Object obj) {
        boolean z2 = false;
        switch (i3) {
            case 100:
                MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f126632a;
                if (mBridgeClickMiniCardView != null) {
                    mBridgeClickMiniCardView.webviewshow();
                    MBridgeClickMiniCardView mBridgeClickMiniCardView2 = this.f126632a;
                    mBridgeClickMiniCardView2.onSelfConfigurationChanged(mBridgeClickMiniCardView2.getResources().getConfiguration());
                }
                break;
            case 101:
            case 102:
                z2 = true;
                break;
            case InterfaceC13347c3.d.b.f99513d /* 103 */:
                i3 = 107;
                break;
        }
        if (z2) {
            return;
        }
        super.mo115024a(i3, obj);
    }
}
