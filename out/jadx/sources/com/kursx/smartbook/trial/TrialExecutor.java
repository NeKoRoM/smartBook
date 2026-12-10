package com.kursx.smartbook.trial;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.entities.ActivateTrialUseCase;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001B/\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialExecutor;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutor;", "Lcom/kursx/smartbook/trial/TrialStore$Intent;", "", "Lcom/kursx/smartbook/trial/TrialStore$State;", "Lcom/kursx/smartbook/trial/TrialStore$Message;", "Lcom/kursx/smartbook/trial/TrialStore$Effect;", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "Lcom/kursx/smartbook/entities/ActivateTrialUseCase;", "activateTrialUseCase", "Lcom/kursx/smartbook/common/Analytics;", "analytics", "<init>", "(Lcom/kursx/smartbook/common/RemoteConfig;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/CommonRouter;Lcom/kursx/smartbook/entities/ActivateTrialUseCase;Lcom/kursx/smartbook/common/Analytics;)V", "Lkotlinx/coroutines/Job;", CampaignEx.JSON_KEY_AD_K, "()Lkotlinx/coroutines/Job;", "action", "l", "(Lkotlin/Unit;)V", "intent", "m", "(Lcom/kursx/smartbook/trial/TrialStore$Intent;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/common/RemoteConfig;", "f", "Lcom/kursx/smartbook/prefs/Preferences;", "g", "Lcom/kursx/smartbook/common/CommonRouter;", "h", "Lcom/kursx/smartbook/entities/ActivateTrialUseCase;", "i", "Lcom/kursx/smartbook/common/Analytics;", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TrialExecutor extends CoroutineExecutor<TrialStore.Intent, Unit, TrialStore.State, TrialStore.Message, TrialStore.Effect> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final CommonRouter commonRouter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ActivateTrialUseCase activateTrialUseCase;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Analytics analytics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrialExecutor(RemoteConfig remoteConfig, Preferences preferences, CommonRouter commonRouter, ActivateTrialUseCase activateTrialUseCase, Analytics analytics) {
        super(Dispatchers.m158455c());
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(commonRouter, "commonRouter");
        Intrinsics.m151744j(activateTrialUseCase, "activateTrialUseCase");
        Intrinsics.m151744j(analytics, "analytics");
        this.remoteConfig = remoteConfig;
        this.preferences = preferences;
        this.commonRouter = commonRouter;
        this.activateTrialUseCase = activateTrialUseCase;
        this.analytics = analytics;
    }

    /* JADX INFO: renamed from: k */
    private final Job m110912k() {
        return BuildersKt__Builders_commonKt.m158294d(getScope(), null, null, new TrialExecutor$activate$1(this, null), 3, null);
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo55239b(Unit action) {
        Intrinsics.m151744j(action, "action");
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo55240c(TrialStore.Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        if (intent instanceof TrialStore.Intent.Activate) {
            m110912k();
        } else if (intent instanceof TrialStore.Intent.Close) {
            m55285f(TrialStore.Effect.Close.f121114a);
        } else {
            if (!(intent instanceof TrialStore.Intent.ShowStore)) {
                throw new NoWhenBranchMatchedException();
            }
            m55285f(TrialStore.Effect.ShowStore.f121116a);
        }
    }
}
