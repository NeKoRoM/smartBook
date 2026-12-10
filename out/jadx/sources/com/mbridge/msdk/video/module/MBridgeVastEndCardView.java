package com.mbridge.msdk.video.module;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.video.signal.factory.C17503b;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a;

/* JADX INFO: loaded from: classes4.dex */
public class MBridgeVastEndCardView extends MBridgeBaseView {

    /* JADX INFO: renamed from: m */
    private ViewGroup f126469m;

    /* JADX INFO: renamed from: n */
    private View f126470n;

    /* JADX INFO: renamed from: o */
    private View f126471o;

    public MBridgeVastEndCardView(Context context) {
        super(context);
    }

    public MBridgeVastEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* JADX INFO: renamed from: c */
    protected final void mo115308c() {
        super.mo115308c();
        if (this.f126298e) {
            this.f126470n.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVastEndCardView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeVastEndCardView.this.notifyListener.mo115024a(104, "");
                }
            });
            this.f126471o.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.module.MBridgeVastEndCardView.2
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                protected final void onNoDoubleClick(View view) {
                    MBridgeVastEndCardView mBridgeVastEndCardView = MBridgeVastEndCardView.this;
                    mBridgeVastEndCardView.notifyListener.mo115024a(108, mBridgeVastEndCardView.m115309d());
                }
            });
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_endcard_vast");
        if (iFindLayout >= 0) {
            this.f126296c.inflate(iFindLayout, this);
            this.f126469m = (ViewGroup) findViewById(findID("mbridge_rl_content"));
            this.f126470n = findViewById(findID("mbridge_iv_vastclose"));
            View viewFindViewById = findViewById(findID("mbridge_iv_vastok"));
            this.f126471o = viewFindViewById;
            this.f126298e = isNotNULL(this.f126469m, this.f126470n, viewFindViewById);
            mo115308c();
            if (this.f126298e) {
                setMatchParent();
                setBackgroundResource(findColor("mbridge_reward_endcard_vast_bg"));
                setClickable(true);
                ((RelativeLayout.LayoutParams) this.f126469m.getLayoutParams()).addRule(13, -1);
            }
        }
    }

    public void notifyShowListener() {
        this.notifyListener.mo115024a(InterfaceC13347c3.d.b.f99518i, "");
    }

    public void preLoadData(C17503b c17503b) {
    }
}
