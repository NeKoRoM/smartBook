package com.kursx.smartbook.common.files;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Ljava/io/File;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "a", "(Ljava/io/File;Landroid/content/Context;)Landroid/net/Uri;", "common_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FileExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final Uri m101104a(File file, Context context) {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(context, "context");
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", file);
        Intrinsics.m151743i(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }
}
