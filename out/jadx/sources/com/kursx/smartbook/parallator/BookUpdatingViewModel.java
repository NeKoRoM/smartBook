package com.kursx.smartbook.parallator;

import android.content.Context;
import android.net.Uri;
import androidx.p504lifecycle.SavedStateHandle;
import com.google.android.gms.drive.MetadataChangeSet;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.assisted.AssistedFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001(BK\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020\u00148VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/BookUpdatingViewModel;", "Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/common/PreferredLanguage;", "preferredLanguage", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/common/PreferredLanguage;Lcom/kursx/smartbook/db/dao/BookmarksDao;)V", "Lcom/kursx/smartbook/parallator/ParallatorModel;", "B", "(Landroidx/lifecycle/SavedStateHandle;)Lcom/kursx/smartbook/parallator/ParallatorModel;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "C", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "Landroid/content/Context;", "context", "u", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/db/table/BookEntity;", "A", "()Lcom/kursx/smartbook/db/table/BookEntity;", "r", "Lkotlin/properties/ReadWriteProperty;", "()Lcom/kursx/smartbook/parallator/ParallatorModel;", "model", "Factory", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookUpdatingViewModel extends ParallatorViewModel {

    /* JADX INFO: renamed from: s */
    static final /* synthetic */ KProperty[] f112244s = {Reflection.m151775j(new PropertyReference1Impl(BookUpdatingViewModel.class, "model", "getModel()Lcom/kursx/smartbook/parallator/ParallatorModel;", 0))};

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final BookEntity bookEntity;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ReadWriteProperty model;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/BookUpdatingViewModel$Factory;", "Lcom/kursx/smartbook/shared/AssistedSavedStateViewModelFactory;", "Lcom/kursx/smartbook/parallator/BookUpdatingViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "a", "(Landroidx/lifecycle/SavedStateHandle;)Lcom/kursx/smartbook/parallator/BookUpdatingViewModel;", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public interface Factory extends AssistedSavedStateViewModelFactory<BookUpdatingViewModel> {
        @Override // com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory
        /* JADX INFO: renamed from: a */
        BookUpdatingViewModel mo99540a(SavedStateHandle savedStateHandle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookUpdatingViewModel(final SavedStateHandle savedStateHandle, StringResource stringResource, LanguageStorage languageStorage, Preferences prefs, DatabaseHelper dbHelper, FilesManager filesManager, PreferredLanguage preferredLanguage, BookmarksDao bookmarksDao) {
        super(stringResource, languageStorage, prefs, dbHelper, filesManager, preferredLanguage, bookmarksDao);
        Intrinsics.m151744j(savedStateHandle, "savedStateHandle");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(dbHelper, "dbHelper");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(preferredLanguage, "preferredLanguage");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Object objM31433f = savedStateHandle.m31433f("BOOK_ID");
        Intrinsics.m151741g(objM31433f);
        BookEntity bookEntityMo101444j = dbHelper.mo101351e().mo101444j(((Number) objM31433f).intValue());
        m104844v(bookEntityMo101444j.getName());
        getEncoding().setValue(bookEntityMo101444j.getEncoding());
        getSplitter().setValue(bookEntityMo101444j.getSplitter());
        getAuthor().setValue(bookEntityMo101444j.getAuthor());
        m104845w(bookEntityMo101444j.getLanguage());
        File fileM101115k = filesManager.m101115k(bookEntityMo101444j.m101719x());
        if (fileM101115k.exists()) {
            getThumbnail().setValue(Uri.fromFile(fileM101115k));
        }
        this.bookEntity = bookEntityMo101444j;
        final ParallatorModel parallatorModelM104692B = m104692B(savedStateHandle);
        final String str = null;
        this.model = new ReadWriteProperty<Object, ParallatorModel>() { // from class: com.kursx.smartbook.parallator.BookUpdatingViewModel$special$$inlined$notNullDelegate$default$1
            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public Object getValue(Object thisRef, KProperty property) {
                Intrinsics.m151744j(thisRef, "thisRef");
                Intrinsics.m151744j(property, "property");
                String name = str;
                if (name == null) {
                    name = property.getName();
                }
                Object objM31433f2 = savedStateHandle.m31433f(name);
                if (objM31433f2 != null) {
                    return objM31433f2;
                }
                savedStateHandle.m31436j(name, parallatorModelM104692B);
                return parallatorModelM104692B;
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

    /* JADX INFO: renamed from: B */
    private final ParallatorModel m104692B(SavedStateHandle savedStateHandle) {
        File fileM101087b = getFilesManager().getDirectoriesManager().m101087b(this.bookEntity.m101713r());
        ParallatorModel parallatorModel = new ParallatorModel(new ArrayList());
        ArrayList arrayListM108832f = this.bookEntity.m101703f().m108832f();
        File[] fileArrListFiles = fileM101087b.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        int i3 = 0;
        for (Object obj : ExtensionsKt.m108740l(fileArrListFiles)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            File file = (File) obj;
            ChapterConfig chapterConfig = (ChapterConfig) CollectionsKt.m151154x0(arrayListM108832f, i3);
            if (chapterConfig != null) {
                ChapterItem chapterItem = new ChapterItem(false, chapterConfig.m108842b(i3), null, null, null, null, false, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, null);
                FilesManager.Companion companion = FilesManager.INSTANCE;
                chapterItem.m104711q(new File(file, companion.m101118a()));
                if (new File(file, companion.m101119b()).exists()) {
                    chapterItem.m104713t(new File(file, companion.m101119b()));
                }
                parallatorModel.getItems().add(chapterItem);
            }
            i3 = i4;
        }
        ChapterItem chapterItemM104839o = m104839o(savedStateHandle, getStringResource().invoke(com.kursx.smartbook.shared.R.string.f117630T, new Object[0]) + " " + (parallatorModel.getItems().size() + 1));
        if (chapterItemM104839o.m104703f() != null || chapterItemM104839o.getSource() != null) {
            parallatorModel.getItems().add(chapterItemM104839o);
        }
        return parallatorModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m104693C(BookEntity bookEntity) {
        bookEntity.m101687T(getLanguage());
        bookEntity.m101689V(getBookName());
        bookEntity.m101683P((String) getEncoding().getValue());
        bookEntity.m101679L((String) getAuthor().getValue());
        bookEntity.m101692Y((String) getSplitter().getValue());
        ArrayList items = mo104687q().getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (!((ChapterItem) obj).getDeleted()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new ChapterConfig(((ChapterItem) it.next()).getName(), 0, 0, null, null, 30, null));
        }
        bookEntity.m101680M(new BookConfig(arrayList2));
        getFilesManager().getDirectoriesManager().m101101t(bookEntity.m101713r()).delete();
        getDbHelper().mo101351e().mo101438d(bookEntity);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final BookEntity getBookEntity() {
        return this.bookEntity;
    }

    @Override // com.kursx.smartbook.parallator.ParallatorViewModel
    /* JADX INFO: renamed from: q */
    public ParallatorModel mo104687q() {
        return (ParallatorModel) this.model.getValue(this, f112244s[0]);
    }

    @Override // com.kursx.smartbook.parallator.ParallatorViewModel
    /* JADX INFO: renamed from: u */
    public Object mo104688u(Context context, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new BookUpdatingViewModel$load$2(this, context, null), continuation);
    }
}
