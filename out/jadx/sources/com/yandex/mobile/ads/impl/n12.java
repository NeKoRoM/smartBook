package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.drive.DriveFile;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class n12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final m12 f155776a;

    public n12() {
        this(new m12());
    }

    public n12(@NotNull m12 intentCreator) {
        Intrinsics.m151744j(intentCreator, "intentCreator");
        this.f155776a = intentCreator;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m139011a(@NotNull Context context, @NotNull String url) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        try {
            this.f155776a.getClass();
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(url, "url");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.putExtra("monetization_ads_activity_click", true);
            if (!(context instanceof Activity)) {
                intent.addFlags(DriveFile.MODE_READ_ONLY);
            }
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
