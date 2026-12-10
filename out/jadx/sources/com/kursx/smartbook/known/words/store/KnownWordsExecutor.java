package com.kursx.smartbook.known.words.store;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor;
import com.json.C13832nb;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Language;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsExecutor;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutor;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;", "", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$State;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "repository", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "<init>", "(Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/prefs/Preferences;)V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "Lkotlinx/coroutines/Job;", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/entities/Direction;)Lkotlinx/coroutines/Job;", "", "setting", CampaignEx.JSON_KEY_AD_K, "(Z)V", "", "word", "o", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;)Lkotlinx/coroutines/Job;", C13832nb.f102296q, CampaignEx.JSON_KEY_AD_Q, "action", "l", "(Lkotlin/Unit;)V", "intent", "m", "(Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Intent;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "f", "Lcom/kursx/smartbook/prefs/Preferences;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KnownWordsExecutor extends CoroutineExecutor {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final KnownWordsRepository repository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KnownWordsExecutor(KnownWordsRepository repository, Preferences preferences) {
        super(Dispatchers.m158455c());
        Intrinsics.m151744j(repository, "repository");
        Intrinsics.m151744j(preferences, "preferences");
        this.repository = repository;
        this.preferences = preferences;
    }

    /* JADX INFO: renamed from: k */
    private final void m103821k(boolean setting) {
        this.preferences.m104932D(SBKey.SETTING_HIGHLIGHT_LEARNT.f112717c, setting);
        m55283d(new KnownWordsStore.Message.ChangeHighlightSetting(setting));
    }

    /* JADX INFO: renamed from: n */
    private final Job m103822n(Direction direction) {
        return BuildersKt__Builders_commonKt.m158294d(getScope(), null, null, new KnownWordsExecutor$initData$1(this, direction, null), 3, null);
    }

    /* JADX INFO: renamed from: o */
    private final Job m103823o(String word, Direction direction) {
        return BuildersKt__Builders_commonKt.m158294d(getScope(), null, null, new KnownWordsExecutor$remove$1(this, word, direction, null), 3, null);
    }

    /* JADX INFO: renamed from: p */
    private final Job m103824p(Direction direction) {
        return BuildersKt__Builders_commonKt.m158294d(getScope(), null, null, new KnownWordsExecutor$removeAll$1(this, direction, null), 3, null);
    }

    /* JADX INFO: renamed from: q */
    private final Job m103825q(Direction direction) {
        return BuildersKt__Builders_commonKt.m158294d(getScope(), null, null, new KnownWordsExecutor$showWords$1(this, direction, null), 3, null);
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo55239b(Unit action) {
        Intrinsics.m151744j(action, "action");
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo55240c(KnownWordsStore.Intent intent) {
        String id;
        Intrinsics.m151744j(intent, "intent");
        if (intent instanceof KnownWordsStore.Intent.InitData) {
            Language language = ((KnownWordsStore.Intent.InitData) intent).getLanguage();
            m103822n((language == null || (id = language.getId()) == null) ? null : new Direction(id, this.preferences.m104959v()));
            return;
        }
        if (intent instanceof KnownWordsStore.Intent.ShowWords) {
            m103825q(new Direction(((KnownWordsStore.Intent.ShowWords) intent).getLanguage(), this.preferences.m104959v()));
            return;
        }
        if (intent instanceof KnownWordsStore.Intent.ChangeHighlightSetting) {
            m103821k(((KnownWordsStore.Intent.ChangeHighlightSetting) intent).getSetting());
            Unit unit = Unit.f175455a;
            return;
        }
        if (intent instanceof KnownWordsStore.Intent.Loading) {
            m55283d(new KnownWordsStore.Message.Loading(((KnownWordsStore.Intent.Loading) intent).getCom.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil.STATES_LOADING java.lang.String()));
            Unit unit2 = Unit.f175455a;
        } else if (intent instanceof KnownWordsStore.Intent.Remove) {
            KnownWordsStore.Intent.Remove remove = (KnownWordsStore.Intent.Remove) intent;
            m103823o(remove.getWord(), new Direction(remove.getLanguage(), this.preferences.m104959v()));
        } else {
            if (!(intent instanceof KnownWordsStore.Intent.RemoveAll)) {
                throw new NoWhenBranchMatchedException();
            }
            m103824p(new Direction(((KnownWordsStore.Intent.RemoveAll) intent).getLanguage(), this.preferences.m104959v()));
        }
    }
}
