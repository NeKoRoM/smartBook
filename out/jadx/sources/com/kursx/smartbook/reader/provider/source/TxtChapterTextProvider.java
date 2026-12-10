package com.kursx.smartbook.reader.provider.source;

import com.google.gson.Gson;
import com.json.C14170v8;
import com.kursx.smartbook.book.text.SBBookTextProvider;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.binder.TxtBinder;
import com.kursx.smartbook.reader.item.ParagraphItem;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Splitter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\rj\b\u0012\u0004\u0012\u00020\u0002`\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R&\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00020\rj\b\u0012\u0004\u0012\u00020\u0002`\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006'²\u0006\u0012\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\nX\u008a\u0084\u0002²\u0006\u0012\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 8\nX\u008a\u0084\u0002²\u0006\u0012\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\nX\u008a\u0084\u0002²\u0006\u0012\u0010%\u001a\b\u0012\u0004\u0012\u00020!0 8\nX\u008a\u0084\u0002²\u0006\u0012\u0010&\u001a\b\u0012\u0004\u0012\u00020!0 8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/source/TxtChapterTextProvider;", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "Lcom/kursx/smartbook/reader/item/ParagraphItem;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/prefs/Preferences;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "A", "()Ljava/util/ArrayList;", "", C14170v8.h.f104147L, "z", "(I)Lcom/kursx/smartbook/reader/item/ParagraphItem;", "c", "Ljava/util/ArrayList;", "paragraphs", "Lcom/kursx/smartbook/reader/binder/TxtBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/reader/binder/TxtBinder;", "y", "()Lcom/kursx/smartbook/reader/binder/TxtBinder;", "setBinder", "(Lcom/kursx/smartbook/reader/binder/TxtBinder;)V", "binder", "", "", "list1", "list2", "list3", "list4", "list5", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TxtChapterTextProvider extends ChapterTextProvider<ParagraphItem> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ArrayList paragraphs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private TxtBinder binder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TxtChapterTextProvider(BookEntity bookEntity, Bookmark bookmark, FilesManager filesManager, Preferences prefs) {
        super(bookEntity, bookmark.m101751d());
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(bookmark, "bookmark");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(prefs, "prefs");
        this.paragraphs = new ArrayList();
        int i3 = 0;
        this.binder = new TxtBinder(prefs.m104950k(SBKey.SETTINGS_REVERSE_READING.f112698c.m104992b(getBook().getFilename()), false));
        File fileM100342b = SBBookTextProvider.INSTANCE.m100342b(filesManager, getBook(), bookmark.m101751d());
        FilesManager.Companion companion = FilesManager.INSTANCE;
        File file = new File(fileM100342b, companion.m101118a());
        File file2 = new File(fileM100342b, companion.m101119b());
        final String string = StringsKt.m158044o1(filesManager.m101114i(file, getBook().getEncoding())).toString();
        Splitter.Companion companion2 = Splitter.INSTANCE;
        List listM108507d = companion2.m108507d(string, getBook().getSplitter());
        if (listM108507d.size() == 1 && string.length() > 100 && Intrinsics.m151739e(getBook().getSplitter(), companion2.m108506b(getBook().m101715t())) && new Regex("([.?!])[\\s\\n]").m157907b(string)) {
            final Lazy lazyB = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.provider.source.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TxtChapterTextProvider.m105842n(string);
                }
            });
            final Lazy lazyB2 = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.provider.source.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TxtChapterTextProvider.m105845q(string);
                }
            });
            final Lazy lazyB3 = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.provider.source.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TxtChapterTextProvider.m105847s(string);
                }
            });
            final Lazy lazyB4 = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.provider.source.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TxtChapterTextProvider.m105849u(string);
                }
            });
            final Lazy lazyB5 = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.provider.source.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TxtChapterTextProvider.m105851w(string);
                }
            });
            listM108507d = m105846r(lazyB2).size() > 1 ? m105846r(lazyB2) : m105848t(lazyB3).size() > 1 ? m105848t(lazyB3) : m105850v(lazyB4).size() > 1 ? m105850v(lazyB4) : m105852x(lazyB5);
            new Thread(new Runnable() { // from class: com.kursx.smartbook.reader.provider.source.f
                @Override // java.lang.Runnable
                public final void run() {
                    TxtChapterTextProvider.m105844p(string, lazyB, lazyB2, lazyB3, lazyB4, lazyB5);
                }
            }).start();
        }
        List listM108507d2 = file2.exists() ? companion2.m108507d(filesManager.m101114i(file2, getBook().getEncoding()), getBook().getSplitter()) : null;
        for (Object obj : listM108507d) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            this.paragraphs.add(new ParagraphItem((String) obj, listM108507d2 != null ? (String) CollectionsKt.m151154x0(listM108507d2, i3) : null));
            i3 = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final List m105842n(String str) {
        return new Regex("(?<=[.!?][\"”»])|(?<=[.!?])[\\s\\n]").m157915n(str, 0);
    }

    /* JADX INFO: renamed from: o */
    private static final List m105843o(Lazy lazy) {
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m105844p(String str, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5) {
        LoggerKt.m108356c(new Exception(new Gson().m87090v(MapsKt.m151210o(TuplesKt.m150704a("(?<=[.!?][\"”»])|(?<=[.!?])[\\s\\n]", Integer.valueOf(m105843o(lazy).size())), TuplesKt.m150704a("(?<=[.?!])[\\s\\n]", Integer.valueOf(m105846r(lazy2).size())), TuplesKt.m150704a("\\(?<=[.?!])[\\s\\n]", Integer.valueOf(new Regex("(?<=[.?!])[\\s\\n]").m157915n(str, 0).size())), TuplesKt.m150704a("(?<=[.?!])", Integer.valueOf(m105848t(lazy3).size())), TuplesKt.m150704a("[.?!]", Integer.valueOf(m105850v(lazy4).size())), TuplesKt.m150704a(".", Integer.valueOf(m105852x(lazy5).size())), TuplesKt.m150704a("t(?<=[.!?][\"”»])|(?<=[.!?])[\\s\\n]", new Regex("(?<=[.!?][\"”»])|(?<=[.!?])[\\s\\n]").m157915n("test. test", 0)), TuplesKt.m150704a("t(?<=[.?!])[\\s\\n]", new Regex("(?<=[.?!])[\\s\\n]").m157915n("test. test", 0)), TuplesKt.m150704a("t(?<=[.?!])", new Regex("(?<=[.?!])").m157915n("test. test", 0)), TuplesKt.m150704a("t[.?!]", new Regex("[.?!]").m157915n("test. test", 0)), TuplesKt.m150704a("text", str)))), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final List m105845q(String str) {
        return new Regex("(?<=[.?!])[\\s\\n]").m157915n(str, 0);
    }

    /* JADX INFO: renamed from: r */
    private static final List m105846r(Lazy lazy) {
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final List m105847s(String str) {
        return new Regex("(?<=[.?!])").m157915n(str, 0);
    }

    /* JADX INFO: renamed from: t */
    private static final List m105848t(Lazy lazy) {
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final List m105849u(String str) {
        return new Regex("[.?!]").m157915n(str, 0);
    }

    /* JADX INFO: renamed from: v */
    private static final List m105850v(Lazy lazy) {
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final List m105851w(String str) {
        return StringsKt.m157995O0(str, new String[]{"."}, false, 0, 6, null);
    }

    /* JADX INFO: renamed from: x */
    private static final List m105852x(Lazy lazy) {
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: A, reason: from getter */
    public ArrayList getParagraphs() {
        return this.paragraphs;
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: y, reason: from getter */
    public TxtBinder getBinder() {
        return this.binder;
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public ParagraphItem mo105813d(int position) {
        Object obj = this.paragraphs.get(position);
        Intrinsics.m151743i(obj, "get(...)");
        return (ParagraphItem) obj;
    }
}
