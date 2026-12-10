package com.kursx.smartbook.book.text;

import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.kursx.fb2.C14346P;
import com.kursx.fb2.Image;
import com.kursx.fb2.Section;
import com.kursx.fb2.Title;
import com.kursx.smartbook.p211db.ChapterNotFound;
import com.kursx.smartbook.p211db.OutOfMemoryBookException;
import com.kursx.smartbook.p211db.SimpleBookException;
import com.kursx.smartbook.p211db.WrongBookFile;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import nl.siegmann.epublib.domain.EpubBook;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.domain.ResourceReference;
import nl.siegmann.epublib.domain.SpineReference;
import nl.siegmann.epublib.domain.TOCReference;
import org.jsoup.Jsoup;
import org.w3c.dom.DOMException;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0012j\b\u0012\u0004\u0012\u00020\u000f`\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/EpubBookTextProvider;", "Lcom/kursx/smartbook/book/text/XMLBookTextProvider;", "Lnl/siegmann/epublib/domain/EpubBook;", "epub", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "<init>", "(Lnl/siegmann/epublib/domain/EpubBook;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/dao/BookmarksDao;)V", "", "", "chaptersPath", "Lcom/kursx/fb2/Section;", "l", "(Ljava/util/List;)Lcom/kursx/fb2/Section;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "h", "()Ljava/util/ArrayList;", "e", "Lnl/siegmann/epublib/domain/EpubBook;", "getEpub", "()Lnl/siegmann/epublib/domain/EpubBook;", "setEpub", "(Lnl/siegmann/epublib/domain/EpubBook;)V", "f", "Companion", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EpubBookTextProvider extends XMLBookTextProvider {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private EpubBook epub;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ji\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t24\u0010\u000f\u001a0\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\u0012\u0004\u0012\u00028\u00000\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00190\rj\b\u0012\u0004\u0012\u00020\u0019`\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00190\rj\b\u0012\u0004\u0012\u00020\u0019`\u000eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010(J\u0097\u0001\u0010-\u001a\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\"\b\b\u0000\u0010\u0004*\u00020\u00012\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u001224\u0010\u000f\u001a0\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\u0012\u0004\u0012\u00028\u00000\u000b2\u001e\u0010,\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00028\u00000+¢\u0006\u0004\b-\u0010.J+\u00103\u001a\u0002022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00100\u001a\u00020/2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b5\u00106J\u001d\u0010:\u001a\u00020\u001f*\u00020\u001c2\n\u00109\u001a\u000607j\u0002`8¢\u0006\u0004\b:\u0010;J-\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\f2\b\b\u0002\u0010?\u001a\u00020#¢\u0006\u0004\b@\u0010A¨\u0006C²\u0006\f\u0010B\u001a\u00020\f8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/EpubBookTextProvider$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "version", "Lnl/siegmann/epublib/domain/TOCReference;", "tocReference", "", "path", "Lkotlin/Function3;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "creator", "u", "(ILnl/siegmann/epublib/domain/TOCReference;Ljava/util/List;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "Lnl/siegmann/epublib/domain/EpubBook;", "epub", "Lnl/siegmann/epublib/domain/ResourceReference;", "l", "(Lnl/siegmann/epublib/domain/EpubBook;I)Ljava/util/List;", "Lorg/w3c/dom/NodeList;", "nodeList", "Lcom/kursx/fb2/Tag;", "t", "(Lorg/w3c/dom/NodeList;)Ljava/util/ArrayList;", "Lorg/w3c/dom/Node;", "node", "list", "", "e", "(Lorg/w3c/dom/Node;Ljava/util/ArrayList;)V", "child", "", "s", "(Lorg/w3c/dom/Node;)Z", "tag", "j", "(Lorg/w3c/dom/Node;Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "creatorSpine", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/Context;ILnl/siegmann/epublib/domain/EpubBook;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;)Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "chaptersPath", "Lcom/kursx/fb2/Section;", TtmlNode.TAG_P, "(Lnl/siegmann/epublib/domain/EpubBook;Lcom/kursx/smartbook/db/table/BookEntity;Ljava/util/List;)Lcom/kursx/fb2/Section;", "r", "(Lorg/w3c/dom/Node;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "buf", CampaignEx.JSON_KEY_AD_Q, "(Lorg/w3c/dom/Node;Ljava/lang/StringBuilder;)V", "", "content", "encoding", "jsouped", "f", "([BLjava/lang/String;Z)Ljava/util/List;", "string", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: e */
        private final void m100312e(Node node, ArrayList list) {
            String string;
            if (m100321s(node)) {
                String strM100328r = m100328r(node);
                if (strM100328r == null || (string = StringsKt.m158044o1(strM100328r).toString()) == null) {
                    string = "";
                }
                if (string.length() > 0) {
                    list.add(new C14346P(string));
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ List m100313g(Companion companion, byte[] bArr, String str, boolean z2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                z2 = false;
            }
            return companion.m100324f(bArr, str, z2);
        }

        /* JADX INFO: renamed from: h */
        private static final String m100314h(Lazy lazy) {
            return (String) lazy.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final String m100315i(byte[] bArr) {
            return new String(bArr, Charsets.UTF_8);
        }

        /* JADX INFO: renamed from: j */
        private final boolean m100316j(Node node, String tag) {
            NodeList childNodes = node.getChildNodes();
            int length = childNodes.getLength();
            for (int i3 = 0; i3 < length; i3++) {
                Node nodeItem = childNodes.item(i3);
                if (nodeItem.hasChildNodes()) {
                    Intrinsics.m151741g(nodeItem);
                    if (m100316j(nodeItem, tag)) {
                        return true;
                    }
                }
                if (Intrinsics.m151739e(nodeItem.getNodeName(), tag)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: l */
        private final List m100317l(EpubBook epub, int version) {
            Object next;
            ArrayList arrayList = new ArrayList();
            final Regex regex = new Regex("The Project Gutenberg eBook of .*, by .*");
            Function1 function1 = new Function1() { // from class: com.kursx.smartbook.book.text.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(EpubBookTextProvider.Companion.m100318m(regex, (TOCReference) obj));
                }
            };
            if (version == 1) {
                List listM161836c = epub.m161748g().m161836c();
                Intrinsics.m151743i(listM161836c, "getTocReferences(...)");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listM161836c) {
                    if (((Boolean) function1.invoke(obj)).booleanValue()) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
                List listM161834a = epub.m161748g().m161834a(version);
                final ArrayList arrayList3 = new ArrayList();
                for (SpineReference spineReference : epub.m161747f().m161825d()) {
                    String strM161804b = spineReference.m161804b();
                    if (strM161804b != null) {
                        arrayList3.add(strM161804b);
                        Intrinsics.m151741g(listM161834a);
                        Iterator it = listM161834a.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.m151739e((String) next, spineReference.m161804b()));
                        if (next == null) {
                            arrayList.add(spineReference);
                        }
                    }
                }
                final Function2 function2 = new Function2() { // from class: com.kursx.smartbook.book.text.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Integer.valueOf(EpubBookTextProvider.Companion.m100319n(arrayList3, (ResourceReference) obj2, (ResourceReference) obj3));
                    }
                };
                CollectionsKt.m151059D(arrayList, new Comparator() { // from class: com.kursx.smartbook.book.text.h
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return EpubBookTextProvider.Companion.m100320o(function2, obj2, obj3);
                    }
                });
            } else {
                List listM161834a2 = epub.m161748g().m161834a(version);
                for (SpineReference spineReference2 : epub.m161747f().m161825d()) {
                    if (listM161834a2.contains(spineReference2.m161804b())) {
                        break;
                    }
                    arrayList.add(spineReference2);
                }
                List listM161836c2 = epub.m161748g().m161836c();
                Intrinsics.m151743i(listM161836c2, "getTocReferences(...)");
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : listM161836c2) {
                    if (((Boolean) function1.invoke(obj2)).booleanValue()) {
                        arrayList4.add(obj2);
                    }
                }
                arrayList.addAll(arrayList4);
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final boolean m100318m(Regex regex, TOCReference it) {
            Intrinsics.m151744j(it, "it");
            String strM161838d = it.m161838d();
            return (strM161838d == null || !regex.m157911i(strM161838d)) && !Intrinsics.m151739e(it.m161838d(), "THE FULL PROJECT GUTENBERG LICENSE");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static final int m100319n(ArrayList arrayList, ResourceReference resourceReference, ResourceReference resourceReference2) {
            if ((resourceReference instanceof TOCReference) && (resourceReference2 instanceof TOCReference)) {
                return 0;
            }
            return CollectionsKt.m151158z0(arrayList, resourceReference.m161804b()) - CollectionsKt.m151158z0(arrayList, resourceReference2.m161804b());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final int m100320o(Function2 function2, Object obj, Object obj2) {
            return ((Number) function2.invoke(obj, obj2)).intValue();
        }

        /* JADX INFO: renamed from: s */
        private final boolean m100321s(Node child) {
            return (child.getNodeType() == 8 || child.getNodeType() == 7) ? false : true;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x004d  */
        /* JADX WARN: Code duplicated, block: B:15:0x0057  */
        /* JADX WARN: Code duplicated, block: B:16:0x005f  */
        /* JADX WARN: Code duplicated, block: B:18:0x0065  */
        /* JADX WARN: Code duplicated, block: B:19:0x0074  */
        /* JADX WARN: Code duplicated, block: B:25:0x0090  */
        /* JADX WARN: Code duplicated, block: B:27:0x009c  */
        /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:41:0x00e1 A[SYNTHETIC] */
        /* JADX INFO: renamed from: t */
        private final ArrayList m100322t(NodeList nodeList) {
            ArrayList arrayList = new ArrayList();
            int length = nodeList.getLength();
            for (int i3 = 0; i3 < length; i3++) {
                Node nodeItem = nodeList.item(i3);
                if (!Intrinsics.m151739e(nodeItem.getNodeName(), "script")) {
                    if (Intrinsics.m151739e(nodeItem.getNodeName(), TtmlNode.TAG_P)) {
                        Intrinsics.m151741g(nodeItem);
                        if (m100316j(nodeItem, "img") || m100316j(nodeItem, "image")) {
                            NodeList childNodes = nodeItem.getChildNodes();
                            Intrinsics.m151743i(childNodes, "getChildNodes(...)");
                            arrayList.addAll(m100322t(childNodes));
                        } else if (Intrinsics.m151739e(nodeItem.getNodeName(), TtmlNode.TAG_P)) {
                            Intrinsics.m151741g(nodeItem);
                            m100312e(nodeItem, arrayList);
                        } else if (nodeItem.hasChildNodes()) {
                            NodeList childNodes2 = nodeItem.getChildNodes();
                            Intrinsics.m151743i(childNodes2, "getChildNodes(...)");
                            arrayList.addAll(m100322t(childNodes2));
                        } else if (Intrinsics.m151739e(nodeItem.getNodeName(), "img") && !Intrinsics.m151739e(nodeItem.getNodeName(), "image")) {
                            Intrinsics.m151741g(nodeItem);
                            m100312e(nodeItem, arrayList);
                        } else if (nodeItem.getAttributes().getNamedItem("src") != null) {
                            Image image = new Image();
                            image.m99299c(nodeItem.getAttributes().getNamedItem("src").getNodeValue());
                            arrayList.add(new C14346P(image));
                        } else if (nodeItem.getAttributes().getNamedItem("xlink:href") != null) {
                            Image image2 = new Image();
                            image2.m99299c(nodeItem.getAttributes().getNamedItem("xlink:href").getNodeValue());
                            arrayList.add(new C14346P(image2));
                        }
                    } else if (Intrinsics.m151739e(nodeItem.getNodeName(), TtmlNode.TAG_P)) {
                        Intrinsics.m151741g(nodeItem);
                        m100312e(nodeItem, arrayList);
                    } else if (nodeItem.hasChildNodes()) {
                        NodeList childNodes3 = nodeItem.getChildNodes();
                        Intrinsics.m151743i(childNodes3, "getChildNodes(...)");
                        arrayList.addAll(m100322t(childNodes3));
                    } else if (Intrinsics.m151739e(nodeItem.getNodeName(), "img")) {
                        if (nodeItem.getAttributes().getNamedItem("src") != null) {
                            Image image3 = new Image();
                            image3.m99299c(nodeItem.getAttributes().getNamedItem("src").getNodeValue());
                            arrayList.add(new C14346P(image3));
                        } else if (nodeItem.getAttributes().getNamedItem("xlink:href") != null) {
                            Image image4 = new Image();
                            image4.m99299c(nodeItem.getAttributes().getNamedItem("xlink:href").getNodeValue());
                            arrayList.add(new C14346P(image4));
                        }
                    } else if (nodeItem.getAttributes().getNamedItem("src") != null) {
                        Image image5 = new Image();
                        image5.m99299c(nodeItem.getAttributes().getNamedItem("src").getNodeValue());
                        arrayList.add(new C14346P(image5));
                    } else if (nodeItem.getAttributes().getNamedItem("xlink:href") != null) {
                        Image image6 = new Image();
                        image6.m99299c(nodeItem.getAttributes().getNamedItem("xlink:href").getNodeValue());
                        arrayList.add(new C14346P(image6));
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: u */
        private final Object m100323u(int version, TOCReference tocReference, List path, Function3 creator) {
            String strM161793b;
            ArrayList arrayList = new ArrayList();
            List listM161831e = tocReference.m161831e(version);
            Intrinsics.m151743i(listM161831e, "getChildren(...)");
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listM161831e.iterator();
            while (true) {
                String str = "";
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                TOCReference tOCReference = (TOCReference) next;
                Resource resourceM161803a = tOCReference.m161803a();
                if (resourceM161803a != null && (strM161793b = resourceM161803a.m161793b()) != null) {
                    str = strM161793b;
                }
                Object objM161804b = tOCReference.m161804b();
                if (objM161804b == null) {
                    objM161804b = Integer.valueOf(tOCReference.hashCode());
                }
                if (hashSet.add(str + objM161804b)) {
                    arrayList2.add(next);
                }
            }
            int i3 = 0;
            for (Object obj : arrayList2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                TOCReference tOCReference2 = (TOCReference) obj;
                Companion companion = EpubBookTextProvider.INSTANCE;
                Intrinsics.m151741g(tOCReference2);
                arrayList.add(companion.m100323u(version, tOCReference2, CollectionsKt.m151107U0(path, Integer.valueOf(i3)), creator));
                i3 = i4;
            }
            String strM161838d = tocReference.m161838d();
            return creator.invoke(strM161838d != null ? strM161838d : "", path, arrayList);
        }

        /* JADX INFO: renamed from: f */
        public final List m100324f(final byte[] content, String encoding, boolean jsouped) throws ParserConfigurationException {
            Intrinsics.m151744j(content, "content");
            Intrinsics.m151744j(encoding, "encoding");
            DocumentBuilder documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            ArrayList arrayList = new ArrayList();
            try {
                InputSource inputSource = new InputSource(new ByteArrayInputStream(content));
                inputSource.setEncoding(encoding);
                Node nodeItem = documentBuilderNewDocumentBuilder.parse(inputSource).getElementsByTagName("body").item(0);
                if (nodeItem != null) {
                    NodeList childNodes = nodeItem.getChildNodes();
                    Intrinsics.m151741g(childNodes);
                    arrayList.addAll(m100322t(childNodes));
                }
            } catch (DOMException e3) {
                e3.printStackTrace();
                arrayList.add(new C14346P("DOMException"));
                String message = e3.getMessage();
                if (message != null) {
                    arrayList.add(new C14346P(message));
                }
                arrayList.add(new C14346P("This chapter is broken"));
                arrayList.add(new C14346P("Send this book to kursxinc@gmail.com"));
            } catch (SAXException e4) {
                e4.printStackTrace();
                if (!jsouped) {
                    Charset charset = Charsets.UTF_8;
                    String strM164252G0 = Jsoup.m164089a(new String(content, charset)).m164252G0();
                    Intrinsics.m151743i(strM164252G0, "html(...)");
                    byte[] bytes = strM164252G0.getBytes(charset);
                    Intrinsics.m151743i(bytes, "getBytes(...)");
                    return m100324f(bytes, encoding, true);
                }
                if (e4 instanceof SAXParseException) {
                    Lazy lazyB = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.book.text.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EpubBookTextProvider.Companion.m100315i(content);
                        }
                    });
                    Regex regex = new Regex(">\\s*<br>\\s*<");
                    String message2 = e4.getMessage();
                    if (KotlinExtensionsKt.m108754i(message2 != null ? Boolean.valueOf(StringsKt.m157971R(message2, "expected: /br read: ", false, 2, null)) : null) && regex.m157907b(m100314h(lazyB))) {
                        byte[] bytes2 = regex.m157912j(m100314h(lazyB), "><").getBytes(Charsets.UTF_8);
                        Intrinsics.m151743i(bytes2, "getBytes(...)");
                        return m100313g(this, bytes2, encoding, false, 4, null);
                    }
                    String message3 = e4.getMessage();
                    if (KotlinExtensionsKt.m108754i(message3 != null ? Boolean.valueOf(StringsKt.m157971R(message3, "expected: /meta read", false, 2, null)) : null)) {
                        byte[] bytes3 = new Regex("<meta [a-zA-Z=\\-\" 0-9,;\\/]+>").m157912j(m100314h(lazyB), "").getBytes(Charsets.UTF_8);
                        Intrinsics.m151743i(bytes3, "getBytes(...)");
                        if (content.length != bytes3.length) {
                            return m100313g(this, bytes3, encoding, false, 4, null);
                        }
                    } else {
                        arrayList.add(new C14346P("SAXParseException"));
                    }
                } else {
                    arrayList.add(new C14346P("SAXException"));
                }
                String message4 = e4.getMessage();
                if (message4 != null) {
                    arrayList.add(new C14346P(message4));
                }
                arrayList.add(new C14346P("This chapter is broken"));
                arrayList.add(new C14346P("Send this book to kursxinc@gmail.com"));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: k */
        public final ArrayList m100325k(Context context, int version, EpubBook epub, Function3 creator, Function2 creatorSpine) {
            String strM161804b;
            Intrinsics.m151744j(epub, "epub");
            Intrinsics.m151744j(creator, "creator");
            Intrinsics.m151744j(creatorSpine, "creatorSpine");
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (Object obj : m100317l(epub, version)) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                ResourceReference resourceReference = (ResourceReference) obj;
                try {
                    if (resourceReference instanceof TOCReference) {
                        arrayList.add(EpubBookTextProvider.INSTANCE.m100323u(version, (TOCReference) resourceReference, CollectionsKt.m151033e(Integer.valueOf(i3)), creator));
                    } else if ((resourceReference instanceof SpineReference) && ((SpineReference) resourceReference).m161803a().m161798g() == null) {
                        if (!ArraysKt.m150978h0(new String[]{"coverpage-wrapper", "cover"}, ((SpineReference) resourceReference).m161804b()) || i3 != 0) {
                            strM161804b = ((SpineReference) resourceReference).m161804b();
                        } else if (context == null || (strM161804b = context.getString(com.kursx.smartbook.shared.R.string.f117824o0)) == null) {
                            strM161804b = "";
                        }
                        if (strM161804b != null) {
                            arrayList.add(creatorSpine.invoke(strM161804b, CollectionsKt.m151033e(Integer.valueOf(i3))));
                        }
                    }
                } catch (ChapterNotFound e3) {
                    e3.printStackTrace();
                }
                i3 = i4;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: p */
        public final Section m100326p(EpubBook epub, BookEntity book, List chaptersPath) throws ChapterNotFound, SimpleBookException, OutOfMemoryBookException, WrongBookFile {
            Intrinsics.m151744j(epub, "epub");
            Intrinsics.m151744j(book, "book");
            Intrinsics.m151744j(chaptersPath, "chaptersPath");
            int iM101698c = (int) book.m101698c();
            ResourceReference resourceReference = (ResourceReference) CollectionsKt.m151154x0(m100317l(epub, (int) book.m101698c()), ((Number) chaptersPath.get(0)).intValue());
            if (resourceReference == null) {
                throw new ChapterNotFound(chaptersPath);
            }
            int size = chaptersPath.size();
            int i3 = 1;
            for (int i4 = 1; i4 < size; i4++) {
                if (!(resourceReference instanceof TOCReference)) {
                    throw WrongBookFile.f107759d;
                }
                List listM161831e = ((TOCReference) resourceReference).m161831e(iM101698c);
                Intrinsics.m151743i(listM161831e, "getChildren(...)");
                resourceReference = (TOCReference) CollectionsKt.m151154x0(listM161831e, ((Number) chaptersPath.get(i4)).intValue());
                if (resourceReference == null) {
                    throw new ChapterNotFound(chaptersPath);
                }
            }
            try {
                Resource resourceM161803a = resourceReference.m161803a();
                if (resourceM161803a == null) {
                    return new Section();
                }
                Section section = new Section();
                Companion companion = EpubBookTextProvider.INSTANCE;
                byte[] bArrMo161769a = resourceM161803a.mo161769a();
                Intrinsics.m151743i(bArrMo161769a, "getData(...)");
                String strM161795d = resourceM161803a.m161795d();
                Intrinsics.m151743i(strM161795d, "getInputEncoding(...)");
                section.m99309d(m100313g(companion, bArrMo161769a, strM161795d, false, 4, null));
                int iM161823b = epub.m161747f().m161823b(resourceM161803a.m161794c());
                List listM161834a = epub.m161748g().m161834a(iM101698c);
                if (listM161834a.contains(resourceM161803a.m161794c())) {
                    while (true) {
                        List listM161825d = epub.m161747f().m161825d();
                        Intrinsics.m151743i(listM161825d, "getSpineReferences(...)");
                        SpineReference spineReference = (SpineReference) CollectionsKt.m151154x0(listM161825d, iM161823b + i3);
                        if (spineReference == null || listM161834a.contains(spineReference.m161804b())) {
                            break;
                            break;
                        }
                        Companion companion2 = EpubBookTextProvider.INSTANCE;
                        byte[] bArrMo161769a2 = spineReference.m161803a().mo161769a();
                        Intrinsics.m151743i(bArrMo161769a2, "getData(...)");
                        String strM161795d2 = resourceM161803a.m161795d();
                        Intrinsics.m151743i(strM161795d2, "getInputEncoding(...)");
                        section.m99309d(m100313g(companion2, bArrMo161769a2, strM161795d2, false, 4, null));
                        i3++;
                    }
                }
                return section;
            } catch (IOException e3) {
                e3.printStackTrace();
                throw new SimpleBookException(e3, "Wrong epub file", book);
            } catch (OutOfMemoryError e4) {
                throw new OutOfMemoryBookException(e4);
            }
        }

        /* JADX INFO: renamed from: q */
        public final void m100327q(Node node, StringBuilder buf) {
            Intrinsics.m151744j(node, "<this>");
            Intrinsics.m151744j(buf, "buf");
            if (node.hasChildNodes()) {
                for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                    if (m100321s(firstChild)) {
                        m100327q(firstChild, buf);
                    }
                }
                return;
            }
            String nodeValue = node.getNodeValue();
            if (nodeValue != null) {
                buf.append(nodeValue);
                return;
            }
            if (node.getNodeType() == 5) {
                String nodeName = node.getNodeName();
                Intrinsics.m151743i(nodeName, "getNodeName(...)");
                if (nodeName.length() > 0) {
                    Spanned spannedFromHtml = Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(C14170v8.i.f104244c + node.getNodeName() + Word.TAGS_SPLITTER, 0) : Html.fromHtml(C14170v8.i.f104244c + node.getNodeName() + Word.TAGS_SPLITTER);
                    Intrinsics.m151741g(spannedFromHtml);
                    if (StringsKt.m158004U0(spannedFromHtml, C14170v8.i.f104244c, false, 2, null)) {
                        return;
                    }
                    buf.append((CharSequence) spannedFromHtml);
                }
            }
        }

        /* JADX INFO: renamed from: r */
        public final String m100328r(Node node) {
            Intrinsics.m151744j(node, "node");
            if (node.getNodeType() == 3) {
                StringBuilder sb = new StringBuilder();
                m100327q(node, sb);
                return sb.toString();
            }
            Node firstChild = node.getFirstChild();
            if (firstChild == null) {
                return "";
            }
            if (firstChild.getNextSibling() == null) {
                return m100321s(firstChild) ? firstChild.getTextContent() : "";
            }
            StringBuilder sb2 = new StringBuilder();
            for (Node firstChild2 = node.getFirstChild(); firstChild2 != null; firstChild2 = firstChild2.getNextSibling()) {
                if (m100321s(firstChild2)) {
                    m100327q(firstChild2, sb2);
                }
            }
            return sb2.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpubBookTextProvider(EpubBook epub, BookEntity bookEntity, BooksDao booksDao, BookmarksDao bookmarksDao) {
        super(booksDao, bookmarksDao, bookEntity);
        Intrinsics.m151744j(epub, "epub");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        this.epub = epub;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Section m100304o(EpubBookTextProvider epubBookTextProvider, String name, List path, ArrayList sections) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(sections, "sections");
        if (sections.size() <= 0) {
            return epubBookTextProvider.mo100307l(path);
        }
        Section section = new Section();
        section.m99318n(new Title(name));
        section.m99317m(sections);
        return section;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Section m100305p(EpubBookTextProvider epubBookTextProvider, String str, List path) {
        Intrinsics.m151744j(str, "<unused var>");
        Intrinsics.m151744j(path, "path");
        return epubBookTextProvider.mo100307l(path);
    }

    @Override // com.kursx.smartbook.book.text.XMLBookTextProvider
    /* JADX INFO: renamed from: h */
    public ArrayList mo100306h() {
        return INSTANCE.m100325k(null, (int) getBookEntity().m101698c(), this.epub, new Function3() { // from class: com.kursx.smartbook.book.text.b
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return EpubBookTextProvider.m100304o(this.f106064b, (String) obj, (List) obj2, (ArrayList) obj3);
            }
        }, new Function2() { // from class: com.kursx.smartbook.book.text.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return EpubBookTextProvider.m100305p(this.f106065b, (String) obj, (List) obj2);
            }
        });
    }

    @Override // com.kursx.smartbook.book.text.XMLBookTextProvider
    /* JADX INFO: renamed from: l */
    public Section mo100307l(List chaptersPath) {
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        return INSTANCE.m100326p(this.epub, getBookEntity(), chaptersPath);
    }
}
