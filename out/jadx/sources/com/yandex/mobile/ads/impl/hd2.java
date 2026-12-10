package com.yandex.mobile.ads.impl;

import android.location.Location;
import com.yandex.mobile.ads.common.AdRequestConfiguration;
import com.yandex.mobile.ads.common.AdTheme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class hd2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ck1 f153171a;

    public /* synthetic */ hd2() {
        this(new ck1());
    }

    @JvmOverloads
    public hd2(@NotNull ck1 requestedAdThemeFactory) {
        Intrinsics.m151744j(requestedAdThemeFactory, "requestedAdThemeFactory");
        this.f153171a = requestedAdThemeFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22422s6 m136969a(@NotNull AdRequestConfiguration adRequestConfiguration) {
        Intrinsics.m151744j(adRequestConfiguration, "adRequestConfiguration");
        String age = adRequestConfiguration.getAge();
        String gender = adRequestConfiguration.getGender();
        String contextQuery = adRequestConfiguration.getContextQuery();
        List<String> contextTags = adRequestConfiguration.getContextTags();
        Location location = adRequestConfiguration.getLocation();
        Map<String, String> parameters = adRequestConfiguration.getParameters();
        String biddingData = adRequestConfiguration.getBiddingData();
        AdTheme preferredTheme = adRequestConfiguration.getPreferredTheme();
        C22422s6.a aVar = new C22422s6.a(adRequestConfiguration.getAdUnitId());
        if (age != null) {
            if (StringsKt.m158041n0(age)) {
                age = null;
            }
            if (age != null) {
                aVar.m140637a(age);
            }
        }
        if (gender != null) {
            if (StringsKt.m158041n0(gender)) {
                gender = null;
            }
            if (gender != null) {
                aVar.m140644c(gender);
            }
        }
        if (contextQuery != null) {
            aVar = aVar.m140643b(contextQuery);
        }
        if (contextTags != null) {
            aVar = aVar.m140638a(contextTags);
        }
        if (location != null) {
            aVar = aVar.m140635a(location);
        }
        if (parameters != null) {
            aVar = aVar.m140639a(parameters);
        }
        if (biddingData != null) {
            aVar = aVar.m140645d(biddingData);
        }
        if (preferredTheme != null) {
            this.f153171a.getClass();
            aVar = aVar.m140636a(ck1.m134961a(preferredTheme));
        }
        return aVar.m140641a();
    }
}
