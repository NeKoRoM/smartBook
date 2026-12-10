package com.json;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.kh */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/kh;", "", "Lcom/ironsource/lh;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/zh;", "interstitialAdProperties", "Lcom/ironsource/jh;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13663kh {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C13626jh m95709a(@NotNull InterfaceC13700lh listener, @NotNull C13647k1 adTools, @NotNull C14327zh interstitialAdProperties) {
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(interstitialAdProperties, "interstitialAdProperties");
        return new C13626jh(listener, adTools, interstitialAdProperties, null, null, 24, null);
    }
}
