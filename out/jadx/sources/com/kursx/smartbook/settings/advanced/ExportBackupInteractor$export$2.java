package com.kursx.smartbook.settings.advanced;

import android.net.Uri;
import com.json.C14170v8;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.FileExtensionsKt;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.kursx.smartbook.p211db.NewDBImport;
import com.kursx.smartbook.settings.UnnecessaryFilesMigration;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FileLogger;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.dto.UserResponse;
import com.kursx.smartbook.shared.dto.UserResponseKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.Json;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Landroid/net/Uri;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.ExportBackupInteractor$export$2", m151441f = "ExportBackupInteractor.kt", m151442l = {79}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ExportBackupInteractor$export$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Uri>, Object> {

    /* JADX INFO: renamed from: l */
    int f115815l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ExportBackupInteractor f115816m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ boolean f115817n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExportBackupInteractor$export$2(ExportBackupInteractor exportBackupInteractor, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f115816m = exportBackupInteractor;
        this.f115817n = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ExportBackupInteractor$export$2(this.f115816m, this.f115817n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ExportBackupInteractor$export$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0232  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115815l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            List list = (List) this.f115816m.purchasesChecker.getPurchasesJson().getValue();
            if (list != null) {
                FileLogger.m108278f(this.f115816m.fileLogger, CollectionsKt.m151091E0(list, StringUtils.COMMA, "Purchases: [", C14170v8.i.f104248e, 0, null, null, 56, null), null, 2, null);
            }
            UserDto userDto = (UserDto) this.f115816m.com.google.android.gms.common.Scopes.PROFILE java.lang.String.getUser().getValue();
            if (userDto != null) {
                ExportBackupInteractor exportBackupInteractor = this.f115816m;
                FileLogger fileLogger = exportBackupInteractor.fileLogger;
                Json json = exportBackupInteractor.json;
                UserResponse userResponseM108679b = UserResponseKt.m108679b(userDto);
                json.getSerializersModule();
                FileLogger.m108278f(fileLogger, json.mo159884c(UserResponse.INSTANCE.serializer(), userResponseM108679b), null, 2, null);
            }
            FileLogger.m108278f(this.f115816m.fileLogger, "Installed: " + this.f115816m.encrData.mo101037a(), null, 2, null);
            FileLogger fileLogger2 = this.f115816m.fileLogger;
            EnumEntries<Product> enumEntriesM108384c = Product.m108384c();
            ExportBackupInteractor exportBackupInteractor2 = this.f115816m;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(enumEntriesM108384c, 10));
            for (final Product product : enumEntriesM108384c) {
                final EncrDataImpl encrDataImpl = exportBackupInteractor2.encrData;
                arrayList.add(Boxing.m151433a(((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.ExportBackupInteractor$export$2$invokeSuspend$lambda$2$$inlined$isPurchased$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImpl.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(exportBackupInteractor2.purchasesChecker)).booleanValue()));
            }
            FileLogger.m108278f(fileLogger2, "Products: " + CollectionsKt.m151091E0(arrayList, StringUtils.COMMA, null, null, 0, null, null, 62, null), null, 2, null);
            FileLogger fileLogger3 = this.f115816m.fileLogger;
            EnumEntries enumEntriesM108384c2 = Product.m108384c();
            ExportBackupInteractor exportBackupInteractor3 = this.f115816m;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(enumEntriesM108384c2, 10));
            Iterator<E> it = enumEntriesM108384c2.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boxing.m151433a(((Boolean) exportBackupInteractor3.encrData.m108259n((Product) it.next()).invoke(exportBackupInteractor3.purchasesChecker)).booleanValue()));
            }
            FileLogger.m108278f(fileLogger3, "Sharing: " + CollectionsKt.m151091E0(arrayList2, StringUtils.COMMA, null, null, 0, null, null, 62, null), null, 2, null);
            FileLogger.m108278f(this.f115816m.fileLogger, "Premium on first start: " + this.f115816m.encrData.m108258m(), null, 2, null);
            FileLogger fileLogger4 = this.f115816m.fileLogger;
            Profile profile = this.f115816m.com.google.android.gms.common.Scopes.PROFILE java.lang.String;
            UserDto userDto2 = (UserDto) profile.getUser().getValue();
            if (userDto2 == null || (subscriptionEnd = userDto2.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e3) {
                    UserDto userDto3 = (UserDto) profile.getUser().getValue();
                    if (userDto3 == null || (email = userDto3.getEmail()) == null) {
                        email = "email";
                    }
                    LoggerKt.m108355b(e3, email);
                    zAfter = false;
                }
            }
            FileLogger.m108278f(fileLogger4, "isSubscribed: " + zAfter, null, 2, null);
            FileLogger fileLogger5 = this.f115816m.fileLogger;
            PurchasesChecker purchasesChecker = this.f115816m.purchasesChecker;
            final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            final Product product2 = Product.PREMIUM;
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.ExportBackupInteractor$export$2$invokeSuspend$lambda$4$$inlined$isPurchased$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    String purchases;
                    List listO0;
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    UserDto userDto4 = (UserDto) profile2.getUser().getValue();
                    return Boolean.valueOf((userDto4 == null || (purchases = userDto4.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product2.mo108386d()));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z2 = true;
            } else {
                final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                final Product product3 = Product.REWORD_PREMIUM;
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.ExportBackupInteractor$export$2$invokeSuspend$lambda$4$$inlined$isPurchased$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        UserDto userDto4 = (UserDto) profile3.getUser().getValue();
                        return Boolean.valueOf((userDto4 == null || (purchases = userDto4.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product3.mo108386d()));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            FileLogger.m108278f(fileLogger5, "isPremium: " + Boxing.m151433a(z2), null, 2, null);
            FileLogger.m108278f(this.f115816m.fileLogger, "isAdsDisabled: " + this.f115816m.com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS java.lang.String.m100072e(), null, 2, null);
            UnnecessaryFilesMigration unnecessaryFilesMigration = this.f115816m.unnecessaryFilesMigration;
            this.f115815l = 1;
            if (unnecessaryFilesMigration.m106770d(this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        File databasePath = this.f115816m.context.getDatabasePath("smart_book.room.db");
        File databasePath2 = this.f115816m.context.getDatabasePath("new_db.sqlite");
        Files files = Files.f118226a;
        Intrinsics.m151741g(databasePath);
        Intrinsics.m151741g(databasePath2);
        files.m108810c(databasePath, databasePath2);
        NewDBImport newDBImport = new NewDBImport(this.f115816m.context, this.f115816m.bookStatisticsRepository, this.f115816m.knownWordsRepository, this.f115816m.recommendationsRepository, SmartBookDatabase.INSTANCE.m101134a().getVersion());
        newDBImport.m101364d();
        newDBImport.close();
        File file = new File(this.f115816m.directoriesManager.m101092j(), "smart-book.sbackup");
        file.delete();
        ZipFile zipFile = new ZipFile(file);
        ZipParameters zipParameters = new ZipParameters();
        if (this.f115817n) {
            zipParameters.m161477t(8);
            zipParameters.m161476s(9);
            zipParameters.m161479v(true);
            zipParameters.m161480w(99);
            zipParameters.m161475r(3);
            zipParameters.m161481x(ExtensionsKt.m108733e());
        }
        zipFile.m161192a(this.f115816m.context.getDatabasePath("smartbook"), zipParameters);
        zipFile.m161192a(databasePath2, zipParameters);
        zipFile.m161192a(new File(this.f115816m.directoriesManager.m101095m(), "PERSONAL_DATA.xml"), zipParameters);
        zipFile.m161192a(new File(this.f115816m.directoriesManager.m101095m(), "com.kursx.smartbook_preferences.xml"), zipParameters);
        FilesManager filesManager = this.f115816m.filesManager;
        File[] fileArrListFiles = this.f115816m.directoriesManager.getBooksDirectory().listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList3 = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (!Intrinsics.m151739e(file2.getName(), "fonts") && !Intrinsics.m151739e(file2.getName(), "thumbnails")) {
                arrayList3.add(file2);
            }
        }
        filesManager.m101108c(zipFile, arrayList3, this.f115816m.directoriesManager.getBooksDirectory());
        this.f115816m.filesManager.m101109d(zipFile, this.f115816m.directoriesManager.getFontsDir(), this.f115816m.directoriesManager.getFontsDir());
        this.f115816m.filesManager.m101109d(zipFile, this.f115816m.directoriesManager.m101097o(), this.f115816m.directoriesManager.m101097o());
        databasePath2.delete();
        File file3 = new File(this.f115816m.directoriesManager.m101092j(), "logs");
        if (file3.exists()) {
            this.f115816m.filesManager.m101109d(zipFile, file3, file3);
        }
        return FileExtensionsKt.m101104a(file, this.f115816m.context);
    }
}
