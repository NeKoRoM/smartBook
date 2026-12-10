package com.json;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3239c0;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3241d0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.g1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u001a\u0010\n\u001a\u00020\u00068GX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0005\u0010\u0007¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/g1;", "", "Landroid/content/Context;", "context", "Landroid/adservices/measurement/MeasurementManager;", "a", "", "()I", "getSdkExtensionLevel$annotations", "()V", "sdkExtensionLevel", "<init>", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13500g1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13500g1 f100278a = new C13500g1();

    private C13500g1() {
    }

    @SuppressLint({"WrongConstant", "NewApi"})
    /* JADX INFO: renamed from: a */
    public static final int m94767a() {
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        try {
            return SdkExtensions.getExtensionVersion(1000000);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return 0;
        }
    }

    @JvmStatic
    @SuppressLint({"NewApi"})
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final MeasurementManager m94768a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        if (Build.VERSION.SDK_INT < 30 || m94767a() < 4) {
            return null;
        }
        try {
            return AbstractC3241d0.m39372a(context.getSystemService(AbstractC3239c0.m39370a()));
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m94769b() {
    }
}
