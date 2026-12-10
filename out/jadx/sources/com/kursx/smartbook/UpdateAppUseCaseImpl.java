package com.kursx.smartbook;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.news.UpdateAppUseCase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096B¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/UpdateAppUseCaseImpl;", "Lcom/kursx/smartbook/news/UpdateAppUseCase;", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "<init>", "(Lcom/kursx/smartbook/common/RemoteConfig;)V", "Landroid/app/Activity;", "activity", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/common/RemoteConfig;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UpdateAppUseCaseImpl implements UpdateAppUseCase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RemoteConfig remoteConfig;

    public UpdateAppUseCaseImpl(RemoteConfig remoteConfig) {
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        this.remoteConfig = remoteConfig;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(Activity activity, Continuation continuation) {
        activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.remoteConfig.mo101051a("play_store"))));
        return Unit.f175455a;
    }
}
