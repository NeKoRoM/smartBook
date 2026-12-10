package nl.siegmann.epublib.util.commons.p415io;

import com.json.InterfaceC13347c3;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.text.MessageFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class XmlStreamReader extends Reader {

    /* JADX INFO: renamed from: f */
    private static final ByteOrderMark[] f184310f = {ByteOrderMark.f184305d, ByteOrderMark.f184306f, ByteOrderMark.f184307g};

    /* JADX INFO: renamed from: g */
    private static final ByteOrderMark[] f184311g = {new ByteOrderMark(C16907C.UTF8_NAME, 60, 63, 120, InterfaceC13347c3.d.b.f99516g), new ByteOrderMark("UTF-16BE", 0, 60, 0, 63), new ByteOrderMark("UTF-16LE", 60, 0, 63, 0), new ByteOrderMark("CP1047", 76, InterfaceC13347c3.d.b.f99518i, 167, 148)};

    /* JADX INFO: renamed from: h */
    private static final Pattern f184312h = Pattern.compile("charset=[\"']?([.[^; \"']]*)[\"']?");

    /* JADX INFO: renamed from: i */
    public static final Pattern f184313i = Pattern.compile("<\\?xml.*encoding[\\s]*=[\\s]*((?:\".[^\"]*\")|(?:'.[^']*'))", 8);

    /* JADX INFO: renamed from: b */
    private final Reader f184314b;

    /* JADX INFO: renamed from: c */
    private final String f184315c;

    /* JADX INFO: renamed from: d */
    private final String f184316d;

    public XmlStreamReader(InputStream inputStream, String str) {
        this(inputStream, str, true);
    }

    public XmlStreamReader(InputStream inputStream, String str, boolean z2) {
        this(inputStream, str, z2, null);
    }

    public XmlStreamReader(InputStream inputStream, String str, boolean z2, String str2) throws XmlStreamReaderException {
        this.f184316d = str2;
        BOMInputStream bOMInputStream = new BOMInputStream(new BufferedInputStream(inputStream, 4096), false, f184310f);
        BOMInputStream bOMInputStream2 = new BOMInputStream(bOMInputStream, true, f184311g);
        String strM161921c = m161921c(bOMInputStream, bOMInputStream2, str, z2);
        this.f184315c = strM161921c;
        this.f184314b = new InputStreamReader(bOMInputStream2, strM161921c);
    }

    /* JADX INFO: renamed from: c */
    private String m161921c(BOMInputStream bOMInputStream, BOMInputStream bOMInputStream2, String str, boolean z2) throws XmlStreamReaderException {
        String strM161914g = bOMInputStream.m161914g();
        String strM161914g2 = bOMInputStream2.m161914g();
        try {
            return m161928a(str, strM161914g, strM161914g2, m161925h(bOMInputStream2, strM161914g2), z2);
        } catch (XmlStreamReaderException e3) {
            if (z2) {
                return m161922d(str, e3);
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: d */
    private String m161922d(String str, XmlStreamReaderException xmlStreamReaderException) {
        if (str != null && str.startsWith("text/html")) {
            try {
                return m161928a("text/xml" + str.substring(9), xmlStreamReaderException.m161930a(), xmlStreamReaderException.m161933d(), xmlStreamReaderException.m161932c(), true);
            } catch (XmlStreamReaderException e3) {
                xmlStreamReaderException = e3;
            }
        }
        String strM161932c = xmlStreamReaderException.m161932c();
        if (strM161932c == null) {
            strM161932c = xmlStreamReaderException.m161931b();
        }
        if (strM161932c != null) {
            return strM161932c;
        }
        String str2 = this.f184316d;
        return str2 == null ? C16907C.UTF8_NAME : str2;
    }

    /* JADX INFO: renamed from: e */
    static String m161923e(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(Word.TAGS_SPLITTER)) <= -1) {
            return null;
        }
        Matcher matcher = f184312h.matcher(str.substring(iIndexOf + 1));
        String strGroup = matcher.find() ? matcher.group(1) : null;
        if (strGroup != null) {
            return strGroup.toUpperCase();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    static String m161924g(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(Word.TAGS_SPLITTER);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return str.trim();
    }

    /* JADX INFO: renamed from: h */
    private static String m161925h(InputStream inputStream, String str) throws IOException {
        if (str == null) {
            return null;
        }
        byte[] bArr = new byte[4096];
        inputStream.mark(4096);
        int i3 = inputStream.read(bArr, 0, 4096);
        String str2 = null;
        int iIndexOf = -1;
        int i4 = 0;
        int i5 = 4096;
        while (i3 != -1 && iIndexOf == -1 && i4 < 4096) {
            i4 += i3;
            i5 -= i3;
            i3 = inputStream.read(bArr, i4, i5);
            str2 = new String(bArr, 0, i4, str);
            iIndexOf = str2.indexOf(62);
        }
        if (iIndexOf == -1) {
            if (i3 == -1) {
                throw new IOException("Unexpected end of XML stream");
            }
            throw new IOException("XML prolog or ROOT element not found on first " + i4 + " bytes");
        }
        if (i4 <= 0) {
            return null;
        }
        inputStream.reset();
        BufferedReader bufferedReader = new BufferedReader(new StringReader(str2.substring(0, iIndexOf + 1)));
        StringBuilder sb = new StringBuilder();
        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
            sb.append(line);
        }
        Matcher matcher = f184313i.matcher(sb);
        if (!matcher.find()) {
            return null;
        }
        String upperCase = matcher.group(1).toUpperCase();
        return upperCase.substring(1, upperCase.length() - 1);
    }

    /* JADX INFO: renamed from: i */
    static boolean m161926i(String str) {
        return str != null && (str.equals("application/xml") || str.equals("application/xml-dtd") || str.equals("application/xml-external-parsed-entity") || (str.startsWith("application/") && str.endsWith("+xml")));
    }

    /* JADX INFO: renamed from: j */
    static boolean m161927j(String str) {
        return str != null && (str.equals("text/xml") || str.equals("text/xml-external-parsed-entity") || (str.startsWith("text/") && str.endsWith("+xml")));
    }

    /* JADX INFO: renamed from: a */
    String m161928a(String str, String str2, String str3, String str4, boolean z2) throws XmlStreamReaderException {
        if (z2 && str4 != null) {
            return str4;
        }
        String strM161924g = m161924g(str);
        String strM161923e = m161923e(str);
        boolean zM161926i = m161926i(strM161924g);
        boolean zM161927j = m161927j(strM161924g);
        if (!zM161926i && !zM161927j) {
            throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], Invalid MIME", strM161924g, strM161923e, str2, str3, str4), strM161924g, strM161923e, str2, str3, str4);
        }
        if (strM161923e == null) {
            if (zM161926i) {
                return m161929b(str2, str3, str4);
            }
            String str5 = this.f184316d;
            return str5 == null ? C16907C.ASCII_NAME : str5;
        }
        if (strM161923e.equals("UTF-16BE") || strM161923e.equals("UTF-16LE")) {
            if (str2 == null) {
                return strM161923e;
            }
            throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], BOM must be NULL", strM161924g, strM161923e, str2, str3, str4), strM161924g, strM161923e, str2, str3, str4);
        }
        if (!strM161923e.equals(C16907C.UTF16_NAME)) {
            return strM161923e;
        }
        if (str2 == null || !str2.startsWith(C16907C.UTF16_NAME)) {
            throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], encoding mismatch", strM161924g, strM161923e, str2, str3, str4), strM161924g, strM161923e, str2, str3, str4);
        }
        return str2;
    }

    /* JADX INFO: renamed from: b */
    String m161929b(String str, String str2, String str3) throws XmlStreamReaderException {
        if (str == null) {
            if (str2 != null && str3 != null) {
                return (str3.equals(C16907C.UTF16_NAME) && (str2.equals("UTF-16BE") || str2.equals("UTF-16LE"))) ? str2 : str3;
            }
            String str4 = this.f184316d;
            return str4 == null ? C16907C.UTF8_NAME : str4;
        }
        if (str.equals(C16907C.UTF8_NAME)) {
            if (str2 != null && !str2.equals(C16907C.UTF8_NAME)) {
                throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
            }
            if (str3 == null || str3.equals(C16907C.UTF8_NAME)) {
                return str;
            }
            throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
        }
        if (!str.equals("UTF-16BE") && !str.equals("UTF-16LE")) {
            throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] unknown BOM", str, str2, str3), str, str2, str3);
        }
        if (str2 != null && !str2.equals(str)) {
            throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
        }
        if (str3 == null || str3.equals(C16907C.UTF16_NAME) || str3.equals(str)) {
            return str;
        }
        throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f184314b.close();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) {
        return this.f184314b.read(cArr, i3, i4);
    }
}
