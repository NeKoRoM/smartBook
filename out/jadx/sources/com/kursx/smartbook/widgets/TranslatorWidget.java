package com.kursx.smartbook.widgets;

import android.content.Context;
import android.content.Intent;
import com.kursx.smartbook.translation.translator.ExternalTranslatorActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/widgets/TranslatorWidget;", "Lcom/kursx/smartbook/widgets/LauncherWidget;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Landroid/content/Intent;", "", "c", "()I", "a", "widgets_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslatorWidget extends LauncherWidget {
    @Override // com.kursx.smartbook.widgets.LauncherWidget
    /* JADX INFO: renamed from: a */
    public int mo111191a() {
        return com.kursx.smartbook.res.R.drawable.f114259s;
    }

    @Override // com.kursx.smartbook.widgets.LauncherWidget
    /* JADX INFO: renamed from: b */
    public Intent mo111192b(Context context) {
        Intrinsics.m151744j(context, "context");
        return new Intent(context, (Class<?>) ExternalTranslatorActivity.class);
    }

    @Override // com.kursx.smartbook.widgets.LauncherWidget
    /* JADX INFO: renamed from: c */
    public int mo111193c() {
        return com.kursx.smartbook.shared.R.string.f117476B7;
    }
}
