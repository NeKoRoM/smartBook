package com.kursx.smartbook.settings.translators.p221vm;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.AutomaticTextTranslatorKt;
import com.kursx.smartbook.settings.translators.TranslatorItem;
import com.kursx.smartbook.settings.translators.TranslatorsAdapter;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.BaseViewModel;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.EncrDataImplKt;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001QB9\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\"\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\u001e00H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u0002H\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020D008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020H008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010FR\u0014\u0010M\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\bN\u0010F\u001a\u0004\bO\u00102¨\u0006R"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel;", "Lcom/kursx/smartbook/shared/BaseViewModel;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/settings/translators/TranslatorsAdapter;", "adapter", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/settings/translators/TranslatorsAdapter;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "", "Lcom/kursx/smartbook/settings/translators/TranslatorItem;", "", "v", "(Ljava/util/List;)V", "u", "", C14170v8.h.f104147L, "y", "(I)V", "Lcom/kursx/smartbook/prefs/SBKey;", C14170v8.h.f104159W, "Lcom/kursx/smartbook/entities/Translator;", "translator", "Lcom/kursx/smartbook/settings/translators/TranslatorItem$Child;", "item", "H", "(Lcom/kursx/smartbook/prefs/SBKey;Lcom/kursx/smartbook/entities/Translator;Lcom/kursx/smartbook/settings/translators/TranslatorItem$Child;)V", "I", "(Lcom/kursx/smartbook/entities/Translator;)V", "K", "()V", "", "isChecked", "w", "(IZ)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lcom/kursx/smartbook/entities/Translator;)Z", "M", "(I)Lcom/kursx/smartbook/entities/Translator;", "", "C", "()Ljava/util/List;", NotificationCompat.CATEGORY_EVENT, "E", "(Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent;)V", "g", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "i", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "j", "Lcom/kursx/smartbook/settings/translators/TranslatorsAdapter;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/StringResource;", "Lcom/kursx/smartbook/settings/translators/TranslatorItem$Parent;", "l", "Lcom/kursx/smartbook/settings/translators/TranslatorItem$Parent;", "phraseTranslatorsTitle", "Lcom/kursx/smartbook/entities/TextTranslator;", "m", "Ljava/util/List;", "textTranslators", "Lcom/kursx/smartbook/entities/WordTranslator;", C13832nb.f102296q, "wordTranslators", "o", "Lcom/kursx/smartbook/prefs/SBKey;", "wordTranslatorKey", TtmlNode.TAG_P, "D", "items", "Factory", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslatorsViewModel extends BaseViewModel<TranslatorsViewModelEvent, TranslatorsViewModelEffect> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TranslatorsAdapter adapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TranslatorItem.Parent phraseTranslatorsTitle;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final List textTranslators;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final List wordTranslators;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final SBKey wordTranslatorKey;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final List items;

    /* JADX INFO: loaded from: classes.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel$Factory;", "", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel;", "a", "()Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        TranslatorsViewModel mo99714a();
    }

    public TranslatorsViewModel(Preferences prefs, EncrDataImpl encrData, PurchasesChecker purchasesChecker, TranslatorsAdapter adapter, StringResource stringResource, FirebaseRemoteConfig remoteConfig) {
        boolean zAfter;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        this.prefs = prefs;
        this.encrData = encrData;
        this.purchasesChecker = purchasesChecker;
        this.adapter = adapter;
        this.stringResource = stringResource;
        this.phraseTranslatorsTitle = new TranslatorItem.Parent(R.string.f117829o5, null, 2, null);
        Translator.Companion companion = Translator.INSTANCE;
        List listM102634h = companion.m102634h();
        boolean z2 = true;
        listM102634h = !remoteConfig.mo101053c("deepl") && !Intrinsics.m151739e(encrData.m108247A(), TextTranslator.DeepL.getId()) ? CollectionsKt.m151103Q0(listM102634h, TextTranslator.DeepL) : listM102634h;
        this.textTranslators = Intrinsics.m151739e(prefs.m104959v(), "uk") ? CollectionsKt.m151103Q0(listM102634h, TextTranslator.YandexText) : listM102634h;
        List listM102633g = companion.m102633g();
        listM102633g = !remoteConfig.mo101053c("google_words_translator") && !Intrinsics.m151739e(EncrDataImplKt.m108272a(encrData, purchasesChecker, prefs, remoteConfig), WordTranslator.GoogleWord.getId()) ? CollectionsKt.m151103Q0(listM102633g, WordTranslator.GoogleWord) : listM102633g;
        listM102633g = Intrinsics.m151739e(prefs.m104959v(), "uk") ? CollectionsKt.m151103Q0(listM102633g, WordTranslator.YandexWord) : listM102633g;
        this.wordTranslators = listM102633g;
        this.wordTranslatorKey = new SBKey(ASCIISecrets.f117213a.m108157z(), null, 2, null);
        List listC = CollectionsKt.m151031c();
        listC.add(new TranslatorItem.Parent(R.string.f117692Z7, null, 2, null));
        for (WordTranslator wordTranslator : CollectionsKt.m151102P0(listM102633g, companion.m102630d())) {
            listC.add(new TranslatorItem.Common(wordTranslator, this.wordTranslatorKey, m107958G(wordTranslator), new TranslatorsViewModel$items$1$1$1(this), null, 16, null));
        }
        for (WordTranslator wordTranslator2 : Translator.INSTANCE.m102630d()) {
            listC.add(new TranslatorItem.Common(wordTranslator2, this.wordTranslatorKey, m107958G(wordTranslator2), new TranslatorsViewModel$items$1$2$1(this), null, 16, null));
        }
        listC.add(new TranslatorItem.Parent(R.string.f117750f7, null, 2, null));
        for (TextTranslator textTranslator : this.textTranslators) {
            listC.add(new TranslatorItem.Common(textTranslator, new SBKey(ASCIISecrets.f117213a.m108153v(), null, 2, null), m107958G(textTranslator), new TranslatorsViewModel$items$1$3$1(this), null, 16, null));
        }
        listC.add(this.phraseTranslatorsTitle);
        m107973v(listC);
        if (ExtensionsKt.m108735g()) {
            PurchasesChecker purchasesChecker2 = this.purchasesChecker;
            Profile profile = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto = (UserDto) profile.getUser().getValue();
            if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e3) {
                    UserDto userDto2 = (UserDto) profile.getUser().getValue();
                    LoggerKt.m108355b(e3, (userDto2 == null || (email = userDto2.getEmail()) == null) ? "email" : email);
                    zAfter = false;
                }
            }
            if (!zAfter) {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b = purchasesChecker2.getSecretPrefs();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$items$lambda$7$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue()) {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker2.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$items$lambda$7$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker2.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$items$lambda$7$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker2.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$items$lambda$7$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker2)).booleanValue()) {
                                z2 = false;
                            }
                        }
                    }
                }
            }
            if (z2) {
                m107972u(listC);
            }
        }
        this.items = CollectionsKt.m151143r1(CollectionsKt.m151029a(listC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final TranslatorsViewModelEffect m107954A(Translator translator) {
        return new TranslatorsViewModelEffect.ShowToken(CollectionsKt.m151126j0(Translator.INSTANCE.m102632f(), translator));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final TranslatorsViewModelEffect m107955B() {
        return TranslatorsViewModelEffect.ShowStoreActivityForAutoTranslation.f117120a;
    }

    /* JADX INFO: renamed from: C */
    private final List m107956C() {
        List listM104928r = Preferences.m104928r(this.prefs, SBKey.DISABLED_TRANSLATORS.f112590c, null, 2, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM104928r.iterator();
        while (it.hasNext()) {
            Translator translatorM102628b = Translator.INSTANCE.m102628b((String) it.next());
            if (translatorM102628b != null) {
                arrayList.add(translatorM102628b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final TranslatorsViewModelEffect m107957F(TranslatorsViewModelEvent translatorsViewModelEvent) {
        return new TranslatorsViewModelEffect.OpenBrowser(((TranslatorsViewModelEvent.OpenBrowser) translatorsViewModelEvent).getLink());
    }

    /* JADX INFO: renamed from: G */
    private final boolean m107958G(Translator translator) {
        return !m107956C().contains(translator);
    }

    /* JADX INFO: renamed from: H */
    private final void m107959H(SBKey key, Translator translator, TranslatorItem.Child item) {
        this.encrData.m108262r(key.m104991a(), translator.getId());
        item.setChecked(true);
    }

    /* JADX INFO: renamed from: I */
    private final void m107960I(final Translator translator) {
        m108183k(new Function0() { // from class: com.kursx.smartbook.settings.translators.vm.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslatorsViewModel.m107961J(translator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final TranslatorsViewModelEffect m107961J(Translator translator) {
        return new TranslatorsViewModelEffect.ShowStoreActivity(translator.getId());
    }

    /* JADX INFO: renamed from: K */
    private final void m107962K() {
        m108183k(new Function0() { // from class: com.kursx.smartbook.settings.translators.vm.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslatorsViewModel.m107963L();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final TranslatorsViewModelEffect m107963L() {
        return TranslatorsViewModelEffect.ShowStoreActivityForOffline.f117121a;
    }

    /* JADX INFO: renamed from: M */
    private final Translator m107964M(int position) {
        Object obj = this.items.get(position);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.translators.TranslatorItem.Child");
        return ((TranslatorItem.Child) obj).getTranslator();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0110  */
    /* JADX INFO: renamed from: u */
    private final void m107972u(List list) {
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        list.add(new TranslatorItem.Parent(0, ArraysKt.m150946M0(new String[]{this.stringResource.invoke(R.string.f117877u, new Object[0]), this.stringResource.invoke(R.string.f117655V6, new Object[0]), this.stringResource.invoke(R.string.f117794k6, new Object[0])}, null, null, null, 0, null, null, 63, null)));
        SBKey sBKey = new SBKey(ASCIISecrets.f117213a.m108134c(), null, 2, null);
        TextTranslator textTranslator = TextTranslator.Text;
        list.add(new TranslatorItem.Common(textTranslator, sBKey, m107958G(textTranslator), new TranslatorsViewModel$addAutoTranslators$1(this), null, 16, null));
        TextTranslator textTranslator2 = TextTranslator.Offline;
        list.add(new TranslatorItem.Common(textTranslator2, sBKey, m107958G(textTranslator2), new TranslatorsViewModel$addAutoTranslators$2(this), null, 16, null));
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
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
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$addAutoTranslators$$inlined$isSubscribed$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$addAutoTranslators$$inlined$isSubscribed$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$addAutoTranslators$$inlined$isSubscribed$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                        z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$addAutoTranslators$$inlined$isSubscribed$4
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
        if (z2) {
            for (TextTranslator textTranslator3 : Translator.INSTANCE.m102632f()) {
                list.add(new TranslatorItem.Common(textTranslator3, sBKey, m107958G(textTranslator3), new TranslatorsViewModel$addAutoTranslators$3$1(this), null, 16, null));
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m107973v(List list) {
        Translator.Companion companion = Translator.INSTANCE;
        Translator translatorM102628b = companion.m102628b(this.encrData.m108260p());
        Translator translatorM102628b2 = companion.m102628b(this.encrData.m108247A());
        LinkedHashSet<Translator> linkedHashSet = new LinkedHashSet();
        if (translatorM102628b != null) {
            linkedHashSet.add(translatorM102628b);
        }
        if (translatorM102628b2 != null && !CollectionsKt.m151126j0(companion.m102629c(), translatorM102628b2)) {
            linkedHashSet.add(translatorM102628b2);
        }
        linkedHashSet.add(WordTranslator.Reverso);
        linkedHashSet.addAll(companion.m102630d());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(linkedHashSet, 10));
        for (Translator translator : linkedHashSet) {
            arrayList.add(new TranslatorItem.Common(translator, new SBKey(ASCIISecrets.f117213a.m108148q(), null, 2, null), m107958G(translator), new TranslatorsViewModel$addPhraseTranslators$1$1(this), null, 16, null));
        }
        list.addAll(list.indexOf(this.phraseTranslatorsTitle) + 1, arrayList);
    }

    /* JADX INFO: renamed from: w */
    private final void m107974w(int position, boolean isChecked) {
        Translator translatorM107964M = m107964M(position);
        String strE0 = CollectionsKt.m151091E0(isChecked ? CollectionsKt.m151103Q0(m107956C(), translatorM107964M) : CollectionsKt.m151107U0(m107956C(), translatorM107964M), StringUtils.COMMA, null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.settings.translators.vm.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorsViewModel.m107975x((Translator) obj);
            }
        }, 30, null);
        Object obj = this.items.get(position);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.translators.TranslatorItem.Child");
        ((TranslatorItem.Child) obj).setChecked(isChecked);
        this.prefs.m104962y(KeyValue.INSTANCE.m104901a(), strE0);
        this.adapter.notifyItemChanged(position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final CharSequence m107975x(Translator it) {
        Intrinsics.m151744j(it, "it");
        return it.getId();
    }

    /* JADX WARN: Code duplicated, block: B:114:0x028f  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:146:0x033b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0399  */
    /* JADX WARN: Code duplicated, block: B:193:0x0444  */
    /* JADX WARN: Code duplicated, block: B:199:0x0457  */
    /* JADX WARN: Code duplicated, block: B:213:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:259:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:265:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:279:0x0619  */
    /* JADX WARN: Code duplicated, block: B:35:0x00da  */
    /* JADX WARN: Code duplicated, block: B:361:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:367:0x0803  */
    /* JADX WARN: Code duplicated, block: B:381:0x0855  */
    /* JADX WARN: Code duplicated, block: B:393:0x089c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:504:0x0b23  */
    /* JADX WARN: Code duplicated, block: B:536:0x0bdc  */
    /* JADX WARN: Code duplicated, block: B:542:0x0bef  */
    /* JADX WARN: Code duplicated, block: B:556:0x0c41  */
    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:571:0x0c8f  */
    /* JADX WARN: Code duplicated, block: B:600:0x0d40  */
    /* JADX WARN: Code duplicated, block: B:67:0x0186  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e4  */
    /* JADX INFO: renamed from: y */
    private final void m107976y(int position) {
        boolean zAfter;
        boolean z2;
        String str;
        String subscriptionEnd;
        String email;
        boolean zAfter2;
        boolean z3;
        boolean zAfter3;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd2;
        String email2;
        String subscriptionEnd3;
        String email3;
        boolean zAfter4;
        String subscriptionEnd4;
        String email4;
        boolean zAfter5;
        String subscriptionEnd5;
        String email5;
        boolean zAfter6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String subscriptionEnd6;
        String email6;
        boolean zAfter7;
        String subscriptionEnd7;
        String email7;
        boolean zAfter8;
        boolean z11;
        boolean z12;
        boolean z13;
        String subscriptionEnd8;
        String email8;
        boolean zAfter9;
        boolean z14;
        boolean z15;
        boolean z16;
        String subscriptionEnd9;
        String email9;
        boolean zAfter10;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        String subscriptionEnd10;
        String email10;
        boolean zAfter11;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        String subscriptionEnd11;
        String email11;
        Object obj = (TranslatorItem) this.items.get(position);
        if (obj instanceof TranslatorItem.Parent) {
            return;
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.translators.TranslatorItem.Child");
        TranslatorItem.Child child = (TranslatorItem.Child) obj;
        SBKey sbKey = child.getSbKey();
        final Translator translator = child.getTranslator();
        String strM104991a = child.getSbKey().m104991a();
        ASCIISecrets aSCIISecrets = ASCIISecrets.f117213a;
        String str2 = "email";
        boolean z25 = true;
        if (Intrinsics.m151739e(strM104991a, aSCIISecrets.m108157z())) {
            if (translator == WordTranslator.Reverso) {
                PurchasesChecker purchasesChecker = this.purchasesChecker;
                Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto = (UserDto) profile.getUser().getValue();
                if (userDto == null || (subscriptionEnd11 = userDto.getSubscriptionEnd()) == null) {
                    zAfter11 = false;
                } else {
                    try {
                        zAfter11 = DateTime.f117260a.m108210k(subscriptionEnd11).after(new Date());
                    } catch (NumberFormatException e3) {
                        UserDto userDto2 = (UserDto) profile.getUser().getValue();
                        if (userDto2 != null && (email11 = userDto2.getEmail()) != null) {
                            str2 = email11;
                        }
                        LoggerKt.m108355b(e3, str2);
                        zAfter11 = false;
                    }
                }
                if (zAfter11) {
                    z21 = true;
                } else {
                    final Product product = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z21 = true;
                    } else {
                        final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z21 = true;
                        } else {
                            final Product product3 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                z21 = true;
                            } else {
                                final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                            }
                        }
                    }
                }
                if (z21) {
                    z22 = true;
                } else {
                    final Product product5 = Product.PREMIUM;
                    Product product6 = Product.OFFLINE;
                    if (product5 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                        z23 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$5
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                            z23 = true;
                        } else {
                            final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$6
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
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                        }
                    }
                    if (z23) {
                        z22 = true;
                    } else {
                        final Product product7 = Product.REWORD_PREMIUM;
                        if (product7 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                            z24 = true;
                        } else {
                            final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$7
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                                z24 = true;
                            } else {
                                final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$8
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
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                            }
                        }
                        if (z24) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                    }
                }
                if (z22) {
                    m107959H(sbKey, translator, child);
                } else {
                    PurchasesChecker purchasesChecker2 = this.purchasesChecker;
                    final Product product8 = Product.REVERSO;
                    if (product8 != Product.OFFLINE || !purchasesChecker2.getRegionManager().m108431m()) {
                        final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$hasAccess$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue() && !((Boolean) purchasesChecker2.getSecretPrefs().m108259n(product8).invoke(purchasesChecker2)).booleanValue()) {
                            final Profile profile4 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$hasAccess$2
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                                    return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                                }
                            }.invoke(purchasesChecker2)).booleanValue()) {
                                z25 = false;
                            }
                        }
                    }
                    if (z25) {
                        m107959H(sbKey, translator, child);
                    } else {
                        m107960I(translator);
                    }
                }
            } else if (translator == WordTranslator.Oxford) {
                PurchasesChecker purchasesChecker3 = this.purchasesChecker;
                Profile profile5 = purchasesChecker3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto3 = (UserDto) profile5.getUser().getValue();
                if (userDto3 == null || (subscriptionEnd10 = userDto3.getSubscriptionEnd()) == null) {
                    zAfter10 = false;
                } else {
                    try {
                        zAfter10 = DateTime.f117260a.m108210k(subscriptionEnd10).after(new Date());
                    } catch (NumberFormatException e4) {
                        UserDto userDto4 = (UserDto) profile5.getUser().getValue();
                        if (userDto4 != null && (email10 = userDto4.getEmail()) != null) {
                            str2 = email10;
                        }
                        LoggerKt.m108355b(e4, str2);
                        zAfter10 = false;
                    }
                }
                if (zAfter10) {
                    z17 = true;
                } else {
                    final Product product9 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b8 = purchasesChecker3.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$9
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                            Intrinsics.m151744j(purchasesChecker4, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b8.getPreferences().m119168p(product9.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker3)).booleanValue()) {
                        z17 = true;
                    } else {
                        final Product product10 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b9 = purchasesChecker3.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$10
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                Intrinsics.m151744j(purchasesChecker4, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b9.getPreferences().m119168p(product10.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker3)).booleanValue()) {
                            z17 = true;
                        } else {
                            final Product product11 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b10 = purchasesChecker3.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$11
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                    Intrinsics.m151744j(purchasesChecker4, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b10.getPreferences().m119168p(product11.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker3)).booleanValue()) {
                                z17 = true;
                            } else {
                                final Product product12 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b11 = purchasesChecker3.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$12
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                        Intrinsics.m151744j(purchasesChecker4, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b11.getPreferences().m119168p(product12.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker3)).booleanValue()) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                            }
                        }
                    }
                }
                if (z17) {
                    z18 = true;
                } else {
                    final Product product13 = Product.PREMIUM;
                    Product product14 = Product.OFFLINE;
                    if (product13 == product14 && purchasesChecker3.getRegionManager().m108431m()) {
                        z19 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b12 = purchasesChecker3.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$13
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                Intrinsics.m151744j(purchasesChecker4, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b12.getPreferences().m119168p(product13.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker3)).booleanValue() || ((Boolean) purchasesChecker3.getSecretPrefs().m108259n(product13).invoke(purchasesChecker3)).booleanValue()) {
                            z19 = true;
                        } else {
                            final Profile profile6 = purchasesChecker3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$14
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker4, "<this>");
                                    UserDto userDto5 = (UserDto) profile6.getUser().getValue();
                                    return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product13.mo108386d()));
                                }
                            }.invoke(purchasesChecker3)).booleanValue()) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                        }
                    }
                    if (z19) {
                        z18 = true;
                    } else {
                        final Product product15 = Product.REWORD_PREMIUM;
                        if (product15 == product14 && purchasesChecker3.getRegionManager().m108431m()) {
                            z20 = true;
                        } else {
                            final EncrDataImpl encrDataImplMo108403b13 = purchasesChecker3.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$15
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                    Intrinsics.m151744j(purchasesChecker4, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b13.getPreferences().m119168p(product15.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker3)).booleanValue() || ((Boolean) purchasesChecker3.getSecretPrefs().m108259n(product15).invoke(purchasesChecker3)).booleanValue()) {
                                z20 = true;
                            } else {
                                final Profile profile7 = purchasesChecker3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$16
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker4, "<this>");
                                        UserDto userDto5 = (UserDto) profile7.getUser().getValue();
                                        return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product15.mo108386d()));
                                    }
                                }.invoke(purchasesChecker3)).booleanValue()) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                            }
                        }
                        if (z20) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                    }
                }
                if (z18) {
                    m107959H(sbKey, translator, child);
                } else {
                    PurchasesChecker purchasesChecker4 = this.purchasesChecker;
                    final Product product16 = Product.OXFORD;
                    if (product16 != Product.OFFLINE || !purchasesChecker4.getRegionManager().m108431m()) {
                        final EncrDataImpl encrDataImplMo108403b14 = purchasesChecker4.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$hasAccess$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                Intrinsics.m151744j(purchasesChecker5, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b14.getPreferences().m119168p(product16.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker4)).booleanValue() && !((Boolean) purchasesChecker4.getSecretPrefs().m108259n(product16).invoke(purchasesChecker4)).booleanValue()) {
                            final Profile profile8 = purchasesChecker4.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$hasAccess$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker5, "<this>");
                                    UserDto userDto5 = (UserDto) profile8.getUser().getValue();
                                    return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product16.mo108386d()));
                                }
                            }.invoke(purchasesChecker4)).booleanValue()) {
                                z25 = false;
                            }
                        }
                    }
                    if (z25) {
                        m107959H(sbKey, translator, child);
                    } else {
                        m107960I(translator);
                    }
                }
            } else if (translator == WordTranslator.GoogleWord) {
                PurchasesChecker purchasesChecker5 = this.purchasesChecker;
                Profile profile9 = purchasesChecker5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto5 = (UserDto) profile9.getUser().getValue();
                if (userDto5 == null || (subscriptionEnd9 = userDto5.getSubscriptionEnd()) == null) {
                    zAfter9 = false;
                } else {
                    try {
                        zAfter9 = DateTime.f117260a.m108210k(subscriptionEnd9).after(new Date());
                    } catch (NumberFormatException e5) {
                        UserDto userDto6 = (UserDto) profile9.getUser().getValue();
                        if (userDto6 != null && (email9 = userDto6.getEmail()) != null) {
                            str2 = email9;
                        }
                        LoggerKt.m108355b(e5, str2);
                        zAfter9 = false;
                    }
                }
                if (zAfter9) {
                    z14 = true;
                } else {
                    final Product product17 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b15 = purchasesChecker5.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$17
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                            Intrinsics.m151744j(purchasesChecker6, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b15.getPreferences().m119168p(product17.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker5)).booleanValue()) {
                        z14 = true;
                    } else {
                        final Product product18 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b16 = purchasesChecker5.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$18
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                Intrinsics.m151744j(purchasesChecker6, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b16.getPreferences().m119168p(product18.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker5)).booleanValue()) {
                            z14 = true;
                        } else {
                            final Product product19 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b17 = purchasesChecker5.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$19
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                    Intrinsics.m151744j(purchasesChecker6, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b17.getPreferences().m119168p(product19.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker5)).booleanValue()) {
                                z14 = true;
                            } else {
                                final Product product20 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b18 = purchasesChecker5.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$20
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                        Intrinsics.m151744j(purchasesChecker6, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b18.getPreferences().m119168p(product20.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker5)).booleanValue()) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                            }
                        }
                    }
                }
                if (!z14) {
                    final Product product21 = Product.PREMIUM;
                    Product product22 = Product.OFFLINE;
                    if (product21 == product22 && purchasesChecker5.getRegionManager().m108431m()) {
                        z15 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b19 = purchasesChecker5.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$21
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                Intrinsics.m151744j(purchasesChecker6, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b19.getPreferences().m119168p(product21.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker5)).booleanValue() || ((Boolean) purchasesChecker5.getSecretPrefs().m108259n(product21).invoke(purchasesChecker5)).booleanValue()) {
                            z15 = true;
                        } else {
                            final Profile profile10 = purchasesChecker5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$22
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker6, "<this>");
                                    UserDto userDto7 = (UserDto) profile10.getUser().getValue();
                                    return Boolean.valueOf((userDto7 == null || (purchases = userDto7.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product21.mo108386d()));
                                }
                            }.invoke(purchasesChecker5)).booleanValue()) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                        }
                    }
                    if (!z15) {
                        final Product product23 = Product.REWORD_PREMIUM;
                        if (product23 == product22 && purchasesChecker5.getRegionManager().m108431m()) {
                            z16 = true;
                        } else {
                            final EncrDataImpl encrDataImplMo108403b20 = purchasesChecker5.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$23
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                    Intrinsics.m151744j(purchasesChecker6, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b20.getPreferences().m119168p(product23.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker5)).booleanValue() || ((Boolean) purchasesChecker5.getSecretPrefs().m108259n(product23).invoke(purchasesChecker5)).booleanValue()) {
                                z16 = true;
                            } else {
                                final Profile profile11 = purchasesChecker5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$24
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker6, "<this>");
                                        UserDto userDto7 = (UserDto) profile11.getUser().getValue();
                                        return Boolean.valueOf((userDto7 == null || (purchases = userDto7.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product23.mo108386d()));
                                    }
                                }.invoke(purchasesChecker5)).booleanValue()) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                            }
                        }
                        if (!z16) {
                            z25 = false;
                        }
                    }
                }
                if (z25 || Intrinsics.m151739e(this.prefs.m104952n(), WordTranslator.GoogleWord.getId())) {
                    m107959H(sbKey, translator, child);
                } else {
                    m107960I(translator);
                }
            } else if (translator == WordTranslator.YandexWord) {
                PurchasesChecker purchasesChecker6 = this.purchasesChecker;
                Profile profile12 = purchasesChecker6.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto7 = (UserDto) profile12.getUser().getValue();
                if (userDto7 == null || (subscriptionEnd8 = userDto7.getSubscriptionEnd()) == null) {
                    zAfter8 = false;
                } else {
                    try {
                        zAfter8 = DateTime.f117260a.m108210k(subscriptionEnd8).after(new Date());
                    } catch (NumberFormatException e6) {
                        UserDto userDto8 = (UserDto) profile12.getUser().getValue();
                        if (userDto8 != null && (email8 = userDto8.getEmail()) != null) {
                            str2 = email8;
                        }
                        LoggerKt.m108355b(e6, str2);
                        zAfter8 = false;
                    }
                }
                if (zAfter8) {
                    z11 = true;
                } else {
                    final Product product24 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b21 = purchasesChecker6.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$25
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                            Intrinsics.m151744j(purchasesChecker7, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b21.getPreferences().m119168p(product24.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker6)).booleanValue()) {
                        z11 = true;
                    } else {
                        final Product product25 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b22 = purchasesChecker6.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$26
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                Intrinsics.m151744j(purchasesChecker7, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b22.getPreferences().m119168p(product25.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker6)).booleanValue()) {
                            z11 = true;
                        } else {
                            final Product product26 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b23 = purchasesChecker6.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$27
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                    Intrinsics.m151744j(purchasesChecker7, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b23.getPreferences().m119168p(product26.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker6)).booleanValue()) {
                                z11 = true;
                            } else {
                                final Product product27 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b24 = purchasesChecker6.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$28
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                        Intrinsics.m151744j(purchasesChecker7, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b24.getPreferences().m119168p(product27.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker6)).booleanValue()) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            }
                        }
                    }
                }
                if (!z11) {
                    final Product product28 = Product.PREMIUM;
                    Product product29 = Product.OFFLINE;
                    if (product28 == product29 && purchasesChecker6.getRegionManager().m108431m()) {
                        z12 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b25 = purchasesChecker6.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$29
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                Intrinsics.m151744j(purchasesChecker7, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b25.getPreferences().m119168p(product28.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker6)).booleanValue() || ((Boolean) purchasesChecker6.getSecretPrefs().m108259n(product28).invoke(purchasesChecker6)).booleanValue()) {
                            z12 = true;
                        } else {
                            final Profile profile13 = purchasesChecker6.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$30
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker7, "<this>");
                                    UserDto userDto9 = (UserDto) profile13.getUser().getValue();
                                    return Boolean.valueOf((userDto9 == null || (purchases = userDto9.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product28.mo108386d()));
                                }
                            }.invoke(purchasesChecker6)).booleanValue()) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        }
                    }
                    if (!z12) {
                        final Product product30 = Product.REWORD_PREMIUM;
                        if (product30 == product29 && purchasesChecker6.getRegionManager().m108431m()) {
                            z13 = true;
                        } else {
                            final EncrDataImpl encrDataImplMo108403b26 = purchasesChecker6.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$31
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                    Intrinsics.m151744j(purchasesChecker7, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b26.getPreferences().m119168p(product30.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker6)).booleanValue() || ((Boolean) purchasesChecker6.getSecretPrefs().m108259n(product30).invoke(purchasesChecker6)).booleanValue()) {
                                z13 = true;
                            } else {
                                final Profile profile14 = purchasesChecker6.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$32
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker7, "<this>");
                                        UserDto userDto9 = (UserDto) profile14.getUser().getValue();
                                        return Boolean.valueOf((userDto9 == null || (purchases = userDto9.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product30.mo108386d()));
                                    }
                                }.invoke(purchasesChecker6)).booleanValue()) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                            }
                        }
                        if (!z13) {
                            z25 = false;
                        }
                    }
                }
                if (z25 || Intrinsics.m151739e(this.prefs.m104952n(), WordTranslator.YandexWord.getId())) {
                    m107959H(sbKey, translator, child);
                } else {
                    m107960I(translator);
                }
            } else if (CollectionsKt.m151126j0(Translator.INSTANCE.m102630d(), translator)) {
                PurchasesChecker purchasesChecker7 = this.purchasesChecker;
                Profile profile15 = purchasesChecker7.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto9 = (UserDto) profile15.getUser().getValue();
                if (userDto9 == null || (subscriptionEnd7 = userDto9.getSubscriptionEnd()) == null) {
                    zAfter7 = false;
                } else {
                    try {
                        zAfter7 = DateTime.f117260a.m108210k(subscriptionEnd7).after(new Date());
                    } catch (NumberFormatException e7) {
                        UserDto userDto10 = (UserDto) profile15.getUser().getValue();
                        if (userDto10 != null && (email7 = userDto10.getEmail()) != null) {
                            str2 = email7;
                        }
                        LoggerKt.m108355b(e7, str2);
                        zAfter7 = false;
                    }
                }
                if (!zAfter7) {
                    final Product product31 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b27 = purchasesChecker7.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                            Intrinsics.m151744j(purchasesChecker8, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b27.getPreferences().m119168p(product31.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker7)).booleanValue()) {
                        final Product product32 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b28 = purchasesChecker7.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                Intrinsics.m151744j(purchasesChecker8, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b28.getPreferences().m119168p(product32.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker7)).booleanValue()) {
                            final Product product33 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b29 = purchasesChecker7.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                    Intrinsics.m151744j(purchasesChecker8, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b29.getPreferences().m119168p(product33.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker7)).booleanValue()) {
                                final Product product34 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b30 = purchasesChecker7.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                        Intrinsics.m151744j(purchasesChecker8, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b30.getPreferences().m119168p(product34.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker7)).booleanValue()) {
                                    z25 = false;
                                }
                            }
                        }
                    }
                }
                if (z25) {
                    m107959H(sbKey, translator, child);
                } else {
                    m107960I(translator);
                }
            }
        } else if (Intrinsics.m151739e(strM104991a, aSCIISecrets.m108153v())) {
            TextTranslator textTranslator = TextTranslator.Text;
            if (translator == textTranslator) {
                m107959H(sbKey, textTranslator, child);
            } else if (translator == TextTranslator.Offline) {
                PurchasesChecker purchasesChecker8 = this.purchasesChecker;
                Profile profile16 = purchasesChecker8.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto11 = (UserDto) profile16.getUser().getValue();
                if (userDto11 == null || (subscriptionEnd6 = userDto11.getSubscriptionEnd()) == null) {
                    zAfter6 = false;
                } else {
                    try {
                        zAfter6 = DateTime.f117260a.m108210k(subscriptionEnd6).after(new Date());
                    } catch (NumberFormatException e8) {
                        UserDto userDto12 = (UserDto) profile16.getUser().getValue();
                        if (userDto12 != null && (email6 = userDto12.getEmail()) != null) {
                            str2 = email6;
                        }
                        LoggerKt.m108355b(e8, str2);
                        zAfter6 = false;
                    }
                }
                if (zAfter6) {
                    z7 = true;
                } else {
                    final Product product35 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b31 = purchasesChecker8.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$33
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker9) {
                            Intrinsics.m151744j(purchasesChecker9, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b31.getPreferences().m119168p(product35.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker8)).booleanValue()) {
                        z7 = true;
                    } else {
                        final Product product36 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b32 = purchasesChecker8.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$34
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker9) {
                                Intrinsics.m151744j(purchasesChecker9, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b32.getPreferences().m119168p(product36.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker8)).booleanValue()) {
                            z7 = true;
                        } else {
                            final Product product37 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b33 = purchasesChecker8.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$35
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker9) {
                                    Intrinsics.m151744j(purchasesChecker9, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b33.getPreferences().m119168p(product37.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker8)).booleanValue()) {
                                z7 = true;
                            } else {
                                final Product product38 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b34 = purchasesChecker8.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$36
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker9) {
                                        Intrinsics.m151744j(purchasesChecker9, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b34.getPreferences().m119168p(product38.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker8)).booleanValue()) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                            }
                        }
                    }
                }
                if (z7) {
                    z8 = true;
                } else {
                    final Product product39 = Product.PREMIUM;
                    Product product40 = Product.OFFLINE;
                    if (product39 == product40 && purchasesChecker8.getRegionManager().m108431m()) {
                        z9 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b35 = purchasesChecker8.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$37
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker9) {
                                Intrinsics.m151744j(purchasesChecker9, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b35.getPreferences().m119168p(product39.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker8)).booleanValue() || ((Boolean) purchasesChecker8.getSecretPrefs().m108259n(product39).invoke(purchasesChecker8)).booleanValue()) {
                            z9 = true;
                        } else {
                            final Profile profile17 = purchasesChecker8.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$38
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker9) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker9, "<this>");
                                    UserDto userDto13 = (UserDto) profile17.getUser().getValue();
                                    return Boolean.valueOf((userDto13 == null || (purchases = userDto13.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product39.mo108386d()));
                                }
                            }.invoke(purchasesChecker8)).booleanValue()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                        }
                    }
                    if (z9) {
                        z8 = true;
                    } else {
                        final Product product41 = Product.REWORD_PREMIUM;
                        if (product41 == product40 && purchasesChecker8.getRegionManager().m108431m()) {
                            z10 = true;
                        } else {
                            final EncrDataImpl encrDataImplMo108403b36 = purchasesChecker8.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$39
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker9) {
                                    Intrinsics.m151744j(purchasesChecker9, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b36.getPreferences().m119168p(product41.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker8)).booleanValue() || ((Boolean) purchasesChecker8.getSecretPrefs().m108259n(product41).invoke(purchasesChecker8)).booleanValue()) {
                                z10 = true;
                            } else {
                                final Profile profile18 = purchasesChecker8.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$40
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker9) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker9, "<this>");
                                        UserDto userDto13 = (UserDto) profile18.getUser().getValue();
                                        return Boolean.valueOf((userDto13 == null || (purchases = userDto13.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product41.mo108386d()));
                                    }
                                }.invoke(purchasesChecker8)).booleanValue()) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            }
                        }
                        if (z10) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                    }
                }
                if (!z8) {
                    PurchasesChecker purchasesChecker9 = this.purchasesChecker;
                    final Product product42 = Product.OFFLINE;
                    if (!purchasesChecker9.getRegionManager().m108431m()) {
                        final EncrDataImpl encrDataImplMo108403b37 = purchasesChecker9.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$hasAccess$5
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker10) {
                                Intrinsics.m151744j(purchasesChecker10, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b37.getPreferences().m119168p(product42.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker9)).booleanValue() && !((Boolean) purchasesChecker9.getSecretPrefs().m108259n(product42).invoke(purchasesChecker9)).booleanValue()) {
                            final Profile profile19 = purchasesChecker9.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$hasAccess$6
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker10) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker10, "<this>");
                                    UserDto userDto13 = (UserDto) profile19.getUser().getValue();
                                    return Boolean.valueOf((userDto13 == null || (purchases = userDto13.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product42.mo108386d()));
                                }
                            }.invoke(purchasesChecker9)).booleanValue()) {
                                z25 = false;
                            }
                        }
                    }
                    if (!z25) {
                        m107962K();
                        return;
                    }
                }
                m107959H(sbKey, TextTranslator.Offline, child);
            } else if (translator == TextTranslator.GoogleText) {
                PurchasesChecker purchasesChecker10 = this.purchasesChecker;
                Profile profile20 = purchasesChecker10.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto13 = (UserDto) profile20.getUser().getValue();
                if (userDto13 == null || (subscriptionEnd5 = userDto13.getSubscriptionEnd()) == null) {
                    zAfter5 = false;
                } else {
                    try {
                        zAfter5 = DateTime.f117260a.m108210k(subscriptionEnd5).after(new Date());
                    } catch (NumberFormatException e9) {
                        UserDto userDto14 = (UserDto) profile20.getUser().getValue();
                        if (userDto14 != null && (email5 = userDto14.getEmail()) != null) {
                            str2 = email5;
                        }
                        LoggerKt.m108355b(e9, str2);
                        zAfter5 = false;
                    }
                }
                if (!zAfter5) {
                    final Product product43 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b38 = purchasesChecker10.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker11) {
                            Intrinsics.m151744j(purchasesChecker11, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b38.getPreferences().m119168p(product43.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker10)).booleanValue()) {
                        final Product product44 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b39 = purchasesChecker10.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$6
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker11) {
                                Intrinsics.m151744j(purchasesChecker11, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b39.getPreferences().m119168p(product44.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker10)).booleanValue()) {
                            final Product product45 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b40 = purchasesChecker10.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$7
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker11) {
                                    Intrinsics.m151744j(purchasesChecker11, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b40.getPreferences().m119168p(product45.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker10)).booleanValue()) {
                                final Product product46 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b41 = purchasesChecker10.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$8
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker11) {
                                        Intrinsics.m151744j(purchasesChecker11, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b41.getPreferences().m119168p(product46.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker10)).booleanValue()) {
                                    z25 = false;
                                }
                            }
                        }
                    }
                }
                if (!z25 && !this.prefs.m104949j(KeyValue.INSTANCE.m104903c())) {
                    m107960I(translator);
                    return;
                }
                m107959H(sbKey, TextTranslator.GoogleText, child);
            } else {
                PurchasesChecker purchasesChecker11 = this.purchasesChecker;
                Profile profile21 = purchasesChecker11.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto15 = (UserDto) profile21.getUser().getValue();
                if (userDto15 == null || (subscriptionEnd4 = userDto15.getSubscriptionEnd()) == null) {
                    zAfter4 = false;
                } else {
                    try {
                        zAfter4 = DateTime.f117260a.m108210k(subscriptionEnd4).after(new Date());
                    } catch (NumberFormatException e10) {
                        UserDto userDto16 = (UserDto) profile21.getUser().getValue();
                        if (userDto16 != null && (email4 = userDto16.getEmail()) != null) {
                            str2 = email4;
                        }
                        LoggerKt.m108355b(e10, str2);
                        zAfter4 = false;
                    }
                }
                if (!zAfter4) {
                    final Product product47 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b42 = purchasesChecker11.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$9
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker12) {
                            Intrinsics.m151744j(purchasesChecker12, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b42.getPreferences().m119168p(product47.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker11)).booleanValue()) {
                        final Product product48 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b43 = purchasesChecker11.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$10
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker12) {
                                Intrinsics.m151744j(purchasesChecker12, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b43.getPreferences().m119168p(product48.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker11)).booleanValue()) {
                            final Product product49 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b44 = purchasesChecker11.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$11
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker12) {
                                    Intrinsics.m151744j(purchasesChecker12, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b44.getPreferences().m119168p(product49.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker11)).booleanValue()) {
                                final Product product50 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b45 = purchasesChecker11.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$12
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker12) {
                                        Intrinsics.m151744j(purchasesChecker12, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b45.getPreferences().m119168p(product50.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker11)).booleanValue()) {
                                    z25 = false;
                                }
                            }
                        }
                    }
                }
                if (!z25) {
                    m107960I(translator);
                    return;
                }
                m107959H(sbKey, translator, child);
            }
            CollectionsKt.m151068M(this.items, new Function1() { // from class: com.kursx.smartbook.settings.translators.vm.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TranslatorsViewModel.m107977z((TranslatorItem) obj2));
                }
            });
            m107973v(this.items);
        } else if (Intrinsics.m151739e(strM104991a, aSCIISecrets.m108148q())) {
            PurchasesChecker purchasesChecker12 = this.purchasesChecker;
            Profile profile22 = purchasesChecker12.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto17 = (UserDto) profile22.getUser().getValue();
            if (userDto17 == null || (subscriptionEnd3 = userDto17.getSubscriptionEnd()) == null) {
                zAfter2 = false;
            } else {
                try {
                    zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd3).after(new Date());
                } catch (NumberFormatException e11) {
                    UserDto userDto18 = (UserDto) profile22.getUser().getValue();
                    if (userDto18 == null || (email3 = userDto18.getEmail()) == null) {
                        email3 = "email";
                    }
                    LoggerKt.m108355b(e11, email3);
                    zAfter2 = false;
                }
            }
            if (zAfter2) {
                z3 = true;
            } else {
                final Product product51 = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b46 = purchasesChecker12.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$13
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker13) {
                        Intrinsics.m151744j(purchasesChecker13, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b46.getPreferences().m119168p(product51.mo108387e(), false));
                    }
                }.invoke(purchasesChecker12)).booleanValue()) {
                    z3 = true;
                } else {
                    final Product product52 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b47 = purchasesChecker12.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$14
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker13) {
                            Intrinsics.m151744j(purchasesChecker13, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b47.getPreferences().m119168p(product52.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker12)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product53 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b48 = purchasesChecker12.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$15
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker13) {
                                Intrinsics.m151744j(purchasesChecker13, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b48.getPreferences().m119168p(product53.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker12)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product54 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b49 = purchasesChecker12.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$16
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker13) {
                                    Intrinsics.m151744j(purchasesChecker13, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b49.getPreferences().m119168p(product54.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker12)).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                }
            }
            if (z3 || Intrinsics.m151739e(translator.getId(), this.encrData.m108247A())) {
                m107959H(sbKey, translator, child);
            } else {
                if (translator == WordTranslator.Reverso) {
                    PurchasesChecker purchasesChecker13 = this.purchasesChecker;
                    Profile profile23 = purchasesChecker13.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto19 = (UserDto) profile23.getUser().getValue();
                    if (userDto19 == null || (subscriptionEnd2 = userDto19.getSubscriptionEnd()) == null) {
                        zAfter3 = false;
                    } else {
                        try {
                            zAfter3 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                        } catch (NumberFormatException e12) {
                            UserDto userDto20 = (UserDto) profile23.getUser().getValue();
                            if (userDto20 != null && (email2 = userDto20.getEmail()) != null) {
                                str2 = email2;
                            }
                            LoggerKt.m108355b(e12, str2);
                            zAfter3 = false;
                        }
                    }
                    if (zAfter3) {
                        z4 = true;
                    } else {
                        final Product product55 = Product.SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b50 = purchasesChecker13.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$41
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker14) {
                                Intrinsics.m151744j(purchasesChecker14, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b50.getPreferences().m119168p(product55.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker13)).booleanValue()) {
                            z4 = true;
                        } else {
                            final Product product56 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b51 = purchasesChecker13.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$42
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker14) {
                                    Intrinsics.m151744j(purchasesChecker14, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b51.getPreferences().m119168p(product56.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker13)).booleanValue()) {
                                z4 = true;
                            } else {
                                final Product product57 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl encrDataImplMo108403b52 = purchasesChecker13.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$43
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker14) {
                                        Intrinsics.m151744j(purchasesChecker14, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b52.getPreferences().m119168p(product57.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker13)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    final Product product58 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl encrDataImplMo108403b53 = purchasesChecker13.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$44
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker14) {
                                            Intrinsics.m151744j(purchasesChecker14, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b53.getPreferences().m119168p(product58.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker13)).booleanValue()) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                            }
                        }
                    }
                    if (!z4) {
                        final Product product59 = Product.PREMIUM;
                        Product product60 = Product.OFFLINE;
                        if (product59 == product60 && purchasesChecker13.getRegionManager().m108431m()) {
                            z5 = true;
                        } else {
                            final EncrDataImpl encrDataImplMo108403b54 = purchasesChecker13.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$45
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker14) {
                                    Intrinsics.m151744j(purchasesChecker14, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b54.getPreferences().m119168p(product59.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker13)).booleanValue() || ((Boolean) purchasesChecker13.getSecretPrefs().m108259n(product59).invoke(purchasesChecker13)).booleanValue()) {
                                z5 = true;
                            } else {
                                final Profile profile24 = purchasesChecker13.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$46
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker14) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker14, "<this>");
                                        UserDto userDto21 = (UserDto) profile24.getUser().getValue();
                                        return Boolean.valueOf((userDto21 == null || (purchases = userDto21.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product59.mo108386d()));
                                    }
                                }.invoke(purchasesChecker13)).booleanValue()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                            }
                        }
                        if (!z5) {
                            final Product product61 = Product.REWORD_PREMIUM;
                            if (product61 == product60 && purchasesChecker13.getRegionManager().m108431m()) {
                                z6 = true;
                            } else {
                                final EncrDataImpl encrDataImplMo108403b55 = purchasesChecker13.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$47
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker14) {
                                        Intrinsics.m151744j(purchasesChecker14, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b55.getPreferences().m119168p(product61.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker13)).booleanValue() || ((Boolean) purchasesChecker13.getSecretPrefs().m108259n(product61).invoke(purchasesChecker13)).booleanValue()) {
                                    z6 = true;
                                } else {
                                    final Profile profile25 = purchasesChecker13.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isPremium$48
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker14) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker14, "<this>");
                                            UserDto userDto21 = (UserDto) profile25.getUser().getValue();
                                            return Boolean.valueOf((userDto21 == null || (purchases = userDto21.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product61.mo108386d()));
                                        }
                                    }.invoke(purchasesChecker13)).booleanValue()) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                }
                            }
                            if (!z6) {
                                z25 = false;
                            }
                        }
                    }
                    if (z25) {
                        m107959H(sbKey, translator, child);
                    }
                }
                m107960I(translator);
            }
        } else {
            if (!Intrinsics.m151739e(strM104991a, aSCIISecrets.m108134c())) {
                throw new IllegalArgumentException(child.getSbKey().m104991a());
            }
            PurchasesChecker purchasesChecker14 = this.purchasesChecker;
            Profile profile26 = purchasesChecker14.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto21 = (UserDto) profile26.getUser().getValue();
            if (userDto21 == null || (subscriptionEnd = userDto21.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e13) {
                    UserDto userDto22 = (UserDto) profile26.getUser().getValue();
                    if (userDto22 != null && (email = userDto22.getEmail()) != null) {
                        str2 = email;
                    }
                    LoggerKt.m108355b(e13, str2);
                    zAfter = false;
                }
            }
            if (zAfter) {
                z2 = true;
            } else {
                final Product product62 = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b56 = purchasesChecker14.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$17
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker15) {
                        Intrinsics.m151744j(purchasesChecker15, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b56.getPreferences().m119168p(product62.mo108387e(), false));
                    }
                }.invoke(purchasesChecker14)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product63 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b57 = purchasesChecker14.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$18
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker15) {
                            Intrinsics.m151744j(purchasesChecker15, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b57.getPreferences().m119168p(product63.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker14)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product64 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b58 = purchasesChecker14.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$19
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker15) {
                                Intrinsics.m151744j(purchasesChecker15, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b58.getPreferences().m119168p(product64.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker14)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product65 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b59 = purchasesChecker14.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel$clickItem$$inlined$isSubscribed$20
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker15) {
                                    Intrinsics.m151744j(purchasesChecker15, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b59.getPreferences().m119168p(product65.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker14)).booleanValue()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                    }
                }
            }
            if (z2) {
                m107959H(sbKey, translator, child);
                CharSequence charSequence = (CharSequence) AutomaticTextTranslatorKt.m106029a(this.prefs, translator.getId()).m150682f();
                if (charSequence != null && charSequence.length() != 0) {
                    z25 = false;
                }
                if (z25) {
                    String strM108249d = this.encrData.m108249d();
                    if (Intrinsics.m151739e(strM108249d, TextTranslator.ChatGpt.getId())) {
                        str = "gpt-4o-mini";
                    } else if (Intrinsics.m151739e(strM108249d, TextTranslator.Claude.getId())) {
                        str = "claude-3-haiku-20240307";
                    } else {
                        str = Intrinsics.m151739e(strM108249d, TextTranslator.OpenRouter.getId()) ? "openai/gpt-4o-mini" : null;
                    }
                    if (str != null) {
                        AutomaticTextTranslatorKt.m106030b(this.prefs, translator.getId(), str);
                        Unit unit = Unit.f175455a;
                    }
                }
                m108183k(new Function0() { // from class: com.kursx.smartbook.settings.translators.vm.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TranslatorsViewModel.m107954A(translator);
                    }
                });
            } else {
                m108183k(new Function0() { // from class: com.kursx.smartbook.settings.translators.vm.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TranslatorsViewModel.m107955B();
                    }
                });
            }
        }
        this.adapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public static final boolean m107977z(TranslatorItem it) {
        SBKey sbKey;
        Intrinsics.m151744j(it, "it");
        String strM104991a = null;
        TranslatorItem.Child child = it instanceof TranslatorItem.Child ? (TranslatorItem.Child) it : null;
        if (child != null && (sbKey = child.getSbKey()) != null) {
            strM104991a = sbKey.m104991a();
        }
        return Intrinsics.m151739e(strM104991a, ASCIISecrets.f117213a.m108148q());
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    @Override // com.kursx.smartbook.shared.BaseViewModel
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo103456j(final TranslatorsViewModelEvent event) {
        Intrinsics.m151744j(event, "event");
        if (event instanceof TranslatorsViewModelEvent.OnClickItem) {
            m107976y(((TranslatorsViewModelEvent.OnClickItem) event).getCom.ironsource.v8.h.L java.lang.String());
            return;
        }
        if (event instanceof TranslatorsViewModelEvent.OnCheckItem) {
            TranslatorsViewModelEvent.OnCheckItem onCheckItem = (TranslatorsViewModelEvent.OnCheckItem) event;
            m107974w(onCheckItem.getCom.ironsource.v8.h.L java.lang.String(), onCheckItem.getChecked());
        } else {
            if (!(event instanceof TranslatorsViewModelEvent.OpenBrowser)) {
                throw new NoWhenBranchMatchedException();
            }
            m108183k(new Function0() { // from class: com.kursx.smartbook.settings.translators.vm.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TranslatorsViewModel.m107957F(event);
                }
            });
        }
    }
}
