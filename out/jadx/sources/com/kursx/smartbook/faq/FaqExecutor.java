package com.kursx.smartbook.faq;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001B'\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqExecutor;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutor;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "", "Lcom/kursx/smartbook/faq/FaqStore$State;", "Lcom/kursx/smartbook/faq/FaqStore$Message;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "Lcom/kursx/smartbook/common/Analytics;", "analytics", "<init>", "(Lcom/kursx/smartbook/common/RemoteConfig;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/CommonRouter;Lcom/kursx/smartbook/common/Analytics;)V", "action", "h", "(Lkotlin/Unit;)V", "intent", "i", "(Lcom/kursx/smartbook/faq/FaqStore$Intent;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/common/RemoteConfig;", "f", "Lcom/kursx/smartbook/prefs/Preferences;", "g", "Lcom/kursx/smartbook/common/CommonRouter;", "Lcom/kursx/smartbook/common/Analytics;", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FaqExecutor extends CoroutineExecutor<FaqStore.Intent, Unit, FaqStore.State, FaqStore.Message, FaqStore.Effect> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final CommonRouter commonRouter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Analytics analytics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaqExecutor(RemoteConfig remoteConfig, Preferences preferences, CommonRouter commonRouter, Analytics analytics) {
        super(Dispatchers.m158455c());
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(commonRouter, "commonRouter");
        Intrinsics.m151744j(analytics, "analytics");
        this.remoteConfig = remoteConfig;
        this.preferences = preferences;
        this.commonRouter = commonRouter;
        this.analytics = analytics;
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo55239b(Unit action) {
        Intrinsics.m151744j(action, "action");
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo55240c(FaqStore.Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        if (intent instanceof FaqStore.Intent.OpenUrl) {
            m55285f(new FaqStore.Effect.OpenUri(((FaqStore.Intent.OpenUrl) intent).getUrl()));
            return;
        }
        if (intent instanceof FaqStore.Intent.ShowAbout) {
            m55285f(FaqStore.Effect.ShowAbout.f109441a);
            return;
        }
        if (intent instanceof FaqStore.Intent.ShowSupport) {
            m55285f(FaqStore.Effect.ShowSupport.f109442a);
            return;
        }
        if (intent instanceof FaqStore.Intent.OpenMail) {
            m55285f(FaqStore.Effect.OpenMail.f109438a);
            return;
        }
        if (intent instanceof FaqStore.Intent.ShowPolicy) {
            m55285f(new FaqStore.Effect.OpenUri(this.remoteConfig.getUrl() + "/policy"));
            return;
        }
        if (intent instanceof FaqStore.Intent.OpenGooglePlay) {
            m55285f(new FaqStore.Effect.OpenUri(this.remoteConfig.mo101051a("play_store")));
            return;
        }
        if (intent instanceof FaqStore.Intent.ShowFeedback) {
            this.analytics.mo101014a("FEEDBACK", new Pair[0]);
            m55285f(new FaqStore.Effect.OpenUri(this.remoteConfig.mo101051a("feedback_site")));
            return;
        }
        if (intent instanceof FaqStore.Intent.OpenReddit) {
            this.analytics.mo101014a("REDDIT", new Pair[0]);
            m55285f(new FaqStore.Effect.OpenUri(this.remoteConfig.mo101051a("reddit_site")));
        } else if (intent instanceof FaqStore.Intent.OpenTelegram) {
            this.analytics.mo101014a("TELEGRAM", new Pair[0]);
            this.preferences.m104931C(SBKey.SOCIAL_NETWORK.f112722c, "tg");
            m55285f(FaqStore.Effect.OpenTelegram.f109439a);
        } else {
            if (!(intent instanceof FaqStore.Intent.OpenX)) {
                throw new NoWhenBranchMatchedException();
            }
            this.analytics.mo101014a("X", new Pair[0]);
            this.preferences.m104931C(SBKey.SOCIAL_NETWORK.f112722c, "x");
            m55285f(new FaqStore.Effect.OpenUri("https://twitter.com/_kursx_"));
        }
    }
}
