package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.L0 */
/* JADX INFO: loaded from: classes7.dex */
public class C20119L0 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public File m130674a(@NonNull Context context) {
        File parentFile;
        if (C20345U2.m131417a(24)) {
            parentFile = context.getDataDir();
        } else {
            File filesDir = context.getFilesDir();
            parentFile = filesDir == null ? null : filesDir.getParentFile();
        }
        if (parentFile == null) {
            return null;
        }
        File file = new File(parentFile, "lib");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public File m130675a(@NonNull Context context, @NonNull String str) {
        File noBackupFilesDir = C20345U2.m131417a(21) ? context.getNoBackupFilesDir() : context.getFilesDir();
        if (noBackupFilesDir == null) {
            return null;
        }
        return new File(noBackupFilesDir, str);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public File m130676a(@Nullable File file, @NonNull String str) {
        if (file == null) {
            return null;
        }
        return m130678b(file.getAbsoluteFile(), str);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public File m130677b(@NonNull Context context) {
        return m130675a(context, "YandexMetricaNativeCrashes");
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public File m130678b(@Nullable File file, @NonNull String str) {
        if (file == null) {
            return null;
        }
        return new File(file, str);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public String m130679b(@NonNull Context context, @NonNull String str) {
        File noBackupFilesDir = C20345U2.m131417a(21) ? context.getNoBackupFilesDir() : context.getFilesDir();
        if (noBackupFilesDir == null) {
            return null;
        }
        return noBackupFilesDir.getAbsolutePath() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str;
    }
}
