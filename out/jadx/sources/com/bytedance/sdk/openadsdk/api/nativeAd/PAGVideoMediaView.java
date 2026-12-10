package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.p165Sg.YFl;
import com.bytedance.sdk.openadsdk.utils.C6984tN;

/* JADX INFO: loaded from: classes11.dex */
public class PAGVideoMediaView extends PAGMediaView implements YFl.InterfaceC28300YFl {
    private Wwa AlY;

    /* JADX INFO: renamed from: Sg */
    private C6611vc f65594Sg;

    /* JADX INFO: renamed from: tN */
    private final com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl f65595tN;

    public PAGVideoMediaView(Context context, @Nullable View view, @Nullable com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl) {
        super(context);
        YFl(view);
        this.f65595tN = yFl;
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m58243Sg() {
        C6611vc c6611vc = this.f65594Sg;
        if (c6611vc != null) {
            return c6611vc.YoT();
        }
        return false;
    }

    private void YFl() {
        C6611vc c6611vc = this.f65594Sg;
        if (c6611vc != null) {
            c6611vc.pDU();
        }
    }

    private void YFl(View view) {
        if (view instanceof C6611vc) {
            C6611vc c6611vc = (C6611vc) view;
            this.f65594Sg = c6611vc;
            addView(c6611vc, -1, -1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void close() {
        C6611vc c6611vc = this.f65594Sg;
        if (c6611vc != null) {
            c6611vc.m58847EH();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl
    public long getVideoProgress() {
        C6611vc c6611vc = this.f65594Sg;
        if (c6611vc == null || c6611vc.getNativeVideoController() == null) {
            return 0L;
        }
        return this.f65594Sg.getNativeVideoController().mo55672wN();
    }

    public void handleInterruptVideo() {
        if (m58243Sg()) {
            return;
        }
        YFl();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6984tN.YFl(this, this.AlY);
    }

    public void setMaterialMeta(Wwa wwa) {
        this.AlY = wwa;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof YFl) {
            ((YFl) onClickListener).YFl((YFl.InterfaceC28300YFl) this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void setVideoAdListener(final PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl = this.f65595tN;
        if (yFl == null) {
            return;
        }
        yFl.YFl(new PAGVideoAdListener() { // from class: com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView.1
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdComplete() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPaused() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPlay() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoError() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }
        });
    }
}
