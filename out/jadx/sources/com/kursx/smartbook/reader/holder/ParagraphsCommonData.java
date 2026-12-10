package com.kursx.smartbook.reader.holder;

import com.json.C13832nb;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.InterfacePreferences;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.reader.provider.translation.TxtOfflineTranslationProvider;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010#\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010%\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b$\u0010 R\u0017\u0010'\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b&\u0010 R\u0017\u0010(\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b\u001d\u0010 R\u0017\u0010*\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b\u0011\u0010 R\u0017\u0010,\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b\r\u0010 R\u0017\u0010.\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b\u0019\u0010 R\u0017\u00100\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b\u0015\u0010 R\u0017\u00102\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b1\u0010\u001e\u001a\u0004\b)\u0010 ¨\u00063"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lcom/kursx/smartbook/shared/ABTesting;", "settings", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "chapterTranslationProvider", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/book/ChapterModel;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "a", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "pronunciationPreferences", "Lcom/kursx/smartbook/prefs/InterfacePreferences;", "c", "Lcom/kursx/smartbook/prefs/InterfacePreferences;", "interfacePreferences", "Lcom/kursx/smartbook/prefs/AdvancedPreferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/prefs/AdvancedPreferences;", "advancedPreferences", "", "e", "Z", "f", "()Z", "isAutoTranslationEnabled", "g", "isEmphasisesEnabled", "h", "isPlayEnabled", "i", "isPlayTranslationEnabled", "translationReplaceMode", "j", "hasBottomSpace", CampaignEx.JSON_KEY_AD_K, "hasBottomPanel", "l", "hasTranslationInText", "m", "hasParagraphIndent", C13832nb.f102296q, "isTranslateButtonHidden", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ParagraphsCommonData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BookEntity bookEntity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PronunciationPreferences pronunciationPreferences;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InterfacePreferences interfacePreferences;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AdvancedPreferences advancedPreferences;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean isAutoTranslationEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isEmphasisesEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean isPlayEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean isPlayTranslationEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final boolean translationReplaceMode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final boolean hasBottomSpace;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean hasBottomPanel;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean hasTranslationInText;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean hasParagraphIndent;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final boolean isTranslateButtonHidden;

    /* JADX WARN: Code duplicated, block: B:29:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:45:0x0126  */
    public ParagraphsCommonData(Preferences prefs, ChapterModel chapterModel, ABTesting settings, ChapterTranslationProvider chapterTranslationProvider) {
        boolean z2;
        boolean zAfter;
        boolean z3;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(chapterModel, "chapterModel");
        Intrinsics.m151744j(settings, "settings");
        Intrinsics.m151744j(chapterTranslationProvider, "chapterTranslationProvider");
        BookEntity bookEntity = chapterModel.getBookEntity();
        this.bookEntity = bookEntity;
        this.pronunciationPreferences = new PronunciationPreferences(prefs, bookEntity.getFilename());
        this.interfacePreferences = new InterfacePreferences(prefs, bookEntity.getFilename());
        this.advancedPreferences = new AdvancedPreferences(prefs, bookEntity.getFilename());
        if (prefs.m104950k(SBKey.SETTINGS_AUTO_TRANSLATE.f112674c.m104992b(bookEntity.getFilename()), false)) {
            PurchasesChecker purchasesChecker = settings.getPurchasesChecker();
            Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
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
            if (zAfter) {
                z3 = true;
            } else {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.holder.ParagraphsCommonData$special$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z3 = true;
                } else {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.holder.ParagraphsCommonData$special$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.holder.ParagraphsCommonData$special$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.holder.ParagraphsCommonData$special$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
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
            if (!z3) {
                BookEntity bookEntity2 = this.bookEntity;
                if (!((bookEntity2.m101674G() || bookEntity2.m101675H()) && Intrinsics.m151739e(bookEntity2.m101721z(), prefs.m104959v())) && (!this.bookEntity.m101676I() || !(chapterTranslationProvider instanceof TxtOfflineTranslationProvider))) {
                    z2 = false;
                }
            }
            z2 = true;
        } else {
            z2 = false;
        }
        this.isAutoTranslationEnabled = z2;
        this.isEmphasisesEnabled = prefs.m104950k(SBKey.EMPHASISES.f112594c.m104992b(this.bookEntity.getFilename()), false);
        this.isPlayEnabled = this.pronunciationPreferences.m104973d(Boolean.valueOf(chapterModel.m101405g()));
        this.isPlayTranslationEnabled = this.pronunciationPreferences.m104974e();
        this.translationReplaceMode = this.advancedPreferences.m104866j();
        KeyValue.Companion companion = KeyValue.INSTANCE;
        this.hasBottomSpace = prefs.m104949j(companion.m104916p());
        this.hasBottomPanel = !prefs.m104949j(companion.m104920t());
        this.hasTranslationInText = this.advancedPreferences.m104865i();
        this.hasParagraphIndent = prefs.m104949j(companion.m104917q());
        this.isTranslateButtonHidden = this.interfacePreferences.m104873d();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getHasBottomPanel() {
        return this.hasBottomPanel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getHasBottomSpace() {
        return this.hasBottomSpace;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getHasParagraphIndent() {
        return this.hasParagraphIndent;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getHasTranslationInText() {
        return this.hasTranslationInText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getTranslationReplaceMode() {
        return this.translationReplaceMode;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsAutoTranslationEnabled() {
        return this.isAutoTranslationEnabled;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsEmphasisesEnabled() {
        return this.isEmphasisesEnabled;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsPlayEnabled() {
        return this.isPlayEnabled;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsPlayTranslationEnabled() {
        return this.isPlayTranslationEnabled;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsTranslateButtonHidden() {
        return this.isTranslateButtonHidden;
    }
}
