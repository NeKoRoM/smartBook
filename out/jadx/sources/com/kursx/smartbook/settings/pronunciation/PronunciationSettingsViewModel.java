package com.kursx.smartbook.settings.pronunciation;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.speech.tts.TextToSpeech;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.SavedStateHandle;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.drive.DriveFile;
import com.json.C13474fc;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.NarratorMode;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.p222vm.BaseSettingsViewModel;
import com.kursx.smartbook.settings.p222vm.effect.PronunciationSettingsEffect;
import com.kursx.smartbook.settings.p222vm.event.PronunciationSettingsEvent;
import com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 K2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002LMBM\b\u0007\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u0010;\u001a\n 8*\u0004\u0018\u000107078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R8\u0010A\u001a&\u0012\f\u0012\n 8*\u0004\u0018\u00010=0= 8*\u0012\u0012\f\u0012\n 8*\u0004\u0018\u00010=0=\u0018\u00010>0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010CR\u0014\u0010F\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006N"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel;", "Lcom/kursx/smartbook/settings/vm/BaseSettingsViewModel;", "Lcom/kursx/smartbook/settings/vm/event/PronunciationSettingsEvent;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "adapter", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "questionLinks", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/TTS;Lcom/kursx/smartbook/shared/QuestionLinksImpl;Landroidx/lifecycle/SavedStateHandle;)V", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", C14170v8.h.f104147L, "", "H", "(Lcom/kursx/smartbook/prefs/SBKey;I)V", "t", "()V", "", "link", "s", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_EVENT, "J", "(Lcom/kursx/smartbook/settings/vm/event/PronunciationSettingsEvent;)V", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/StringResource;", "l", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "m", "Lcom/kursx/smartbook/shared/TTS;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "o", "Landroidx/lifecycle/SavedStateHandle;", TtmlNode.TAG_P, "Ljava/lang/String;", C13474fc.c.f100190b, "Landroid/content/pm/PackageManager;", "kotlin.jvm.PlatformType", CampaignEx.JSON_KEY_AD_Q, "Landroid/content/pm/PackageManager;", "packageManager", "", "Landroid/speech/tts/TextToSpeech$EngineInfo;", "", "r", "Ljava/util/List;", "engines", "Landroid/media/AudioManager;", "Landroid/media/AudioManager;", "manager", "I", AppLovinMediationProvider.MAX, "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "u", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "pronunciationPreferences", "v", "Factory", "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PronunciationSettingsViewModel extends BaseSettingsViewModel<PronunciationSettingsEvent, PronunciationSettingsEffect> {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w */
    public static final int f116274w = 8;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final SettingsAdapter adapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TTS tts;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final QuestionLinksImpl questionLinks;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final SavedStateHandle savedStateHandle;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final String fileName;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final PackageManager packageManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final List engines;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final AudioManager manager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final int max;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final PronunciationPreferences pronunciationPreferences;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0087\u0001\u0010\u001b\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel$Companion;", "", "<init>", "()V", "", "isTranslatable", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "questionLinks", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/settings/adapter/SettingItem;", "Lkotlin/collections/ArrayList;", "data", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "pronunciationPreferences", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lkotlin/Function0;", "", ToolBar.REFRESH, "showStoreForPronunciation", "Lkotlin/Function1;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "handleSettingsEvent", "g", "(Ljava/lang/Boolean;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/QuestionLinksImpl;Ljava/util/ArrayList;Lcom/kursx/smartbook/prefs/PronunciationPreferences;Lcom/kursx/smartbook/prefs/Preferences;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final Unit m107378h(PronunciationPreferences pronunciationPreferences, Preferences preferences, Function0 function0, boolean z2) {
            if (!z2 && ArraysKt.m150978h0(new String[]{NarratorMode.Source.getValue(), NarratorMode.SourceAndTranslation.getValue(), NarratorMode.TranslationAndSource.getValue(), NarratorMode.SourceTranslationSource.getValue()}, pronunciationPreferences.m104979m())) {
                KeyValue keyValueM104978l = pronunciationPreferences.m104978l();
                preferences.m104962y(keyValueM104978l, (String) keyValueM104978l.getDefaultValue());
                function0.invoke();
            }
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m107379i(PronunciationPreferences pronunciationPreferences, Preferences preferences, Function0 function0, boolean z2) {
            if (!z2 && ArraysKt.m150978h0(new String[]{NarratorMode.Translation.getValue(), NarratorMode.SourceAndTranslation.getValue(), NarratorMode.TranslationAndSource.getValue(), NarratorMode.SourceTranslationSource.getValue()}, pronunciationPreferences.m104979m())) {
                preferences.m104962y(pronunciationPreferences.m104978l(), NarratorMode.Source.getValue());
                function0.invoke();
            }
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x00ab  */
        /* JADX INFO: renamed from: j */
        public static final Unit m107380j(PurchasesChecker purchasesChecker, Function0 function0, Preferences preferences, PronunciationPreferences pronunciationPreferences, Function0 function1, String str) {
            boolean zAfter;
            boolean z2;
            String subscriptionEnd;
            String email;
            if (!Intrinsics.m151739e(str, NarratorMode.Source.getValue())) {
                Profile profile = purchasesChecker.getProfile();
                UserDto userDto = (UserDto) profile.getUser().getValue();
                if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                    zAfter = false;
                } else {
                    try {
                        zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                    } catch (NumberFormatException e3) {
                        UserDto userDto2 = (UserDto) profile.getUser().getValue();
                        if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                            email = "email";
                        }
                        LoggerKt.m108355b(e3, email);
                        zAfter = false;
                    }
                }
                if (!zAfter) {
                    final Product product = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$lambda$2$$inlined$isSubscribed$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$lambda$2$$inlined$isSubscribed$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product3 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$lambda$2$$inlined$isSubscribed$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                                z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$lambda$2$$inlined$isSubscribed$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue();
                            }
                        }
                    }
                }
                if (!z2) {
                    function0.invoke();
                    preferences.m104962y(pronunciationPreferences.m104978l(), NarratorMode.Source.getValue());
                    return Unit.f175455a;
                }
            }
            if (str != null && !Intrinsics.m151739e(str, NarratorMode.Source.getValue())) {
                preferences.m104963z(pronunciationPreferences.m104981o(), true);
            }
            function1.invoke();
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final CharSequence m107381k(StringResource stringResource, int i3) {
            return stringResource.invoke(i3, new Object[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public static final CharSequence m107382l(StringResource stringResource, int i3) {
            return stringResource.invoke(i3, new Object[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final CharSequence m107383m(StringResource stringResource, int i3) {
            return stringResource.invoke(i3, new Object[0]);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:65:0x02b0  */
        /* JADX INFO: renamed from: g */
        public final void m107384g(Boolean isTranslatable, final StringResource stringResource, final PurchasesChecker purchasesChecker, QuestionLinksImpl questionLinks, ArrayList data, final PronunciationPreferences pronunciationPreferences, final Preferences prefs, final Function0 refresh, final Function0 showStoreForPronunciation, Function1 handleSettingsEvent) {
            boolean zAfter;
            boolean z2;
            String str;
            boolean zAfter2;
            boolean z3;
            String subscriptionEnd;
            String email;
            String subscriptionEnd2;
            String email2;
            Intrinsics.m151744j(stringResource, "stringResource");
            Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
            Intrinsics.m151744j(questionLinks, "questionLinks");
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(pronunciationPreferences, "pronunciationPreferences");
            Intrinsics.m151744j(prefs, "prefs");
            Intrinsics.m151744j(refresh, "refresh");
            Intrinsics.m151744j(showStoreForPronunciation, "showStoreForPronunciation");
            Intrinsics.m151744j(handleSettingsEvent, "handleSettingsEvent");
            KeyValue keyValueM104980n = pronunciationPreferences.m104980n(isTranslatable);
            KeyValue keyValueM104981o = pronunciationPreferences.m104981o();
            data.add(new SettingItem.Switch(keyValueM104980n, prefs.m104949j(keyValueM104980n), R.string.f117757g5, R.string.f117838p5, new Function1() { // from class: com.kursx.smartbook.settings.pronunciation.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PronunciationSettingsViewModel.Companion.m107378h(pronunciationPreferences, prefs, refresh, ((Boolean) obj).booleanValue());
                }
            }, null, null, null, handleSettingsEvent, 224, null));
            data.add(new SettingItem.Switch(keyValueM104981o, pronunciationPreferences.m104974e(), R.string.f117767h6, R.string.f117776i6, new Function1() { // from class: com.kursx.smartbook.settings.pronunciation.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PronunciationSettingsViewModel.Companion.m107379i(pronunciationPreferences, prefs, refresh, ((Boolean) obj).booleanValue());
                }
            }, null, questionLinks.mo101049a("paragraph_translation_pronunciation"), null, handleSettingsEvent, 160, null));
            if (pronunciationPreferences.m104973d(isTranslatable)) {
                data.add(new SettingItem.Switch(pronunciationPreferences.m104982p(), pronunciationPreferences.m104975f(), R.string.f117883u5, R.string.f117892v5, null, null, questionLinks.mo101049a("pronunciation_highlight"), null, handleSettingsEvent, 176, null));
            }
            data.add(new SettingItem.CollapsableCheckBoxes(R.string.f117730d6, Integer.valueOf(R.string.f117740e6), CollectionsKt.m151045q(new Triple(pronunciationPreferences.m104990x().getCom.ironsource.v8.h.W java.lang.String(), Boolean.valueOf(pronunciationPreferences.m104977h()), stringResource.invoke(R.string.f117629S7, new Object[0])), new Triple(pronunciationPreferences.m104985s().getCom.ironsource.v8.h.W java.lang.String(), Boolean.valueOf(pronunciationPreferences.m104976g()), stringResource.invoke(R.string.f117741e7, new Object[0]))), handleSettingsEvent, questionLinks.mo101049a("auto_pronunciation")));
            if (pronunciationPreferences.m104974e() || pronunciationPreferences.m104973d(isTranslatable)) {
                Profile profile = purchasesChecker.getProfile();
                UserDto userDto = (UserDto) profile.getUser().getValue();
                String str2 = "email";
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
                    final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$$inlined$isSubscribed$1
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
                        final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$$inlined$isSubscribed$2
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
                            final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$$inlined$isSubscribed$3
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
                                final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$$inlined$isSubscribed$4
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
                    str = "";
                } else {
                    str = " (" + stringResource.invoke(TranslatorExtensionsKt.m110173b(TextTranslator.Text), new Object[0]) + ")";
                }
                String str3 = str;
                Function1 function1 = new Function1() { // from class: com.kursx.smartbook.settings.pronunciation.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PronunciationSettingsViewModel.Companion.m107380j(purchasesChecker, showStoreForPronunciation, prefs, pronunciationPreferences, refresh, (String) obj);
                    }
                };
                Integer numValueOf = Integer.valueOf(com.kursx.smartbook.res.R.drawable.f114230K);
                Profile profile2 = purchasesChecker.getProfile();
                UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                if (userDto3 == null || (subscriptionEnd = userDto3.getSubscriptionEnd()) == null) {
                    zAfter2 = false;
                } else {
                    try {
                        zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                    } catch (NumberFormatException e4) {
                        UserDto userDto4 = (UserDto) profile2.getUser().getValue();
                        if (userDto4 != null && (email = userDto4.getEmail()) != null) {
                            str2 = email;
                        }
                        LoggerKt.m108355b(e4, str2);
                        zAfter2 = false;
                    }
                }
                if (zAfter2) {
                    z3 = true;
                } else {
                    final Product product5 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$lambda$3$$inlined$isSubscribed$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product6 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$lambda$3$$inlined$isSubscribed$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product6.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product7 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker.mo108403b();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$lambda$3$$inlined$isSubscribed$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product7.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                z3 = true;
                            } else {
                                final Product product8 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b8 = purchasesChecker.mo108403b();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel$Companion$addSwitches$lambda$3$$inlined$isSubscribed$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b8.getPreferences().m119168p(product8.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        }
                    }
                }
                if (z3) {
                    numValueOf = null;
                }
                NarratorMode narratorMode = NarratorMode.Source;
                data.add(new SettingItem.CollapsableRadio(stringResource.invoke(R.string.f117794k6, new Object[0]), pronunciationPreferences.m104979m(), stringResource.invoke(R.string.f117803l6, new Object[0]), pronunciationPreferences.m104978l().getCom.ironsource.v8.h.W java.lang.String(), "disabled", narratorMode.getValue(), questionLinks.mo101049a("narrator"), CollectionsKt.m151045q(new Triple(narratorMode.getValue(), stringResource.invoke(R.string.f117857r6, new Object[0]), null), new Triple(NarratorMode.Translation.getValue(), stringResource.invoke(R.string.f117849q7, new Object[0]) + str3, numValueOf), new Triple(NarratorMode.SourceAndTranslation.getValue(), ArraysKt.m150946M0(new Integer[]{Integer.valueOf(R.string.f117857r6), Integer.valueOf(R.string.f117849q7)}, " - ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.settings.pronunciation.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PronunciationSettingsViewModel.Companion.m107381k(stringResource, ((Integer) obj).intValue());
                    }
                }, 30, null) + str3, numValueOf), new Triple(NarratorMode.TranslationAndSource.getValue(), ArraysKt.m150946M0(new Integer[]{Integer.valueOf(R.string.f117849q7), Integer.valueOf(R.string.f117857r6)}, " - ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.settings.pronunciation.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PronunciationSettingsViewModel.Companion.m107382l(stringResource, ((Integer) obj).intValue());
                    }
                }, 30, null) + str3, numValueOf), new Triple(NarratorMode.SourceTranslationSource.getValue(), ArraysKt.m150946M0(new Integer[]{Integer.valueOf(R.string.f117857r6), Integer.valueOf(R.string.f117849q7), Integer.valueOf(R.string.f117857r6)}, " - ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.settings.pronunciation.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PronunciationSettingsViewModel.Companion.m107383m(stringResource, ((Integer) obj).intValue());
                    }
                }, 30, null) + str3, numValueOf)), function1, handleSettingsEvent));
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel$Factory;", "Lcom/kursx/smartbook/shared/AssistedSavedStateViewModelFactory;", "Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "a", "(Landroidx/lifecycle/SavedStateHandle;)Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public interface Factory extends AssistedSavedStateViewModelFactory<PronunciationSettingsViewModel> {
        @Override // com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory
        /* JADX INFO: renamed from: a */
        PronunciationSettingsViewModel mo99540a(SavedStateHandle savedStateHandle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PronunciationSettingsViewModel(Context context, Preferences prefs, SettingsAdapter adapter, StringResource stringResource, PurchasesChecker purchasesChecker, TTS tts, QuestionLinksImpl questionLinks, SavedStateHandle savedStateHandle) {
        super(prefs, adapter);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(questionLinks, "questionLinks");
        Intrinsics.m151744j(savedStateHandle, "savedStateHandle");
        this.prefs = prefs;
        this.adapter = adapter;
        this.stringResource = stringResource;
        this.purchasesChecker = purchasesChecker;
        this.tts = tts;
        this.questionLinks = questionLinks;
        this.savedStateHandle = savedStateHandle;
        String str = (String) savedStateHandle.m31433f("FILE_NAME");
        this.fileName = str;
        this.packageManager = context.getPackageManager();
        this.engines = tts.m108536k();
        Object systemService = context.getSystemService("audio");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.manager = audioManager;
        this.max = audioManager.getStreamMaxVolume(3);
        this.pronunciationPreferences = new PronunciationPreferences(prefs, str);
        mo107007t();
    }

    /* JADX INFO: renamed from: H */
    private final void m107357H(SBKey sbKey, int position) {
        if (Intrinsics.m151739e(Preferences.m104927l(this.prefs, sbKey, null, 2, null), ((TextToSpeech.EngineInfo) this.engines.get(position)).name)) {
            return;
        }
        Preferences preferences = this.prefs;
        SBKey.SETTINGS_TTS_ENGINE settings_tts_engine = SBKey.SETTINGS_TTS_ENGINE.f112710c;
        String name = ((TextToSpeech.EngineInfo) this.engines.get(position)).name;
        Intrinsics.m151743i(name, "name");
        preferences.m104931C(settings_tts_engine, name);
        this.tts.m108535h(new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PronunciationSettingsViewModel.m107358I(this.f116334b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Unit m107358I(PronunciationSettingsViewModel pronunciationSettingsViewModel) {
        pronunciationSettingsViewModel.mo107007t();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final PronunciationSettingsEffect m107359K(String str) {
        return new PronunciationSettingsEffect.OpenLink(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final Unit m107360L(PronunciationSettingsViewModel pronunciationSettingsViewModel) {
        pronunciationSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PronunciationSettingsViewModel.m107361M();
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final PronunciationSettingsEffect m107361M() {
        return new PronunciationSettingsEffect.ShowStore("AUTO_PRONUNCIATION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final Unit m107362N(PronunciationSettingsViewModel pronunciationSettingsViewModel) {
        pronunciationSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PronunciationSettingsViewModel.m107363O();
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final PronunciationSettingsEffect m107363O() {
        return new PronunciationSettingsEffect.OpenLink("https://play.google.com/store/apps/details?id=com.google.android.tts");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Unit m107364P(PronunciationSettingsViewModel pronunciationSettingsViewModel) {
        pronunciationSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PronunciationSettingsViewModel.m107365Q();
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final PronunciationSettingsEffect m107365Q() {
        return PronunciationSettingsEffect.AdvancedSettingsActivity.f117160a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Unit m107366R(PronunciationSettingsViewModel pronunciationSettingsViewModel) {
        pronunciationSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PronunciationSettingsViewModel.m107367S();
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final PronunciationSettingsEffect m107367S() {
        return PronunciationSettingsEffect.ShowVoicesActivity.f117164a;
    }

    @Override // com.kursx.smartbook.shared.BaseViewModel
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo103456j(PronunciationSettingsEvent event) {
        Intrinsics.m151744j(event, "event");
        if (!(event instanceof PronunciationSettingsEvent.DropDownChanged)) {
            throw new NoWhenBranchMatchedException();
        }
        PronunciationSettingsEvent.DropDownChanged dropDownChanged = (PronunciationSettingsEvent.DropDownChanged) event;
        m107357H(dropDownChanged.getSbKey(), dropDownChanged.getPosition());
    }

    @Override // com.kursx.smartbook.settings.p222vm.BaseSettingsViewModel
    /* JADX INFO: renamed from: s */
    protected void mo107006s(final String link) {
        Intrinsics.m151744j(link, "link");
        m108183k(new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PronunciationSettingsViewModel.m107359K(link);
            }
        });
    }

    @Override // com.kursx.smartbook.settings.p222vm.BaseSettingsViewModel
    /* JADX INFO: renamed from: t */
    protected void mo107007t() {
        ArrayList arrayListH = CollectionsKt.m151036h(new SettingItem.Space(DisplayManager.f117298a.m108240b(4)));
        List engines = this.engines;
        Intrinsics.m151743i(engines, "engines");
        if (!engines.isEmpty()) {
            SBKey.SETTINGS_TTS_ENGINE settings_tts_engine = SBKey.SETTINGS_TTS_ENGINE.f112710c;
            int i3 = R.layout.f117454m;
            List engines2 = this.engines;
            Intrinsics.m151743i(engines2, "engines");
            List list = engines2;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TextToSpeech.EngineInfo) it.next()).label);
            }
            List engines3 = this.engines;
            Intrinsics.m151743i(engines3, "engines");
            Iterator it2 = engines3.iterator();
            int i4 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i4 = -1;
                    break;
                } else if (Intrinsics.m151739e(((TextToSpeech.EngineInfo) it2.next()).name, Preferences.m104927l(this.prefs, SBKey.SETTINGS_TTS_ENGINE.f112710c, null, 2, null))) {
                    break;
                } else {
                    i4++;
                }
            }
            Integer numValueOf = Integer.valueOf(i4);
            Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
            arrayListH.add(new SettingItem.DropDown(null, settings_tts_engine, i3, arrayList, num != null ? num.intValue() : 0, new PronunciationSettingsViewModel$refresh$4(this)));
        }
        if (this.engines.isEmpty()) {
            arrayListH.add(new SettingItem.Button(R.string.f117866s6, Integer.valueOf(com.kursx.smartbook.settings.R.mipmap.f115441b), Integer.valueOf(com.kursx.smartbook.settings.R.drawable.f115280b), null, null, new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PronunciationSettingsViewModel.m107362N(this.f116335b);
                }
            }, 24, null));
        }
        Intent intent = new Intent();
        intent.setAction("com.android.settings.TTS_SETTINGS");
        intent.setFlags(DriveFile.MODE_READ_ONLY);
        List engines4 = this.engines;
        Intrinsics.m151743i(engines4, "engines");
        if (!engines4.isEmpty() && intent.resolveActivity(this.packageManager) != null) {
            arrayListH.add(new SettingItem.Button(R.string.f117640U0, null, null, null, null, new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PronunciationSettingsViewModel.m107364P(this.f116336b);
                }
            }, 30, null));
        }
        if (!this.tts.m108544z().isEmpty()) {
            arrayListH.add(new SettingItem.Button(R.string.f117666X, null, null, null, null, new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PronunciationSettingsViewModel.m107366R(this.f116337b);
                }
            }, 30, null));
        }
        arrayListH.add(new SettingItem.Slider(R.string.f117611Q7, this.pronunciationPreferences.m104989w(this.max), this.pronunciationPreferences.m104988v(this.max), 0, this.max, new PronunciationSettingsViewModel$refresh$8(this)));
        arrayListH.add(new SettingItem.Slider(R.string.f117901w5, this.pronunciationPreferences.m104984r(), this.pronunciationPreferences.m104983q(), 1, 20, new PronunciationSettingsViewModel$refresh$9(this)));
        if (ArraysKt.m150978h0(new String[]{NarratorMode.Translation.getValue(), NarratorMode.SourceAndTranslation.getValue(), NarratorMode.TranslationAndSource.getValue()}, this.pronunciationPreferences.m104979m()) || this.pronunciationPreferences.m104974e()) {
            arrayListH.add(new SettingItem.Slider(R.string.f117910x5, this.pronunciationPreferences.m104987u(), this.pronunciationPreferences.m104986t(), 1, 20, new PronunciationSettingsViewModel$refresh$10(this)));
        }
        INSTANCE.m107384g(null, this.stringResource, this.purchasesChecker, this.questionLinks, arrayListH, this.pronunciationPreferences, this.prefs, new PronunciationSettingsViewModel$refresh$11(this), new Function0() { // from class: com.kursx.smartbook.settings.pronunciation.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PronunciationSettingsViewModel.m107360L(this.f116338b);
            }
        }, new PronunciationSettingsViewModel$refresh$13(this));
        if (this.pronunciationPreferences.m104972c()) {
            arrayListH.add(new SettingItem.Float(this.pronunciationPreferences.m104971b(), this.pronunciationPreferences.m104970a(), R.string.f117874t5, new PronunciationSettingsViewModel$refresh$14(this)));
        }
        arrayListH.add(new SettingItem.Space(8));
        this.adapter.m106868y(arrayListH);
    }
}
