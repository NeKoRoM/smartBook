package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.InterfaceC17147c;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C17169e implements InterfaceC17147c {
    @Override // com.mbridge.msdk.tracker.network.InterfaceC17147c
    /* JADX INFO: renamed from: a */
    public final String mo114665a(AbstractC17179u<?> abstractC17179u) {
        String strM114777k = abstractC17179u.m114777k();
        int iM114775i = abstractC17179u.m114775i();
        if (iM114775i == 0) {
            return strM114777k;
        }
        return Integer.toString(iM114775i) + '-' + strM114777k;
    }
}
