package com.kursx.smartbook.navigation;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p507navigation.Navigation;
import com.google.android.gms.drive.DriveFile;
import com.json.C13474fc;
import com.kursx.smartbook.MainActivity;
import com.kursx.smartbook.books.BooksActivity;
import com.kursx.smartbook.cards.CardCreatorContract;
import com.kursx.smartbook.cards.CardEditorContract;
import com.kursx.smartbook.chapters.ChaptersActivity;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.dictionary.DictionaryActivity;
import com.kursx.smartbook.files.FilesActivity;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.load.LoadActivity;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BookmarksDaoImpl;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.parallator.ParallatorActivity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.ReaderActivity;
import com.kursx.smartbook.settings.BookSettingsActivity;
import com.kursx.smartbook.settings.language.LanguagePickerFragment;
import com.kursx.smartbook.settings.reader.InterfaceSettingsActivity;
import com.kursx.smartbook.settings.translators.TranslatorsActivity;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.statistics.StatisticsActivity;
import com.kursx.smartbook.store.StoreActivity;
import com.kursx.smartbook.translation.translator.ExternalTranslatorActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.scopes.ActivityScoped;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BU\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b \u0010!J=\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\"\u0010!J!\u0010&\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b&\u0010'J?\u0010+\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b+\u0010,J!\u00101\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\u001f2\u0006\u00104\u001a\u0002032\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b5\u00106J!\u00109\u001a\u00020\u001f2\u0006\u00108\u001a\u0002072\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b9\u0010:J+\u0010>\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u001a2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001f0<H\u0016¢\u0006\u0004\b>\u0010?J;\u0010E\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020@2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ0\u0010K\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010PR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010SR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006X"}, m150671d2 = {"Lcom/kursx/smartbook/navigation/AppRouter;", "Lcom/kursx/smartbook/shared/routing/Router;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/db/DBHelper;", "dbHelper", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/load/DefaultBooks;", "defaultBooks", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "dividingRepository", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/db/DBHelper;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/load/DefaultBooks;Lcom/kursx/smartbook/db/repository/DividingRepository;)V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "reader", "", "", "path", "", "s", "(Landroid/content/Context;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;ZLjava/util/List;)V", "t", "", "url", "requestCode", "a", "(Ljava/lang/String;Ljava/lang/Integer;)V", C13474fc.c.f100190b, "finishSelf", "bookmarkPosition", "c", "(Ljava/lang/String;ZZLjava/util/List;Ljava/lang/Integer;)V", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "type", "Landroid/os/Bundle;", "arguments", "g", "(Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "e", "(Landroid/content/Intent;Z)V", "Lcom/kursx/smartbook/shared/routing/Router$DestinationFragment;", "fragment", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/shared/routing/Router$DestinationFragment;Landroid/os/Bundle;)V", "new", "Lkotlin/Function1;", "callback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/shared/DestinationActivity;", "destination", "clearTop", "Landroid/net/Uri;", "data", "f", "(Lcom/kursx/smartbook/shared/DestinationActivity;Landroid/os/Bundle;ZZLandroid/net/Uri;)V", "Lcom/kursx/smartbook/shared/model/BookConfig;", "bookConfig", "Lcom/kursx/smartbook/book/text/BookTextProvider;", "bookTextProvider", CampaignEx.JSON_KEY_AD_Q, "(Lcom/kursx/smartbook/shared/model/BookConfig;Lcom/kursx/smartbook/book/text/BookTextProvider;Lcom/kursx/smartbook/db/DBHelper;Lcom/kursx/smartbook/db/repository/DividingRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/fragment/app/FragmentActivity;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Lcom/kursx/smartbook/db/DBHelper;", "Lcom/kursx/smartbook/common/files/FilesManager;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/load/DefaultBooks;", "i", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@ActivityScoped
@SourceDebugExtension
public final class AppRouter implements Router {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FragmentActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DBHelper dbHelper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final DefaultBooks defaultBooks;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final DividingRepository dividingRepository;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f111243a;

        static {
            int[] iArr = new int[Router.DestinationFragment.values().length];
            try {
                iArr[Router.DestinationFragment.Onboarding.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Router.DestinationFragment.MainHost.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f111243a = iArr;
        }
    }

    public AppRouter(FragmentActivity activity, CoroutineScope applicationScope, FirebaseRemoteConfig remoteConfig, DBHelper dbHelper, FilesManager filesManager, PurchasesChecker purchasesChecker, Preferences prefs, DefaultBooks defaultBooks, DividingRepository dividingRepository) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(dbHelper, "dbHelper");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(defaultBooks, "defaultBooks");
        Intrinsics.m151744j(dividingRepository, "dividingRepository");
        this.activity = activity;
        this.applicationScope = applicationScope;
        this.remoteConfig = remoteConfig;
        this.dbHelper = dbHelper;
        this.filesManager = filesManager;
        this.purchasesChecker = purchasesChecker;
        this.prefs = prefs;
        this.defaultBooks = defaultBooks;
        this.dividingRepository = dividingRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m104093r(AppRouter appRouter, BookEntity bookEntity, boolean z2, List list, Integer num, boolean z3, Result result) {
        Intent intent;
        Object value = result.getValue();
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            if (thM150688e instanceof BookException) {
                ContextExtensionsKt.m101034f(appRouter.activity, ((BookException) thM150688e).getErrorMessage(), 0, 2, null);
            } else if (thM150688e instanceof FileNotFoundException) {
                String message = thM150688e.getMessage();
                if (Intrinsics.m151739e(message, "sb")) {
                    appRouter.m104094s(appRouter.activity, bookEntity, appRouter.remoteConfig, z2, list);
                } else if (Intrinsics.m151739e(message, "xml")) {
                    appRouter.m104095t(appRouter.activity, bookEntity, appRouter.remoteConfig, z2, list);
                }
            }
        }
        if (Result.m150691i(value)) {
            if (z2) {
                intent = new Intent(appRouter.activity, (Class<?>) ReaderActivity.class);
                BookmarksDaoImpl bookmarksDaoImplMo101349c = appRouter.dbHelper.mo101349c();
                String filename = bookEntity.getFilename();
                List listM108827b = list;
                if (listM108827b.isEmpty()) {
                    listM108827b = BookConfig.m108827b(bookEntity.m101703f(), null, null, 3, null);
                }
                intent.putExtra("BOOKMARK_EXTRA", BookmarksDao.DefaultImpls.m101423a(bookmarksDaoImplMo101349c, filename, CollectionsKt.m151091E0(listM108827b, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null), 0L, 4, null).getId());
                if (num != null) {
                    intent.putExtra("BOOKMARK_POSITION", num.intValue());
                }
            } else {
                intent = new Intent(appRouter.activity, (Class<?>) ChaptersActivity.class);
                intent.putIntegerArrayListExtra("CHAPTERS_PATH", ExtensionsKt.m108742n(list));
                intent.putExtra("BOOK_ID", bookEntity.getId());
            }
            appRouter.mo104100e(intent, z3);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: s */
    private final void m104094s(Context context, BookEntity bookEntity, FirebaseRemoteConfig remoteConfig, boolean reader, List path) {
        String filename;
        if (bookEntity.getIsWrapped()) {
            filename = bookEntity.getFilename() + "2";
        } else {
            filename = bookEntity.getFilename();
        }
        Intent intent = new Intent(context, (Class<?>) LoadActivity.class);
        intent.setData(Uri.parse(remoteConfig.getUrl() + "/book/" + filename));
        intent.putIntegerArrayListExtra("CHAPTERS_PATH", ExtensionsKt.m108742n(path));
        intent.putExtra("READER", reader);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: t */
    private final void m104095t(Context context, BookEntity bookEntity, FirebaseRemoteConfig remoteConfig, boolean reader, List path) {
        Intent intent = new Intent(context, (Class<?>) LoadActivity.class);
        intent.setData(Uri.parse(remoteConfig.getUrl() + "/book/" + bookEntity.getHash()));
        intent.putIntegerArrayListExtra("CHAPTERS_PATH", ExtensionsKt.m108742n(path));
        intent.putExtra("READER", reader);
        context.startActivity(intent);
    }

    @Override // com.kursx.smartbook.shared.routing.Router
    /* JADX INFO: renamed from: a */
    public void mo104096a(String url, Integer requestCode) {
        Intrinsics.m151744j(url, "url");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.setFlags(DriveFile.MODE_READ_ONLY);
            if (requestCode == null) {
                this.activity.startActivity(intent);
            } else {
                this.activity.startActivityForResult(intent, requestCode.intValue());
            }
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(this.activity, R.string.f117594P, 1).show();
        } catch (SecurityException e3) {
            FragmentActivity fragmentActivity = this.activity;
            String message = e3.getMessage();
            if (message == null) {
                message = "SecurityException";
            }
            Toast.makeText(fragmentActivity, message, 1).show();
        }
    }

    @Override // com.kursx.smartbook.shared.routing.Router
    /* JADX INFO: renamed from: b */
    public void mo104097b(boolean z2, Function1 callback) {
        Intrinsics.m151744j(callback, "callback");
        if (ExtensionsKt.m108736h() || !z2) {
            Router.DefaultImpls.m108935d(this, Router.BottomSheet.LanguagePicker.f118300a, null, 2, null);
        } else {
            FragmentManager supportFragmentManager = this.activity.getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
            Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
            fragmentTransactionM31024q.m31132b(com.kursx.smartbook.R.id.f105577k, new LanguagePickerFragment());
            fragmentTransactionM31024q.mo30758j();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f175969b = BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this.activity), null, null, new AppRouter$showLanguagePicker$2(this, callback, objectRef, null), 3, null);
    }

    @Override // com.kursx.smartbook.shared.routing.Router
    /* JADX INFO: renamed from: c */
    public void mo104098c(String fileName, final boolean finishSelf, final boolean reader, final List path, final Integer bookmarkPosition) {
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(path, "path");
        final BookEntity bookEntityMo101436b = this.dbHelper.mo101351e().mo101436b(fileName);
        if (bookEntityMo101436b == null) {
            return;
        }
        ActivityExtensionsKt.m108695b(this.activity, new AppRouter$openBook$1(this, bookEntityMo101436b, this.filesManager.getDirectoriesManager().m101090h(bookEntityMo101436b.getFilename()).exists() && bookEntityMo101436b.m101669B(), null), new Function1() { // from class: com.kursx.smartbook.navigation.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppRouter.m104093r(this.f111304b, bookEntityMo101436b, reader, path, bookmarkPosition, finishSelf, (Result) obj);
            }
        }, true);
    }

    @Override // com.kursx.smartbook.shared.routing.Router
    /* JADX INFO: renamed from: d */
    public void mo104099d(Router.DestinationFragment fragment, Bundle arguments) {
        int i3;
        Intrinsics.m151744j(fragment, "fragment");
        int i4 = WhenMappings.f111243a[fragment.ordinal()];
        if (i4 == 1) {
            i3 = ExtensionsKt.m108735g() ? com.kursx.smartbook.R.id.f105568b : com.kursx.smartbook.R.id.f105569c;
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = com.kursx.smartbook.R.id.f105567a;
        }
        try {
            Navigation.m38971b(this.activity, com.kursx.smartbook.R.id.f105577k).m38628R(i3, arguments);
        } catch (IllegalArgumentException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    @Override // com.kursx.smartbook.shared.routing.Router
    /* JADX INFO: renamed from: e */
    public void mo104100e(Intent intent, boolean finishSelf) {
        Intrinsics.m151744j(intent, "intent");
        this.activity.startActivity(intent);
        if (Build.VERSION.SDK_INT >= 34) {
            this.activity.overrideActivityTransition(0, R.anim.f117410b, R.anim.f117409a);
        } else {
            this.activity.overridePendingTransition(R.anim.f117410b, R.anim.f117409a);
        }
        if (finishSelf) {
            this.activity.finish();
        }
    }

    @Override // com.kursx.smartbook.shared.routing.Router
    /* JADX INFO: renamed from: f */
    public void mo104101f(DestinationActivity destination, Bundle arguments, boolean finishSelf, boolean clearTop, Uri data) {
        Intent intent;
        Intrinsics.m151744j(destination, "destination");
        if (destination instanceof DestinationActivity.Statistics) {
            intent = new Intent(this.activity, (Class<?>) StatisticsActivity.class);
        } else if (destination instanceof DestinationActivity.Main) {
            intent = new Intent(this.activity, (Class<?>) MainActivity.class);
        } else if (destination instanceof DestinationActivity.Dictionary) {
            intent = new Intent(this.activity, (Class<?>) DictionaryActivity.class);
        } else if (destination instanceof DestinationActivity.Parallator) {
            intent = new Intent(this.activity, (Class<?>) ParallatorActivity.class);
        } else if (destination instanceof DestinationActivity.ExternalTranslator) {
            intent = new Intent(this.activity, (Class<?>) ExternalTranslatorActivity.class);
            intent.putExtra("EXPLICIT", true);
        } else if (destination instanceof DestinationActivity.BookSettings) {
            intent = new Intent(this.activity, (Class<?>) BookSettingsActivity.class);
        } else if (destination instanceof DestinationActivity.Books) {
            intent = new Intent(this.activity, (Class<?>) BooksActivity.class);
        } else if (destination instanceof DestinationActivity.Files) {
            intent = new Intent(this.activity, (Class<?>) FilesActivity.class);
        } else if (destination instanceof DestinationActivity.Chapters) {
            intent = new Intent(this.activity, (Class<?>) ChaptersActivity.class);
        } else if (destination instanceof DestinationActivity.Translators) {
            intent = new Intent(this.activity, (Class<?>) TranslatorsActivity.class);
            intent.putExtra("AUTO_TRANSLATOR", ((DestinationActivity.Translators) destination).getForAutoTranslators());
        } else if (destination instanceof DestinationActivity.Load) {
            intent = new Intent(this.activity, (Class<?>) LoadActivity.class);
        } else if (destination instanceof DestinationActivity.Reader) {
            intent = new Intent(this.activity, (Class<?>) ReaderActivity.class);
        } else if (destination instanceof DestinationActivity.Store) {
            intent = new Intent(this.activity, (Class<?>) StoreActivity.class);
        } else if (destination instanceof DestinationActivity.EditWordCard) {
            DestinationActivity.EditWordCard editWordCard = (DestinationActivity.EditWordCard) destination;
            intent = new CardEditorContract(editWordCard.getRecolor()).mo417a(this.activity, editWordCard.getDto());
        } else if (destination instanceof DestinationActivity.NewWordCard) {
            DestinationActivity.NewWordCard newWordCard = (DestinationActivity.NewWordCard) destination;
            intent = new CardCreatorContract(newWordCard.getRecolor()).mo417a(this.activity, newWordCard.getDto());
        } else {
            if (!(destination instanceof DestinationActivity.InterfaceSettings)) {
                throw new NoWhenBranchMatchedException();
            }
            intent = new Intent(this.activity, (Class<?>) InterfaceSettingsActivity.class);
        }
        intent.setData(data);
        if (clearTop) {
            intent.setFlags(67108864);
        }
        if (arguments != null) {
            intent.putExtras(arguments);
        }
        intent.putExtras(destination.getBundle());
        mo104100e(intent, finishSelf);
    }

    @Override // com.kursx.smartbook.shared.routing.Router
    /* JADX INFO: renamed from: g */
    public void mo104102g(Router.BottomSheet type, Bundle arguments) {
        Intrinsics.m151744j(type, "type");
        new BottomSheetManagerImpl().mo104118a(this.activity, type, arguments);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f A[Catch: BookException -> 0x0049, Exception -> 0x00c2, TryCatch #1 {BookException -> 0x0049, blocks: (B:12:0x003d, B:29:0x00a3, B:23:0x0069, B:25:0x006f, B:32:0x00c5, B:21:0x0057), top: B:41:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009d -> B:45:0x00a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: q */
    public final java.lang.Object m104103q(com.kursx.smartbook.shared.model.BookConfig r8, com.kursx.smartbook.book.text.BookTextProvider r9, com.kursx.smartbook.p211db.DBHelper r10, com.kursx.smartbook.p211db.repository.DividingRepository r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.navigation.AppRouter.m104103q(com.kursx.smartbook.shared.model.BookConfig, com.kursx.smartbook.book.text.BookTextProvider, com.kursx.smartbook.db.DBHelper, com.kursx.smartbook.db.repository.DividingRepository, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
