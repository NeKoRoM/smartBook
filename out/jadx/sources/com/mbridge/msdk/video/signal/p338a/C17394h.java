package com.mbridge.msdk.video.signal.p338a;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.video.signal.InterfaceC17507j;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.h */
/* JADX INFO: loaded from: classes13.dex */
public class C17394h implements InterfaceC17507j {
    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void alertWebViewShowed() {
        C16489af.m112964a("DefaultJSVideoModule", "alertWebViewShowed:");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void closeVideoOperate(int i3, int i4) {
        C16489af.m112964a("DefaultJSVideoModule", "closeOperte:close=" + i3 + "closeViewVisible=" + i4);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void dismissAllAlert() {
        C16489af.m112964a("DefaultJSVideoModule", "dismissAllAlert");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewHeight() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewLeft() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewRadius() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewTop() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public int getBorderViewWidth() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public String getCurrentProgress() {
        C16489af.m112964a("DefaultJSVideoModule", "getCurrentProgress");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void hideAlertView(int i3) {
        C16489af.m112964a("DefaultJSVideoModule", "hideAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public boolean isH5Canvas() {
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void notifyCloseBtn(int i3) {
        C16489af.m112964a("DefaultJSVideoModule", "notifyCloseBtn:" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void progressBarOperate(int i3) {
        C16489af.m112964a("DefaultJSVideoModule", "progressBarOperate:progressViewVisible=" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void progressOperate(int i3, int i4) {
        C16489af.m112964a("DefaultJSVideoModule", "progressOperate:progress=" + i3 + "progressViewVisible=" + i4);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void setCover(boolean z2) {
        C16489af.m112964a("DefaultJSVideoModule", "setCover:" + z2);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void setMiniEndCardState(boolean z2) {
        C16489af.m112964a("DefaultJSVideoModule", "setMiniEndCardState");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void setScaleFitXY(int i3) {
        C16489af.m112964a("DefaultJSVideoModule", "setScaleFitXY:" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void setVisible(int i3) {
        C16489af.m112964a("DefaultJSVideoModule", "setVisible:" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void showAlertView() {
        C16489af.m112964a("DefaultJSVideoModule", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void showIVRewardAlertView(String str) {
        C16489af.m112964a("DefaultJSVideoModule", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void showVideoLocation(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        C16489af.m112964a("DefaultJSVideoModule", "showVideoLocation:marginTop=" + i3 + ",marginLeft=" + i4 + ",width=" + i5 + ",height=" + i6 + ",radius=" + i7 + ",borderTop=" + i8 + ",borderTop=" + i8 + ",borderLeft=" + i9 + ",borderWidth=" + i10 + ",borderHeight=" + i11);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void soundOperate(int i3, int i4) {
        C16489af.m112964a("DefaultJSVideoModule", "soundOperate:mute=" + i3 + ",soundViewVisible=" + i4);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void soundOperate(int i3, int i4, String str) {
        C16489af.m112964a("DefaultJSVideoModule", "soundOperate:mute=" + i3 + ",soundViewVisible=" + i4 + ",pt=" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17507j
    public void videoOperate(int i3) {
        C16489af.m112964a("DefaultJSVideoModule", "videoOperate:" + i3);
    }
}
