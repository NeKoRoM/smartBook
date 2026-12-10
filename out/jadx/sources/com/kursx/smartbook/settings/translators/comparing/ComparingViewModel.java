package com.kursx.smartbook.settings.translators.comparing;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelKt;
import com.google.gson.Gson;
import com.json.C13832nb;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.ServerImplKt;
import com.kursx.smartbook.server.api.TranslationApi;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.server.usecase.GetTranslationsUseCase;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.Splitter;
import com.kursx.smartbook.shared.StringResource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ResponseBody;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001eBY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010(\u001a\u00020\u00172\u0006\u0010$\u001a\u00020!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020;0\u001d8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010 R\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020;0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010P\u001a\u00020K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR2\u0010U\u001a\u001e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020!0Qj\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020!`R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001a0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010GR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001a0X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R(\u0010b\u001a\b\u0012\u0004\u0012\u00020;0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010B\u001a\u0004\b_\u0010 \"\u0004\b`\u0010aR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020&0\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010 ¨\u0006f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/shared/StringResource;", "strings", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translatorApiProvider", "Lcom/kursx/smartbook/common/PreferredLanguage;", "preferredLanguage", "stringResource", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/server/usecase/GetTranslationsUseCase;", "getTranslationsUseCase", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encryptedPreferences", "<init>", "(Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/server/api/TranslatorApiProvider;Lcom/kursx/smartbook/common/PreferredLanguage;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/server/usecase/GetTranslationsUseCase;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "", "D", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingState;", "F", "()Lcom/kursx/smartbook/settings/translators/comparing/ComparingState;", "", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingState$Result;", "u", "()Ljava/util/List;", "", "E", "()I", "step", "", "Lcom/kursx/smartbook/entities/Translator;", "translators", "C", "(ILjava/util/Collection;)V", "Lkotlinx/coroutines/Job;", "A", "()Lkotlinx/coroutines/Job;", "c", "Lcom/kursx/smartbook/shared/StringResource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/NetworkManager;", "f", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "g", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/server/usecase/GetTranslationsUseCase;", "i", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "j", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/String;", "testingFinished", "l", "pleaseWait", "m", "Ljava/util/List;", "y", "languages", "Lkotlinx/coroutines/flow/MutableStateFlow;", C13832nb.f102296q, "Lkotlinx/coroutines/flow/MutableStateFlow;", "x", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "language", "Lcom/kursx/smartbook/server/api/TranslationApi;", "o", "Lcom/kursx/smartbook/server/api/TranslationApi;", "v", "()Lcom/kursx/smartbook/server/api/TranslationApi;", "api", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", TtmlNode.TAG_P, "Ljava/util/HashMap;", "answers", CampaignEx.JSON_KEY_AD_Q, "translations", "Lkotlinx/coroutines/flow/StateFlow;", "r", "Lkotlinx/coroutines/flow/StateFlow;", "B", "()Lkotlinx/coroutines/flow/StateFlow;", "translationsFlow", "s", "z", "setSource", "(Ljava/util/List;)V", "source", "w", "disabledTranslators", "Factory", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComparingViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final GetTranslationsUseCase getTranslationsUseCase;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final EncrDataImpl encryptedPreferences;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final String testingFinished;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final String pleaseWait;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final List languages;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableStateFlow language;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final TranslationApi api;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private HashMap answers;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final MutableStateFlow translations;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final StateFlow translationsFlow;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private List source;

    /* JADX INFO: loaded from: classes14.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel$Factory;", "", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel;", "a", "()Lcom/kursx/smartbook/settings/translators/comparing/ComparingViewModel;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        ComparingViewModel mo99715a();
    }

    public ComparingViewModel(StringResource strings, TranslatorApiProvider translatorApiProvider, PreferredLanguage preferredLanguage, StringResource stringResource, NetworkManager networkManager, FirebaseRemoteConfig remoteConfig, Preferences prefs, GetTranslationsUseCase getTranslationsUseCase, AnalyticsImpl analytics, EncrDataImpl encryptedPreferences) {
        Intrinsics.m151744j(strings, "strings");
        Intrinsics.m151744j(translatorApiProvider, "translatorApiProvider");
        Intrinsics.m151744j(preferredLanguage, "preferredLanguage");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(getTranslationsUseCase, "getTranslationsUseCase");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(encryptedPreferences, "encryptedPreferences");
        this.stringResource = stringResource;
        this.networkManager = networkManager;
        this.remoteConfig = remoteConfig;
        this.prefs = prefs;
        this.getTranslationsUseCase = getTranslationsUseCase;
        this.analytics = analytics;
        this.encryptedPreferences = encryptedPreferences;
        this.testingFinished = strings.invoke(R.string.f117752g0, new Object[0]);
        this.pleaseWait = strings.invoke(R.string.f117847q5, new Object[0]);
        List listM108299i = remoteConfig.m108299i("comparing");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM108299i) {
            if (!Intrinsics.m151739e((String) obj, this.prefs.m104959v())) {
                arrayList.add(obj);
            }
        }
        this.languages = arrayList;
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(arrayList.contains(preferredLanguage.invoke()) ? (String) preferredLanguage.invoke() : (String) CollectionsKt.m151148u0(arrayList));
        this.language = mutableStateFlowM159308a;
        this.api = translatorApiProvider.m106256i(this.remoteConfig.getUrl());
        this.answers = new HashMap();
        MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(m107840F());
        this.translations = mutableStateFlowM159308a2;
        this.translationsFlow = mutableStateFlowM159308a2;
        this.source = CollectionsKt.m151042n();
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), EmptyCoroutineContext.f175698b, null, new ComparingViewModel$special$$inlined$launchAndCollect$default$1(mutableStateFlowM159308a, null, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00d8, please report this as an issue */
    /* JADX INFO: renamed from: D */
    public final Object m107838D(Continuation continuation) {
        ComparingViewModel$start$1 comparingViewModel$start$1;
        HttpException httpException;
        ComparingViewModel comparingViewModel;
        ComparingViewModel comparingViewModel2;
        HttpException httpException2;
        EncrDataImpl encrDataImpl;
        ComparingViewModel comparingViewModel3;
        String message;
        if (continuation instanceof ComparingViewModel$start$1) {
            comparingViewModel$start$1 = (ComparingViewModel$start$1) continuation;
            int i3 = comparingViewModel$start$1.f116759p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                comparingViewModel$start$1.f116759p = i3 - Integer.MIN_VALUE;
            } else {
                comparingViewModel$start$1 = new ComparingViewModel$start$1(this, continuation);
            }
        } else {
            comparingViewModel$start$1 = new ComparingViewModel$start$1(this, continuation);
        }
        ComparingViewModel$start$1 comparingViewModel$start$2 = comparingViewModel$start$1;
        Object objM106240t = comparingViewModel$start$2.f116757n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = comparingViewModel$start$2.f116759p;
        if (i4 == 0) {
            ResultKt.m150695b(objM106240t);
            try {
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "translator/comparing/" + this.language.getValue()));
                TranslationApi translationApi = this.api;
                String str = (String) this.language.getValue();
                comparingViewModel$start$2.f116755l = this;
                comparingViewModel$start$2.f116759p = 1;
                objM106240t = translationApi.m106240t(str, comparingViewModel$start$2);
                if (objM106240t == objF) {
                    return objF;
                }
                comparingViewModel2 = this;
            } catch (IOException e3) {
                e = e3;
                comparingViewModel2 = this;
                e.printStackTrace();
                comparingViewModel2.translations.setValue(new ComparingState(0, IOExtensionsKt.m106298u(e, comparingViewModel2.stringResource, comparingViewModel2.networkManager, comparingViewModel2.remoteConfig), false, CollectionsKt.m151042n(), comparingViewModel2.m107854u()));
            } catch (HttpException e4) {
                httpException = e4;
                comparingViewModel = this;
                if (ServerImplKt.m106107d(httpException)) {
                    encrDataImpl = comparingViewModel.encryptedPreferences;
                    comparingViewModel$start$2.f116755l = comparingViewModel;
                    comparingViewModel$start$2.f116756m = httpException;
                    comparingViewModel$start$2.f116759p = 2;
                    if (ServerImplKt.m106106c(httpException, encrDataImpl, null, null, comparingViewModel$start$2, 4, null) == objF) {
                        return objF;
                    }
                    comparingViewModel3 = comparingViewModel;
                    httpException2 = httpException;
                    comparingViewModel2 = comparingViewModel3;
                } else {
                    LoggerKt.m108356c(new SmartBookHttpException(httpException, "ComparingViewModel " + comparingViewModel.language.getValue() + " " + comparingViewModel.m107839E()), null, 2, null);
                    Unit unit = Unit.f175455a;
                    HttpException httpException3 = httpException;
                    comparingViewModel2 = comparingViewModel;
                    httpException2 = httpException3;
                }
                MutableStateFlow mutableStateFlow = comparingViewModel2.translations;
                message = httpException2.getMessage();
                if (message == null) {
                    message = "Error";
                }
                mutableStateFlow.setValue(new ComparingState(0, message, false, CollectionsKt.m151042n(), comparingViewModel2.m107854u()));
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                httpException = (HttpException) comparingViewModel$start$2.f116756m;
                comparingViewModel3 = (ComparingViewModel) comparingViewModel$start$2.f116755l;
                ResultKt.m150695b(objM106240t);
                httpException2 = httpException;
                comparingViewModel2 = comparingViewModel3;
                MutableStateFlow mutableStateFlow2 = comparingViewModel2.translations;
                message = httpException2.getMessage();
                if (message == null) {
                    message = "Error";
                }
                mutableStateFlow2.setValue(new ComparingState(0, message, false, CollectionsKt.m151042n(), comparingViewModel2.m107854u()));
                comparingViewModel2.m107856A();
                return Unit.f175455a;
            }
            comparingViewModel2 = (ComparingViewModel) comparingViewModel$start$2.f116755l;
            try {
                ResultKt.m150695b(objM106240t);
            } catch (IOException e5) {
                e = e5;
                e.printStackTrace();
                comparingViewModel2.translations.setValue(new ComparingState(0, IOExtensionsKt.m106298u(e, comparingViewModel2.stringResource, comparingViewModel2.networkManager, comparingViewModel2.remoteConfig), false, CollectionsKt.m151042n(), comparingViewModel2.m107854u()));
            } catch (HttpException e6) {
                ComparingViewModel comparingViewModel4 = comparingViewModel2;
                httpException = e6;
                comparingViewModel = comparingViewModel4;
                if (ServerImplKt.m106107d(httpException)) {
                    encrDataImpl = comparingViewModel.encryptedPreferences;
                    comparingViewModel$start$2.f116755l = comparingViewModel;
                    comparingViewModel$start$2.f116756m = httpException;
                    comparingViewModel$start$2.f116759p = 2;
                    if (ServerImplKt.m106106c(httpException, encrDataImpl, null, null, comparingViewModel$start$2, 4, null) == objF) {
                        return objF;
                    }
                    comparingViewModel3 = comparingViewModel;
                    httpException2 = httpException;
                    comparingViewModel2 = comparingViewModel3;
                } else {
                    LoggerKt.m108356c(new SmartBookHttpException(httpException, "ComparingViewModel " + comparingViewModel.language.getValue() + " " + comparingViewModel.m107839E()), null, 2, null);
                    Unit unit2 = Unit.f175455a;
                    HttpException httpException4 = httpException;
                    comparingViewModel2 = comparingViewModel;
                    httpException2 = httpException4;
                }
                MutableStateFlow mutableStateFlow3 = comparingViewModel2.translations;
                message = httpException2.getMessage();
                if (message == null) {
                    message = "Error";
                }
                mutableStateFlow3.setValue(new ComparingState(0, message, false, CollectionsKt.m151042n(), comparingViewModel2.m107854u()));
            }
        }
        Splitter.Companion companion = Splitter.INSTANCE;
        comparingViewModel2.source = companion.m108507d(((ResponseBody) objM106240t).string(), companion.m108506b((String) comparingViewModel2.language.getValue()));
        comparingViewModel2.m107856A();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final int m107839E() {
        return this.prefs.m104944e(SBKey.TRANSLATORS_TEST_STEP.f112734c.m104992b((String) this.language.getValue()), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final ComparingState m107840F() {
        return new ComparingState(0, this.pleaseWait, true, CollectionsKt.m151042n(), m107854u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final List m107854u() {
        ComparingState.Result result;
        Set<Map.Entry> setEntrySet = this.answers.entrySet();
        Intrinsics.m151743i(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            Translator translatorM102628b = Translator.INSTANCE.m102628b((String) entry.getKey());
            if (translatorM102628b == null) {
                result = null;
            } else {
                Object value = entry.getValue();
                Intrinsics.m151743i(value, "<get-value>(...)");
                result = new ComparingState.Result(translatorM102628b, ((Number) value).intValue());
            }
            if (result != null) {
                arrayList.add(result);
            }
        }
        return CollectionsKt.m151116d1(arrayList, new Comparator() { // from class: com.kursx.smartbook.settings.translators.comparing.ComparingViewModel$answersList$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(Integer.valueOf(((ComparingState.Result) obj2).getCount()), Integer.valueOf(((ComparingState.Result) obj).getCount()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final List m107855w() {
        List listO0 = StringsKt.m157995O0(this.prefs.m104946g(KeyValue.INSTANCE.m104901a()), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            Translator translatorM102628b = Translator.INSTANCE.m102628b((String) it.next());
            if (translatorM102628b != null) {
                arrayList.add(translatorM102628b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: A */
    public final Job m107856A() {
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new ComparingViewModel$getTranslations$1(this, null), 3, null);
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final StateFlow getTranslationsFlow() {
        return this.translationsFlow;
    }

    /* JADX INFO: renamed from: C */
    public final void m107858C(int step, Collection translators) {
        Intrinsics.m151744j(translators, "translators");
        if (this.source.isEmpty()) {
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new ComparingViewModel$saveResults$2(this, null), 3, null);
            return;
        }
        Iterator it = translators.iterator();
        while (it.hasNext()) {
            Translator translator = (Translator) it.next();
            if (this.answers.containsKey(translator.getId())) {
                this.answers.put(translator.getId(), Integer.valueOf(((Number) MapsKt.m151207l(this.answers, translator.getId())).intValue() + 1));
            } else {
                this.answers.put(translator.getId(), 1);
            }
        }
        Preferences preferences = this.prefs;
        SBKey sBKeyM104992b = SBKey.TRANSLATORS_TEST.f112733c.m104992b((String) this.language.getValue());
        String strM87090v = new Gson().m87090v(this.answers);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        preferences.m104931C(sBKeyM104992b, strM87090v);
        this.prefs.m104929A(SBKey.TRANSLATORS_TEST_STEP.f112734c.m104992b((String) this.language.getValue()), m107839E() + 1);
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158454b(), null, new ComparingViewModel$saveResults$1(this, step, translators, null), 2, null);
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final TranslationApi getApi() {
        return this.api;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final MutableStateFlow getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final List getLanguages() {
        return this.languages;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final List getSource() {
        return this.source;
    }
}
