package com.kursx.smartbook.parallator;

import android.content.Context;
import android.net.Uri;
import androidx.core.net.UriKt;
import androidx.p504lifecycle.SavedStateHandle;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.assisted.AssistedFactory;
import java.io.File;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001(BS\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020\u00168VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001e\u0010&¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/BookCreatingViewModel;", "Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/db/repository/BooksRepository;", "booksRepository", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/common/PreferredLanguage;", "preferredLanguage", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/db/repository/BooksRepository;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/common/PreferredLanguage;Lcom/kursx/smartbook/db/dao/BookmarksDao;)V", "Lcom/kursx/smartbook/parallator/ParallatorModel;", "A", "(Landroidx/lifecycle/SavedStateHandle;)Lcom/kursx/smartbook/parallator/ParallatorModel;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/db/table/BookEntity;", "u", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/lifecycle/SavedStateHandle;", "r", "Lcom/kursx/smartbook/db/repository/BooksRepository;", "z", "()Lcom/kursx/smartbook/db/repository/BooksRepository;", "s", "Lkotlin/properties/ReadWriteProperty;", "()Lcom/kursx/smartbook/parallator/ParallatorModel;", "model", "Factory", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookCreatingViewModel extends ParallatorViewModel {

    /* JADX INFO: renamed from: t */
    static final /* synthetic */ KProperty[] f112224t = {Reflection.m151775j(new PropertyReference1Impl(BookCreatingViewModel.class, "model", "getModel()Lcom/kursx/smartbook/parallator/ParallatorModel;", 0))};

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final SavedStateHandle savedStateHandle;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final BooksRepository booksRepository;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ReadWriteProperty model;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/BookCreatingViewModel$Factory;", "Lcom/kursx/smartbook/shared/AssistedSavedStateViewModelFactory;", "Lcom/kursx/smartbook/parallator/BookCreatingViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "a", "(Landroidx/lifecycle/SavedStateHandle;)Lcom/kursx/smartbook/parallator/BookCreatingViewModel;", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public interface Factory extends AssistedSavedStateViewModelFactory<BookCreatingViewModel> {
        @Override // com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory
        /* JADX INFO: renamed from: a */
        BookCreatingViewModel mo99540a(SavedStateHandle savedStateHandle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookCreatingViewModel(final SavedStateHandle savedStateHandle, StringResource stringResource, LanguageStorage languageStorage, Preferences prefs, DatabaseHelper dbHelper, BooksRepository booksRepository, FilesManager filesManager, PreferredLanguage preferredLanguage, BookmarksDao bookmarksDao) {
        super(stringResource, languageStorage, prefs, dbHelper, filesManager, preferredLanguage, bookmarksDao);
        Intrinsics.m151744j(savedStateHandle, "savedStateHandle");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(dbHelper, "dbHelper");
        Intrinsics.m151744j(booksRepository, "booksRepository");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(preferredLanguage, "preferredLanguage");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        this.savedStateHandle = savedStateHandle;
        this.booksRepository = booksRepository;
        final ParallatorModel parallatorModelM104686A = m104686A(savedStateHandle);
        final String str = null;
        this.model = new ReadWriteProperty<Object, ParallatorModel>() { // from class: com.kursx.smartbook.parallator.BookCreatingViewModel$special$$inlined$notNullDelegate$default$1
            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public Object getValue(Object thisRef, KProperty property) {
                Intrinsics.m151744j(thisRef, "thisRef");
                Intrinsics.m151744j(property, "property");
                String name = str;
                if (name == null) {
                    name = property.getName();
                }
                Object objM31433f = savedStateHandle.m31433f(name);
                if (objM31433f != null) {
                    return objM31433f;
                }
                savedStateHandle.m31436j(name, parallatorModelM104686A);
                return parallatorModelM104686A;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public void setValue(Object thisRef, KProperty property, Object value) {
                Intrinsics.m151744j(thisRef, "thisRef");
                Intrinsics.m151744j(property, "property");
                String name = str;
                if (name == null) {
                    name = property.getName();
                }
                savedStateHandle.m31436j(name, value);
            }
        };
    }

    /* JADX INFO: renamed from: A */
    private final ParallatorModel m104686A(SavedStateHandle savedStateHandle) {
        Uri uri;
        File fileM27408a;
        String str = (String) savedStateHandle.m31433f("data");
        if (str != null && (uri = Uri.parse(str)) != null && (fileM27408a = UriKt.m27408a(uri)) != null) {
            m104844v(StringExtensionsKt.m108767f(FilesKt.m151511q(fileM27408a)));
        }
        return new ParallatorModel(CollectionsKt.m151036h(m104839o(savedStateHandle, "")));
    }

    @Override // com.kursx.smartbook.parallator.ParallatorViewModel
    /* JADX INFO: renamed from: q */
    public ParallatorModel mo104687q() {
        return (ParallatorModel) this.model.getValue(this, f112224t[0]);
    }

    @Override // com.kursx.smartbook.parallator.ParallatorViewModel
    /* JADX INFO: renamed from: u */
    public Object mo104688u(Context context, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new BookCreatingViewModel$load$2(this, context, null), continuation);
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final BooksRepository getBooksRepository() {
        return this.booksRepository;
    }
}
