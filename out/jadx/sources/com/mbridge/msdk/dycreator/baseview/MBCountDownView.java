package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.p244e.p245a.C16298b;
import com.mbridge.msdk.p244e.p245a.InterfaceC16297a;

/* JADX INFO: loaded from: classes8.dex */
public class MBCountDownView extends MBTextView {

    /* JADX INFO: renamed from: a */
    private C16298b f122205a;

    /* JADX INFO: renamed from: b */
    private MBCountDownView f122206b;

    public MBCountDownView(Context context) {
        super(context);
        this.f122206b = this;
    }

    public MBCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122206b = this;
    }

    public MBCountDownView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122206b = this;
    }

    public void initView(final String str, final String str2, int i3) {
        this.f122205a = new C16298b().m111869b(i3 * 1000).m111866a(1000L).m111867a(new InterfaceC16297a() { // from class: com.mbridge.msdk.dycreator.baseview.MBCountDownView.1
            @Override // com.mbridge.msdk.p244e.p245a.InterfaceC16297a
            public void onFinish() {
                MBCountDownView.this.f122205a.m111868a();
                SplashResData splashResData = new SplashResData();
                splashResData.seteAction(EAction.CLOSE);
                EventBus.getDefault().post(splashResData);
            }

            @Override // com.mbridge.msdk.p244e.p245a.InterfaceC16297a
            public void onTick(long j3) {
                if (str2.startsWith("zh")) {
                    MBCountDownView.this.f122206b.setText((j3 / 1000) + "s" + str);
                    return;
                }
                MBCountDownView.this.f122206b.setText(MBCountDownView.this.f122206b + " " + (j3 / 1000) + "s");
            }
        });
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C16298b c16298b = this.f122205a;
        if (c16298b != null) {
            c16298b.m111870b();
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C16298b c16298b = this.f122205a;
        if (c16298b != null) {
            c16298b.m111868a();
        }
    }
}
