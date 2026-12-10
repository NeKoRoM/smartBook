package com.applovin.impl;

import android.util.Xml;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: renamed from: com.applovin.impl.fs */
/* JADX INFO: loaded from: classes5.dex */
public class C4374fs {

    /* JADX INFO: renamed from: a */
    private final C5030n f54573a;

    /* JADX INFO: renamed from: b */
    private Stack f54574b;

    /* JADX INFO: renamed from: c */
    private StringBuilder f54575c;

    /* JADX INFO: renamed from: d */
    private long f54576d;

    /* JADX INFO: renamed from: e */
    private b f54577e;

    /* JADX INFO: renamed from: com.applovin.impl.fs$a */
    /* JADX INFO: loaded from: classes.dex */
    class a implements ContentHandler {
        a() {
        }

        @Override // org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i3, int i4) {
            String strTrim = new String(Arrays.copyOfRange(cArr, i3, i4)).trim();
            if (StringUtils.isValidString(strTrim)) {
                C4374fs.this.f54575c.append(strTrim);
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void endDocument() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - C4374fs.this.f54576d;
            C5030n unused = C4374fs.this.f54573a;
            if (C5030n.m52216a()) {
                C4374fs.this.f54573a.m52227a("XmlParser", "Finished parsing in " + seconds + " seconds");
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            C4374fs c4374fs = C4374fs.this;
            c4374fs.f54577e = (b) c4374fs.f54574b.pop();
            C4374fs.this.f54577e.m48147d(C4374fs.this.f54575c.toString().trim());
            C4374fs.this.f54575c.setLength(0);
        }

        @Override // org.xml.sax.ContentHandler
        public void endPrefixMapping(String str) {
        }

        @Override // org.xml.sax.ContentHandler
        public void ignorableWhitespace(char[] cArr, int i3, int i4) {
        }

        @Override // org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
        }

        @Override // org.xml.sax.ContentHandler
        public void setDocumentLocator(Locator locator) {
        }

        @Override // org.xml.sax.ContentHandler
        public void skippedEntity(String str) {
        }

        @Override // org.xml.sax.ContentHandler
        public void startDocument() {
            C5030n unused = C4374fs.this.f54573a;
            if (C5030n.m52216a()) {
                C4374fs.this.f54573a.m52227a("XmlParser", "Begin parsing...");
            }
            C4374fs.this.f54576d = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        }

        @Override // org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            try {
                b bVar = !C4374fs.this.f54574b.isEmpty() ? (b) C4374fs.this.f54574b.peek() : null;
                b bVar2 = new b(str2, C4374fs.this.m48140a(attributes), bVar);
                if (bVar != null) {
                    bVar.m48146a(bVar2);
                }
                C4374fs.this.f54574b.push(bVar2);
            } catch (Exception e3) {
                C5030n unused = C4374fs.this.f54573a;
                if (C5030n.m52216a()) {
                    C4374fs.this.f54573a.m52228a("XmlParser", "Unable to process element <" + str2 + ">", e3);
                }
                throw new SAXException("Failed to start element", e3);
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void startPrefixMapping(String str, String str2) {
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fs$b */
    /* JADX INFO: loaded from: classes14.dex */
    private static class b extends C4337es {
        b(String str, Map map, C4337es c4337es) {
            super(str, map, c4337es);
        }

        /* JADX INFO: renamed from: a */
        void m48146a(C4337es c4337es) {
            if (c4337es == null) {
                throw new IllegalArgumentException("None specified.");
            }
            this.f54307e.add(c4337es);
        }

        /* JADX INFO: renamed from: d */
        void m48147d(String str) {
            this.f54306d = str;
        }
    }

    C4374fs(C5018j c5018j) {
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f54573a = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    public static C4337es m48136a(String str, C5018j c5018j) {
        return new C4374fs(c5018j).m48145a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Map m48140a(Attributes attributes) {
        if (attributes == null) {
            return Collections.emptyMap();
        }
        int length = attributes.getLength();
        HashMap map = new HashMap(length);
        for (int i3 = 0; i3 < length; i3++) {
            map.put(attributes.getQName(i3), attributes.getValue(i3));
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public C4337es m48145a(String str) throws SAXException {
        if (str == null) {
            throw new IllegalArgumentException("Unable to parse. No XML specified.");
        }
        this.f54575c = new StringBuilder();
        this.f54574b = new Stack();
        this.f54577e = null;
        Xml.parse(str, new a());
        b bVar = this.f54577e;
        if (bVar != null) {
            return bVar;
        }
        throw new SAXException("Unable to parse XML into node");
    }
}
