package com.kursx.smartbook.reader;

import android.view.LayoutInflater;
import androidx.fragment.app.FragmentActivity;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.databinding.DialogSameLanguagesBinding;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.hilt.android.scopes.ActivityScoped;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes3.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/reader/SameLanguagesDialog;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/prefs/Preferences;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "a", "Landroidx/fragment/app/FragmentActivity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/routing/Router;", "c", "Lcom/kursx/smartbook/shared/LanguageStorage;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "e", "Lcom/kursx/smartbook/prefs/Preferences;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SameLanguagesDialog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FragmentActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Preferences prefs;

    public SameLanguagesDialog(FragmentActivity activity, Router router, LanguageStorage languageStorage, BooksDao booksDao, Preferences prefs) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(prefs, "prefs");
        this.activity = activity;
        this.router = router;
        this.languageStorage = languageStorage;
        this.booksDao = booksDao;
        this.prefs = prefs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m105198e(BookEntity bookEntity, SameLanguagesDialog sameLanguagesDialog, Ref.BooleanRef booleanRef, String language) {
        Intrinsics.m151744j(language, "language");
        bookEntity.m101687T(language);
        sameLanguagesDialog.booksDao.mo101438d(bookEntity);
        booleanRef.f175962b = true;
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m105199f(Ref.BooleanRef booleanRef, String it) {
        Intrinsics.m151744j(it, "it");
        booleanRef.f175962b = true;
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m105200g(SameLanguagesDialog sameLanguagesDialog, List list, BookEntity bookEntity, Ref.BooleanRef booleanRef, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        sameLanguagesDialog.prefs.m104931C(SBKey.SAME_LANGUAGES_DIALOGS.f112664c, CollectionsKt.m151091E0(CollectionsKt.m151107U0(list, bookEntity.getFilename()), StringUtils.COMMA, null, null, 0, null, null, 62, null));
        if (booleanRef.f175962b) {
            sameLanguagesDialog.activity.finish();
            FragmentActivity fragmentActivity = sameLanguagesDialog.activity;
            fragmentActivity.startActivity(fragmentActivity.getIntent());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    public final void m105201d(final BookEntity bookEntity) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        final List listM104928r = Preferences.m104928r(this.prefs, SBKey.SAME_LANGUAGES_DIALOGS.f112664c, null, 2, null);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (listM104928r.contains(bookEntity.getFilename())) {
            return;
        }
        DialogSameLanguagesBinding dialogSameLanguagesBindingM105419c = DialogSameLanguagesBinding.m105419c(LayoutInflater.from(this.activity), null, false);
        Intrinsics.m151743i(dialogSameLanguagesBindingM105419c, "inflate(...)");
        LanguageSpinnerAdapter.Companion companion = LanguageSpinnerAdapter.INSTANCE;
        Router router = this.router;
        DropDown bookLanguage = dialogSameLanguagesBindingM105419c.f113323b;
        Intrinsics.m151743i(bookLanguage, "bookLanguage");
        LanguageSpinnerAdapter.Companion.m108321m(companion, router, bookLanguage, bookEntity.getLanguage(), this.languageStorage, 0, new Function1() { // from class: com.kursx.smartbook.reader.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SameLanguagesDialog.m105198e(bookEntity, this, booleanRef, (String) obj);
            }
        }, 16, null);
        Router router2 = this.router;
        Preferences preferences = this.prefs;
        DropDown translationLanguage = dialogSameLanguagesBindingM105419c.f113325d;
        Intrinsics.m151743i(translationLanguage, "translationLanguage");
        companion.m108331r(router2, preferences, translationLanguage, this.languageStorage, (48 & 16) != 0, (48 & 32) != 0 ? false : false, (48 & 64) != 0 ? null : new Function1() { // from class: com.kursx.smartbook.reader.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SameLanguagesDialog.m105199f(booleanRef, (String) obj);
            }
        });
        MaterialDialog.m43403v(DialogCustomViewExtKt.m43438b(DialogBuilder.f117290a.m108233d(this.activity), null, dialogSameLanguagesBindingM105419c.getRoot(), false, false, false, false, 57, null), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.reader.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SameLanguagesDialog.m105200g(this.f113603b, listM104928r, bookEntity, booleanRef, (MaterialDialog) obj);
            }
        }, 2, null).show();
    }
}
