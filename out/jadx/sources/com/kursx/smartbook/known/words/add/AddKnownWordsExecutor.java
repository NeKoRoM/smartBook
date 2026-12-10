package com.kursx.smartbook.known.words.add;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor;
import com.json.C13832nb;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsExecutor;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutor;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;", "", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$State;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Message;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Label;", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "repository", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "<init>", "(Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "language", "text", C13832nb.f102296q, "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "m", "(Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;)V", "action", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/Unit;)V", "intent", "l", "(Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "f", "Lcom/kursx/smartbook/prefs/Preferences;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AddKnownWordsExecutor extends CoroutineExecutor<AddKnownWordsStore.Intent, Unit, AddKnownWordsStore.State, AddKnownWordsStore.Message, AddKnownWordsStore.Label> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final KnownWordsRepository repository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddKnownWordsExecutor(KnownWordsRepository repository, Preferences preferences) {
        super(Dispatchers.m158455c());
        Intrinsics.m151744j(repository, "repository");
        Intrinsics.m151744j(preferences, "preferences");
        this.repository = repository;
        this.preferences = preferences;
    }

    /* JADX INFO: renamed from: m */
    private final void m103733m(Direction direction, String text) {
        m55283d(new AddKnownWordsStore.Message.Loading(true));
        BuildersKt__Builders_commonKt.m158294d(getScope(), Dispatchers.m158456d(), null, new AddKnownWordsExecutor$importWords$1(direction, text, this, null), 2, null);
    }

    /* JADX INFO: renamed from: n */
    private final void m103734n(String language, String text) {
        BuildersKt__Builders_commonKt.m158294d(getScope(), Dispatchers.m158456d(), null, new AddKnownWordsExecutor$parseBigText$1(language, text, this, null), 2, null);
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo55239b(Unit action) {
        Intrinsics.m151744j(action, "action");
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo55240c(AddKnownWordsStore.Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        if (intent instanceof AddKnownWordsStore.Intent.SaveWords) {
            AddKnownWordsStore.Intent.SaveWords saveWords = (AddKnownWordsStore.Intent.SaveWords) intent;
            m103733m(new Direction(saveWords.getLanguage(), this.preferences.m104959v()), saveWords.getText());
        } else {
            if (intent instanceof AddKnownWordsStore.Intent.Import) {
                m55283d(new AddKnownWordsStore.Message.ShowText(((AddKnownWordsStore.Intent.Import) intent).getText()));
                return;
            }
            if (intent instanceof AddKnownWordsStore.Intent.Loading) {
                m55283d(new AddKnownWordsStore.Message.Loading(((AddKnownWordsStore.Intent.Loading) intent).getCom.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil.STATES_LOADING java.lang.String()));
            } else {
                if (!(intent instanceof AddKnownWordsStore.Intent.ParseBigText)) {
                    throw new NoWhenBranchMatchedException();
                }
                AddKnownWordsStore.Intent.ParseBigText parseBigText = (AddKnownWordsStore.Intent.ParseBigText) intent;
                m103734n(parseBigText.getLanguage(), parseBigText.getText());
            }
        }
    }
}
