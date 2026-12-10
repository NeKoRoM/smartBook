package com.mbridge.msdk.video.p315bt.module.p318b;

import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.videocommon.p340b.C17513c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.b.b */
/* JADX INFO: loaded from: classes6.dex */
public class C17240b implements InterfaceC17246h {

    /* JADX INFO: renamed from: b */
    public boolean f126014b = false;

    /* JADX INFO: renamed from: c */
    public boolean f126015c = false;

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public void mo114082a(int i3, String str, String str2) {
        C16489af.m112964a("ShowRewardListener", "onAutoLoad: " + str2);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public void mo114083a(C16456c c16456c) {
        C16489af.m112964a("ShowRewardListener", "onAdShow");
        this.f126014b = true;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public void mo114084a(C16456c c16456c, String str) {
        C16489af.m112964a("ShowRewardListener", "onShowFail:" + str);
        this.f126015c = true;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public void mo114085a(C16456c c16456c, boolean z2, C17513c c17513c) {
        C16489af.m112964a("ShowRewardListener", "onAdClose:isCompleteView:" + z2 + ",reward:" + c17513c);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public void mo114086a(String str, String str2) {
        C16489af.m112964a("ShowRewardListener", "onVideoComplete: " + str2);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public void mo114087a(boolean z2, int i3) {
        C16489af.m112964a("ShowRewardListener", "onAdCloseWithIVReward: " + z2 + "  " + i3);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public void mo114088a(boolean z2, String str, String str2) {
        C16489af.m112964a("ShowRewardListener", "onVideoAdClicked:" + str2);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: b */
    public void mo114089b(String str, String str2) {
        C16489af.m112964a("ShowRewardListener", "onEndcardShow: " + str2);
    }
}
