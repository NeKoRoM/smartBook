package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.feed.FeedAdAppearance;
import com.yandex.mobile.ads.feed.FeedAdRequestConfiguration;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i50 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final c50 f153469a;

    public /* synthetic */ i50() {
        this(new c50());
    }

    public i50(@NotNull c50 appearanceParametersProvider) {
        Intrinsics.m151744j(appearanceParametersProvider, "appearanceParametersProvider");
        this.f153469a = appearanceParametersProvider;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22422s6 m137230a(@Nullable FeedAdRequestConfiguration feedAdRequestConfiguration, @Nullable FeedAdAppearance appearance) {
        Map mapK;
        if (appearance != null) {
            this.f153469a.getClass();
            Intrinsics.m151744j(appearance, "appearance");
            Map mapD = MapsKt.m151193d();
            if (appearance.getCardCornerRadius() != null) {
                mapD.put("card_corner_radius", appearance.getCardCornerRadius().toString());
            }
            if (appearance.getCardWidth() != null) {
                mapD.put("card_width", appearance.getCardWidth().toString());
            }
            mapK = MapsKt.m151192c(mapD);
            if (mapK == null) {
                mapK = MapsKt.m151206k();
            }
        } else {
            mapK = MapsKt.m151206k();
        }
        Map mapD2 = MapsKt.m151193d();
        if ((feedAdRequestConfiguration != null ? feedAdRequestConfiguration.getParameters() : null) != null) {
            mapD2.putAll(feedAdRequestConfiguration.getParameters());
        }
        mapD2.putAll(mapK);
        Map<String, String> mapC = MapsKt.m151192c(mapD2);
        String adUnitId = feedAdRequestConfiguration != null ? feedAdRequestConfiguration.getAdUnitId() : null;
        if (adUnitId == null) {
            adUnitId = "";
        }
        return new C22422s6.a(adUnitId).m140637a(feedAdRequestConfiguration != null ? feedAdRequestConfiguration.getAge() : null).m140644c(feedAdRequestConfiguration != null ? feedAdRequestConfiguration.getGender() : null).m140643b(feedAdRequestConfiguration != null ? feedAdRequestConfiguration.getContextQuery() : null).m140638a(feedAdRequestConfiguration != null ? feedAdRequestConfiguration.getContextTags() : null).m140635a(feedAdRequestConfiguration != null ? feedAdRequestConfiguration.getLocation() : null).m140639a(mapC).m140641a();
    }
}
