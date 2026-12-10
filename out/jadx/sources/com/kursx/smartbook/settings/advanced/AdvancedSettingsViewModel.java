package com.kursx.smartbook.settings.advanced;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.ViewModelKt;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.PagesMode;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.UnnecessaryFilesMigration;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.p222vm.BaseSettingsViewModel;
import com.kursx.smartbook.settings.p222vm.effect.AdvancedSettingsEffect;
import com.kursx.smartbook.settings.p222vm.event.AdvancedSettingsEvent;
import com.kursx.smartbook.settings.p222vm.event.SettingsUiEvent;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 O2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002PQBs\b\u0007\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020 2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020%H\u0014¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020%2\u0006\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020%2\u0006\u00102\u001a\u00020\u0002H\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010IR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010JR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006R"}, m150671d2 = {"Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel;", "Lcom/kursx/smartbook/settings/vm/BaseSettingsViewModel;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "adapter", "Lcom/kursx/smartbook/shared/ABTesting;", "abTesting", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/onyx/EInkApi;", "eInkApi", "Lcom/kursx/smartbook/settings/UnnecessaryFilesMigration;", "unnecessaryFilesMigration", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "dividingRepository", "Lcom/kursx/smartbook/settings/advanced/ExportBackupInteractor;", "exportBackupInteractor", "Lcom/kursx/smartbook/settings/advanced/ImportBackupInteractor;", "importBackupInteractor", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "questionLinks", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/onyx/EInkApi;Lcom/kursx/smartbook/settings/UnnecessaryFilesMigration;Lcom/kursx/smartbook/db/repository/DividingRepository;Lcom/kursx/smartbook/settings/advanced/ExportBackupInteractor;Lcom/kursx/smartbook/settings/advanced/ImportBackupInteractor;Lcom/kursx/smartbook/shared/QuestionLinksImpl;)V", "Lkotlinx/coroutines/Job;", "N", "()Lkotlinx/coroutines/Job;", "Ljava/io/File;", C14170v8.h.f104164b, "", "S", "(Ljava/io/File;)V", "", "secret", "U", "(Z)Lkotlinx/coroutines/Job;", "t", "()V", "", "link", "s", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_EVENT, "O", "(Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;)V", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "Lcom/kursx/smartbook/shared/EncrDataImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "l", "Lcom/kursx/smartbook/shared/ABTesting;", "m", "Lcom/kursx/smartbook/shared/StringResource;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "o", "Lcom/kursx/smartbook/onyx/EInkApi;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/settings/UnnecessaryFilesMigration;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/db/repository/DividingRepository;", "r", "Lcom/kursx/smartbook/settings/advanced/ExportBackupInteractor;", "Lcom/kursx/smartbook/settings/advanced/ImportBackupInteractor;", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "", "u", "I", TtmlNode.TAG_LAYOUT, "v", "Factory", "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AdvancedSettingsViewModel extends BaseSettingsViewModel<AdvancedSettingsEvent, AdvancedSettingsEffect> {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w */
    public static final int f115717w = 8;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final SettingsAdapter adapter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ABTesting abTesting;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final EInkApi eInkApi;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final UnnecessaryFilesMigration unnecessaryFilesMigration;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DividingRepository dividingRepository;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ExportBackupInteractor exportBackupInteractor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ImportBackupInteractor importBackupInteractor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final QuestionLinksImpl questionLinks;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final int layout;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0013\u001a\u00020\u0011*\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel$Companion;", "", "<init>", "()V", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/settings/adapter/SettingItem;", "Lkotlin/collections/ArrayList;", "Lcom/kursx/smartbook/prefs/AdvancedPreferences;", "advancedPreferences", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "questionLinks", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lkotlin/Function1;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "", "handleSettingsEvent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/ArrayList;Lcom/kursx/smartbook/prefs/AdvancedPreferences;Lcom/kursx/smartbook/shared/QuestionLinksImpl;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/StringResource;Lkotlin/jvm/functions/Function1;)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m107009c(Preferences preferences, AdvancedPreferences advancedPreferences, Function1 function1, boolean z2) {
            if (!z2) {
                preferences.m104963z(advancedPreferences.m104860d(), false);
            }
            function1.invoke(SettingsUiEvent.Refresh.f117185a);
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: b */
        public final void m107010b(ArrayList arrayList, final AdvancedPreferences advancedPreferences, QuestionLinksImpl questionLinks, final Preferences prefs, StringResource stringResource, final Function1 handleSettingsEvent) {
            Intrinsics.m151744j(arrayList, "<this>");
            Intrinsics.m151744j(advancedPreferences, "advancedPreferences");
            Intrinsics.m151744j(questionLinks, "questionLinks");
            Intrinsics.m151744j(prefs, "prefs");
            Intrinsics.m151744j(stringResource, "stringResource");
            Intrinsics.m151744j(handleSettingsEvent, "handleSettingsEvent");
            arrayList.add(new SettingItem.Switch(advancedPreferences.m104859c(), advancedPreferences.m104862f(), R.string.f117486D, 0, new Function1() { // from class: com.kursx.smartbook.settings.advanced.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AdvancedSettingsViewModel.Companion.m107009c(prefs, advancedPreferences, handleSettingsEvent, ((Boolean) obj).booleanValue());
                }
            }, null, questionLinks.mo101049a("bionic_reading"), null, handleSettingsEvent, 168, null));
            if (advancedPreferences.m104862f()) {
                arrayList.add(new SettingItem.Switch(advancedPreferences.m104860d(), advancedPreferences.m104863g(), 0, 0, null, null, null, stringResource.invoke(R.string.f117486D, new Object[0]) + " (" + stringResource.invoke(R.string.f117858r7, new Object[0]) + ")", handleSettingsEvent, 120, null));
                arrayList.add(new SettingItem.Slider(R.string.f117477C, advancedPreferences.m104858b(), advancedPreferences.m104857a(), 1, 9, handleSettingsEvent));
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel$Factory;", "", "Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel;", "a", "()Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        AdvancedSettingsViewModel mo99725a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedSettingsViewModel(Context context, Preferences prefs, EncrDataImpl encrData, SettingsAdapter adapter, ABTesting abTesting, StringResource stringResource, PurchasesChecker purchasesChecker, EInkApi eInkApi, UnnecessaryFilesMigration unnecessaryFilesMigration, DividingRepository dividingRepository, ExportBackupInteractor exportBackupInteractor, ImportBackupInteractor importBackupInteractor, QuestionLinksImpl questionLinks) {
        super(prefs, adapter);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(abTesting, "abTesting");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(eInkApi, "eInkApi");
        Intrinsics.m151744j(unnecessaryFilesMigration, "unnecessaryFilesMigration");
        Intrinsics.m151744j(dividingRepository, "dividingRepository");
        Intrinsics.m151744j(exportBackupInteractor, "exportBackupInteractor");
        Intrinsics.m151744j(importBackupInteractor, "importBackupInteractor");
        Intrinsics.m151744j(questionLinks, "questionLinks");
        this.prefs = prefs;
        this.encrData = encrData;
        this.adapter = adapter;
        this.abTesting = abTesting;
        this.stringResource = stringResource;
        this.purchasesChecker = purchasesChecker;
        this.eInkApi = eInkApi;
        this.unnecessaryFilesMigration = unnecessaryFilesMigration;
        this.dividingRepository = dividingRepository;
        this.exportBackupInteractor = exportBackupInteractor;
        this.importBackupInteractor = importBackupInteractor;
        this.questionLinks = questionLinks;
        this.layout = context.getResources().getInteger(com.kursx.smartbook.res.R.integer.f114267a);
        mo107007t();
    }

    /* JADX INFO: renamed from: N */
    private final Job m106989N() {
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new AdvancedSettingsViewModel$clearUnnecessaryFiles$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final AdvancedSettingsEffect m106990P() {
        return AdvancedSettingsEffect.ShowResetDialog.f117150a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final AdvancedSettingsEffect m106991Q() {
        return AdvancedSettingsEffect.ImportBackup.f117145a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final AdvancedSettingsEffect m106992R(String str) {
        return new AdvancedSettingsEffect.OpenLink(str);
    }

    /* JADX INFO: renamed from: S */
    private final void m106993S(File file) {
        m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsViewModel.m106994T();
            }
        });
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new AdvancedSettingsViewModel$processBackup$2(this, file, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final AdvancedSettingsEffect m106994T() {
        return new AdvancedSettingsEffect.ShowProgressDialog(0);
    }

    /* JADX INFO: renamed from: U */
    private final Job m106995U(boolean secret) {
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new AdvancedSettingsViewModel$processExportBackupEvent$1(secret, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final Unit m106996V(AdvancedSettingsViewModel advancedSettingsViewModel, String str) {
        advancedSettingsViewModel.m108085q(SettingsUiEvent.Refresh.f117185a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final Unit m106997W(AdvancedSettingsViewModel advancedSettingsViewModel) {
        advancedSettingsViewModel.m108184l(AdvancedSettingsEvent.CreateSecretBackup.f117167a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Unit m106998X(AdvancedSettingsViewModel advancedSettingsViewModel) {
        advancedSettingsViewModel.m108184l(AdvancedSettingsEvent.CreateBackup.f117166a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Unit m106999Y(AdvancedSettingsViewModel advancedSettingsViewModel) {
        advancedSettingsViewModel.m108184l(AdvancedSettingsEvent.ImportBackup.f117168a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Unit m107000Z(AdvancedSettingsViewModel advancedSettingsViewModel) {
        advancedSettingsViewModel.m108184l(AdvancedSettingsEvent.ClearUnnecessaryFiles.f117165a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final Unit m107001a0(AdvancedSettingsViewModel advancedSettingsViewModel) {
        advancedSettingsViewModel.m108184l(AdvancedSettingsEvent.ResetSettings.f117170a);
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.shared.BaseViewModel
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void mo103456j(AdvancedSettingsEvent event) {
        Intrinsics.m151744j(event, "event");
        if (event instanceof AdvancedSettingsEvent.ShowResetDialog) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AdvancedSettingsViewModel.m106990P();
                }
            });
            return;
        }
        if (event instanceof AdvancedSettingsEvent.ImportBackup) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AdvancedSettingsViewModel.m106991Q();
                }
            });
            return;
        }
        if (event instanceof AdvancedSettingsEvent.ClearUnnecessaryFiles) {
            m106989N();
            return;
        }
        if (event instanceof AdvancedSettingsEvent.ProcessBackup) {
            m106993S(((AdvancedSettingsEvent.ProcessBackup) event).getCom.ironsource.v8.h.b java.lang.String());
            return;
        }
        if (event instanceof AdvancedSettingsEvent.CreateBackup) {
            m106995U(false);
            return;
        }
        if (event instanceof AdvancedSettingsEvent.CreateSecretBackup) {
            m106995U(true);
            return;
        }
        if (!(event instanceof AdvancedSettingsEvent.ResetSettings)) {
            throw new NoWhenBranchMatchedException();
        }
        this.prefs.m104939K();
        EncrDataImpl encrDataImpl = this.encrData;
        ASCIISecrets aSCIISecrets = ASCIISecrets.f117213a;
        encrDataImpl.m108263s(aSCIISecrets.m108134c());
        this.encrData.m108263s(aSCIISecrets.m108148q());
        this.encrData.m108263s(aSCIISecrets.m108153v());
        this.encrData.m108263s(aSCIISecrets.m108157z());
    }

    @Override // com.kursx.smartbook.settings.p222vm.BaseSettingsViewModel
    /* JADX INFO: renamed from: s */
    protected void mo107006s(final String link) {
        Intrinsics.m151744j(link, "link");
        m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsViewModel.m106992R(link);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0439  */
    /* JADX WARN: Code duplicated, block: B:115:0x048b  */
    /* JADX WARN: Code duplicated, block: B:125:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:34:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0319  */
    /* JADX WARN: Code duplicated, block: B:66:0x0360  */
    /* JADX WARN: Code duplicated, block: B:95:0x0426  */
    @Override // com.kursx.smartbook.settings.p222vm.BaseSettingsViewModel
    /* JADX INFO: renamed from: t */
    protected void mo107007t() {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean zAfter2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String subscriptionEnd;
        String email;
        boolean z8;
        boolean z9;
        String subscriptionEnd2;
        String email2;
        AdvancedPreferences advancedPreferences = new AdvancedPreferences(this.prefs, null);
        String strInvoke = this.stringResource.invoke(R.string.f117729d5, new Object[0]);
        Preferences preferences = this.prefs;
        SBKey.SETTINGS_PAGER settings_pager = SBKey.SETTINGS_PAGER.f112691c;
        String strM104958u = preferences.m104958u(settings_pager);
        PagesMode pagesMode = (!this.eInkApi.mo104684a() && this.layout == 1) ? PagesMode.Top : PagesMode.Bottom;
        SettingItem.CollapsableRadio collapsableRadio = new SettingItem.CollapsableRadio(strInvoke, strM104958u, null, settings_pager, null, pagesMode.getValue(), null, CollectionsKt.m151045q(new Triple(PagesMode.Top.getValue(), this.stringResource.invoke(R.string.f117813m7, new Object[0]), null), new Triple(PagesMode.Bottom.getValue(), this.stringResource.invoke(R.string.f117576N, new Object[0]), null), new Triple(PagesMode.Hide.getValue(), this.stringResource.invoke(R.string.f117798l1, new Object[0]), null)), new Function1() { // from class: com.kursx.smartbook.settings.advanced.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdvancedSettingsViewModel.m106996V(this.f115898b, (String) obj);
            }
        }, new AdvancedSettingsViewModel$refresh$pagesMode$1(this), 64, null);
        SettingItem.Switch r3 = new SettingItem.Switch(advancedPreferences.m104868n(), advancedPreferences.m104866j(), R.string.f117555K5, 0, null, null, this.questionLinks.mo101049a("translation_replace"), null, new AdvancedSettingsViewModel$refresh$miniSettings$1(this), 184, null);
        SettingItem.Switch r4 = new SettingItem.Switch(advancedPreferences.m104867m(), advancedPreferences.m104865i(), R.string.f117921y7, 0, null, null, this.questionLinks.mo101049a("translation_in_text"), null, new AdvancedSettingsViewModel$refresh$miniSettings$2(this), 184, null);
        SettingItem.Switch r5 = new SettingItem.Switch(this.abTesting.getAutoBookmark(), this.prefs.m104949j(this.abTesting.getAutoBookmark()), R.string.f117868t, 0, null, null, this.questionLinks.mo101049a("auto_bookmark"), null, new AdvancedSettingsViewModel$refresh$miniSettings$3(this), 184, null);
        KeyValue.Companion companion = KeyValue.INSTANCE;
        ArrayList arrayListH = CollectionsKt.m151036h(collapsableRadio, r3, r4, r5, new SettingItem.Switch(companion.m104910j(), this.prefs.m104949j(companion.m104910j()), R.string.f117841q, 0, null, null, null, null, new AdvancedSettingsViewModel$refresh$miniSettings$4(this), 248, null), new SettingItem.Switch(companion.m104913m(), this.prefs.m104949j(companion.m104913m()), R.string.f117816n1, 0, null, null, this.questionLinks.mo101049a("hide_translation_in_panel"), null, new AdvancedSettingsViewModel$refresh$miniSettings$5(this), 184, null), new SettingItem.Switch(companion.m104911k(), this.prefs.m104949j(companion.m104911k()), R.string.f117895w, 0, null, null, this.questionLinks.mo101049a("auto_expand_translation"), null, new AdvancedSettingsViewModel$refresh$miniSettings$6(this), 184, null));
        INSTANCE.m107010b(arrayListH, advancedPreferences, this.questionLinks, this.prefs, this.stringResource, new AdvancedSettingsViewModel$refresh$1(this));
        arrayListH.add(new SettingItem.Switch(companion.m104912l(), this.prefs.m104949j(companion.m104912l()), R.string.f117644U4, 0, null, null, null, null, new AdvancedSettingsViewModel$refresh$2(this), 248, null));
        arrayListH.add(new SettingItem.Integer(companion.m104922v(), this.prefs.m104943d(companion.m104922v()), R.string.f117830o6, new AdvancedSettingsViewModel$refresh$3(this)));
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        String str = "email";
        if (userDto == null || (subscriptionEnd2 = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (email2 = userDto2.getEmail()) == null) {
                    email2 = "email";
                }
                LoggerKt.m108355b(e3, email2);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (z2) {
            z3 = true;
        } else {
            final Product product5 = Product.PREMIUM;
            Product product6 = Product.OFFLINE;
            if (product5 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                z8 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                    z8 = true;
                } else {
                    final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$6
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
            }
            if (z8) {
                z3 = true;
            } else {
                final Product product7 = Product.REWORD_PREMIUM;
                if (product7 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                    z9 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                        z9 = true;
                    } else {
                        final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    }
                }
                if (z9) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (z3) {
            KeyValue.Companion companion2 = KeyValue.INSTANCE;
            arrayListH.add(new SettingItem.Integer(companion2.m104918r(), this.prefs.m104943d(companion2.m104918r()), R.string.f117519G5, new AdvancedSettingsViewModel$refresh$4(this)));
        }
        int i3 = R.string.f117604Q0;
        PurchasesChecker purchasesChecker2 = this.purchasesChecker;
        Profile profile4 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto3 = (UserDto) profile4.getUser().getValue();
        if (userDto3 == null || (subscriptionEnd = userDto3.getSubscriptionEnd()) == null) {
            zAfter2 = false;
        } else {
            try {
                zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e4) {
                UserDto userDto4 = (UserDto) profile4.getUser().getValue();
                if (userDto4 != null && (email = userDto4.getEmail()) != null) {
                    str = email;
                }
                LoggerKt.m108355b(e4, str);
                zAfter2 = false;
            }
        }
        if (zAfter2) {
            z4 = true;
        } else {
            final Product product8 = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$9
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                }
            }.invoke(purchasesChecker2)).booleanValue()) {
                z4 = true;
            } else {
                final Product product9 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b8 = purchasesChecker2.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$10
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b8.getPreferences().m119168p(product9.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue()) {
                    z4 = true;
                } else {
                    final Product product10 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b9 = purchasesChecker2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$11
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b9.getPreferences().m119168p(product10.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        z4 = true;
                    } else {
                        final Product product11 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b10 = purchasesChecker2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$12
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b10.getPreferences().m119168p(product11.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                }
            }
        }
        if (!z4) {
            final Product product12 = Product.PREMIUM;
            Product product13 = Product.OFFLINE;
            if (product12 == product13 && purchasesChecker2.getRegionManager().m108431m()) {
                z6 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b11 = purchasesChecker2.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$13
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b11.getPreferences().m119168p(product12.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.getSecretPrefs().m108259n(product12).invoke(purchasesChecker2)).booleanValue()) {
                    z6 = true;
                } else {
                    final Profile profile5 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$14
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            UserDto userDto5 = (UserDto) profile5.getUser().getValue();
                            return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product12.mo108386d()));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
            }
            if (!z6) {
                final Product product14 = Product.REWORD_PREMIUM;
                if (product14 == product13 && purchasesChecker2.getRegionManager().m108431m()) {
                    z7 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b12 = purchasesChecker2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$15
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b12.getPreferences().m119168p(product14.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.getSecretPrefs().m108259n(product14).invoke(purchasesChecker2)).booleanValue()) {
                        z7 = true;
                    } else {
                        final Profile profile6 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$refresh$$inlined$isPremium$16
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                UserDto userDto5 = (UserDto) profile6.getUser().getValue();
                                return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product14.mo108386d()));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                }
                z5 = z7;
            }
        }
        arrayListH.add(new SettingItem.Button(i3, null, z5 ? null : Integer.valueOf(com.kursx.smartbook.res.R.drawable.f114230K), null, new Function0() { // from class: com.kursx.smartbook.settings.advanced.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsViewModel.m106997W(this.f115899b);
            }
        }, new Function0() { // from class: com.kursx.smartbook.settings.advanced.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsViewModel.m106998X(this.f115900b);
            }
        }, 10, null));
        arrayListH.add(new SettingItem.Button(R.string.f117843q1, null, null, null, null, new Function0() { // from class: com.kursx.smartbook.settings.advanced.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsViewModel.m106999Y(this.f115901b);
            }
        }, 30, null));
        arrayListH.add(new SettingItem.Button(R.string.f117896w0, null, null, null, null, new Function0() { // from class: com.kursx.smartbook.settings.advanced.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsViewModel.m107000Z(this.f115902b);
            }
        }, 30, null));
        arrayListH.add(new SettingItem.Button(R.string.f117573M5, null, null, null, null, new Function0() { // from class: com.kursx.smartbook.settings.advanced.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsViewModel.m107001a0(this.f115903b);
            }
        }, 30, null));
        if (advancedPreferences.m104864h()) {
            Preferences preferences2 = this.prefs;
            KeyValue.Companion companion3 = KeyValue.INSTANCE;
            if (!preferences2.m104949j(companion3.m104920t())) {
                arrayListH.add(1, new SettingItem.Switch(companion3.m104916p(), this.prefs.m104949j(companion3.m104916p()), R.string.f117725d1, 0, null, null, null, null, new AdvancedSettingsViewModel$refresh$10(this), 248, null));
            }
        }
        if (ExtensionsKt.m108735g() && !advancedPreferences.m104864h()) {
            arrayListH.remove(collapsableRadio);
        }
        this.adapter.m106868y(arrayListH);
    }
}
