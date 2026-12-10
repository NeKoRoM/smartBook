package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import java.io.File;
import kotlin.p400io.FilesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y9 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23918Y9 implements InterfaceC24586xn {

    /* JADX INFO: renamed from: a */
    public final Context f164199a;

    /* JADX INFO: renamed from: b */
    public final String f164200b;

    public C23918Y9(@NotNull Context context, @NotNull String str) {
        this.f164199a = context;
        this.f164200b = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24586xn
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo144782a() {
        try {
            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.f164199a, this.f164200b);
            if (fileFromSdkStorage == null) {
                return null;
            }
            fileFromSdkStorage.exists();
            File fileFromAppStorage = FileUtils.getFileFromAppStorage(this.f164199a, this.f164200b);
            if (fileFromAppStorage != null) {
                FileUtils.copyToNullable(fileFromAppStorage, fileFromSdkStorage);
            }
            return FilesKt.m151503i(fileFromSdkStorage, null, 1, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24586xn
    /* JADX INFO: renamed from: a */
    public final void mo144783a(@NotNull String str) {
        try {
            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.f164199a, this.f164200b);
            if (fileFromSdkStorage != null) {
                FilesKt.m151506l(fileFromSdkStorage, str, null, 2, null);
            }
        } catch (Throwable unused) {
        }
    }
}
