package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.FilesKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class zg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f161911a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wg0 f161912b;

    public zg0(@NotNull Context context, @NotNull wg0 fileProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(fileProvider, "fileProvider");
        this.f161911a = context;
        this.f161912b = fileProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final yg0 m143557a(@NotNull String reportText) {
        Intrinsics.m151744j(reportText, "reportText");
        try {
            File fileM142431a = this.f161912b.m142431a();
            File parentFile = fileM142431a.getParentFile();
            long freeSpace = parentFile != null ? parentFile.getFreeSpace() : 0L;
            byte[] bytes = reportText.getBytes(Charsets.UTF_8);
            Intrinsics.m151743i(bytes, "getBytes(...)");
            if (bytes.length >= freeSpace) {
                return new yg0.C22836a("Not enough space error");
            }
            FilesKt.m151504j(fileM142431a, bytes);
            Uri uriForFile = FileProvider.getUriForFile(this.f161911a, this.f161911a.getPackageName() + ".monetization.ads.inspector.fileprovider", fileM142431a);
            Intrinsics.m151741g(uriForFile);
            return new yg0.C22838c(uriForFile);
        } catch (Exception unused) {
            dl0.m135498c(new Object[0]);
            return new yg0.C22836a("Failed to save report");
        }
    }
}
