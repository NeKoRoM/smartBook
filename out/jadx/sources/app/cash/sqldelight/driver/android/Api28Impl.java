package app.cash.sqldelight.driver.android;

import android.database.AbstractWindowedCursor;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lapp/cash/sqldelight/driver/android/Api28Impl;", "", "<init>", "()V", "Landroid/database/AbstractWindowedCursor;", "", "windowSizeBytes", "", "a", "(Landroid/database/AbstractWindowedCursor;J)V", "sqldelight-android-driver_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class Api28Impl {

    /* JADX INFO: renamed from: a */
    public static final Api28Impl f49625a = new Api28Impl();

    private Api28Impl() {
    }

    @JvmStatic
    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static final void m42677a(@NotNull AbstractWindowedCursor abstractWindowedCursor, long j3) {
        Intrinsics.m151744j(abstractWindowedCursor, "<this>");
        abstractWindowedCursor.setWindow(AbstractC3725a.m42678a(null, j3));
    }
}
