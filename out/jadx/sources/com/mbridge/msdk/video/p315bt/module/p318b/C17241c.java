package com.mbridge.msdk.video.p315bt.module.p318b;

import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b;
import com.mbridge.msdk.videocommon.p340b.C17513c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.b.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C17241c extends C17240b {

    /* JADX INFO: renamed from: a */
    private InterfaceC17238b f126016a;

    /* JADX INFO: renamed from: d */
    private String f126017d;

    public C17241c(InterfaceC17238b interfaceC17238b, String str) {
        this.f126016a = interfaceC17238b;
        this.f126017d = str;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114082a(int i3, String str, String str2) {
        if (this.f126016a != null) {
            C16489af.m112964a("H5ShowRewardListener", "onAutoLoad");
            this.f126016a.mo115059a(this.f126017d, i3, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114083a(C16456c c16456c) {
        if (this.f126016a != null) {
            C16489af.m112964a("H5ShowRewardListener", "onAdShow");
            this.f126016a.mo115058a(this.f126017d);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114084a(C16456c c16456c, String str) {
        if (this.f126016a != null) {
            C16489af.m112964a("H5ShowRewardListener", "onShowFail");
            this.f126016a.mo115060a(this.f126017d, str);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114085a(C16456c c16456c, boolean z2, C17513c c17513c) {
        if (this.f126016a != null) {
            C16489af.m112964a("H5ShowRewardListener", "onAdClose");
            this.f126016a.mo115062a(this.f126017d, z2, c17513c);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114086a(String str, String str2) {
        if (this.f126016a != null) {
            C16489af.m112964a("H5ShowRewardListener", "onVideoComplete");
            this.f126016a.mo115064b(this.f126017d, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114088a(boolean z2, String str, String str2) {
        if (this.f126016a != null) {
            C16489af.m112964a("H5ShowRewardListener", "onVideoAdClicked");
            this.f126016a.mo115061a(this.f126017d, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: b */
    public final void mo114089b(String str, String str2) {
        if (this.f126016a != null) {
            C16489af.m112964a("H5ShowRewardListener", "onEndcardShow");
            this.f126016a.mo115065c(this.f126017d, str, str2);
        }
    }
}
