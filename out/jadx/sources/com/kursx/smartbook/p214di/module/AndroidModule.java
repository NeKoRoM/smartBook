package com.kursx.smartbook.p214di.module;

import android.content.ContentResolver;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import dagger.Module;
import dagger.hilt.InstallIn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/di/module/AndroidModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/ContentResolver;", "a", "(Landroid/content/Context;)Landroid/content/ContentResolver;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class AndroidModule {

    /* JADX INFO: renamed from: a */
    public static final AndroidModule f108370a = new AndroidModule();

    private AndroidModule() {
    }

    /* JADX INFO: renamed from: a */
    public final ContentResolver m101868a(Context context) {
        Intrinsics.m151744j(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.m151743i(contentResolver, "getContentResolver(...)");
        return contentResolver;
    }
}
