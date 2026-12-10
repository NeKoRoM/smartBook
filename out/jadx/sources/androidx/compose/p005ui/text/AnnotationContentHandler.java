package androidx.compose.p005ui.text;

import android.text.Editable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0014\u001a\u00020\t2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\u0016\u0010\rJ \u0010\u0018\u001a\u00020\t2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00170\u0017H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J0\u0010\u001a\u001a\u00020\t2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u0015J0\u0010\u001b\u001a\u00020\t2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00170\u00172\u000e\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u00170\u0017H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001e\u001a\u00020\t2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u001d0\u001dH\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010 \u001a\u00020\t2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00170\u0017H\u0096\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b!\u0010\rJ0\u0010\"\u001a\u00020\t2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00170\u00172\u000e\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u00170\u0017H\u0096\u0001¢\u0006\u0004\b\"\u0010\u001cJ7\u0010'\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u00172\b\u0010$\u001a\u0004\u0018\u00010\u00172\b\u0010%\u001a\u0004\u0018\u00010\u00172\b\u0010&\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b'\u0010(J-\u0010)\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u00172\b\u0010$\u001a\u0004\u0018\u00010\u00172\b\u0010%\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,¨\u0006-"}, m150671d2 = {"Landroidx/compose/ui/text/AnnotationContentHandler;", "Lorg/xml/sax/ContentHandler;", "contentHandler", "Landroid/text/Editable;", "output", "<init>", "(Lorg/xml/sax/ContentHandler;Landroid/text/Editable;)V", "Lorg/xml/sax/Attributes;", "attributes", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/xml/sax/Attributes;)V", "a", "()V", "", "kotlin.jvm.PlatformType", "p0", "", "p1", "p2", "characters", "([CII)V", "endDocument", "", "endPrefixMapping", "(Ljava/lang/String;)V", "ignorableWhitespace", "processingInstruction", "(Ljava/lang/String;Ljava/lang/String;)V", "Lorg/xml/sax/Locator;", "setDocumentLocator", "(Lorg/xml/sax/Locator;)V", "skippedEntity", "startDocument", "startPrefixMapping", "uri", "localName", "qName", "atts", "startElement", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V", "endElement", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lorg/xml/sax/ContentHandler;", "Landroid/text/Editable;", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class AnnotationContentHandler implements ContentHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ContentHandler contentHandler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Editable output;

    public AnnotationContentHandler(ContentHandler contentHandler, Editable editable) {
        this.contentHandler = contentHandler;
        this.output = editable;
    }

    /* JADX INFO: renamed from: a */
    private final void m22042a() {
        Editable editable = this.output;
        Object[] spans = editable.getSpans(0, editable.length(), AnnotationSpan.class);
        ArrayList arrayList = new ArrayList();
        for (Object obj : spans) {
            if (this.output.getSpanFlags((AnnotationSpan) obj) == 17) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotationSpan annotationSpan = (AnnotationSpan) arrayList.get(i3);
            int spanStart = this.output.getSpanStart(annotationSpan);
            int length = this.output.length();
            this.output.removeSpan(annotationSpan);
            if (spanStart != length) {
                this.output.setSpan(annotationSpan, spanStart, length, 33);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m22043b(Attributes attributes) {
        int length = attributes.getLength();
        for (int i3 = 0; i3 < length; i3++) {
            String localName = attributes.getLocalName(i3);
            if (localName == null) {
                localName = "";
            }
            String value = attributes.getValue(i3);
            String str = value != null ? value : "";
            if (localName.length() > 0 && str.length() > 0) {
                int length2 = this.output.length();
                this.output.setSpan(new AnnotationSpan(localName, str), length2, length2, 17);
            }
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void characters(char[] p2, int p3, int p4) throws SAXException {
        this.contentHandler.characters(p2, p3, p4);
    }

    @Override // org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        this.contentHandler.endDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String qName) throws SAXException {
        if (Intrinsics.m151739e(localName, "annotation")) {
            m22042a();
        } else {
            this.contentHandler.endElement(uri, localName, qName);
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void endPrefixMapping(String p2) throws SAXException {
        this.contentHandler.endPrefixMapping(p2);
    }

    @Override // org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] p2, int p3, int p4) throws SAXException {
        this.contentHandler.ignorableWhitespace(p2, p3, p4);
    }

    @Override // org.xml.sax.ContentHandler
    public void processingInstruction(String p2, String p3) throws SAXException {
        this.contentHandler.processingInstruction(p2, p3);
    }

    @Override // org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator p2) {
        this.contentHandler.setDocumentLocator(p2);
    }

    @Override // org.xml.sax.ContentHandler
    public void skippedEntity(String p2) throws SAXException {
        this.contentHandler.skippedEntity(p2);
    }

    @Override // org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.contentHandler.startDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes atts) throws SAXException {
        if (!Intrinsics.m151739e(localName, "annotation")) {
            this.contentHandler.startElement(uri, localName, qName, atts);
        } else if (atts != null) {
            m22043b(atts);
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void startPrefixMapping(String p2, String p3) throws SAXException {
        this.contentHandler.startPrefixMapping(p2, p3);
    }
}
