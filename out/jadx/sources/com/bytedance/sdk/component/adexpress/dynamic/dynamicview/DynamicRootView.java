package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6004vc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6005wN;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6006Sg;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6067wN;
import com.bytedance.sdk.component.adexpress.dynamic.YFl.C6007Sg;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.AlY, com.bytedance.sdk.component.adexpress.theme.YFl {
    private String bgColor;
    private Map<Integer, String> bgMaterialCenterCalcColor;
    private AbstractC6044wN dynamicBaseWidget;
    private int logoUnionHeight;
    private Context mContext;
    private com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl mDynamicClickListener;
    boolean mIsMute;
    private ThemeStatusBroadcastReceiver mReceiver;
    private InterfaceC5984eT mRenderListener;
    private C5982GA mRenderRequest;
    private ViewGroup mTimeOut;
    private InterfaceC6006Sg muteListener;
    protected final com.bytedance.sdk.component.adexpress.p116Sg.pDU renderResult;
    private int scoreCountWithIcon;
    private List<InterfaceC6046tN> timeOutListener;
    private int timedown;
    private InterfaceC6067wN videoListener;
    public View videoView;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z2, C5982GA c5982ga, com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl yFl) {
        super(context);
        this.mTimeOut = null;
        this.timedown = 0;
        this.timeOutListener = new ArrayList();
        this.logoUnionHeight = 0;
        this.scoreCountWithIcon = 0;
        this.mContext = context;
        com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu = new com.bytedance.sdk.component.adexpress.p116Sg.pDU();
        this.renderResult = pdu;
        pdu.YFl(2);
        this.mDynamicClickListener = yFl;
        yFl.YFl(this);
        this.mReceiver = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.YFl(this);
        this.mIsMute = z2;
        this.mRenderRequest = c5982ga;
    }

    private void checkCanOpenLandingPage(com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        C6004vc c6004vcM57294wN;
        C6005wN c6005wNM57167nc = qsh.m57167nc();
        if (c6005wNM57167nc == null || (c6004vcM57294wN = c6005wNM57167nc.m57294wN()) == null) {
            return;
        }
        this.renderResult.m56999Sg(c6004vcM57294wN.m57193JT());
    }

    private boolean checkSizeValid() {
        AbstractC6044wN abstractC6044wN = this.dynamicBaseWidget;
        return abstractC6044wN.f64355wN > 0.0f && abstractC6044wN.f64354vc > 0.0f;
    }

    private void setClipChildren(ViewGroup viewGroup, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !qsh.m57164bZ()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    public void beginHideFromVisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 4);
    }

    public void beginShowFromInvisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 0);
    }

    public void beginShowFromInvisible(AbstractC6044wN abstractC6044wN, int i3) {
        if (abstractC6044wN == null) {
            return;
        }
        if (abstractC6044wN.getBeginInvisibleAndShow()) {
            abstractC6044wN.setVisibility(i3);
            View view = abstractC6044wN.f64346EH;
            if (view != null) {
                view.setVisibility(i3);
            }
        }
        int childCount = abstractC6044wN.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            if (abstractC6044wN.getChildAt(i4) instanceof AbstractC6044wN) {
                beginShowFromInvisible((AbstractC6044wN) abstractC6044wN.getChildAt(i4), i3);
            }
        }
    }

    public void callBackRenderFail(int i3, String str) {
        this.renderResult.YFl(false);
        this.renderResult.m56998Sg(i3);
        this.renderResult.YFl(str);
        this.mRenderListener.YFl(this.renderResult);
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.bgMaterialCenterCalcColor;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl getDynamicClickListener() {
        return this.mDynamicClickListener;
    }

    public int getLogoUnionHeight() {
        return this.logoUnionHeight;
    }

    public InterfaceC5984eT getRenderListener() {
        return this.mRenderListener;
    }

    public C5982GA getRenderRequest() {
        return this.mRenderRequest;
    }

    public int getScoreCountWithIcon() {
        return this.scoreCountWithIcon;
    }

    public ViewGroup getTimeOut() {
        return this.mTimeOut;
    }

    public List<InterfaceC6046tN> getTimeOutListener() {
        return this.timeOutListener;
    }

    public int getTimedown() {
        return this.timedown;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.YFl
    public void onThemeChanged(int i3) {
        AbstractC6044wN abstractC6044wN = this.dynamicBaseWidget;
        if (abstractC6044wN == null) {
            return;
        }
        abstractC6044wN.YFl(i3);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void onvideoComplate() {
        try {
            this.videoListener.YFl();
        } catch (Exception unused) {
        }
    }

    public void render(com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh, int i3) {
        this.dynamicBaseWidget = renderDynamicView(qsh, this, i3);
        this.renderResult.YFl(true);
        this.renderResult.YFl(this.dynamicBaseWidget.f64355wN);
        this.renderResult.m56996Sg(this.dynamicBaseWidget.f64354vc);
        this.renderResult.YFl(this.videoView);
        this.mRenderListener.YFl(this.renderResult);
    }

    public AbstractC6044wN renderDynamicView(com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh, ViewGroup viewGroup, int i3) {
        if (qsh == null) {
            return null;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH> listM57165eT = qsh.m57165eT();
        AbstractC6044wN abstractC6044wNYFl = C6007Sg.YFl(this.mContext, this, qsh);
        if (abstractC6044wNYFl instanceof C6040pq) {
            callBackRenderFail(i3 == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        checkCanOpenLandingPage(qsh);
        abstractC6044wNYFl.m57316tN();
        if (viewGroup != null) {
            viewGroup.addView(abstractC6044wNYFl);
            setClipChildren(viewGroup, qsh);
        }
        if (listM57165eT == null || listM57165eT.size() <= 0) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH> it = listM57165eT.iterator();
        while (it.hasNext()) {
            renderDynamicView(it.next(), abstractC6044wNYFl, i3);
        }
        return abstractC6044wNYFl;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.bgMaterialCenterCalcColor = map;
    }

    public void setDislikeView(View view) {
        this.mDynamicClickListener.mo57328Sg(view);
    }

    public void setLogoUnionHeight(int i3) {
        this.logoUnionHeight = i3;
    }

    public void setMuteListener(InterfaceC6006Sg interfaceC6006Sg) {
        this.muteListener = interfaceC6006Sg;
    }

    public void setRenderListener(InterfaceC5984eT interfaceC5984eT) {
        this.mRenderListener = interfaceC5984eT;
        this.mDynamicClickListener.YFl(interfaceC5984eT);
    }

    public void setScoreCountWithIcon(int i3) {
        this.scoreCountWithIcon = i3;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setSoundMute(boolean z2) {
        InterfaceC6006Sg interfaceC6006Sg = this.muteListener;
        if (interfaceC6006Sg != null) {
            interfaceC6006Sg.setSoundMute(z2);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setTime(CharSequence charSequence, int i3, int i4, boolean z2) {
        for (int i5 = 0; i5 < this.timeOutListener.size(); i5++) {
            if (this.timeOutListener.get(i5) != null) {
                this.timeOutListener.get(i5).YFl(charSequence, i3 == 1, i4, z2);
            }
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.mTimeOut = viewGroup;
    }

    public void setTimeOutListener(InterfaceC6046tN interfaceC6046tN) {
        this.timeOutListener.add(interfaceC6046tN);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setTimeUpdate(int i3) {
        this.videoListener.setTimeUpdate(i3);
    }

    public void setTimedown(int i3) {
        this.timedown = i3;
    }

    public void setVideoListener(InterfaceC6067wN interfaceC6067wN) {
        this.videoListener = interfaceC6067wN;
    }

    public void updateRenderInfoForVideo(double d3, double d4, double d5, double d6, float f3) {
        this.renderResult.m57002tN(d3);
        this.renderResult.AlY(d4);
        this.renderResult.m57008wN(d5);
        this.renderResult.m57006vc(d6);
        this.renderResult.YFl(f3);
        this.renderResult.m56997Sg(f3);
        this.renderResult.m57003tN(f3);
        this.renderResult.AlY(f3);
    }
}
