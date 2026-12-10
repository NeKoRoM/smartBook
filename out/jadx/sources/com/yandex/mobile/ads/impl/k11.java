package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.C22918c;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface k11 {
    @Nullable
    /* JADX INFO: renamed from: a */
    s11 mo135210a();

    /* JADX INFO: renamed from: a */
    void mo135211a(@Nullable InterfaceC21624fr interfaceC21624fr);

    /* JADX INFO: renamed from: a */
    void mo135212a(@NotNull InterfaceC21748hr interfaceC21748hr);

    /* JADX INFO: renamed from: a */
    void mo135213a(@Nullable C22918c c22918c);

    @NotNull
    /* JADX INFO: renamed from: b */
    c41 mo135214b();

    /* JADX INFO: renamed from: b */
    void mo135215b(@NotNull e21 e21Var) throws y01;

    /* JADX INFO: renamed from: b */
    void mo135216b(@NotNull e21 e21Var, @NotNull C22077mm c22077mm) throws y01;

    /* JADX INFO: renamed from: b */
    void mo135217b(@NotNull InterfaceC21748hr interfaceC21748hr);

    @Nullable
    /* JADX INFO: renamed from: c */
    List<d00> mo135218c();

    void destroy();

    @NotNull
    C21563er getAdAssets();

    @NotNull
    tk1 getAdType();

    @Nullable
    String getInfo();

    @Nullable
    C22018lr getNativeAdVideoController();

    void loadImages();
}
