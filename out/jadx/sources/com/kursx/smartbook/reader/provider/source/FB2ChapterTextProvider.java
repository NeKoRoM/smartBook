package com.kursx.smartbook.reader.provider.source;

import com.json.C14170v8;
import com.kursx.fb2.C14346P;
import com.kursx.fb2.EmptyLine;
import com.kursx.fb2.FictionBook;
import com.kursx.fb2.Image;
import com.kursx.fb2.Poem;
import com.kursx.fb2.Section;
import com.kursx.fb2.Stanza;
import com.kursx.fb2.Subtitle;
import com.kursx.fb2.Tag;
import com.kursx.fb2.Title;
import com.kursx.fb2.child.TitleChild;
import com.kursx.smartbook.book.text.Fb2BookTextProviderKt;
import com.kursx.smartbook.p211db.ChapterNotFound;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.reader.binder.SectionChildBinder;
import com.kursx.smartbook.reader.item.ElementItem;
import com.kursx.smartbook.reader.item.EmptyItem;
import com.kursx.smartbook.reader.item.ImageItem;
import com.kursx.smartbook.reader.item.PItem;
import com.kursx.smartbook.reader.item.ReaderItem;
import com.kursx.smartbook.reader.item.SubTitleItem;
import com.kursx.smartbook.reader.item.TitleItem;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0011j\b\u0012\u0004\u0012\u00020\u0002`\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0011j\b\u0012\u0004\u0012\u00020\u0002`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010)\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/source/FB2ChapterTextProvider;", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "Lcom/kursx/smartbook/reader/item/ReaderItem;", "Lcom/kursx/fb2/FictionBook;", "fb2", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "<init>", "(Lcom/kursx/fb2/FictionBook;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;)V", "", "Lcom/kursx/fb2/Tag;", "sectionChild", "", "l", "(Ljava/util/List;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/ArrayList;", "", C14170v8.h.f104147L, "j", "(I)Lcom/kursx/smartbook/reader/item/ReaderItem;", "c", "Lcom/kursx/fb2/FictionBook;", "i", "()Lcom/kursx/fb2/FictionBook;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/ArrayList;", "childs", "", "e", "Ljava/lang/String;", "sectionName", "Lcom/kursx/smartbook/reader/binder/SectionChildBinder;", "f", "Lcom/kursx/smartbook/reader/binder/SectionChildBinder;", "h", "()Lcom/kursx/smartbook/reader/binder/SectionChildBinder;", "binder", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FB2ChapterTextProvider extends ChapterTextProvider<ReaderItem> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FictionBook fb2;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ArrayList childs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String sectionName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final SectionChildBinder binder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FB2ChapterTextProvider(FictionBook fb2, BookEntity bookEntity, Bookmark bookmark) throws ChapterNotFound {
        super(bookEntity, bookmark.m101751d());
        Intrinsics.m151744j(fb2, "fb2");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(bookmark, "bookmark");
        this.fb2 = fb2;
        this.childs = new ArrayList();
        this.binder = new SectionChildBinder(bookEntity);
        List listM101751d = bookmark.m101751d();
        Section section = (Section) CollectionsKt.m151154x0(Fb2BookTextProviderKt.m100329a(fb2), ((Number) listM101751d.get(0)).intValue());
        if (section == null) {
            throw new ChapterNotFound(listM101751d);
        }
        this.sectionName = section.m99314i(", ", ". ");
        int size = listM101751d.size();
        for (int i3 = 1; i3 < size; i3++) {
            List listM99313h = section.m99313h();
            Intrinsics.m151743i(listM99313h, "getSections(...)");
            section = (Section) CollectionsKt.m151154x0(listM99313h, ((Number) listM101751d.get(i3)).intValue());
            if (section == null) {
                throw new ChapterNotFound(listM101751d);
            }
        }
        List listM99310e = section.m99310e();
        Intrinsics.m151743i(listM99310e, "getChilds(...)");
        m105820l(listM99310e);
    }

    /* JADX INFO: renamed from: l */
    private final void m105820l(List sectionChild) {
        Iterator it = sectionChild.iterator();
        while (it.hasNext()) {
            Tag tag = (Tag) it.next();
            if (tag instanceof Title) {
                List<TitleChild> listM99320b = ((Title) tag).m99320b();
                Intrinsics.m151743i(listM99320b, "choice(...)");
                for (TitleChild titleChild : listM99320b) {
                    if (titleChild instanceof C14346P) {
                        this.childs.add(new TitleItem((C14346P) titleChild));
                    } else {
                        this.childs.add(new EmptyItem());
                    }
                }
            } else if (tag instanceof Subtitle) {
                Subtitle subtitle = (Subtitle) tag;
                this.childs.add(new SubTitleItem(subtitle));
                Iterator it2 = subtitle.m99302d().iterator();
                Intrinsics.m151743i(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Image image = (Image) it2.next();
                    ArrayList arrayList = this.childs;
                    Intrinsics.m151741g(image);
                    arrayList.add(new ImageItem(image));
                }
            } else if (tag instanceof C14346P) {
                C14346P c14346p = (C14346P) tag;
                this.childs.add(new PItem(c14346p));
                Iterator it3 = c14346p.m99302d().iterator();
                Intrinsics.m151743i(it3, "iterator(...)");
                while (it3.hasNext()) {
                    Image image2 = (Image) it3.next();
                    ArrayList arrayList2 = this.childs;
                    Intrinsics.m151741g(image2);
                    arrayList2.add(new ImageItem(image2));
                }
            } else if (tag instanceof EmptyLine) {
                this.childs.add(new EmptyItem());
            } else if (tag instanceof Stanza) {
                List listM99319b = ((Stanza) tag).m99319b();
                Intrinsics.m151743i(listM99319b, "sequence(...)");
                m105820l(listM99319b);
                this.childs.add(new EmptyItem());
            } else if (tag instanceof Poem) {
                List listM99305b = ((Poem) tag).m99305b();
                Intrinsics.m151743i(listM99305b, "sequence(...)");
                m105820l(listM99305b);
            } else if (tag instanceof Image) {
                this.childs.add(new ImageItem((Image) tag));
            } else {
                this.childs.add(new ElementItem(tag));
            }
        }
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: h, reason: from getter and merged with bridge method [inline-methods] */
    public SectionChildBinder getBinder() {
        return this.binder;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final FictionBook getFb2() {
        return this.fb2;
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ReaderItem mo105813d(int position) {
        Object obj = this.childs.get(position);
        Intrinsics.m151743i(obj, "get(...)");
        return (ReaderItem) obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: k, reason: from getter and merged with bridge method [inline-methods] */
    public ArrayList getParagraphs() {
        return this.childs;
    }
}
