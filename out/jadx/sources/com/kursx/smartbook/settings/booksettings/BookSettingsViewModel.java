package com.kursx.smartbook.settings.booksettings;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.SavedStateHandle;
import com.json.C13474fc;
import com.json.C13832nb;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.InterfacePreferences;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.provider.translation.TxtOfflineTranslator;
import com.kursx.smartbook.reader.provider.translation.XmlOfflineTranslator;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel;
import com.kursx.smartbook.settings.p222vm.BaseSettingsViewModel;
import com.kursx.smartbook.settings.p222vm.effect.BookSettingsEffect;
import com.kursx.smartbook.settings.p222vm.event.BookSettingsEvent;
import com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel;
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
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001VBU\b\u0007\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J}\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\"0%2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\"H\u0014¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u0018H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\"2\u0006\u00102\u001a\u00020\u0002H\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010KR\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006W"}, m150671d2 = {"Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel;", "Lcom/kursx/smartbook/settings/vm/BaseSettingsViewModel;", "Lcom/kursx/smartbook/settings/vm/event/BookSettingsEvent;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "adapter", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "questionLinks", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/shared/QuestionLinksImpl;Lcom/kursx/smartbook/db/DatabaseHelper;Landroidx/lifecycle/SavedStateHandle;)V", "", C13474fc.c.f100190b, "Lcom/kursx/smartbook/entities/Direction;", "direction", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "Lcom/kursx/smartbook/prefs/KeyValue;", "", "autoTranslateKey", "Lkotlin/Function0;", "", "initSettings", "storeCallback", "Lkotlin/Function1;", "N", "(Lcom/kursx/smartbook/shared/PurchasesChecker;Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/common/files/FilesManager;Landroid/content/Context;Lcom/kursx/smartbook/prefs/KeyValue;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function1;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/settings/adapter/SettingItem;", "Lkotlin/collections/ArrayList;", "P", "()Ljava/util/ArrayList;", "t", "()V", "link", "s", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_EVENT, "Y", "(Lcom/kursx/smartbook/settings/vm/event/BookSettingsEvent;)V", "i", "Landroid/content/Context;", "j", "Lcom/kursx/smartbook/shared/PurchasesChecker;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/StringResource;", "l", "Lcom/kursx/smartbook/prefs/Preferences;", "m", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", C13832nb.f102296q, "Lcom/kursx/smartbook/common/files/FilesManager;", "o", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", TtmlNode.TAG_P, "Landroidx/lifecycle/SavedStateHandle;", CampaignEx.JSON_KEY_AD_Q, "Ljava/lang/String;", "r", "Z", "isTranslatable", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "pronunciationPreferences", "Lcom/kursx/smartbook/prefs/InterfacePreferences;", "Lcom/kursx/smartbook/prefs/InterfacePreferences;", "interfacePreferences", "Lcom/kursx/smartbook/prefs/AdvancedPreferences;", "u", "Lcom/kursx/smartbook/prefs/AdvancedPreferences;", "advancedPreferences", "v", "Lcom/kursx/smartbook/db/table/BookEntity;", "Factory", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookSettingsViewModel extends BaseSettingsViewModel<BookSettingsEvent, BookSettingsEffect> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final SettingsAdapter adapter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final QuestionLinksImpl questionLinks;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final SavedStateHandle savedStateHandle;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final String fileName;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final boolean isTranslatable;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final PronunciationPreferences pronunciationPreferences;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final InterfacePreferences interfacePreferences;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final AdvancedPreferences advancedPreferences;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final BookEntity book;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel$Factory;", "Lcom/kursx/smartbook/shared/AssistedSavedStateViewModelFactory;", "Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "a", "(Landroidx/lifecycle/SavedStateHandle;)Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public interface Factory extends AssistedSavedStateViewModelFactory<BookSettingsViewModel> {
        @Override // com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory
        /* JADX INFO: renamed from: a */
        BookSettingsViewModel mo99540a(SavedStateHandle savedStateHandle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookSettingsViewModel(Context context, PurchasesChecker purchasesChecker, StringResource stringResource, Preferences prefs, SettingsAdapter adapter, FilesManager filesManager, QuestionLinksImpl questionLinks, DatabaseHelper dbHelper, SavedStateHandle savedStateHandle) {
        super(prefs, adapter);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(questionLinks, "questionLinks");
        Intrinsics.m151744j(dbHelper, "dbHelper");
        Intrinsics.m151744j(savedStateHandle, "savedStateHandle");
        this.context = context;
        this.purchasesChecker = purchasesChecker;
        this.stringResource = stringResource;
        this.prefs = prefs;
        this.adapter = adapter;
        this.filesManager = filesManager;
        this.questionLinks = questionLinks;
        this.savedStateHandle = savedStateHandle;
        Object objM31433f = savedStateHandle.m31433f("FILE_NAME");
        Intrinsics.m151741g(objM31433f);
        String str = (String) objM31433f;
        this.fileName = str;
        Object objM31433f2 = savedStateHandle.m31433f("IS_TRANSLATABLE");
        Intrinsics.m151741g(objM31433f2);
        this.isTranslatable = ((Boolean) objM31433f2).booleanValue();
        this.pronunciationPreferences = new PronunciationPreferences(prefs, str);
        this.interfacePreferences = new InterfacePreferences(prefs, str);
        this.advancedPreferences = new AdvancedPreferences(prefs, str);
        BookEntity bookEntityMo101436b = dbHelper.getBooksDao().mo101436b(str);
        Intrinsics.m151741g(bookEntityMo101436b);
        this.book = bookEntityMo101436b;
        mo107007t();
    }

    /* JADX INFO: renamed from: N */
    private final Function1 m107135N(final PurchasesChecker purchasesChecker, final String fileName, final Direction direction, final Preferences prefs, final BookEntity book, final FilesManager filesManager, final Context context, final KeyValue autoTranslateKey, final Function0 initSettings, final Function0 storeCallback) {
        return new Function1() { // from class: com.kursx.smartbook.settings.booksettings.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookSettingsViewModel.m107136O(fileName, direction, prefs, book, filesManager, context, purchasesChecker, autoTranslateKey, initSettings, storeCallback, ((Boolean) obj).booleanValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Unit m107136O(String str, Direction direction, Preferences preferences, BookEntity bookEntity, FilesManager filesManager, Context context, PurchasesChecker purchasesChecker, KeyValue keyValue, Function0 function0, Function0 function1, boolean z2) {
        boolean zAfter;
        String subscriptionEnd;
        String email;
        boolean z3 = true;
        boolean z4 = StringExtensionsKt.m108763b(str, FileExtension.SB, FileExtension.SB2) && Intrinsics.m151739e(direction.getTo(), preferences.m104959v());
        boolean z5 = StringExtensionsKt.m108763b(str, FileExtension.FB2, FileExtension.EPUB) && new XmlOfflineTranslator(bookEntity, filesManager, context).getIsUseOffline();
        if (z2) {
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
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$autoTranslationCallback$lambda$7$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$autoTranslationCallback$lambda$7$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$autoTranslationCallback$lambda$7$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$autoTranslationCallback$lambda$7$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                z3 = false;
                            }
                        }
                    }
                }
            }
            if (!z3 && !z4 && !z5) {
                preferences.m104963z(keyValue, false);
                function0.invoke();
                function1.invoke();
            }
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0154  */
    /* JADX WARN: Code duplicated, block: B:89:0x03cf  */
    /* JADX INFO: renamed from: P */
    private final ArrayList m107137P() {
        boolean zAfter;
        boolean z2;
        String string;
        KeyValue keyValue;
        ArrayList arrayList;
        boolean zAfter2;
        boolean z3;
        String subscriptionEnd;
        String email;
        String subscriptionEnd2;
        String email2;
        boolean z4 = true;
        String language = this.book.getLanguage();
        String translation = this.book.getTranslation();
        if (translation == null) {
            translation = this.prefs.m104959v();
        }
        Direction direction = new Direction(language, translation);
        ArrayList arrayList2 = new ArrayList();
        SBKey sBKeyM104992b = SBKey.SETTINGS_REVERSE_READING.f112698c.m104992b(this.fileName);
        Boolean bool = Boolean.FALSE;
        KeyValue keyValue2 = new KeyValue(sBKeyM104992b, bool);
        KeyValue keyValue3 = new KeyValue(SBKey.ONLINE_TRANSLATOR.f112637c.m104992b(this.fileName), bool);
        final KeyValue keyValue4 = new KeyValue(SBKey.SETTINGS_AUTO_TRANSLATE.f112674c.m104992b(this.fileName), bool);
        final Function1 function1M107135N = m107135N(this.purchasesChecker, this.fileName, direction, this.prefs, this.book, this.filesManager, this.context, keyValue4, new BookSettingsViewModel$getSettings$autoTranslationCallback$1(this), new Function0() { // from class: com.kursx.smartbook.settings.booksettings.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookSettingsViewModel.m107144W(this.f116005b);
            }
        });
        SettingItem.Switch r2 = new SettingItem.Switch(keyValue3, this.prefs.m104949j(keyValue3), R.string.f117617R4, com.kursx.smartbook.settings.R.string.f115451a, new Function1() { // from class: com.kursx.smartbook.settings.booksettings.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookSettingsViewModel.m107138Q(this.f116006b, keyValue4, ((Boolean) obj).booleanValue());
            }
        }, null, null, null, new BookSettingsViewModel$getSettings$onlineTranslator$2(this), 224, null);
        boolean zM104949j = this.prefs.m104949j(keyValue4);
        int i3 = R.string.f117877u;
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
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$getSettings$$inlined$isSubscribed$1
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
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$getSettings$$inlined$isSubscribed$2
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
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$getSettings$$inlined$isSubscribed$3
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
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$getSettings$$inlined$isSubscribed$4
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
            String string2 = this.context.getString(R.string.f117538I6, "");
            Intrinsics.m151743i(string2, "getString(...)");
            string = StringsKt.m157963J(string2, " ()", "", false, 4, null);
        } else {
            Context context = this.context;
            string = context.getString(R.string.f117538I6, context.getString(R.string.f117878u0));
            Intrinsics.m151741g(string);
        }
        SettingItem.Switch r4 = new SettingItem.Switch(keyValue4, zM104949j, i3, 0, new Function1() { // from class: com.kursx.smartbook.settings.booksettings.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookSettingsViewModel.m107139R(function1M107135N, ((Boolean) obj).booleanValue());
            }
        }, string, this.questionLinks.mo101049a("auto_translation"), null, new BookSettingsViewModel$getSettings$autoTranslate$1(this), 136, null);
        SettingItem.Switch r5 = new SettingItem.Switch(keyValue4, this.prefs.m104949j(keyValue4), R.string.f117877u, R.string.f117886v, new Function1() { // from class: com.kursx.smartbook.settings.booksettings.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookSettingsViewModel.m107140S(function1M107135N, ((Boolean) obj).booleanValue());
            }
        }, null, this.questionLinks.mo101049a("auto_translation"), null, new BookSettingsViewModel$getSettings$offlineAutoTranslate$1(this), 160, null);
        if (StringExtensionsKt.m108763b(this.fileName, FileExtension.SB, FileExtension.SB2)) {
            keyValue = keyValue2;
            SettingItem.Switch r3 = new SettingItem.Switch(keyValue, this.prefs.m104949j(keyValue), R.string.f117609Q5, com.kursx.smartbook.settings.R.string.f115452b, new Function1() { // from class: com.kursx.smartbook.settings.booksettings.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookSettingsViewModel.m107141T(this.f116010b, ((Boolean) obj).booleanValue());
                }
            }, null, null, null, new BookSettingsViewModel$getSettings$reverseTranslation$2(this), 224, null);
            if (!this.prefs.m104949j(keyValue)) {
                arrayList = arrayList2;
                if (Intrinsics.m151739e(direction.getTo(), this.prefs.m104959v())) {
                    arrayList.add(r2);
                }
            } else if (Intrinsics.m151739e(direction.getFrom(), this.prefs.m104959v())) {
                arrayList = arrayList2;
                arrayList.add(r2);
            } else {
                arrayList = arrayList2;
            }
            if (!Intrinsics.m151739e(this.prefs.m104959v(), direction.getTo()) || this.prefs.m104949j(keyValue3)) {
                arrayList.add(r4);
            } else {
                arrayList.add(r3);
                arrayList.add(r5);
            }
        } else {
            keyValue = keyValue2;
            arrayList = arrayList2;
            String str2 = this.fileName;
            FileExtension fileExtension = FileExtension.FB2;
            FileExtension fileExtension2 = FileExtension.EPUB;
            if (StringExtensionsKt.m108763b(str2, fileExtension, fileExtension2)) {
                arrayList.add(r4);
                KeyValue keyValue5 = new KeyValue(SBKey.SETTINGS_DISABLE_FB2_DIVIDING.f112683c.m104992b(this.fileName), Boolean.FALSE);
                if (StringExtensionsKt.m108763b(this.fileName, fileExtension)) {
                    arrayList.add(new SettingItem.Switch(keyValue5, this.prefs.m104949j(keyValue5), R.string.f117671X4, R.string.f117680Y4, null, null, null, null, new BookSettingsViewModel$getSettings$1(this), PsExtractor.VIDEO_STREAM_MASK, null));
                } else if (StringExtensionsKt.m108763b(this.fileName, fileExtension2)) {
                    arrayList.add(new SettingItem.Switch(keyValue5, this.prefs.m104949j(keyValue5), R.string.f117671X4, R.string.f117689Z4, null, null, null, null, new BookSettingsViewModel$getSettings$2(this), PsExtractor.VIDEO_STREAM_MASK, null));
                }
            } else if (StringExtensionsKt.m108763b(this.fileName, FileExtension.TXT)) {
                PurchasesChecker purchasesChecker2 = this.purchasesChecker;
                Profile profile2 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                if (userDto3 == null || (subscriptionEnd = userDto3.getSubscriptionEnd()) == null) {
                    zAfter2 = false;
                } else {
                    try {
                        zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                    } catch (NumberFormatException e4) {
                        UserDto userDto4 = (UserDto) profile2.getUser().getValue();
                        if (userDto4 != null && (email = userDto4.getEmail()) != null) {
                            str = email;
                        }
                        LoggerKt.m108355b(e4, str);
                        zAfter2 = false;
                    }
                }
                if (zAfter2) {
                    z3 = true;
                } else {
                    final Product product5 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$getSettings$$inlined$isSubscribed$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product6 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$getSettings$$inlined$isSubscribed$6
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product6.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product7 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$getSettings$$inlined$isSubscribed$7
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product7.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker2)).booleanValue()) {
                                z3 = true;
                            } else {
                                final Product product8 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b8 = purchasesChecker2.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel$getSettings$$inlined$isSubscribed$8
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b8.getPreferences().m119168p(product8.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker2)).booleanValue()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        }
                    }
                }
                if (z3) {
                    arrayList.add(r4);
                } else {
                    Iterator it = this.book.m101703f().m108830c().iterator();
                    Intrinsics.m151743i(it, "iterator(...)");
                    while (it.hasNext()) {
                        Object next = it.next();
                        Intrinsics.m151743i(next, "next(...)");
                        BookEntity bookEntity = this.book;
                        StringUtil stringUtil = StringUtil.f107087a;
                        String chapterPath = ((ChapterConfig) next).getChapterPath();
                        Intrinsics.m151741g(chapterPath);
                        if (!new TxtOfflineTranslator(bookEntity, stringUtil.m101067j(chapterPath), this.filesManager).getOfflineExists()) {
                            z4 = false;
                            break;
                        }
                    }
                    if (z4) {
                        arrayList.add(r5);
                    }
                }
            }
        }
        if (Intrinsics.m151739e(direction.getFrom(), "ru") || (Intrinsics.m151739e(direction.getTo(), "ru") && this.prefs.m104949j(keyValue))) {
            SBKey sBKeyM104992b2 = SBKey.EMPHASISES.f112594c.m104992b(this.fileName);
            Boolean bool2 = Boolean.FALSE;
            arrayList.add(new SettingItem.Switch(new KeyValue(sBKeyM104992b2, bool2), this.prefs.m104949j(new KeyValue(sBKeyM104992b2, bool2)), R.string.f117550K0, 0, new Function1() { // from class: com.kursx.smartbook.settings.booksettings.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookSettingsViewModel.m107142U(this.f115989b, ((Boolean) obj).booleanValue());
                }
            }, null, null, null, new BookSettingsViewModel$getSettings$3(this), 232, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final Unit m107138Q(BookSettingsViewModel bookSettingsViewModel, KeyValue keyValue, boolean z2) {
        if (z2) {
            bookSettingsViewModel.prefs.m104963z(keyValue, false);
        }
        bookSettingsViewModel.mo107007t();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Unit m107139R(Function1 function1, boolean z2) {
        function1.invoke(Boolean.valueOf(z2));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final Unit m107140S(Function1 function1, boolean z2) {
        function1.invoke(Boolean.valueOf(z2));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final Unit m107141T(BookSettingsViewModel bookSettingsViewModel, boolean z2) {
        bookSettingsViewModel.mo107007t();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final Unit m107142U(final BookSettingsViewModel bookSettingsViewModel, boolean z2) {
        bookSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.booksettings.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookSettingsViewModel.m107143V(this.f116000b);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final BookSettingsEffect m107143V(BookSettingsViewModel bookSettingsViewModel) {
        return new BookSettingsEffect.OpenEmphasisManager(bookSettingsViewModel.book);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final Unit m107144W(BookSettingsViewModel bookSettingsViewModel) {
        bookSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.booksettings.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookSettingsViewModel.m107145X();
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final BookSettingsEffect m107145X() {
        return new BookSettingsEffect.OpenStore("AUTO_TRANSLATION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final BookSettingsEffect m107146Z(String str) {
        return new BookSettingsEffect.OpenLink(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final Unit m107147a0(BookSettingsViewModel bookSettingsViewModel) {
        bookSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.booksettings.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookSettingsViewModel.m107148b0();
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final BookSettingsEffect m107148b0() {
        return BookSettingsEffect.OpenAppSettings.f117155a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final Unit m107149c0(final BookSettingsViewModel bookSettingsViewModel) {
        bookSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.booksettings.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookSettingsViewModel.m107150d0(this.f116004b);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final BookSettingsEffect m107150d0(BookSettingsViewModel bookSettingsViewModel) {
        return new BookSettingsEffect.ShowOfflineDialog(bookSettingsViewModel.fileName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final Unit m107151e0(BookSettingsViewModel bookSettingsViewModel) {
        bookSettingsViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.booksettings.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookSettingsViewModel.m107152f0();
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final BookSettingsEffect m107152f0() {
        return new BookSettingsEffect.OpenStore("AUTO_PRONUNCIATION");
    }

    @Override // com.kursx.smartbook.shared.BaseViewModel
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void mo103456j(BookSettingsEvent event) {
        Intrinsics.m151744j(event, "event");
    }

    @Override // com.kursx.smartbook.settings.p222vm.BaseSettingsViewModel
    /* JADX INFO: renamed from: s */
    protected void mo107006s(final String link) {
        Intrinsics.m151744j(link, "link");
        m108183k(new Function0() { // from class: com.kursx.smartbook.settings.booksettings.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookSettingsViewModel.m107146Z(link);
            }
        });
    }

    @Override // com.kursx.smartbook.settings.p222vm.BaseSettingsViewModel
    /* JADX INFO: renamed from: t */
    protected void mo107007t() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SettingItem.Space(4));
        arrayList.add(new SettingItem.Button(R.string.f117743f0, Integer.valueOf(com.kursx.smartbook.res.R.drawable.f114244d), null, Integer.valueOf(DisplayManager.f117298a.m108240b(18)), null, new Function0() { // from class: com.kursx.smartbook.settings.booksettings.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookSettingsViewModel.m107147a0(this.f115988b);
            }
        }, 20, null));
        String language = this.book.getLanguage();
        String translation = this.book.getTranslation();
        if (translation == null) {
            translation = this.prefs.m104959v();
        }
        if (!Intrinsics.m151739e(new Direction(language, translation).getFrom(), this.prefs.m104959v()) && !this.prefs.m104949j(new KeyValue(SBKey.SETTINGS_REVERSE_READING.f112698c.m104992b(this.fileName), Boolean.FALSE))) {
            arrayList.add(new SettingItem.Button(R.string.f117590O4, Integer.valueOf(com.kursx.smartbook.res.R.drawable.f114263w), null, null, null, new Function0() { // from class: com.kursx.smartbook.settings.booksettings.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookSettingsViewModel.m107149c0(this.f116001b);
                }
            }, 28, null));
        }
        arrayList.add(new SettingItem.Title(R.string.f117640U0));
        arrayList.addAll(m107137P());
        AdvancedSettingsViewModel.INSTANCE.m107010b(arrayList, this.advancedPreferences, this.questionLinks, this.prefs, this.stringResource, new BookSettingsViewModel$refresh$3(this));
        arrayList.add(new SettingItem.Title(R.string.f117785j6));
        PronunciationSettingsViewModel.INSTANCE.m107384g(Boolean.valueOf(this.isTranslatable), this.stringResource, this.purchasesChecker, this.questionLinks, arrayList, this.pronunciationPreferences, this.prefs, new BookSettingsViewModel$refresh$4(this), new Function0() { // from class: com.kursx.smartbook.settings.booksettings.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookSettingsViewModel.m107151e0(this.f116002b);
            }
        }, new BookSettingsViewModel$refresh$6(this));
        arrayList.add(new SettingItem.Title(R.string.f117749f6));
        arrayList.add(new SettingItem.Switch(this.advancedPreferences.m104868n(), this.advancedPreferences.m104866j(), R.string.f117555K5, 0, null, null, this.questionLinks.mo101049a("translation_replace"), null, new BookSettingsViewModel$refresh$7(this), 184, null));
        arrayList.add(new SettingItem.Switch(this.advancedPreferences.m104867m(), this.advancedPreferences.m104865i(), R.string.f117921y7, 0, null, null, this.questionLinks.mo101049a("translation_in_text"), null, new BookSettingsViewModel$refresh$8(this), 184, null));
        arrayList.add(new SettingItem.Switch(this.interfacePreferences.m104870a(), this.interfacePreferences.m104873d(), R.string.f117807m1, 0, null, null, null, null, new BookSettingsViewModel$refresh$9(this), 248, null));
        arrayList.add(new SettingItem.Switch(this.interfacePreferences.m104871b(), this.interfacePreferences.m104872c(), R.string.f117748f5, 0, null, null, null, null, new BookSettingsViewModel$refresh$10(this), 248, null));
        this.adapter.m106868y(arrayList);
    }
}
