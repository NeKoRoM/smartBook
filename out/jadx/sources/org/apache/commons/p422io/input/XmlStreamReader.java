package org.apache.commons.p422io.input;

import com.json.InterfaceC13347c3;
import com.kursx.smartbook.p211db.model.Word;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Segment;
import org.apache.commons.p422io.ByteOrderMark;
import org.apache.commons.p422io.IOUtils;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;

/* JADX INFO: loaded from: classes10.dex */
public class XmlStreamReader extends Reader {

    /* JADX INFO: renamed from: f */
    private static final String f185062f;

    /* JADX INFO: renamed from: g */
    private static final String f185063g;

    /* JADX INFO: renamed from: h */
    private static final String f185064h;

    /* JADX INFO: renamed from: i */
    private static final String f185065i;

    /* JADX INFO: renamed from: j */
    private static final String f185066j;

    /* JADX INFO: renamed from: k */
    private static final ByteOrderMark[] f185067k;

    /* JADX INFO: renamed from: l */
    private static final ByteOrderMark[] f185068l;

    /* JADX INFO: renamed from: m */
    private static final Pattern f185069m;

    /* JADX INFO: renamed from: n */
    public static final Pattern f185070n;

    /* JADX INFO: renamed from: b */
    private final Reader f185071b;

    /* JADX INFO: renamed from: c */
    private final String f185072c;

    /* JADX INFO: renamed from: d */
    private final String f185073d;

    /* JADX INFO: loaded from: classes12.dex */
    public static class Builder extends AbstractStreamBuilder<XmlStreamReader, Builder> {

        /* JADX INFO: renamed from: k */
        private boolean f185074k;

        /* JADX INFO: renamed from: l */
        private boolean f185075l;

        /* JADX INFO: renamed from: m */
        private String f185076m;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public XmlStreamReader get() {
            String strName = this.f185074k ? null : m162311l().name();
            return this.f185076m == null ? new XmlStreamReader(m162312m(), this.f185075l, strName) : new XmlStreamReader(m162312m(), this.f185076m, this.f185075l, strName);
        }
    }

    static {
        String strName = StandardCharsets.UTF_8.name();
        f185062f = strName;
        f185063g = StandardCharsets.US_ASCII.name();
        String strName2 = StandardCharsets.UTF_16BE.name();
        f185064h = strName2;
        String strName3 = StandardCharsets.UTF_16LE.name();
        f185065i = strName3;
        f185066j = StandardCharsets.UTF_16.name();
        f185067k = new ByteOrderMark[]{ByteOrderMark.f184558d, ByteOrderMark.f184559f, ByteOrderMark.f184560g, ByteOrderMark.f184561h, ByteOrderMark.f184562i};
        f185068l = new ByteOrderMark[]{new ByteOrderMark(strName, 60, 63, 120, InterfaceC13347c3.d.b.f99516g), new ByteOrderMark(strName2, 0, 60, 0, 63), new ByteOrderMark(strName3, 60, 0, 63, 0), new ByteOrderMark("UTF-32BE", 0, 0, 0, 60, 0, 0, 0, 63, 0, 0, 0, 120, 0, 0, 0, InterfaceC13347c3.d.b.f99516g), new ByteOrderMark("UTF-32LE", 60, 0, 0, 0, 63, 0, 0, 0, 120, 0, 0, 0, InterfaceC13347c3.d.b.f99516g, 0, 0, 0), new ByteOrderMark("CP1047", 76, InterfaceC13347c3.d.b.f99518i, 167, 148)};
        f185069m = Pattern.compile("charset=[\"']?([.[^; \"']]*)[\"']?");
        f185070n = Pattern.compile("^<\\?xml\\s+version\\s*=\\s*(?:(?:\"1\\.[0-9]+\")|(?:'1.[0-9]+'))\\s+encoding\\s*=\\s*((?:\"[A-Za-z0-9][A-Za-z0-9._+:-]*\")|(?:'[A-Za-z0-9][A-Za-z0-9._+:-]*'))", 8);
    }

    public XmlStreamReader(InputStream inputStream, String str, boolean z2, String str2) throws XmlStreamReaderException {
        this.f185073d = str2;
        Objects.requireNonNull(inputStream, "inputStream");
        BOMInputStream bOMInputStream = new BOMInputStream(new BufferedInputStream(inputStream, Segment.SIZE), false, f185067k);
        BOMInputStream bOMInputStream2 = new BOMInputStream(bOMInputStream, true, f185068l);
        String strM162811k = m162811k(bOMInputStream, bOMInputStream2, z2, str);
        this.f185072c = strM162811k;
        this.f185071b = new InputStreamReader(bOMInputStream2, strM162811k);
    }

    public XmlStreamReader(InputStream inputStream, boolean z2, String str) throws XmlStreamReaderException {
        this.f185073d = str;
        Objects.requireNonNull(inputStream, "inputStream");
        BOMInputStream bOMInputStream = new BOMInputStream(new BufferedInputStream(inputStream, Segment.SIZE), false, f185067k);
        BOMInputStream bOMInputStream2 = new BOMInputStream(bOMInputStream, true, f185068l);
        String strM162810j = m162810j(bOMInputStream, bOMInputStream2, z2);
        this.f185072c = strM162810j;
        this.f185071b = new InputStreamReader(bOMInputStream2, strM162810j);
    }

    /* JADX INFO: renamed from: c */
    private String m162804c(String str, XmlStreamReaderException xmlStreamReaderException) {
        if (str != null && str.startsWith("text/html")) {
            try {
                return m162812a(xmlStreamReaderException.m162815a(), xmlStreamReaderException.m162818d(), xmlStreamReaderException.m162817c(), true, "text/xml" + str.substring(9));
            } catch (XmlStreamReaderException e3) {
                xmlStreamReaderException = e3;
            }
        }
        String strM162817c = xmlStreamReaderException.m162817c();
        if (strM162817c == null) {
            strM162817c = xmlStreamReaderException.m162816b();
        }
        if (strM162817c != null) {
            return strM162817c;
        }
        String str2 = this.f185073d;
        return str2 == null ? f185062f : str2;
    }

    /* JADX INFO: renamed from: d */
    static String m162805d(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(Word.TAGS_SPLITTER)) <= -1) {
            return null;
        }
        Matcher matcher = f185069m.matcher(str.substring(iIndexOf + 1));
        String strGroup = matcher.find() ? matcher.group(1) : null;
        if (strGroup != null) {
            return strGroup.toUpperCase(Locale.ROOT);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    static String m162806e(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(Word.TAGS_SPLITTER);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return str.trim();
    }

    /* JADX INFO: renamed from: g */
    private static String m162807g(InputStream inputStream, String str) throws IOException {
        if (str != null) {
            byte[] bArrM162254d = IOUtils.m162254d();
            inputStream.mark(Segment.SIZE);
            int i3 = inputStream.read(bArrM162254d, 0, Segment.SIZE);
            String str2 = "";
            int iIndexOf = -1;
            int i4 = 0;
            int i5 = Segment.SIZE;
            while (i3 != -1 && iIndexOf == -1 && i4 < 8192) {
                i4 += i3;
                i5 -= i3;
                i3 = inputStream.read(bArrM162254d, i4, i5);
                str2 = new String(bArrM162254d, 0, i4, str);
                iIndexOf = str2.indexOf(62);
            }
            if (iIndexOf == -1) {
                if (i3 == -1) {
                    throw new IOException("Unexpected end of XML stream");
                }
                throw new IOException("XML prolog or ROOT element not found on first " + i4 + " bytes");
            }
            if (i4 > 0) {
                inputStream.reset();
                BufferedReader bufferedReader = new BufferedReader(new StringReader(str2.substring(0, iIndexOf + 1)));
                final StringBuilder sb = new StringBuilder();
                AbstractC25560t.m162605f(bufferedReader.lines(), new IOConsumer() { // from class: org.apache.commons.io.input.e1
                    @Override // org.apache.commons.p422io.function.IOConsumer
                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Consumer mo162527a() {
                        return AbstractC25560t.m162600a(this);
                    }

                    @Override // org.apache.commons.p422io.function.IOConsumer
                    public final void accept(Object obj) {
                        sb.append((String) obj);
                    }
                });
                Matcher matcher = f185070n.matcher(sb);
                if (matcher.find()) {
                    String upperCase = matcher.group(1).toUpperCase(Locale.ROOT);
                    return upperCase.substring(1, upperCase.length() - 1);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    static boolean m162808h(String str) {
        return str != null && (str.equals("application/xml") || str.equals("application/xml-dtd") || str.equals("application/xml-external-parsed-entity") || (str.startsWith("application/") && str.endsWith("+xml")));
    }

    /* JADX INFO: renamed from: i */
    static boolean m162809i(String str) {
        return str != null && (str.equals("text/xml") || str.equals("text/xml-external-parsed-entity") || (str.startsWith("text/") && str.endsWith("+xml")));
    }

    /* JADX INFO: renamed from: j */
    private String m162810j(BOMInputStream bOMInputStream, BOMInputStream bOMInputStream2, boolean z2) throws XmlStreamReaderException {
        String strM162625h = bOMInputStream.m162625h();
        String strM162625h2 = bOMInputStream2.m162625h();
        try {
            return m162813b(strM162625h, strM162625h2, m162807g(bOMInputStream2, strM162625h2));
        } catch (XmlStreamReaderException e3) {
            if (z2) {
                return m162804c(null, e3);
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: k */
    private String m162811k(BOMInputStream bOMInputStream, BOMInputStream bOMInputStream2, boolean z2, String str) throws XmlStreamReaderException {
        String strM162625h = bOMInputStream.m162625h();
        String strM162625h2 = bOMInputStream2.m162625h();
        try {
            return m162812a(strM162625h, strM162625h2, m162807g(bOMInputStream2, strM162625h2), z2, str);
        } catch (XmlStreamReaderException e3) {
            if (z2) {
                return m162804c(str, e3);
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: a */
    String m162812a(String str, String str2, String str3, boolean z2, String str4) throws XmlStreamReaderException {
        if (z2 && str3 != null) {
            return str3;
        }
        String strM162806e = m162806e(str4);
        String strM162805d = m162805d(str4);
        boolean zM162808h = m162808h(strM162806e);
        boolean zM162809i = m162809i(strM162806e);
        if (!zM162808h && !zM162809i) {
            throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], Illegal MIME", strM162806e, strM162805d, str, str2, str3), strM162806e, strM162805d, str, str2, str3);
        }
        if (strM162805d == null) {
            if (zM162808h) {
                return m162813b(str, str2, str3);
            }
            String str5 = this.f185073d;
            return str5 == null ? f185063g : str5;
        }
        if (strM162805d.equals(f185064h) || strM162805d.equals(f185065i)) {
            if (str == null) {
                return strM162805d;
            }
            throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], BOM must be null", strM162806e, strM162805d, str, str2, str3), strM162806e, strM162805d, str, str2, str3);
        }
        String str6 = f185066j;
        if (strM162805d.equals(str6)) {
            if (str == null || !str.startsWith(str6)) {
                throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], encoding mismatch", strM162806e, strM162805d, str, str2, str3), strM162806e, strM162805d, str, str2, str3);
            }
            return str;
        }
        if (strM162805d.equals("UTF-32BE") || strM162805d.equals("UTF-32LE")) {
            if (str == null) {
                return strM162805d;
            }
            throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], BOM must be null", strM162806e, strM162805d, str, str2, str3), strM162806e, strM162805d, str, str2, str3);
        }
        if (!strM162805d.equals("UTF-32")) {
            return strM162805d;
        }
        if (str == null || !str.startsWith("UTF-32")) {
            throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], encoding mismatch", strM162806e, strM162805d, str, str2, str3), strM162806e, strM162805d, str, str2, str3);
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    String m162813b(String str, String str2, String str3) throws XmlStreamReaderException {
        if (str == null) {
            if (str2 != null && str3 != null) {
                return (str3.equals(f185066j) && (str2.equals(f185064h) || str2.equals(f185065i))) ? str2 : str3;
            }
            String str4 = this.f185073d;
            return str4 == null ? f185062f : str4;
        }
        String str5 = f185062f;
        if (str.equals(str5)) {
            if (str2 != null && !str2.equals(str5)) {
                throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
            }
            if (str3 == null || str3.equals(str5)) {
                return str;
            }
            throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
        }
        if (str.equals(f185064h) || str.equals(f185065i)) {
            if (str2 != null && !str2.equals(str)) {
                throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
            }
            if (str3 == null || str3.equals(f185066j) || str3.equals(str)) {
                return str;
            }
            throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
        }
        if (!str.equals("UTF-32BE") && !str.equals("UTF-32LE")) {
            throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] unknown BOM", str, str2, str3), str, str2, str3);
        }
        if (str2 != null && !str2.equals(str)) {
            throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
        }
        if (str3 == null || str3.equals("UTF-32") || str3.equals(str)) {
            return str;
        }
        throw new XmlStreamReaderException(MessageFormat.format("Illegal encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f185071b.close();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) {
        return this.f185071b.read(cArr, i3, i4);
    }
}
