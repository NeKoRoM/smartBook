package com.kursx.smartbook.onboarding;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor;
import com.json.C13832nb;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.Constants;
import com.kursx.smartbook.entities.PagesMode;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/onboarding/OnboardingExecutor;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutor;", "Lcom/kursx/smartbook/onboarding/OnboardingStore$Intent;", "", "Lcom/kursx/smartbook/onboarding/OnboardingStore$State;", "Lcom/kursx/smartbook/onboarding/OnboardingStore$Message;", "Lcom/kursx/smartbook/onboarding/OnboardingStore$Effect;", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "", "isAnki", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/CommonRouter;Z)V", "o", "()V", "", "", C13832nb.f102296q, "()Ljava/util/List;", "action", "l", "(Lkotlin/Unit;)V", "intent", "m", "(Lcom/kursx/smartbook/onboarding/OnboardingStore$Intent;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/prefs/Preferences;", "f", "Lcom/kursx/smartbook/common/CommonRouter;", "g", "Z", "onboarding_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OnboardingExecutor extends CoroutineExecutor<OnboardingStore.Intent, Unit, OnboardingStore.State, OnboardingStore.Message, OnboardingStore.Effect> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CommonRouter commonRouter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean isAnki;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingExecutor(Preferences preferences, CommonRouter commonRouter, boolean z2) {
        super(Dispatchers.m158455c());
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(commonRouter, "commonRouter");
        this.preferences = preferences;
        this.commonRouter = commonRouter;
        this.isAnki = z2;
    }

    /* JADX INFO: renamed from: n */
    private final List m104518n() {
        List listO0 = StringsKt.m157995O0(this.preferences.m104947h(SBKey.LANGUAGE_SELECTION_HISTORY.f112607c, CollectionsKt.m151091E0(CollectionsKt.m151109W0(Constants.f107059a.m101028a()), StringUtils.COMMA, null, null, 0, null, null, 62, null)), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m151121g1(arrayList, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m104519o() {
        if (!this.isAnki) {
            m55283d(OnboardingStore.Message.OpenThirdPage.f112058a);
        } else {
            this.preferences.m104931C(SBKey.SETTINGS_PAGER.f112691c, PagesMode.Bottom.getValue());
            m55285f(OnboardingStore.Effect.CloseScreen.f112039a);
        }
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo55239b(Unit action) {
        Intrinsics.m151744j(action, "action");
    }

    @Override // com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor, com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo55240c(OnboardingStore.Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        if (intent instanceof OnboardingStore.Intent.Next) {
            OnboardingStore.State state = (OnboardingStore.State) m55286g();
            if (state instanceof OnboardingStore.State.FirstPage) {
                m55283d(OnboardingStore.Message.OpenSecondPage.f112057a);
                return;
            } else if (state instanceof OnboardingStore.State.SecondPage) {
                BuildersKt__Builders_commonKt.m158294d(getScope(), null, null, new OnboardingExecutor$executeIntent$1(this, state, null), 3, null);
                return;
            } else {
                if (!(state instanceof OnboardingStore.State.ThirdPage)) {
                    throw new NoWhenBranchMatchedException();
                }
                m55285f(OnboardingStore.Effect.CloseScreen.f112039a);
                return;
            }
        }
        if (intent instanceof OnboardingStore.Intent.Previous) {
            OnboardingStore.State state2 = (OnboardingStore.State) m55286g();
            if (state2 instanceof OnboardingStore.State.FirstPage) {
                return;
            }
            if (state2 instanceof OnboardingStore.State.SecondPage) {
                m55283d(OnboardingStore.Message.OpenFirstPage.f112056a);
                return;
            } else {
                if (!(state2 instanceof OnboardingStore.State.ThirdPage)) {
                    throw new NoWhenBranchMatchedException();
                }
                m55283d(OnboardingStore.Message.OpenSecondPage.f112057a);
                return;
            }
        }
        if (intent instanceof OnboardingStore.Intent.ChangeTranslationLanguage) {
            this.preferences.m104931C(SBKey.TO_LANGUAGE_NAME.f112726c, ((OnboardingStore.Intent.ChangeTranslationLanguage) intent).getLanguage());
            m55283d(OnboardingStore.Message.OpenFirstPage.f112056a);
            return;
        }
        if (intent instanceof OnboardingStore.Intent.AddSourceLanguage) {
            m55283d(new OnboardingStore.Message.AddSourceLanguage(((OnboardingStore.Intent.AddSourceLanguage) intent).getLanguage()));
            return;
        }
        if (intent instanceof OnboardingStore.Intent.ChangePage) {
            int page = ((OnboardingStore.Intent.ChangePage) intent).getPage();
            if (page == 0) {
                m55283d(OnboardingStore.Message.OpenFirstPage.f112056a);
                return;
            } else if (page == 1) {
                m55283d(OnboardingStore.Message.OpenSecondPage.f112057a);
                return;
            } else {
                if (page != 2) {
                    return;
                }
                m55283d(OnboardingStore.Message.OpenThirdPage.f112058a);
                return;
            }
        }
        if (intent instanceof OnboardingStore.Intent.CheckChanged) {
            m55283d(new OnboardingStore.Message.CheckChanged(((OnboardingStore.Intent.CheckChanged) intent).getIndex()));
            return;
        }
        if (intent instanceof OnboardingStore.Intent.Skip) {
            BuildersKt__Builders_commonKt.m158294d(getScope(), null, null, new OnboardingExecutor$executeIntent$2(this, null), 3, null);
            return;
        }
        if (intent instanceof OnboardingStore.Intent.ChangePagesMode) {
            OnboardingStore.Intent.ChangePagesMode changePagesMode = (OnboardingStore.Intent.ChangePagesMode) intent;
            if (changePagesMode.getCom.ironsource.v8.a.s java.lang.String()) {
                this.preferences.m104931C(SBKey.SETTINGS_PAGER.f112691c, PagesMode.INSTANCE.m102615a().getValue());
            } else {
                this.preferences.m104937I(SBKey.SETTINGS_PAGER.f112691c);
            }
            m55283d(new OnboardingStore.Message.ChangePagesMode(changePagesMode.getCom.ironsource.v8.a.s java.lang.String()));
            return;
        }
        if (intent instanceof OnboardingStore.Intent.HideLanguagePicker) {
            m55283d(OnboardingStore.Message.HideLanguagePicker.f112055a);
            return;
        }
        if (intent instanceof OnboardingStore.Intent.ShowLanguagePicker) {
            m55283d(OnboardingStore.Message.ShowLanguagePicker.f112059a);
            return;
        }
        if (intent instanceof OnboardingStore.Intent.RemoveLanguageFromHistory) {
            this.preferences.m104931C(SBKey.LANGUAGE_SELECTION_HISTORY.f112607c, CollectionsKt.m151091E0(CollectionsKt.m151103Q0(m104518n(), ((OnboardingStore.Intent.RemoveLanguageFromHistory) intent).getLanguage()), StringUtils.COMMA, null, null, 0, null, null, 62, null));
            m55283d(OnboardingStore.Message.ShowLanguagePicker.f112059a);
        } else {
            if (!(intent instanceof OnboardingStore.Intent.AddLanguageToHistory)) {
                throw new NoWhenBranchMatchedException();
            }
            Preferences preferences = this.preferences;
            SBKey.LANGUAGE_SELECTION_HISTORY language_selection_history = SBKey.LANGUAGE_SELECTION_HISTORY.f112607c;
            List listR1 = CollectionsKt.m151143r1(m104518n());
            listR1.add(0, ((OnboardingStore.Intent.AddLanguageToHistory) intent).getLanguage());
            Unit unit = Unit.f175455a;
            preferences.m104931C(language_selection_history, CollectionsKt.m151091E0(CollectionsKt.m151147t1(CollectionsKt.m151121g1(listR1, 5)), StringUtils.COMMA, null, null, 0, null, null, 62, null));
        }
    }
}
