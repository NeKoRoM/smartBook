package com.kursx.smartbook.load.epub;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import coil.Coil;
import coil.request.ImageRequest;
import com.json.C14170v8;
import com.kursx.smartbook.book.text.FileParser;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.load.BookDescriptionView;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.load.R;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.LangEntity;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.MBridgeConstans;
import java.io.File;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nl.siegmann.epublib.domain.EpubBook;
import nl.siegmann.epublib.domain.Resource;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0017\u0010'\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/load/epub/EpubDescriptionView;", "Lcom/kursx/smartbook/load/BookDescriptionView;", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/shared/BaseActivity;", "activity", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "language", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/load/DefaultBooks;", "defaultBooks", "<init>", "(Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/shared/BaseActivity;Landroid/view/View;Ljava/io/File;Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/load/DefaultBooks;)V", "g", "Lcom/kursx/smartbook/db/table/BookEntity;", "h", "()Lcom/kursx/smartbook/db/table/BookEntity;", "setBookEntity", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "Lnl/siegmann/epublib/domain/EpubBook;", "Lnl/siegmann/epublib/domain/EpubBook;", "i", "()Lnl/siegmann/epublib/domain/EpubBook;", "setEpub", "(Lnl/siegmann/epublib/domain/EpubBook;)V", "epub", "Landroid/widget/EditText;", "Landroid/widget/EditText;", "j", "()Landroid/widget/EditText;", "titleEditText", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EpubDescriptionView extends BookDescriptionView {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private BookEntity bookEntity;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private EpubBook epub;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final EditText titleEditText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpubDescriptionView(final DatabaseHelper dbHelper, BaseActivity activity, View view, File file, BookEntity bookEntity, String language, Router router, final LanguageStorage languageStorage, DefaultBooks defaultBooks) {
        String strM101715t;
        super(file, view, language);
        Intrinsics.m151744j(dbHelper, "dbHelper");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(defaultBooks, "defaultBooks");
        this.bookEntity = bookEntity;
        View viewFindViewById = view.findViewById(R.id.f111082h);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.titleEditText = (EditText) viewFindViewById;
        EpubBook epubBookM100331b = null;
        try {
            epubBookM100331b = FileParser.f106021a.m100331b(file);
        } catch (BookException e3) {
            e3.printStackTrace();
            activity.mo102099r(e3.getErrorMessage());
        } catch (OutOfMemoryError e4) {
            e4.printStackTrace();
            activity.mo102079B(com.kursx.smartbook.shared.R.string.f117709b5);
        }
        EpubBook epubBook = epubBookM100331b;
        View viewM108791l = ViewExtensionsKt.m108791l(view, R.id.f111085k);
        if (epubBook != null) {
            this.epub = epubBook;
            if (this.bookEntity == null) {
                StringUtil stringUtil = StringUtil.f107087a;
                String strM161749i = epubBook.m161749i();
                Intrinsics.m151743i(strM161749i, "getTitle(...)");
                String strM101068k = stringUtil.m101068k(strM161749i);
                strM101068k = strM101068k.length() == 0 ? String.valueOf(new Date().getTime()) : strM101068k;
                this.bookEntity = dbHelper.getBooksDao().mo101436b(((Object) strM101068k) + FileExtension.EPUB.getValue());
            }
            DropDown dropDown = (DropDown) view.findViewById(R.id.f111084j);
            BookEntity bookEntity2 = this.bookEntity;
            m103931e((bookEntity2 == null || (strM101715t = bookEntity2.m101715t()) == null) ? languageStorage.m108348n(epubBook.m161745d().m161776c()) : strM101715t);
            String name = file.getName();
            Intrinsics.m151743i(name, "getName(...)");
            if (defaultBooks.m103950k(name)) {
                Intrinsics.m151741g(dropDown);
                ViewExtensionsKt.m108796q(dropDown);
                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.f111079e);
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.m26177p(constraintLayout);
                constraintSet.m26181t(R.id.f111085k, 6, 0, 6, 0);
                constraintSet.m26171i(constraintLayout);
            } else {
                LanguageSpinnerAdapter.Companion companion = LanguageSpinnerAdapter.INSTANCE;
                Intrinsics.m151741g(dropDown);
                LanguageSpinnerAdapter.Companion.m108321m(companion, router, dropDown, getBookLanguage(), languageStorage, 0, new Function1() { // from class: com.kursx.smartbook.load.epub.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EpubDescriptionView.m104020g(this.f111127b, dbHelper, (String) obj);
                    }
                }, 16, null);
            }
            ViewExtensionsKt.m108795p(viewM108791l);
            Resource resourceM161742a = epubBook.m161742a();
            if (resourceM161742a != null) {
                try {
                    View viewFindViewById2 = view.findViewById(R.id.f111083i);
                    Intrinsics.m151743i(viewFindViewById2, r14);
                    ImageView imageView = (ImageView) viewFindViewById2;
                    Coil.m42789a(imageView.getContext()).mo42823a(new ImageRequest.Builder(imageView.getContext()).m43215b(resourceM161742a.mo161769a()).m43219k(imageView).m43214a());
                } catch (OutOfMemoryError e5) {
                    String name2 = file.getName();
                    Intrinsics.m151743i(name2, "getName(...)");
                    LoggerKt.m108355b(e5, name2);
                    Unit unit = Unit.f175455a;
                }
            } else {
                ViewExtensionsKt.m108795p(ViewExtensionsKt.m108791l(view, R.id.f111083i));
            }
            List listM161774a = epubBook.m161745d().m161774a();
            Intrinsics.m151743i(listM161774a, "getAuthors(...)");
            m103930d(CollectionsKt.m151091E0(listM161774a, ", ", null, null, 0, null, null, 62, null));
            final BookEntity bookEntity3 = this.bookEntity;
            if (bookEntity3 != null) {
                EditText editText = this.titleEditText;
                String string = editText.getContext().getString(com.kursx.smartbook.shared.R.string.f117907x2);
                Intrinsics.m151743i(string, "getString(...)");
                editText.setText(bookEntity3.m101709n(string));
                this.titleEditText.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.load.epub.EpubDescriptionView$special$$inlined$addTextChangedListener$default$1
                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s2) {
                        Object next;
                        Iterator it = bookEntity3.getLangs().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.m151739e(((LangEntity) next).getLang(), languageStorage.m108345j()));
                        LangEntity langEntity = (LangEntity) next;
                        if (langEntity == null) {
                            bookEntity3.m101689V(String.valueOf(s2));
                            dbHelper.getBooksDao().mo101438d(bookEntity3);
                        } else {
                            langEntity.m101779f(String.valueOf(s2));
                            dbHelper.getBooksDao().mo101441g(langEntity);
                        }
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence text, int start, int before, int count) {
                    }
                });
            } else {
                this.titleEditText.setText(epubBook.m161749i());
            }
            DisplayManager displayManager = DisplayManager.f117298a;
            boolean z2 = getAuthor().length() > 0;
            View viewFindViewById3 = view.findViewById(R.id.f111081g);
            Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
            List listM161774a2 = epubBook.m161745d().m161774a();
            Intrinsics.m151743i(listM161774a2, "getAuthors(...)");
            displayManager.m108241c(z2, viewFindViewById3, CollectionsKt.m151091E0(listM161774a2, "\n", null, null, 0, null, null, 62, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m104020g(EpubDescriptionView epubDescriptionView, DatabaseHelper databaseHelper, String lang) {
        Intrinsics.m151744j(lang, "lang");
        epubDescriptionView.m103931e(lang);
        BookEntity bookEntity = epubDescriptionView.bookEntity;
        if (bookEntity != null) {
            bookEntity.m101687T(epubDescriptionView.getBookLanguage());
            databaseHelper.getBooksDao().mo101438d(bookEntity);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final BookEntity getBookEntity() {
        return this.bookEntity;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final EpubBook getEpub() {
        return this.epub;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final EditText getTitleEditText() {
        return this.titleEditText;
    }
}
