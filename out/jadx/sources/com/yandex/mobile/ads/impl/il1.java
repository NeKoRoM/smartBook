package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.reward.ClientSideReward;
import com.monetization.ads.base.model.reward.RewardData;
import com.monetization.ads.base.model.reward.ServerSideReward;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class il1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22559uh f153837a;

    public /* synthetic */ il1() {
        this(new C22559uh());
    }

    @JvmOverloads
    public il1(@NotNull C22559uh base64Decoder) {
        Intrinsics.m151744j(base64Decoder, "base64Decoder");
        this.f153837a = base64Decoder;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final RewardData m137539a(@NotNull jk1 networkResponse) {
        Integer numValueOf;
        String strM141414a;
        Intrinsics.m151744j(networkResponse, "networkResponse");
        Map<String, String> responseHeaders = networkResponse.m137794b();
        rd0 httpHeader = rd0.f157639C;
        int i3 = kb0.f154571b;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader, "httpHeader");
        String strM138112a = kb0.m138112a(responseHeaders, httpHeader);
        int i4 = C21850j9.f154107b;
        ServerSideReward serverSideReward = null;
        if (strM138112a != null) {
            try {
                numValueOf = Integer.valueOf(strM138112a);
            } catch (NumberFormatException unused) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        String strM138112a2 = kb0.m138112a(responseHeaders, rd0.f157641E);
        if (strM138112a2 != null) {
            this.f153837a.getClass();
            strM141414a = C22559uh.m141414a(strM138112a2);
        } else {
            strM141414a = null;
        }
        ClientSideReward clientSideReward = (numValueOf == null || strM141414a == null || strM141414a.length() <= 0) ? null : new ClientSideReward(numValueOf.intValue(), strM141414a);
        rd0 header = rd0.f157642F;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(header, "header");
        String str = (String) CollectionsKt.m151152w0(kb0.m138116c(responseHeaders, header));
        if (str != null && str.length() > 0) {
            serverSideReward = new ServerSideReward(str);
        }
        rd0 httpHeader2 = rd0.f157647K;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader2, "httpHeader");
        String strM138112a3 = kb0.m138112a(responseHeaders, httpHeader2);
        return new RewardData.C17556a().m116073a(clientSideReward).m116074a(serverSideReward).m116075a(strM138112a3 == null ? false : Boolean.parseBoolean(strM138112a3)).m116076a();
    }
}
