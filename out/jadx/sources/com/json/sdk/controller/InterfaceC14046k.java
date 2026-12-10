package com.json.sdk.controller;

import android.content.Context;
import android.content.Intent;
import com.json.InterfaceC13498g;
import com.json.InterfaceC13535h;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.k */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/sdk/controller/k;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC14046k {

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.k$a */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/sdk/controller/k$a;", "Lcom/ironsource/g;", "Landroid/content/Intent;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13498g {
        @Override // com.json.InterfaceC13498g
        @NotNull
        /* JADX INFO: renamed from: a */
        public Intent mo94761a() {
            return new Intent("android.intent.action.VIEW");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.k$b */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/sdk/controller/k$b;", "Lcom/ironsource/h;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13535h {
        @Override // com.json.InterfaceC13535h
        @NotNull
        /* JADX INFO: renamed from: a */
        public Intent mo94956a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            return new Intent(context, (Class<?>) OpenUrlActivity.class);
        }
    }
}
