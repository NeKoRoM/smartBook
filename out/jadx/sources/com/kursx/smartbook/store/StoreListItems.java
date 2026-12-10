package com.kursx.smartbook.store;

import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.DirectionsController;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreListItems;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "questionLinks", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/common/files/DirectoriesManager;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/QuestionLinksImpl;)V", "", "selectedProductId", "", "Lcom/kursx/smartbook/store/StoreItem;", "c", "(Ljava/lang/String;)Ljava/util/List;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/StringResource;", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "e", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "Lcom/kursx/smartbook/store/StoreItem$SubTitle;", "g", "Lcom/kursx/smartbook/store/StoreItem$SubTitle;", "features", "h", "wordTranslators", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StoreListItems {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final QuestionLinksImpl questionLinks;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final StoreItem.SubTitle features;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final StoreItem.SubTitle wordTranslators;

    public StoreListItems(Preferences prefs, StringResource stringResource, DirectoriesManager directoriesManager, RegionManagerImpl regionManager, PurchasesChecker purchasesChecker, QuestionLinksImpl questionLinks) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(questionLinks, "questionLinks");
        this.prefs = prefs;
        this.stringResource = stringResource;
        this.directoriesManager = directoriesManager;
        this.regionManager = regionManager;
        this.purchasesChecker = purchasesChecker;
        this.questionLinks = questionLinks;
        this.features = new StoreItem.SubTitle(com.kursx.smartbook.shared.R.string.f117529H6, 0, 2, null);
        this.wordTranslators = new StoreItem.SubTitle(com.kursx.smartbook.shared.R.string.f117656V7, 0, 2, null);
    }

    /* JADX INFO: renamed from: c */
    private final List m109504c(String selectedProductId) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.wordTranslators);
        String strM104952n = this.prefs.m104952n();
        WordTranslator wordTranslator = WordTranslator.GoogleWord;
        if (!Intrinsics.m151739e(strM104952n, wordTranslator.getId())) {
            arrayList.add(StoreItem.Divider.f119241a);
            arrayList.add(new StoreItem.Translator(com.kursx.smartbook.shared.R.string.f117753g1, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117484C6, new Object[0]), com.kursx.smartbook.res.R.drawable.f114233N, new File(this.directoriesManager.getVideosDir(), "google.mp4"), this.questionLinks.mo101049a(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE), Intrinsics.m151739e(selectedProductId, wordTranslator.getId()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I));
        }
        StoreItem.Divider divider = StoreItem.Divider.f119241a;
        arrayList.add(divider);
        arrayList.add(new StoreItem.Translator(com.kursx.smartbook.shared.R.string.f117618R5, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117511F6, new Object[0]), com.kursx.smartbook.res.R.drawable.f114237R, new File(this.directoriesManager.getVideosDir(), "reverso.mp4"), this.questionLinks.mo101049a("reverso"), Intrinsics.m151739e(selectedProductId, WordTranslator.Reverso.getId()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I));
        DirectionsController directionsController = DirectionsController.f114471a;
        if (directionsController.m106052b(this.prefs)) {
            arrayList.add(divider);
            arrayList.add(new StoreItem.Translator(com.kursx.smartbook.shared.R.string.f117719c5, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117493D6, new Object[0]), com.kursx.smartbook.res.R.drawable.f114236Q, new File(this.directoriesManager.getVideosDir(), "oxford.mov"), this.questionLinks.mo101049a("oxford"), Intrinsics.m151739e(selectedProductId, WordTranslator.Oxford.getId()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I));
        }
        if (directionsController.m106053c(this.prefs)) {
            String strM104952n2 = this.prefs.m104952n();
            WordTranslator wordTranslator2 = WordTranslator.YandexWord;
            if (!Intrinsics.m151739e(strM104952n2, wordTranslator2.getId())) {
                arrayList.add(divider);
                arrayList.add(new StoreItem.Translator(com.kursx.smartbook.shared.R.string.f117702a8, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117520G6, new Object[0]), com.kursx.smartbook.translation.R.drawable.f119738j, new File(this.directoriesManager.getVideosDir(), "yandex.mp4"), this.questionLinks.mo101049a("yandex"), Intrinsics.m151739e(selectedProductId, wordTranslator2.getId()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I));
            }
        }
        arrayList.add(this.features);
        if (!this.regionManager.m108432n()) {
            arrayList.add(new StoreItem.ProductItem(com.kursx.smartbook.shared.R.string.f117655V6, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117556K6, new Object[0]), this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117574M6, new Object[0]), com.kursx.smartbook.res.R.drawable.f114263w, null, this.questionLinks.mo101049a("offline"), Intrinsics.m151739e(selectedProductId, Product.OFFLINE.mo108386d()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I, 16, null));
            arrayList.add(divider);
        }
        arrayList.add(new StoreItem.ProductItem(com.kursx.smartbook.shared.R.string.f117664W6, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117583N6, new Object[0]), this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117502E6, new Object[0]), com.kursx.smartbook.res.R.drawable.f114224E, new File(this.directoriesManager.getVideosDir(), "recommendations.mp4"), this.questionLinks.mo101049a("recommendations"), Intrinsics.m151739e(selectedProductId, Product.RECOMMENDATIONS.mo108386d()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I));
        arrayList.add(divider);
        arrayList.add(new StoreItem.ProductItem(com.kursx.smartbook.shared.R.string.f117682Y6, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117601P6, new Object[0]), this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117610Q6, new Object[0]), com.kursx.smartbook.res.R.drawable.f114256p, new File(this.directoriesManager.getVideosDir(), "statistics.mp4"), this.questionLinks.mo101049a("statistics"), Intrinsics.m151739e(selectedProductId, Product.WORDS_STATISTICS.mo108386d()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I));
        arrayList.add(divider);
        arrayList.add(new StoreItem.ProductItem(com.kursx.smartbook.shared.R.string.f117637T6, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117547J6, new Object[0]), this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117475B6, new Object[0]), com.kursx.smartbook.res.R.drawable.f114252l, null, this.questionLinks.mo101049a("export"), Intrinsics.m151739e(selectedProductId, Product.EXPORT.mo108386d()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I, 16, null));
        if (Intrinsics.m151739e(this.prefs.m104959v(), "ru")) {
            arrayList.add(divider);
            arrayList.add(new StoreItem.ProductItem(com.kursx.smartbook.shared.R.string.f117628S6, this.stringResource.invoke(R.string.f119076b, new Object[0]), this.stringResource.invoke(R.string.f119075a, new Object[0]), com.kursx.smartbook.res.R.drawable.f114222C, null, this.questionLinks.mo101049a("premium_books"), Intrinsics.m151739e(selectedProductId, Product.PREMIUM_BOOKS.mo108386d()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I, 16, null));
        }
        arrayList.add(divider);
        arrayList.add(new StoreItem.ProductItem(com.kursx.smartbook.shared.R.string.f117619R6, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117920y6, new Object[0]), "", com.kursx.smartbook.res.R.drawable.f114251k, null, this.questionLinks.mo101049a(AbstractC16378b.JSON_KEY_ADS), Intrinsics.m151739e(selectedProductId, Product.ADS.mo108386d()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I, 16, null));
        arrayList.add(divider);
        arrayList.add(new StoreItem.ProductItem(com.kursx.smartbook.shared.R.string.f117673X6, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117592O6, new Object[0]), "", com.kursx.smartbook.res.R.drawable.f114255o, null, this.questionLinks.mo101049a("unlimited"), Intrinsics.m151739e(selectedProductId, Product.TRANSLATION.mo108386d()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I, 16, null));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final CharSequence m109505e(StoreListItems storeListItems, TextTranslator it) {
        Intrinsics.m151744j(it, "it");
        return storeListItems.stringResource.invoke(TranslatorExtensionsKt.m110173b(it), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final CharSequence m109506g(StoreListItems storeListItems, TextTranslator it) {
        Intrinsics.m151744j(it, "it");
        return storeListItems.stringResource.invoke(TranslatorExtensionsKt.m110173b(it), new Object[0]);
    }

    /* JADX INFO: renamed from: d */
    public final List m109507d(String selectedProductId) {
        ArrayList arrayList = new ArrayList(m109504c(selectedProductId));
        int i3 = com.kursx.smartbook.shared.R.string.f117867s7;
        StringResource stringResource = this.stringResource;
        arrayList.add(0, new StoreItem.ProductItem(i3, stringResource.invoke(com.kursx.smartbook.shared.R.string.f117885u7, stringResource.invoke(com.kursx.smartbook.shared.R.string.f117878u0, new Object[0])), this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117876t7, new Object[0]), com.kursx.smartbook.res.R.drawable.f114242b, null, this.questionLinks.mo101049a("narrator"), com.kursx.smartbook.res.R.color.f114176A, 16, null));
        int i4 = com.kursx.smartbook.shared.R.string.f117877u;
        StringResource stringResource2 = this.stringResource;
        arrayList.add(0, new StoreItem.ProductItem(i4, stringResource2.invoke(com.kursx.smartbook.shared.R.string.f117538I6, stringResource2.invoke(com.kursx.smartbook.shared.R.string.f117878u0, new Object[0])), this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117466A6, new Object[0]), R.drawable.f119032a, new File(this.directoriesManager.getVideosDir(), "autotranslation.mp4"), this.questionLinks.mo101049a("auto_translation"), com.kursx.smartbook.res.R.color.f114176A));
        int i5 = com.kursx.smartbook.shared.R.string.f117646U6;
        StringResource stringResource3 = this.stringResource;
        String strInvoke = stringResource3.invoke(com.kursx.smartbook.shared.R.string.f117565L6, stringResource3.invoke(com.kursx.smartbook.shared.R.string.f117878u0, new Object[0]));
        StringResource stringResource4 = this.stringResource;
        arrayList.add(0, new StoreItem.ProductItem(i5, strInvoke, stringResource4.invoke(com.kursx.smartbook.shared.R.string.f117565L6, stringResource4.invoke(com.kursx.smartbook.shared.R.string.f117878u0, new Object[0])), com.kursx.smartbook.res.R.drawable.f114263w, new File(this.directoriesManager.getVideosDir(), "offline.mp4"), this.questionLinks.mo101049a("offline"), com.kursx.smartbook.res.R.color.f114176A));
        int i6 = com.kursx.smartbook.shared.R.string.f117691Z6;
        List listM102634h = Translator.INSTANCE.m102634h();
        if (Intrinsics.m151739e(this.prefs.m104959v(), "uk")) {
            listM102634h = CollectionsKt.m151103Q0(listM102634h, TextTranslator.YandexText);
        }
        arrayList.add(0, new StoreItem.TextTranslators(i6, CollectionsKt.m151091E0(listM102634h, ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.store.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StoreListItems.m109505e(this.f119398b, (TextTranslator) obj);
            }
        }, 30, null), new File(this.directoriesManager.getVideosDir(), "translators.mp4"), this.questionLinks.mo101049a("translators"), com.kursx.smartbook.res.R.color.f114176A));
        arrayList.add(0, new StoreItem.Translator(com.kursx.smartbook.shared.R.string.f117648V, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117929z6, new Object[0]), com.kursx.smartbook.res.R.drawable.f114232M, new File(this.directoriesManager.getVideosDir(), "chatgpt.mp4"), this.questionLinks.mo101049a("chatgpt"), com.kursx.smartbook.res.R.color.f114176A));
        arrayList.add(0, new StoreItem.SubTitle(com.kursx.smartbook.shared.R.string.f117600P5, com.kursx.smartbook.res.R.color.f114177B));
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x033a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0348  */
    /* JADX WARN: Code duplicated, block: B:106:0x0354  */
    /* JADX WARN: Code duplicated, block: B:117:0x0381  */
    /* JADX WARN: Code duplicated, block: B:119:0x0384  */
    /* JADX WARN: Code duplicated, block: B:120:0x0386  */
    /* JADX WARN: Code duplicated, block: B:123:0x038a  */
    /* JADX WARN: Code duplicated, block: B:124:0x038c  */
    /* JADX WARN: Code duplicated, block: B:126:0x038f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0252  */
    /* JADX WARN: Code duplicated, block: B:81:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:85:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:89:0x02de  */
    /* JADX WARN: Code duplicated, block: B:91:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x030e  */
    /* JADX WARN: Code duplicated, block: B:95:0x031e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0323  */
    /* JADX WARN: Code duplicated, block: B:99:0x032e  */
    /* JADX INFO: renamed from: f */
    public final List m109508f(String selectedProductId) {
        boolean zAfter;
        boolean z2;
        PurchasesChecker purchasesChecker;
        final Product product;
        final EncrDataImpl secretPrefs;
        boolean z3;
        final Product product2;
        final EncrDataImpl secretPrefs2;
        Profile profile;
        UserDto userDto;
        String subscription;
        UserDto userDto2;
        boolean zAfter2;
        boolean z4;
        String subscriptionEnd;
        String email;
        UserDto userDto3;
        boolean zAfter3;
        String subscriptionEnd2;
        String email2;
        boolean z5;
        boolean z6;
        boolean zAfter4;
        String subscriptionEnd3;
        String email3;
        String subscriptionEnd4;
        String email4;
        ArrayList arrayList = new ArrayList(m109504c(selectedProductId));
        boolean z7 = true;
        int iIndexOf = arrayList.indexOf(this.wordTranslators) + 1;
        StoreItem.Divider divider = StoreItem.Divider.f119241a;
        arrayList.add(iIndexOf, divider);
        arrayList.add(arrayList.indexOf(this.wordTranslators) + 1, new StoreItem.Translator(com.kursx.smartbook.shared.R.string.f117733e, this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117929z6, new Object[0]), com.kursx.smartbook.res.R.drawable.f114232M, new File(this.directoriesManager.getVideosDir(), "chatgpt.mp4"), this.questionLinks.mo101049a("chatgpt"), Intrinsics.m151739e(selectedProductId, WordTranslator.ChatGpt.getId()) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I));
        arrayList.add(arrayList.indexOf(this.features) + 1, divider);
        int iIndexOf2 = arrayList.indexOf(this.features) + 1;
        int i3 = com.kursx.smartbook.shared.R.string.f117867s7;
        StringResource stringResource = this.stringResource;
        arrayList.add(iIndexOf2, new StoreItem.ProductItem(i3, stringResource.invoke(com.kursx.smartbook.shared.R.string.f117885u7, stringResource.invoke(com.kursx.smartbook.shared.R.string.f117878u0, new Object[0])), this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117876t7, new Object[0]), com.kursx.smartbook.res.R.drawable.f114242b, null, this.questionLinks.mo101049a("narrator"), Intrinsics.m151739e(selectedProductId, "AUTO_PRONUNCIATION") ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I, 16, null));
        arrayList.add(arrayList.indexOf(this.features) + 1, divider);
        int iIndexOf3 = arrayList.indexOf(this.features) + 1;
        int i4 = com.kursx.smartbook.shared.R.string.f117877u;
        StringResource stringResource2 = this.stringResource;
        arrayList.add(iIndexOf3, new StoreItem.ProductItem(i4, stringResource2.invoke(com.kursx.smartbook.shared.R.string.f117538I6, stringResource2.invoke(com.kursx.smartbook.shared.R.string.f117878u0, new Object[0])), this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117466A6, new Object[0]), R.drawable.f119032a, new File(this.directoriesManager.getVideosDir(), "autotranslation.mp4"), this.questionLinks.mo101049a("auto_translation"), Intrinsics.m151739e(selectedProductId, "AUTO_TRANSLATION") ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I));
        int i5 = com.kursx.smartbook.shared.R.string.f117691Z6;
        Translator.Companion companion = Translator.INSTANCE;
        List listM102634h = companion.m102634h();
        if (Intrinsics.m151739e(this.prefs.m104959v(), "uk")) {
            listM102634h = CollectionsKt.m151103Q0(listM102634h, TextTranslator.YandexText);
        }
        String strE0 = CollectionsKt.m151091E0(listM102634h, ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.store.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StoreListItems.m109506g(this.f119395b, (TextTranslator) obj);
            }
        }, 30, null);
        File file = new File(this.directoriesManager.getVideosDir(), "translators.mp4");
        String strMo101049a = this.questionLinks.mo101049a("translators");
        List listM102634h2 = companion.m102634h();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM102634h2, 10));
        Iterator it = listM102634h2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((TextTranslator) it.next()).getId());
        }
        arrayList.add(0, new StoreItem.TextTranslators(i5, strE0, file, strMo101049a, CollectionsKt.m151126j0(arrayList2, selectedProductId) ? com.kursx.smartbook.res.R.color.f114185J : com.kursx.smartbook.res.R.color.f114184I));
        PurchasesChecker purchasesChecker2 = this.purchasesChecker;
        Profile profile2 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto4 = (UserDto) profile2.getUser().getValue();
        String str = "email";
        if (userDto4 == null || (subscriptionEnd4 = userDto4.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd4).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto5 = (UserDto) profile2.getUser().getValue();
                if (userDto5 == null || (email4 = userDto5.getEmail()) == null) {
                    email4 = "email";
                }
                LoggerKt.m108355b(e3, email4);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product3 = Product.SUBSCRIPTION;
            final EncrDataImpl secretPrefs3 = purchasesChecker2.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$isSubscribed$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                    return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                }
            }.invoke(purchasesChecker2)).booleanValue()) {
                z2 = true;
            } else {
                final Product product4 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl secretPrefs4 = purchasesChecker2.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$isSubscribed$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product5 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs5 = purchasesChecker2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$isSubscribed$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product6 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl secretPrefs6 = purchasesChecker2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$isSubscribed$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product6.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (z2) {
            PurchasesChecker purchasesChecker3 = this.purchasesChecker;
            final Product product7 = Product.SUBSCRIPTION;
            final EncrDataImpl secretPrefs7 = purchasesChecker3.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$hasMonthSubscription$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                    Intrinsics.m151744j(purchasesChecker4, "<this>");
                    return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product7.mo108387e(), false));
                }
            }.invoke(purchasesChecker3)).booleanValue()) {
                z5 = true;
            } else {
                Profile profile3 = purchasesChecker3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto6 = (UserDto) profile3.getUser().getValue();
                if (Intrinsics.m151739e(userDto6 != null ? userDto6.getSubscription() : null, product7.mo108386d())) {
                    UserDto userDto7 = (UserDto) profile3.getUser().getValue();
                    if (userDto7 == null || (subscriptionEnd3 = userDto7.getSubscriptionEnd()) == null) {
                        zAfter4 = false;
                    } else {
                        try {
                            zAfter4 = DateTime.f117260a.m108210k(subscriptionEnd3).after(new Date());
                        } catch (NumberFormatException e4) {
                            UserDto userDto8 = (UserDto) profile3.getUser().getValue();
                            if (userDto8 == null || (email3 = userDto8.getEmail()) == null) {
                                email3 = "email";
                            }
                            LoggerKt.m108355b(e4, email3);
                            zAfter4 = false;
                        }
                    }
                    if (zAfter4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                if (z6) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            if (z5 || this.purchasesChecker.mo108404c() != null) {
                purchasesChecker = this.purchasesChecker;
                product = Product.YEAR_SUBSCRIPTION;
                secretPrefs = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$hasYearSubscription$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                        Intrinsics.m151744j(purchasesChecker4, "<this>");
                        return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z3 = true;
                } else {
                    product2 = Product.YEAR_SUBSCRIPTION_1;
                    secretPrefs2 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$hasYearSubscription$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                            Intrinsics.m151744j(purchasesChecker4, "<this>");
                            return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z3 = true;
                    } else {
                        profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        userDto = (UserDto) profile.getUser().getValue();
                        if (userDto != null) {
                            subscription = userDto.getSubscription();
                        } else {
                            subscription = null;
                        }
                        if (Intrinsics.m151739e(subscription, product.mo108386d())) {
                            userDto2 = (UserDto) profile.getUser().getValue();
                            if (userDto2 != null || (subscriptionEnd = userDto2.getSubscriptionEnd()) == null) {
                                zAfter2 = false;
                            } else {
                                try {
                                    zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                                } catch (NumberFormatException e5) {
                                    UserDto userDto9 = (UserDto) profile.getUser().getValue();
                                    if (userDto9 == null || (email = userDto9.getEmail()) == null) {
                                        email = "email";
                                    }
                                    LoggerKt.m108355b(e5, email);
                                    zAfter2 = false;
                                }
                            }
                            if (zAfter2) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            userDto3 = (UserDto) profile.getUser().getValue();
                            if (Intrinsics.m151739e(userDto3 != null ? userDto3.getSubscription() : null, product2.mo108386d())) {
                                userDto2 = (UserDto) profile.getUser().getValue();
                                if (userDto2 != null) {
                                    zAfter2 = false;
                                } else {
                                    zAfter2 = false;
                                }
                                if (zAfter2) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (!z3) {
                    arrayList.add(0, StoreItem.SubscriptionType.f119252a);
                }
            }
        } else {
            purchasesChecker = this.purchasesChecker;
            product = Product.YEAR_SUBSCRIPTION;
            secretPrefs = purchasesChecker.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$hasYearSubscription$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                    Intrinsics.m151744j(purchasesChecker4, "<this>");
                    return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                product2 = Product.YEAR_SUBSCRIPTION_1;
                secretPrefs2 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$hasYearSubscription$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                        Intrinsics.m151744j(purchasesChecker4, "<this>");
                        return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    userDto = (UserDto) profile.getUser().getValue();
                    if (userDto != null) {
                        subscription = userDto.getSubscription();
                    } else {
                        subscription = null;
                    }
                    if (Intrinsics.m151739e(subscription, product.mo108386d())) {
                        userDto2 = (UserDto) profile.getUser().getValue();
                        if (userDto2 != null) {
                            zAfter2 = false;
                        } else {
                            zAfter2 = false;
                        }
                        if (zAfter2) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        userDto3 = (UserDto) profile.getUser().getValue();
                        if (Intrinsics.m151739e(userDto3 != null ? userDto3.getSubscription() : null, product2.mo108386d())) {
                            userDto2 = (UserDto) profile.getUser().getValue();
                            if (userDto2 != null) {
                                zAfter2 = false;
                            } else {
                                zAfter2 = false;
                            }
                            if (zAfter2) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z4 = false;
                        }
                    }
                    if (z4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = true;
                }
            } else {
                z3 = true;
            }
            if (!z3) {
                arrayList.add(0, StoreItem.SubscriptionType.f119252a);
            }
        }
        PurchasesChecker purchasesChecker4 = this.purchasesChecker;
        Profile profile4 = purchasesChecker4.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto10 = (UserDto) profile4.getUser().getValue();
        if (userDto10 == null || (subscriptionEnd2 = userDto10.getSubscriptionEnd()) == null) {
            zAfter3 = false;
        } else {
            try {
                zAfter3 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
            } catch (NumberFormatException e6) {
                UserDto userDto11 = (UserDto) profile4.getUser().getValue();
                if (userDto11 != null && (email2 = userDto11.getEmail()) != null) {
                    str = email2;
                }
                LoggerKt.m108355b(e6, str);
                zAfter3 = false;
            }
        }
        if (!zAfter3) {
            final Product product8 = Product.SUBSCRIPTION;
            final EncrDataImpl secretPrefs8 = purchasesChecker4.getSecretPrefs();
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$isSubscribed$5
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                    Intrinsics.m151744j(purchasesChecker5, "<this>");
                    return Boolean.valueOf(secretPrefs8.getPreferences().m119168p(product8.mo108387e(), false));
                }
            }.invoke(purchasesChecker4)).booleanValue()) {
                final Product product9 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl secretPrefs9 = purchasesChecker4.getSecretPrefs();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$isSubscribed$6
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                        Intrinsics.m151744j(purchasesChecker5, "<this>");
                        return Boolean.valueOf(secretPrefs9.getPreferences().m119168p(product9.mo108387e(), false));
                    }
                }.invoke(purchasesChecker4)).booleanValue()) {
                    final Product product10 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs10 = purchasesChecker4.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$isSubscribed$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                            Intrinsics.m151744j(purchasesChecker5, "<this>");
                            return Boolean.valueOf(secretPrefs10.getPreferences().m119168p(product10.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker4)).booleanValue()) {
                        final Product product11 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl secretPrefs11 = purchasesChecker4.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreListItems$subscriptionItems$lambda$4$$inlined$isSubscribed$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                Intrinsics.m151744j(purchasesChecker5, "<this>");
                                return Boolean.valueOf(secretPrefs11.getPreferences().m119168p(product11.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker4)).booleanValue()) {
                            z7 = false;
                        }
                    }
                }
            }
        }
        if (!z7) {
            arrayList.add(0, StoreItem.RestrictedAccessType.f119249a);
        }
        return arrayList;
    }
}
