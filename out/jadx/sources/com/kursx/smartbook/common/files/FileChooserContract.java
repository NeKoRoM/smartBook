package com.kursx.smartbook.common.files;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.view.result.contract.ActivityResultContract;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/common/files/FileChooserContract;", "Landroidx/activity/result/contract/ActivityResultContract;", "", "Landroid/net/Uri;", "", "type", "<init>", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lkotlin/Unit;)Landroid/content/Intent;", "", "resultCode", "intent", "e", "(ILandroid/content/Intent;)Landroid/net/Uri;", "a", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FileChooserContract extends ActivityResultContract<Unit, Uri> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String type;

    public FileChooserContract(String type) {
        Intrinsics.m151744j(type, "type");
        this.type = type;
    }

    public /* synthetic */ FileChooserContract(String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "*/*" : str);
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo417a(Context context, Unit input) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(input, "input");
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType(this.type);
        intent.addCategory("android.intent.category.OPENABLE");
        return intent;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Uri mo418c(int resultCode, Intent intent) {
        Uri data;
        if (resultCode != -1 || intent == null || (data = intent.getData()) == null) {
            return null;
        }
        return data;
    }
}
